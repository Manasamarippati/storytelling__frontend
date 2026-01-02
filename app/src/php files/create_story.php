<?php
// Set headers FIRST before any output
header("Content-Type: application/json");
header("Access-Control-Allow-Origin: *");
header("Access-Control-Allow-Methods: POST, GET, OPTIONS");
header("Access-Control-Allow-Headers: Content-Type");

// Handle preflight requests
if ($_SERVER['REQUEST_METHOD'] === 'OPTIONS') {
    http_response_code(200);
    exit;
}

// Error handling to prevent HTML errors breaking JSON
error_reporting(0);

try {
    include 'db.php';

    // Support both form-data and raw JSON
    $data = json_decode(file_get_contents('php://input'), true);

    $user_id = $_POST['user_id'] ?? $data['user_id'] ?? '';
    $sketch_id = $_POST['sketch_id'] ?? $data['sketch_id'] ?? null;
    $story_text = $_POST['story_text'] ?? $data['story_text'] ?? '';
    $title = $_POST['title'] ?? $data['title'] ?? 'Untitled Story';

    if ($user_id == '' || $story_text == '') {
        echo json_encode(["status" => "error", "message" => "User ID and story text are required"]);
        exit;
    }

    $stmt = $conn->prepare("INSERT INTO stories (user_id, sketch_id, story_text, title, created_at) VALUES (?, ?, ?, ?, NOW())");
    $stmt->bind_param("iiss", $user_id, $sketch_id, $story_text, $title);

    if ($stmt->execute()) {
        echo json_encode([
            "status" => "success",
            "message" => "Story created successfully",
            "data" => [
                "id" => $stmt->insert_id,
                "user_id" => $user_id,
                "sketch_id" => $sketch_id,
                "title" => $title,
                "story_text" => $story_text,
                "created_at" => date("Y-m-d H:i:s")
            ]
        ]);
    } else {
        echo json_encode(["status" => "error", "message" => "Failed to create story"]);
    }
} catch (Exception $e) {
    echo json_encode([
        "status" => "error",
        "message" => "Server error: " . $e->getMessage()
    ]);
}
?>
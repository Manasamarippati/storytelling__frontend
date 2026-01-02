<?php
// Set headers FIRST
header("Content-Type: application/json");
header("Access-Control-Allow-Origin: *");
header("Access-Control-Allow-Methods: POST, OPTIONS");
header("Access-Control-Allow-Headers: Content-Type");

if ($_SERVER['REQUEST_METHOD'] === 'OPTIONS') {
    http_response_code(200);
    exit;
}

error_reporting(0);

try {
    include 'db.php';

    if ($_SERVER['REQUEST_METHOD'] == 'POST') {
        $user_id = $_POST['user_id'] ?? '';
        $title = $_POST['title'] ?? 'Untitled Sketch';

        if (!isset($_FILES['sketch']) || $user_id == '') {
            echo json_encode(["status" => "error", "message" => "User ID or file missing"]);
            exit;
        }

        $file = $_FILES['sketch'];
        $image_url = 'uploads/' . time() . '_' . basename($file['name']);

        if (!file_exists('uploads')) {
            mkdir('uploads', 0777, true);
        }

        if (move_uploaded_file($file['tmp_name'], $image_url)) {
            $stmt = $conn->prepare("INSERT INTO sketches (user_id, image_url, title, created_at) VALUES (?, ?, ?, NOW())");
            $stmt->bind_param("iss", $user_id, $image_url, $title);
            if ($stmt->execute()) {
                echo json_encode([
                    "status" => "success",
                    "message" => "Sketch uploaded successfully",
                    "data" => [
                        "id" => $stmt->insert_id,
                        "user_id" => $user_id,
                        "image_url" => $image_url,
                        "title" => $title,
                        "created_at" => date("Y-m-d H:i:s")
                    ]
                ]);
            } else {
                echo json_encode(["status" => "error", "message" => "Database insert failed"]);
            }
        } else {
            echo json_encode(["status" => "error", "message" => "File upload failed"]);
        }
    } else {
        echo json_encode(["status" => "error", "message" => "POST method required"]);
    }
} catch (Exception $e) {
    echo json_encode(["status" => "error", "message" => "Server error: " . $e->getMessage()]);
}
?>
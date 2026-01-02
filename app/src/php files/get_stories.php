<?php
// Set headers FIRST
header("Content-Type: application/json");
header("Access-Control-Allow-Origin: *");
header("Access-Control-Allow-Methods: GET, OPTIONS");
header("Access-Control-Allow-Headers: Content-Type");

if ($_SERVER['REQUEST_METHOD'] === 'OPTIONS') {
    http_response_code(200);
    exit;
}

error_reporting(0);

try {
    include 'db.php';

    $user_id = $_GET['user_id'] ?? null;

    if ($user_id) {
        $stmt = $conn->prepare("SELECT * FROM stories WHERE user_id = ? ORDER BY created_at DESC");
        $stmt->bind_param("i", $user_id);
        $stmt->execute();
        $result = $stmt->get_result();
    } else {
        $result = $conn->query("SELECT * FROM stories ORDER BY created_at DESC");
    }

    $stories = [];
    while ($row = $result->fetch_assoc()) {
        $stories[] = $row;
    }

    echo json_encode(["status" => "success", "data" => $stories]);
} catch (Exception $e) {
    echo json_encode(["status" => "error", "message" => $e->getMessage()]);
}
?>
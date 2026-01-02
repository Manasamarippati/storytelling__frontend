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

    $data = json_decode(file_get_contents('php://input'), true);

    $username = $_POST['username'] ?? $data['username'] ?? '';
    $email = $_POST['email'] ?? $data['email'] ?? '';
    $phone = $_POST['phone'] ?? $data['phone'] ?? '';
    $password = $_POST['password'] ?? $data['password'] ?? '';
    $usertype = $_POST['usertype'] ?? $data['usertype'] ?? 'user';

    // Only require username, email, and password
    if ($username == '' || $email == '' || $password == '') {
        echo json_encode(["status" => "error", "message" => "Username, email and password are required"]);
        exit;
    }

    // Check if email already exists
    $checkStmt = $conn->prepare("SELECT id FROM users WHERE email = ?");
    $checkStmt->bind_param("s", $email);
    $checkStmt->execute();
    $checkResult = $checkStmt->get_result();

    if ($checkResult->num_rows > 0) {
        echo json_encode(["status" => "error", "message" => "Email already exists"]);
        exit;
    }

    // Insert new user
    $stmt = $conn->prepare("INSERT INTO users (username, email, phone, password, usertype) VALUES (?, ?, ?, ?, ?)");
    $stmt->bind_param("sssss", $username, $email, $phone, $password, $usertype);

    if ($stmt->execute()) {
        echo json_encode([
            "status" => "success",
            "message" => "Account created successfully",
            "data" => [
                "id" => $stmt->insert_id,
                "username" => $username,
                "email" => $email,
                "usertype" => $usertype
            ]
        ]);
    } else {
        echo json_encode(["status" => "error", "message" => "Registration failed"]);
    }
} catch (Exception $e) {
    echo json_encode([
        "status" => "error",
        "message" => "Server error: " . $e->getMessage()
    ]);
}
?>
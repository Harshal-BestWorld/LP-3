/*
 
// SPDX-License-Identifier: MIT
pragma solidity ^0.8.0;

contract StudentData {
    // Structure to represent a student
    struct Student {
        uint256 id;
        string name;
        uint8 age;
        string course;
    }

    // Dynamic array to store multiple students
    Student[] public students;

    // Event logs for actions
    event StudentAdded(uint256 id, string name, uint8 age, string course);
    event EtherReceived(address sender, uint256 amount);

    // Function to add a new student
    function addStudent(uint256 _id, string memory _name, uint8 _age, string memory _course) public {
        Student memory newStudent = Student(_id, _name, _age, _course);
        students.push(newStudent); // Add to array
        emit StudentAdded(_id, _name, _age, _course);
    }

    // Function to get total number of students
    function getStudentCount() public view returns (uint256) {
        return students.length;
    }

    // Function to get a student’s details by index
    function getStudent(uint256 _index)
        public
        view
        returns (uint256 id, string memory name, uint8 age, string memory course)
    {
        require(_index < students.length, "Invalid index");
        Student memory s = students[_index];
        return (s.id, s.name, s.age, s.course);
    }

    // Fallback function — triggered when contract receives Ether or invalid call
    fallback() external payable {
        emit EtherReceived(msg.sender, msg.value);
    }

    // Receive function — handles plain Ether transfers
    receive() external payable {
        emit EtherReceived(msg.sender, msg.value);
    }
}



*/
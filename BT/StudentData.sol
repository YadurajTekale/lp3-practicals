// SPDX-License-Identifier: MIT
pragma solidity ^0.8.0;

contract StudentData {
    // Structure: groups one student's fields
    struct Student {
        uint id;
        string name;
        uint marks;
    }

    // Array: list of all students
    Student[] public students;

    event Received(address from, uint amount);

    function addStudent(uint _id, string memory _name, uint _marks) public {
        students.push(Student(_id, _name, _marks));
    }

    function getStudent(uint index) public view returns (uint, string memory, uint) {
        Student memory s = students[index];
        return (s.id, s.name, s.marks);
    }

    function getCount() public view returns (uint) {
        return students.length;
    }

    // Fallback: runs when a call matches no function
    fallback() external payable {
        emit Received(msg.sender, msg.value);
    }

    // receive: runs when plain Ether is sent with no data
    receive() external payable {
        emit Received(msg.sender, msg.value);
    }
}

package com.example.library_management.service;

import com.example.library_management.dto.BorrowCreateDTO;
import com.example.library_management.entity.Borrow;
import com.example.library_management.repository.BorrowRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BorrowService {

    @Autowired
    private BorrowRepository borrowRepository;

    public Borrow createBorrow(BorrowCreateDTO dto) {
        Borrow borrow = new Borrow();
        borrow.setUsername(dto.getUsername());
        borrow.setBookId(dto.getBookId());
        return borrowRepository.save(borrow);
    }
}

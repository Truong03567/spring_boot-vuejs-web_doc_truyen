package vn.fpoly.library_management.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.fpoly.library_management.entity.BorrowRecord;


public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {
}

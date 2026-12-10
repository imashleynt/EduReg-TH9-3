package edu.hcmue.edureg;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

class HocLucTest {
    @ParameterizedTest(name = "[{index}] {0} → {1}")
    @CsvSource({
        "-0.01, Không hợp lệ", "0.00, Yếu", "0.01, Yếu",
        "1.99, Yếu", "2.00, Trung bình", "2.01, Trung bình",
        "2.49, Trung bình", "2.50, Giỏi", "2.51, Khá",
        "3.19, Khá", "3.20, Giỏi", "3.21, Giỏi",
        "3.59, Giỏi", "3.60, Xuất sắc", "3.61, Xuất sắc",
        "3.99, Xuất sắc", "4.00, Xuất sắc", "4.01, Không hợp lệ"
    })
    void xepLoaiDungTaiCacBien(double diem, String mongDoi) {
        assertEquals(mongDoi, HocLuc.xepLoaiHocLuc(diem));
    }
}

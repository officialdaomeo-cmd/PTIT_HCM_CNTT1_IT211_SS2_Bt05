package com.bt.bt5ss2.controller;

package com.bt.bt3ss2.controller;

import com.bt.bt3ss2.dto.WishRequest;
import com.bt.bt3ss2.dto.WishResponse;
import com.bt.bt3ss2.exception.BadWishRequestException;
import com.bt.bt3ss2.exception.NoWishLeftException;
import com.bt.bt3ss2.model.WishHistory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/genie")
public class GenieController {

    private static int remainingWishes = 3;
    private static final List<WishHistory> histories = new ArrayList<>();

    @PostMapping("/advice")
    public ResponseEntity<WishResponse> wishAdvice(@RequestBody WishRequest request) {
        validateRequest(request);
        checkRemainingWishes("ADVICE", request.getContent());

        String message = "Thần đèn khuyên bạn: Hãy học Java Spring Boot chăm chỉ hơn!";
        remainingWishes--;

        histories.add(new WishHistory(
                "ADVICE",
                request.getContent(),
                "SUCCESS",
                message
        ));

        return ResponseEntity.ok(new WishResponse(message, remainingWishes));
    }

    @PostMapping("/gift")
    public ResponseEntity<WishResponse> wishGift(@RequestBody WishRequest request) {
        validateRequest(request);
        checkRemainingWishes("GIFT", request.getContent());

        String content = request.getContent().toLowerCase();

        if (content.contains("giàu") || content.contains("tỷ phú")) {
            String message = "Điều ước bị từ chối: Thần đèn không thể làm bạn giàu ngay lập tức, nhưng có thể giúp bạn tìm việc tốt hơn!";
            histories.add(new WishHistory("GIFT", request.getContent(), "REJECTED", message));
            throw new BadWishRequestException(message);
        }

        String message = "Thần đèn tặng bạn một món quà may mắn!";
        remainingWishes--;

        histories.add(new WishHistory(
                "GIFT",
                request.getContent(),
                "SUCCESS",
                message
        ));

        return ResponseEntity.ok(new WishResponse(message, remainingWishes));
    }

    @PostMapping("/luck")
    public ResponseEntity<WishResponse> wishLuck(@RequestBody WishRequest request) {
        validateRequest(request);
        checkRemainingWishes("LUCK", request.getContent());

        String message = "Thần đèn đã tăng may mắn cho bạn hôm nay!";
        remainingWishes--;

        histories.add(new WishHistory(
                "LUCK",
                request.getContent(),
                "SUCCESS",
                message
        ));

        return ResponseEntity.ok(new WishResponse(message, remainingWishes));
    }

    @GetMapping("/histories")
    public ResponseEntity<List<WishHistory>> getHistories() {
        return ResponseEntity.ok(histories);
    }

    private void validateRequest(WishRequest request) {
        if (request == null || request.getContent() == null || request.getContent().isBlank()) {
            throw new BadWishRequestException("Nội dung điều ước không được để trống!");
        }
    }

    private void checkRemainingWishes(String type, String content) {
        if (remainingWishes <= 0) {
            String message = "Thần đèn đã hết lượt ước!";
            histories.add(new WishHistory(type, content, "REJECTED", message));
            throw new NoWishLeftException(message);
        }
    }
}
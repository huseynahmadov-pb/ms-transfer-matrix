package az.company.ms.transfer.controller;

import az.company.ms.transfer.model.request.CreateTransferRequest;
import az.company.ms.transfer.service.TransferService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/transfers")
@RequiredArgsConstructor
public class TransferController {
    private final TransferService transferService;

    @PostMapping
    public ResponseEntity<Void> createTransfer(@RequestBody CreateTransferRequest request) {
        transferService.createTransfer(request);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }
}

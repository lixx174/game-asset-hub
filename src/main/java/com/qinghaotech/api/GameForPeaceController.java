package com.qinghaotech.api;

import com.qinghaotech.application.Result;
import com.qinghaotech.application.model.command.CreateQRCodeCommand;
import com.qinghaotech.application.model.dto.QRCodeDto;
import com.qinghaotech.application.service.GameForPeaceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 和平精英
 *
 * @author Jinx
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/game-for-peace")
public class GameForPeaceController {

    private final GameForPeaceService service;

    /**
     * 生成登录二维码
     *
     * @param command 创建二维码参数
     * @return 二维码
     */
    @GetMapping("/qr-code/create")
    public Result<QRCodeDto> createQRCode(CreateQRCodeCommand command) {
        return Result.succeed(service.createQRCode(command));
    }

    @GetMapping("/authorize")
    public Result<Void> authorize() {
        return Result.succeed(service::authorize);
    }
}

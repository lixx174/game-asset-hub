package com.qinghaotech.application.converter;

import com.qinghaotech.application.model.dto.QRCodeDto;
import com.qinghaotech.domain.primitive.QRCode;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

/**
 * @author Jinx
 */
@Mapper
public interface QRCodeConverter {

    @Mappings({
            @Mapping(target = "base64Data", source = "data")
    })
    QRCodeDto convert(QRCode qrCode);
}

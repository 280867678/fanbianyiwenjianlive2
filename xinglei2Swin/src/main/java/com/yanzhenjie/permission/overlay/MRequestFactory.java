package com.yanzhenjie.permission.overlay;

import com.yanzhenjie.permission.Options.OverlayRequestFactory;
import com.yanzhenjie.permission.source.Source;

public class MRequestFactory implements OverlayRequestFactory {
    public OverlayRequest create(Source source) {
        return new MRequest(source);
    }
}

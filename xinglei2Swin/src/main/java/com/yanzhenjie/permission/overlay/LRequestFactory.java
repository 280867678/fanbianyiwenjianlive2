package com.yanzhenjie.permission.overlay;

import com.yanzhenjie.permission.Options.OverlayRequestFactory;
import com.yanzhenjie.permission.source.Source;

public class LRequestFactory implements OverlayRequestFactory {
    public OverlayRequest create(Source source) {
        return new LRequest(source);
    }
}

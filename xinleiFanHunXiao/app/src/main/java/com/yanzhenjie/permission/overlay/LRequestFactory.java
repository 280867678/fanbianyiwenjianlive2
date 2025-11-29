package com.yanzhenjie.permission.overlay;

import com.yanzhenjie.permission.Options;
import com.yanzhenjie.permission.source.Source;

/* loaded from: classes14.dex */
public class LRequestFactory implements Options.OverlayRequestFactory {
    @Override // com.yanzhenjie.permission.Options.OverlayRequestFactory
    public OverlayRequest create(Source source) {
        return new LRequest(source);
    }
}

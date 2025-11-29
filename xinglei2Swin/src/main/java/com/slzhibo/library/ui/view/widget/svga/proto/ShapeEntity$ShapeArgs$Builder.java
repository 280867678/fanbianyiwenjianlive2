package com.slzhibo.library.ui.view.widget.svga.proto;

import com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity.ShapeArgs;
import com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder;

public final class ShapeEntity$ShapeArgs$Builder extends Message$Builder<ShapeArgs, ShapeEntity$ShapeArgs$Builder> {
    public String d;

    public ShapeEntity$ShapeArgs$Builder d(String str) {
        this.d = str;
        return this;
    }

    public ShapeArgs build() {
        return new ShapeArgs(this.d, super.buildUnknownFields());
    }
}

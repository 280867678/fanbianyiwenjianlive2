package com.slzhibo.library.ui.view.widget.svga.proto;

import com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder;
import com.slzhibo.library.ui.view.widget.svga.wire.internal.Internal;
import java.util.List;

public final class SpriteEntity$Builder extends Message$Builder<SpriteEntity, SpriteEntity$Builder> {
    public List<FrameEntity> frames = Internal.newMutableList();
    public String imageKey;
    public String matteKey;

    public SpriteEntity$Builder imageKey(String str) {
        this.imageKey = str;
        return this;
    }

    public SpriteEntity$Builder frames(List<FrameEntity> list) {
        Internal.checkElementsNotNull((List) list);
        this.frames = list;
        return this;
    }

    public SpriteEntity$Builder matteKey(String str) {
        this.matteKey = str;
        return this;
    }

    public SpriteEntity build() {
        return new SpriteEntity(this.imageKey, this.frames, this.matteKey, super.buildUnknownFields());
    }
}

package com.slzhibo.library.ui.view.widget.svga.proto;

import com.slzhibo.library.ui.view.widget.svga.wire.Message;
import com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.ui.view.widget.svga.wire.WireField;
import com.slzhibo.library.ui.view.widget.svga.wire.WireField.Label;
import com.slzhibo.library.ui.view.widget.svga.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

public final class SpriteEntity extends Message<SpriteEntity, SpriteEntity$Builder> {
    public static final ProtoAdapter<SpriteEntity> ADAPTER = new SpriteEntity$ProtoAdapter_SpriteEntity();
    public static final String DEFAULT_IMAGEKEY = "";
    public static final String DEFAULT_MATTEKEY = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.proto.FrameEntity#ADAPTER", label = Label.REPEATED, tag = 2)
    public final List<FrameEntity> frames;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#STRING", tag = 1)
    public final String imageKey;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#STRING", tag = 3)
    public final String matteKey;

    public SpriteEntity(String str, List<FrameEntity> list, String str2) {
        this(str, list, str2, ByteString.EMPTY);
    }

    public SpriteEntity(String str, List<FrameEntity> list, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.imageKey = str;
        this.frames = Internal.immutableCopyOf("frames", list);
        this.matteKey = str2;
    }

    public SpriteEntity$Builder newBuilder() {
        Message$Builder spriteEntity$Builder = new SpriteEntity$Builder();
        spriteEntity$Builder.imageKey = this.imageKey;
        spriteEntity$Builder.frames = Internal.copyOf("frames", this.frames);
        spriteEntity$Builder.matteKey = this.matteKey;
        spriteEntity$Builder.addUnknownFields(unknownFields());
        return spriteEntity$Builder;
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SpriteEntity)) {
            return false;
        }
        SpriteEntity spriteEntity = (SpriteEntity) obj;
        if (!unknownFields().equals(spriteEntity.unknownFields()) || !Internal.equals(this.imageKey, spriteEntity.imageKey) || !this.frames.equals(spriteEntity.frames) || Internal.equals(this.matteKey, spriteEntity.matteKey) == null) {
            z = false;
        }
        return z;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        i = unknownFields().hashCode() * 37;
        String str = this.imageKey;
        int i2 = 0;
        i = (((i + (str != null ? str.hashCode() : 0)) * 37) + this.frames.hashCode()) * 37;
        str = this.matteKey;
        if (str != null) {
            i2 = str.hashCode();
        }
        i += i2;
        this.hashCode = i;
        return i;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        if (this.imageKey != null) {
            stringBuilder.append(", imageKey=");
            stringBuilder.append(this.imageKey);
        }
        if (!this.frames.isEmpty()) {
            stringBuilder.append(", frames=");
            stringBuilder.append(this.frames);
        }
        if (this.matteKey != null) {
            stringBuilder.append(", matteKey=");
            stringBuilder.append(this.matteKey);
        }
        stringBuilder = stringBuilder.replace(0, 2, "SpriteEntity{");
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

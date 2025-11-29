package com.slzhibo.library.ui.view.widget.svga.proto;

import com.slzhibo.library.ui.view.widget.svga.wire.Message;
import com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.ui.view.widget.svga.wire.WireField;
import com.slzhibo.library.ui.view.widget.svga.wire.WireField.Label;
import com.slzhibo.library.ui.view.widget.svga.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

public final class FrameEntity extends Message<FrameEntity, FrameEntity$Builder> {
    public static final ProtoAdapter<FrameEntity> ADAPTER = new FrameEntity$ProtoAdapter_FrameEntity();
    public static final Float DEFAULT_ALPHA = Float.valueOf(0.0f);
    public static final String DEFAULT_CLIPPATH = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 1)
    public final Float alpha;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#STRING", tag = 4)
    public final String clipPath;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.proto.Layout#ADAPTER", tag = 2)
    public final Layout layout;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity#ADAPTER", label = Label.REPEATED, tag = 5)
    public final List<ShapeEntity> shapes;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.proto.Transform#ADAPTER", tag = 3)
    public final Transform transform;

    public FrameEntity(Float f, Layout layout, Transform transform, String str, List<ShapeEntity> list) {
        this(f, layout, transform, str, list, ByteString.EMPTY);
    }

    public FrameEntity(Float f, Layout layout, Transform transform, String str, List<ShapeEntity> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.alpha = f;
        this.layout = layout;
        this.transform = transform;
        this.clipPath = str;
        this.shapes = Internal.immutableCopyOf("shapes", list);
    }

    public FrameEntity$Builder newBuilder() {
        Message$Builder frameEntity$Builder = new FrameEntity$Builder();
        frameEntity$Builder.alpha = this.alpha;
        frameEntity$Builder.layout = this.layout;
        frameEntity$Builder.transform = this.transform;
        frameEntity$Builder.clipPath = this.clipPath;
        frameEntity$Builder.shapes = Internal.copyOf("shapes", this.shapes);
        frameEntity$Builder.addUnknownFields(unknownFields());
        return frameEntity$Builder;
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FrameEntity)) {
            return false;
        }
        FrameEntity frameEntity = (FrameEntity) obj;
        if (!unknownFields().equals(frameEntity.unknownFields()) || !Internal.equals(this.alpha, frameEntity.alpha) || !Internal.equals(this.layout, frameEntity.layout) || !Internal.equals(this.transform, frameEntity.transform) || !Internal.equals(this.clipPath, frameEntity.clipPath) || this.shapes.equals(frameEntity.shapes) == null) {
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
        Float f = this.alpha;
        int i2 = 0;
        i = (i + (f != null ? f.hashCode() : 0)) * 37;
        Layout layout = this.layout;
        i = (i + (layout != null ? layout.hashCode() : 0)) * 37;
        Transform transform = this.transform;
        i = (i + (transform != null ? transform.hashCode() : 0)) * 37;
        String str = this.clipPath;
        if (str != null) {
            i2 = str.hashCode();
        }
        i = ((i + i2) * 37) + this.shapes.hashCode();
        this.hashCode = i;
        return i;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        if (this.alpha != null) {
            stringBuilder.append(", alpha=");
            stringBuilder.append(this.alpha);
        }
        if (this.layout != null) {
            stringBuilder.append(", layout=");
            stringBuilder.append(this.layout);
        }
        if (this.transform != null) {
            stringBuilder.append(", transform=");
            stringBuilder.append(this.transform);
        }
        if (this.clipPath != null) {
            stringBuilder.append(", clipPath=");
            stringBuilder.append(this.clipPath);
        }
        if (!this.shapes.isEmpty()) {
            stringBuilder.append(", shapes=");
            stringBuilder.append(this.shapes);
        }
        stringBuilder = stringBuilder.replace(0, 2, "FrameEntity{");
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

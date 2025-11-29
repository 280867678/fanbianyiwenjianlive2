package com.slzhibo.library.ui.view.widget.svga.proto;

import com.slzhibo.library.ui.view.widget.svga.wire.Message;
import com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.ui.view.widget.svga.wire.WireField;
import com.slzhibo.library.ui.view.widget.svga.wire.internal.Internal;
import okio.ByteString;

public final class Layout extends Message<Layout, Layout$Builder> {
    public static final ProtoAdapter<Layout> ADAPTER = new Layout$ProtoAdapter_Layout();
    public static final Float DEFAULT_HEIGHT;
    public static final Float DEFAULT_WIDTH;
    public static final Float DEFAULT_X;
    public static final Float DEFAULT_Y;
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 4)
    public final Float height;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 3)
    public final Float width;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 1)
    public final Float x;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 2)
    public final Float y;

    static {
        Float valueOf = Float.valueOf(0.0f);
        DEFAULT_X = valueOf;
        DEFAULT_Y = valueOf;
        DEFAULT_WIDTH = valueOf;
        DEFAULT_HEIGHT = valueOf;
    }

    public Layout(Float f, Float f2, Float f3, Float f4) {
        this(f, f2, f3, f4, ByteString.EMPTY);
    }

    public Layout(Float f, Float f2, Float f3, Float f4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.x = f;
        this.y = f2;
        this.width = f3;
        this.height = f4;
    }

    public Layout$Builder newBuilder() {
        Message$Builder layout$Builder = new Layout$Builder();
        layout$Builder.x = this.x;
        layout$Builder.y = this.y;
        layout$Builder.width = this.width;
        layout$Builder.height = this.height;
        layout$Builder.addUnknownFields(unknownFields());
        return layout$Builder;
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Layout)) {
            return false;
        }
        Layout layout = (Layout) obj;
        if (!unknownFields().equals(layout.unknownFields()) || !Internal.equals(this.x, layout.x) || !Internal.equals(this.y, layout.y) || !Internal.equals(this.width, layout.width) || Internal.equals(this.height, layout.height) == null) {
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
        Float f = this.x;
        int i2 = 0;
        i = (i + (f != null ? f.hashCode() : 0)) * 37;
        f = this.y;
        i = (i + (f != null ? f.hashCode() : 0)) * 37;
        f = this.width;
        i = (i + (f != null ? f.hashCode() : 0)) * 37;
        f = this.height;
        if (f != null) {
            i2 = f.hashCode();
        }
        i += i2;
        this.hashCode = i;
        return i;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        if (this.x != null) {
            stringBuilder.append(", x=");
            stringBuilder.append(this.x);
        }
        if (this.y != null) {
            stringBuilder.append(", y=");
            stringBuilder.append(this.y);
        }
        if (this.width != null) {
            stringBuilder.append(", width=");
            stringBuilder.append(this.width);
        }
        if (this.height != null) {
            stringBuilder.append(", height=");
            stringBuilder.append(this.height);
        }
        stringBuilder = stringBuilder.replace(0, 2, "Layout{");
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

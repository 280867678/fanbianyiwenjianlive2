package com.slzhibo.library.p115ui.view.widget.svga.proto;

import com.slzhibo.library.p115ui.view.widget.svga.wire.FieldEncoding;
import com.slzhibo.library.p115ui.view.widget.svga.wire.Message;
import com.slzhibo.library.p115ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.p115ui.view.widget.svga.wire.ProtoReader;
import com.slzhibo.library.p115ui.view.widget.svga.wire.ProtoWriter;
import com.slzhibo.library.p115ui.view.widget.svga.wire.WireField;
import com.slzhibo.library.p115ui.view.widget.svga.wire.internal.Internal;
import java.io.IOException;
import okio.ByteString;

/* renamed from: com.slzhibo.library.ui.view.widget.svga.proto.Layout */
/* loaded from: classes.dex */
public final class Layout extends Message<Layout, Builder> {
    public static final ProtoAdapter<Layout> ADAPTER = new ProtoAdapter_Layout();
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

    /* renamed from: x */
    public final Float f3169x;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 2)

    /* renamed from: y */
    public final Float f3170y;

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
        this.f3169x = f;
        this.f3170y = f2;
        this.width = f3;
        this.height = f4;
    }

    @Override // com.slzhibo.library.p115ui.view.widget.svga.wire.Message
    /* renamed from: newBuilder */
    public Message.Builder<Layout, Builder> newBuilder2() {
        Builder builder = new Builder();
        builder.f3171x = this.f3169x;
        builder.f3172y = this.f3170y;
        builder.width = this.width;
        builder.height = this.height;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Layout)) {
            return false;
        }
        Layout layout = (Layout) obj;
        return unknownFields().equals(layout.unknownFields()) && Internal.equals(this.f3169x, layout.f3169x) && Internal.equals(this.f3170y, layout.f3170y) && Internal.equals(this.width, layout.width) && Internal.equals(this.height, layout.height);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        int hashCode = unknownFields().hashCode() * 37;
        Float f = this.f3169x;
        int i2 = 0;
        int hashCode2 = (hashCode + (f != null ? f.hashCode() : 0)) * 37;
        Float f2 = this.f3170y;
        int hashCode3 = (hashCode2 + (f2 != null ? f2.hashCode() : 0)) * 37;
        Float f3 = this.width;
        int hashCode4 = (hashCode3 + (f3 != null ? f3.hashCode() : 0)) * 37;
        Float f4 = this.height;
        if (f4 != null) {
            i2 = f4.hashCode();
        }
        int i3 = hashCode4 + i2;
        this.hashCode = i3;
        return i3;
    }

    @Override // com.slzhibo.library.p115ui.view.widget.svga.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.f3169x != null) {
            sb.append(", x=");
            sb.append(this.f3169x);
        }
        if (this.f3170y != null) {
            sb.append(", y=");
            sb.append(this.f3170y);
        }
        if (this.width != null) {
            sb.append(", width=");
            sb.append(this.width);
        }
        if (this.height != null) {
            sb.append(", height=");
            sb.append(this.height);
        }
        StringBuilder replace = sb.replace(0, 2, "Layout{");
        replace.append('}');
        return replace.toString();
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.svga.proto.Layout$Builder */
    /* loaded from: classes6.dex */
    public static final class Builder extends Message.Builder<Layout, Builder> {
        public Float height;
        public Float width;

        /* renamed from: x */
        public Float f3171x;

        /* renamed from: y */
        public Float f3172y;

        /* renamed from: x */
        public Builder m1206x(Float f) {
            this.f3171x = f;
            return this;
        }

        /* renamed from: y */
        public Builder m1205y(Float f) {
            this.f3172y = f;
            return this;
        }

        public Builder width(Float f) {
            this.width = f;
            return this;
        }

        public Builder height(Float f) {
            this.height = f;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.slzhibo.library.p115ui.view.widget.svga.wire.Message.Builder
        public Layout build() {
            return new Layout(this.f3171x, this.f3172y, this.width, this.height, super.buildUnknownFields());
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.svga.proto.Layout$ProtoAdapter_Layout */
    /* loaded from: classes6.dex */
    private static final class ProtoAdapter_Layout extends ProtoAdapter<Layout> {
        ProtoAdapter_Layout() {
            super(FieldEncoding.LENGTH_DELIMITED, Layout.class);
        }

        public int encodedSize(Layout layout) {
            Float f = layout.f3169x;
            int i = 0;
            int encodedSizeWithTag = f != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(1, f) : 0;
            Float f2 = layout.f3170y;
            int encodedSizeWithTag2 = encodedSizeWithTag + (f2 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(2, f2) : 0);
            Float f3 = layout.width;
            int encodedSizeWithTag3 = encodedSizeWithTag2 + (f3 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(3, f3) : 0);
            Float f4 = layout.height;
            if (f4 != null) {
                i = ProtoAdapter.FLOAT.encodedSizeWithTag(4, f4);
            }
            return encodedSizeWithTag3 + i + layout.unknownFields().size();
        }

        public void encode(ProtoWriter protoWriter, Layout layout) throws IOException {
            Float f = layout.f3169x;
            if (f != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 1, f);
            }
            Float f2 = layout.f3170y;
            if (f2 != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, f2);
            }
            Float f3 = layout.width;
            if (f3 != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 3, f3);
            }
            Float f4 = layout.height;
            if (f4 != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 4, f4);
            }
            protoWriter.writeBytes(layout.unknownFields());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.slzhibo.library.p115ui.view.widget.svga.wire.ProtoAdapter
        public Layout decode(ProtoReader protoReader) throws IOException {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag == -1) {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                } else if (nextTag == 1) {
                    builder.m1206x(ProtoAdapter.FLOAT.decode(protoReader));
                } else if (nextTag == 2) {
                    builder.m1205y(ProtoAdapter.FLOAT.decode(protoReader));
                } else if (nextTag == 3) {
                    builder.width(ProtoAdapter.FLOAT.decode(protoReader));
                } else if (nextTag != 4) {
                    FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                    builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                } else {
                    builder.height(ProtoAdapter.FLOAT.decode(protoReader));
                }
            }
        }

        public Layout redact(Layout layout) {
            Message.Builder<Layout, Builder> newBuilder = layout.newBuilder2();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }
}

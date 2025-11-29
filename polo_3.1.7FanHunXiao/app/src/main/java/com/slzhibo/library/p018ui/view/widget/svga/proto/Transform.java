package com.slzhibo.library.p018ui.view.widget.svga.proto;

import com.slzhibo.library.p018ui.view.widget.svga.wire.FieldEncoding;
import com.slzhibo.library.p018ui.view.widget.svga.wire.Message;
import com.slzhibo.library.p018ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.p018ui.view.widget.svga.wire.ProtoReader;
import com.slzhibo.library.p018ui.view.widget.svga.wire.ProtoWriter;
import com.slzhibo.library.p018ui.view.widget.svga.wire.WireField;
import com.slzhibo.library.p018ui.view.widget.svga.wire.internal.Internal;
import java.io.IOException;
import okio.ByteString;

/* renamed from: com.slzhibo.library.ui.view.widget.svga.proto.Transform */
/* loaded from: classes.dex */
public final class Transform extends Message<Transform, Builder> {
    public static final ProtoAdapter<Transform> ADAPTER = new ProtoAdapter_Transform();
    public static final Float DEFAULT_A;
    public static final Float DEFAULT_B;
    public static final Float DEFAULT_C;
    public static final Float DEFAULT_D;
    public static final Float DEFAULT_TX;
    public static final Float DEFAULT_TY;
    public static final long serialVersionUID = 0;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 1)

    /* renamed from: a */
    public final Float f9446a;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 2)

    /* renamed from: b */
    public final Float f9447b;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 3)

    /* renamed from: c */
    public final Float f9448c;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 4)

    /* renamed from: d */
    public final Float f9449d;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 5)

    /* renamed from: tx */
    public final Float f9450tx;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 6)

    /* renamed from: ty */
    public final Float f9451ty;

    /* renamed from: com.slzhibo.library.ui.view.widget.svga.proto.Transform$Builder */
    /* loaded from: classes2.dex */
    public static final class Builder extends Message.Builder<Transform, Builder> {

        /* renamed from: a */
        public Float f9452a;

        /* renamed from: b */
        public Float f9453b;

        /* renamed from: c */
        public Float f9454c;

        /* renamed from: d */
        public Float f9455d;

        /* renamed from: tx */
        public Float f9456tx;

        /* renamed from: ty */
        public Float f9457ty;

        /* renamed from: a */
        public Builder m13274a(Float f) {
            this.f9452a = f;
            return this;
        }

        /* renamed from: b */
        public Builder m13273b(Float f) {
            this.f9453b = f;
            return this;
        }

        /* renamed from: c */
        public Builder m13272c(Float f) {
            this.f9454c = f;
            return this;
        }

        /* renamed from: d */
        public Builder m13271d(Float f) {
            this.f9455d = f;
            return this;
        }

        /* renamed from: tx */
        public Builder m13270tx(Float f) {
            this.f9456tx = f;
            return this;
        }

        /* renamed from: ty */
        public Builder m13269ty(Float f) {
            this.f9457ty = f;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.slzhibo.library.p018ui.view.widget.svga.wire.Message.Builder
        public Transform build() {
            return new Transform(this.f9452a, this.f9453b, this.f9454c, this.f9455d, this.f9456tx, this.f9457ty, super.buildUnknownFields());
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.svga.proto.Transform$ProtoAdapter_Transform */
    /* loaded from: classes2.dex */
    public static final class ProtoAdapter_Transform extends ProtoAdapter<Transform> {
        public ProtoAdapter_Transform() {
            super(FieldEncoding.LENGTH_DELIMITED, Transform.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.slzhibo.library.p018ui.view.widget.svga.wire.ProtoAdapter
        public Transform decode(ProtoReader protoReader) throws IOException {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    switch (nextTag) {
                        case 1:
                            builder.m13274a(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        case 2:
                            builder.m13273b(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        case 3:
                            builder.m13272c(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        case 4:
                            builder.m13271d(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        case 5:
                            builder.m13270tx(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        case 6:
                            builder.m13269ty(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        default:
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        public void encode(ProtoWriter protoWriter, Transform transform) throws IOException {
            Float f = transform.f9446a;
            if (f != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 1, f);
            }
            Float f2 = transform.f9447b;
            if (f2 != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, f2);
            }
            Float f3 = transform.f9448c;
            if (f3 != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 3, f3);
            }
            Float f4 = transform.f9449d;
            if (f4 != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 4, f4);
            }
            Float f5 = transform.f9450tx;
            if (f5 != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 5, f5);
            }
            Float f6 = transform.f9451ty;
            if (f6 != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 6, f6);
            }
            protoWriter.writeBytes(transform.unknownFields());
        }

        public int encodedSize(Transform transform) {
            Float f = transform.f9446a;
            int i = 0;
            int encodedSizeWithTag = f != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(1, f) : 0;
            Float f2 = transform.f9447b;
            int encodedSizeWithTag2 = encodedSizeWithTag + (f2 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(2, f2) : 0);
            Float f3 = transform.f9448c;
            int encodedSizeWithTag3 = encodedSizeWithTag2 + (f3 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(3, f3) : 0);
            Float f4 = transform.f9449d;
            int encodedSizeWithTag4 = encodedSizeWithTag3 + (f4 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(4, f4) : 0);
            Float f5 = transform.f9450tx;
            int encodedSizeWithTag5 = encodedSizeWithTag4 + (f5 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(5, f5) : 0);
            Float f6 = transform.f9451ty;
            if (f6 != null) {
                i = ProtoAdapter.FLOAT.encodedSizeWithTag(6, f6);
            }
            return encodedSizeWithTag5 + i + transform.unknownFields().size();
        }

        public Transform redact(Transform transform) {
            Message.Builder<Transform, Builder> newBuilder = transform.newBuilder2();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    static {
        Float valueOf = Float.valueOf(0.0f);
        DEFAULT_A = valueOf;
        DEFAULT_B = valueOf;
        DEFAULT_C = valueOf;
        DEFAULT_D = valueOf;
        DEFAULT_TX = valueOf;
        DEFAULT_TY = valueOf;
    }

    public Transform(Float f, Float f2, Float f3, Float f4, Float f5, Float f6) {
        this(f, f2, f3, f4, f5, f6, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Transform)) {
            return false;
        }
        Transform transform = (Transform) obj;
        return unknownFields().equals(transform.unknownFields()) && Internal.equals(this.f9446a, transform.f9446a) && Internal.equals(this.f9447b, transform.f9447b) && Internal.equals(this.f9448c, transform.f9448c) && Internal.equals(this.f9449d, transform.f9449d) && Internal.equals(this.f9450tx, transform.f9450tx) && Internal.equals(this.f9451ty, transform.f9451ty);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        int hashCode = unknownFields().hashCode() * 37;
        Float f = this.f9446a;
        int i2 = 0;
        int hashCode2 = (hashCode + (f != null ? f.hashCode() : 0)) * 37;
        Float f2 = this.f9447b;
        int hashCode3 = (hashCode2 + (f2 != null ? f2.hashCode() : 0)) * 37;
        Float f3 = this.f9448c;
        int hashCode4 = (hashCode3 + (f3 != null ? f3.hashCode() : 0)) * 37;
        Float f4 = this.f9449d;
        int hashCode5 = (hashCode4 + (f4 != null ? f4.hashCode() : 0)) * 37;
        Float f5 = this.f9450tx;
        int hashCode6 = (hashCode5 + (f5 != null ? f5.hashCode() : 0)) * 37;
        Float f6 = this.f9451ty;
        if (f6 != null) {
            i2 = f6.hashCode();
        }
        int i3 = hashCode6 + i2;
        this.hashCode = i3;
        return i3;
    }

    @Override // com.slzhibo.library.p018ui.view.widget.svga.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.f9446a != null) {
            sb.append(", a=");
            sb.append(this.f9446a);
        }
        if (this.f9447b != null) {
            sb.append(", b=");
            sb.append(this.f9447b);
        }
        if (this.f9448c != null) {
            sb.append(", c=");
            sb.append(this.f9448c);
        }
        if (this.f9449d != null) {
            sb.append(", d=");
            sb.append(this.f9449d);
        }
        if (this.f9450tx != null) {
            sb.append(", tx=");
            sb.append(this.f9450tx);
        }
        if (this.f9451ty != null) {
            sb.append(", ty=");
            sb.append(this.f9451ty);
        }
        StringBuilder replace = sb.replace(0, 2, "Transform{");
        replace.append('}');
        return replace.toString();
    }

    public Transform(Float f, Float f2, Float f3, Float f4, Float f5, Float f6, ByteString byteString) {
        super(ADAPTER, byteString);
        this.f9446a = f;
        this.f9447b = f2;
        this.f9448c = f3;
        this.f9449d = f4;
        this.f9450tx = f5;
        this.f9451ty = f6;
    }

    @Override // com.slzhibo.library.p018ui.view.widget.svga.wire.Message
    /* renamed from: newBuilder */
    public Message.Builder<Transform, Builder> newBuilder2() {
        Builder builder = new Builder();
        builder.f9452a = this.f9446a;
        builder.f9453b = this.f9447b;
        builder.f9454c = this.f9448c;
        builder.f9455d = this.f9449d;
        builder.f9456tx = this.f9450tx;
        builder.f9457ty = this.f9451ty;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}

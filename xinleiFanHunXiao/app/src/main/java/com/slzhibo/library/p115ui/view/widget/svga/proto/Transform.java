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
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 1)

    /* renamed from: a */
    public final Float f3193a;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 2)

    /* renamed from: b */
    public final Float f3194b;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 3)

    /* renamed from: c */
    public final Float f3195c;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 4)

    /* renamed from: d */
    public final Float f3196d;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 5)

    /* renamed from: tx */
    public final Float f3197tx;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 6)

    /* renamed from: ty */
    public final Float f3198ty;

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

    public Transform(Float f, Float f2, Float f3, Float f4, Float f5, Float f6, ByteString byteString) {
        super(ADAPTER, byteString);
        this.f3193a = f;
        this.f3194b = f2;
        this.f3195c = f3;
        this.f3196d = f4;
        this.f3197tx = f5;
        this.f3198ty = f6;
    }

    @Override // com.slzhibo.library.p115ui.view.widget.svga.wire.Message
    /* renamed from: newBuilder */
    public Message.Builder<Transform, Builder> newBuilder2() {
        Builder builder = new Builder();
        builder.f3199a = this.f3193a;
        builder.f3200b = this.f3194b;
        builder.f3201c = this.f3195c;
        builder.f3202d = this.f3196d;
        builder.f3203tx = this.f3197tx;
        builder.f3204ty = this.f3198ty;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Transform)) {
            return false;
        }
        Transform transform = (Transform) obj;
        return unknownFields().equals(transform.unknownFields()) && Internal.equals(this.f3193a, transform.f3193a) && Internal.equals(this.f3194b, transform.f3194b) && Internal.equals(this.f3195c, transform.f3195c) && Internal.equals(this.f3196d, transform.f3196d) && Internal.equals(this.f3197tx, transform.f3197tx) && Internal.equals(this.f3198ty, transform.f3198ty);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        int hashCode = unknownFields().hashCode() * 37;
        Float f = this.f3193a;
        int i2 = 0;
        int hashCode2 = (hashCode + (f != null ? f.hashCode() : 0)) * 37;
        Float f2 = this.f3194b;
        int hashCode3 = (hashCode2 + (f2 != null ? f2.hashCode() : 0)) * 37;
        Float f3 = this.f3195c;
        int hashCode4 = (hashCode3 + (f3 != null ? f3.hashCode() : 0)) * 37;
        Float f4 = this.f3196d;
        int hashCode5 = (hashCode4 + (f4 != null ? f4.hashCode() : 0)) * 37;
        Float f5 = this.f3197tx;
        int hashCode6 = (hashCode5 + (f5 != null ? f5.hashCode() : 0)) * 37;
        Float f6 = this.f3198ty;
        if (f6 != null) {
            i2 = f6.hashCode();
        }
        int i3 = hashCode6 + i2;
        this.hashCode = i3;
        return i3;
    }

    @Override // com.slzhibo.library.p115ui.view.widget.svga.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.f3193a != null) {
            sb.append(", a=");
            sb.append(this.f3193a);
        }
        if (this.f3194b != null) {
            sb.append(", b=");
            sb.append(this.f3194b);
        }
        if (this.f3195c != null) {
            sb.append(", c=");
            sb.append(this.f3195c);
        }
        if (this.f3196d != null) {
            sb.append(", d=");
            sb.append(this.f3196d);
        }
        if (this.f3197tx != null) {
            sb.append(", tx=");
            sb.append(this.f3197tx);
        }
        if (this.f3198ty != null) {
            sb.append(", ty=");
            sb.append(this.f3198ty);
        }
        StringBuilder replace = sb.replace(0, 2, "Transform{");
        replace.append('}');
        return replace.toString();
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.svga.proto.Transform$Builder */
    /* loaded from: classes11.dex */
    public static final class Builder extends Message.Builder<Transform, Builder> {

        /* renamed from: a */
        public Float f3199a;

        /* renamed from: b */
        public Float f3200b;

        /* renamed from: c */
        public Float f3201c;

        /* renamed from: d */
        public Float f3202d;

        /* renamed from: tx */
        public Float f3203tx;

        /* renamed from: ty */
        public Float f3204ty;

        /* renamed from: a */
        public Builder m1322a(Float f) {
            this.f3199a = f;
            return this;
        }

        /* renamed from: b */
        public Builder m1321b(Float f) {
            this.f3200b = f;
            return this;
        }

        /* renamed from: c */
        public Builder m1320c(Float f) {
            this.f3201c = f;
            return this;
        }

        /* renamed from: d */
        public Builder m1319d(Float f) {
            this.f3202d = f;
            return this;
        }

        /* renamed from: tx */
        public Builder m1318tx(Float f) {
            this.f3203tx = f;
            return this;
        }

        /* renamed from: ty */
        public Builder m1317ty(Float f) {
            this.f3204ty = f;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.slzhibo.library.p115ui.view.widget.svga.wire.Message.Builder
        public Transform build() {
            return new Transform(this.f3199a, this.f3200b, this.f3201c, this.f3202d, this.f3203tx, this.f3204ty, super.buildUnknownFields());
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.svga.proto.Transform$ProtoAdapter_Transform */
    /* loaded from: classes11.dex */
    private static final class ProtoAdapter_Transform extends ProtoAdapter<Transform> {
        ProtoAdapter_Transform() {
            super(FieldEncoding.LENGTH_DELIMITED, Transform.class);
        }

        public int encodedSize(Transform transform) {
            Float f = transform.f3193a;
            int i = 0;
            int encodedSizeWithTag = f != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(1, f) : 0;
            Float f2 = transform.f3194b;
            int encodedSizeWithTag2 = encodedSizeWithTag + (f2 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(2, f2) : 0);
            Float f3 = transform.f3195c;
            int encodedSizeWithTag3 = encodedSizeWithTag2 + (f3 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(3, f3) : 0);
            Float f4 = transform.f3196d;
            int encodedSizeWithTag4 = encodedSizeWithTag3 + (f4 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(4, f4) : 0);
            Float f5 = transform.f3197tx;
            int encodedSizeWithTag5 = encodedSizeWithTag4 + (f5 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(5, f5) : 0);
            Float f6 = transform.f3198ty;
            if (f6 != null) {
                i = ProtoAdapter.FLOAT.encodedSizeWithTag(6, f6);
            }
            return encodedSizeWithTag5 + i + transform.unknownFields().size();
        }

        public void encode(ProtoWriter protoWriter, Transform transform) throws IOException {
            Float f = transform.f3193a;
            if (f != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 1, f);
            }
            Float f2 = transform.f3194b;
            if (f2 != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, f2);
            }
            Float f3 = transform.f3195c;
            if (f3 != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 3, f3);
            }
            Float f4 = transform.f3196d;
            if (f4 != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 4, f4);
            }
            Float f5 = transform.f3197tx;
            if (f5 != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 5, f5);
            }
            Float f6 = transform.f3198ty;
            if (f6 != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 6, f6);
            }
            protoWriter.writeBytes(transform.unknownFields());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.slzhibo.library.p115ui.view.widget.svga.wire.ProtoAdapter
        public Transform decode(ProtoReader protoReader) throws IOException {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    switch (nextTag) {
                        case 1:
                            builder.m1322a(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        case 2:
                            builder.m1321b(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        case 3:
                            builder.m1320c(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        case 4:
                            builder.m1319d(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        case 5:
                            builder.m1318tx(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        case 6:
                            builder.m1317ty(ProtoAdapter.FLOAT.decode(protoReader));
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

        public Transform redact(Transform transform) {
            Message.Builder<Transform, Builder> newBuilder = transform.newBuilder2();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }
}

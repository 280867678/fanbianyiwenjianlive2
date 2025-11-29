package com.slzhibo.library.p095ui.view.widget.svga.proto;

import com.slzhibo.library.p095ui.view.widget.svga.wire.FieldEncoding;
import com.slzhibo.library.p095ui.view.widget.svga.wire.Message;
import com.slzhibo.library.p095ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.p095ui.view.widget.svga.wire.ProtoReader;
import com.slzhibo.library.p095ui.view.widget.svga.wire.ProtoWriter;
import com.slzhibo.library.p095ui.view.widget.svga.wire.WireField;
import com.slzhibo.library.p095ui.view.widget.svga.wire.internal.Internal;
import java.io.IOException;
import okio.ByteString;

/* renamed from: com.slzhibo.library.ui.view.widget.svga.proto.Transform */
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
    public final Float f1966a;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 2)

    /* renamed from: b */
    public final Float f1967b;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 3)

    /* renamed from: c */
    public final Float f1968c;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 4)

    /* renamed from: d */
    public final Float f1969d;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 5)

    /* renamed from: tx */
    public final Float f1970tx;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 6)

    /* renamed from: ty */
    public final Float f1971ty;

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
        this.f1966a = f;
        this.f1967b = f2;
        this.f1968c = f3;
        this.f1969d = f4;
        this.f1970tx = f5;
        this.f1971ty = f6;
    }

    /* Return type fixed from 'com.slzhibo.library.ui.view.widget.svga.proto.Transform$Builder' to match base method */
    @Override // com.slzhibo.library.p095ui.view.widget.svga.wire.Message
    public Message.Builder<Transform, Builder> newBuilder() {
        Builder builder = new Builder();
        builder.f1972a = this.f1966a;
        builder.f1973b = this.f1967b;
        builder.f1974c = this.f1968c;
        builder.f1975d = this.f1969d;
        builder.f1976tx = this.f1970tx;
        builder.f1977ty = this.f1971ty;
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
        if (!unknownFields().equals(transform.unknownFields()) || !Internal.equals(this.f1966a, transform.f1966a) || !Internal.equals(this.f1967b, transform.f1967b) || !Internal.equals(this.f1968c, transform.f1968c) || !Internal.equals(this.f1969d, transform.f1969d) || !Internal.equals(this.f1970tx, transform.f1970tx) || !Internal.equals(this.f1971ty, transform.f1971ty)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        int hashCode = unknownFields().hashCode() * 37;
        Float f = this.f1966a;
        int i2 = 0;
        int hashCode2 = (hashCode + (f != null ? f.hashCode() : 0)) * 37;
        Float f2 = this.f1967b;
        int hashCode3 = (hashCode2 + (f2 != null ? f2.hashCode() : 0)) * 37;
        Float f3 = this.f1968c;
        int hashCode4 = (hashCode3 + (f3 != null ? f3.hashCode() : 0)) * 37;
        Float f4 = this.f1969d;
        int hashCode5 = (hashCode4 + (f4 != null ? f4.hashCode() : 0)) * 37;
        Float f5 = this.f1970tx;
        int hashCode6 = (hashCode5 + (f5 != null ? f5.hashCode() : 0)) * 37;
        Float f6 = this.f1971ty;
        if (f6 != null) {
            i2 = f6.hashCode();
        }
        int i3 = hashCode6 + i2;
        this.hashCode = i3;
        return i3;
    }

    @Override // com.slzhibo.library.p095ui.view.widget.svga.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.f1966a != null) {
            sb.append(", a=");
            sb.append(this.f1966a);
        }
        if (this.f1967b != null) {
            sb.append(", b=");
            sb.append(this.f1967b);
        }
        if (this.f1968c != null) {
            sb.append(", c=");
            sb.append(this.f1968c);
        }
        if (this.f1969d != null) {
            sb.append(", d=");
            sb.append(this.f1969d);
        }
        if (this.f1970tx != null) {
            sb.append(", tx=");
            sb.append(this.f1970tx);
        }
        if (this.f1971ty != null) {
            sb.append(", ty=");
            sb.append(this.f1971ty);
        }
        StringBuilder replace = sb.replace(0, 2, "Transform{");
        replace.append('}');
        return replace.toString();
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.svga.proto.Transform$Builder */
    public static final class Builder extends Message.Builder<Transform, Builder> {

        /* renamed from: a */
        public Float f1972a;

        /* renamed from: b */
        public Float f1973b;

        /* renamed from: c */
        public Float f1974c;

        /* renamed from: d */
        public Float f1975d;

        /* renamed from: tx */
        public Float f1976tx;

        /* renamed from: ty */
        public Float f1977ty;

        /* renamed from: a */
        public Builder mo48044a(Float f) {
            this.f1972a = f;
            return this;
        }

        /* renamed from: b */
        public Builder mo48045b(Float f) {
            this.f1973b = f;
            return this;
        }

        /* renamed from: c */
        public Builder mo48046c(Float f) {
            this.f1974c = f;
            return this;
        }

        /* renamed from: d */
        public Builder mo48047d(Float f) {
            this.f1975d = f;
            return this;
        }

        /* renamed from: tx */
        public Builder mo48048tx(Float f) {
            this.f1976tx = f;
            return this;
        }

        /* renamed from: ty */
        public Builder mo48049ty(Float f) {
            this.f1977ty = f;
            return this;
        }

        @Override // com.slzhibo.library.p095ui.view.widget.svga.wire.Message.Builder
        public Transform build() {
            return new Transform(this.f1972a, this.f1973b, this.f1974c, this.f1975d, this.f1976tx, this.f1977ty, super.buildUnknownFields());
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.svga.proto.Transform$ProtoAdapter_Transform */
    private static final class ProtoAdapter_Transform extends ProtoAdapter<Transform> {
        ProtoAdapter_Transform() {
            super(FieldEncoding.LENGTH_DELIMITED, Transform.class);
        }

        public int encodedSize(Transform transform) {
            Float f = transform.f1966a;
            int i = 0;
            int encodedSizeWithTag = f != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(1, f) : 0;
            Float f2 = transform.f1967b;
            int encodedSizeWithTag2 = encodedSizeWithTag + (f2 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(2, f2) : 0);
            Float f3 = transform.f1968c;
            int encodedSizeWithTag3 = encodedSizeWithTag2 + (f3 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(3, f3) : 0);
            Float f4 = transform.f1969d;
            int encodedSizeWithTag4 = encodedSizeWithTag3 + (f4 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(4, f4) : 0);
            Float f5 = transform.f1970tx;
            int encodedSizeWithTag5 = encodedSizeWithTag4 + (f5 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(5, f5) : 0);
            Float f6 = transform.f1971ty;
            if (f6 != null) {
                i = ProtoAdapter.FLOAT.encodedSizeWithTag(6, f6);
            }
            return encodedSizeWithTag5 + i + transform.unknownFields().size();
        }

        public void encode(ProtoWriter protoWriter, Transform transform) throws IOException {
            Float f = transform.f1966a;
            if (f != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 1, f);
            }
            Float f2 = transform.f1967b;
            if (f2 != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, f2);
            }
            Float f3 = transform.f1968c;
            if (f3 != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 3, f3);
            }
            Float f4 = transform.f1969d;
            if (f4 != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 4, f4);
            }
            Float f5 = transform.f1970tx;
            if (f5 != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 5, f5);
            }
            Float f6 = transform.f1971ty;
            if (f6 != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 6, f6);
            }
            protoWriter.writeBytes(transform.unknownFields());
        }

        @Override // com.slzhibo.library.p095ui.view.widget.svga.wire.ProtoAdapter
        public Transform decode(ProtoReader protoReader) throws IOException {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    switch (nextTag) {
                        case 1:
                            builder.mo48044a(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        case 2:
                            builder.mo48045b(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        case 3:
                            builder.mo48046c(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        case 4:
                            builder.mo48047d(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        case 5:
                            builder.mo48048tx(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        case 6:
                            builder.mo48049ty(ProtoAdapter.FLOAT.decode(protoReader));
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

        /* JADX WARN: Type inference failed for: r1v1, types: [com.slzhibo.library.ui.view.widget.svga.proto.Transform$Builder, com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder] */
        /* JADX WARNING: Unknown variable types count: 1 */
        public Transform redact(Transform transform) {
            ?? newBuilder = transform.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }
}

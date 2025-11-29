package com.opensource.svgaplayer.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import okio.ByteString;

/* loaded from: classes3.dex */
public final class Transform extends Message<Transform, Builder> {
    public static final ProtoAdapter<Transform> ADAPTER = new ProtoAdapter_Transform();
    public static final Float DEFAULT_A;
    public static final Float DEFAULT_B;
    public static final Float DEFAULT_C;
    public static final Float DEFAULT_D;
    public static final Float DEFAULT_TX;
    public static final Float DEFAULT_TY;
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 1)

    /* renamed from: a */
    public final Float f38285a;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 2)

    /* renamed from: b */
    public final Float f38286b;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 3)

    /* renamed from: c */
    public final Float f38287c;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 4)

    /* renamed from: d */
    public final Float f38288d;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 5)

    /* renamed from: tx */
    public final Float f38289tx;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 6)

    /* renamed from: ty */
    public final Float f38290ty;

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
        this.f38285a = f;
        this.f38286b = f2;
        this.f38287c = f3;
        this.f38288d = f4;
        this.f38289tx = f5;
        this.f38290ty = f6;
    }

    @Override // com.squareup.wire.Message
    /* renamed from: newBuilder */
    public Message.Builder<Transform, Builder> newBuilder2() {
        Builder builder = new Builder();
        builder.f38291a = this.f38285a;
        builder.f38292b = this.f38286b;
        builder.f38293c = this.f38287c;
        builder.f38294d = this.f38288d;
        builder.f38295tx = this.f38289tx;
        builder.f38296ty = this.f38290ty;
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
        return unknownFields().equals(transform.unknownFields()) && Internal.equals(this.f38285a, transform.f38285a) && Internal.equals(this.f38286b, transform.f38286b) && Internal.equals(this.f38287c, transform.f38287c) && Internal.equals(this.f38288d, transform.f38288d) && Internal.equals(this.f38289tx, transform.f38289tx) && Internal.equals(this.f38290ty, transform.f38290ty);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        int hashCode = unknownFields().hashCode() * 37;
        Float f = this.f38285a;
        int i2 = 0;
        int hashCode2 = (hashCode + (f != null ? f.hashCode() : 0)) * 37;
        Float f2 = this.f38286b;
        int hashCode3 = (hashCode2 + (f2 != null ? f2.hashCode() : 0)) * 37;
        Float f3 = this.f38287c;
        int hashCode4 = (hashCode3 + (f3 != null ? f3.hashCode() : 0)) * 37;
        Float f4 = this.f38288d;
        int hashCode5 = (hashCode4 + (f4 != null ? f4.hashCode() : 0)) * 37;
        Float f5 = this.f38289tx;
        int hashCode6 = (hashCode5 + (f5 != null ? f5.hashCode() : 0)) * 37;
        Float f6 = this.f38290ty;
        if (f6 != null) {
            i2 = f6.hashCode();
        }
        int i3 = hashCode6 + i2;
        this.hashCode = i3;
        return i3;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.f38285a != null) {
            sb.append(", a=");
            sb.append(this.f38285a);
        }
        if (this.f38286b != null) {
            sb.append(", b=");
            sb.append(this.f38286b);
        }
        if (this.f38287c != null) {
            sb.append(", c=");
            sb.append(this.f38287c);
        }
        if (this.f38288d != null) {
            sb.append(", d=");
            sb.append(this.f38288d);
        }
        if (this.f38289tx != null) {
            sb.append(", tx=");
            sb.append(this.f38289tx);
        }
        if (this.f38290ty != null) {
            sb.append(", ty=");
            sb.append(this.f38290ty);
        }
        StringBuilder replace = sb.replace(0, 2, "Transform{");
        replace.append('}');
        return replace.toString();
    }

    /* loaded from: classes4.dex */
    public static final class Builder extends Message.Builder<Transform, Builder> {

        /* renamed from: a */
        public Float f38291a;

        /* renamed from: b */
        public Float f38292b;

        /* renamed from: c */
        public Float f38293c;

        /* renamed from: d */
        public Float f38294d;

        /* renamed from: tx */
        public Float f38295tx;

        /* renamed from: ty */
        public Float f38296ty;

        /* renamed from: a */
        public Builder m34294a(Float f) {
            this.f38291a = f;
            return this;
        }

        /* renamed from: b */
        public Builder m34293b(Float f) {
            this.f38292b = f;
            return this;
        }

        /* renamed from: c */
        public Builder m34292c(Float f) {
            this.f38293c = f;
            return this;
        }

        /* renamed from: d */
        public Builder m34291d(Float f) {
            this.f38294d = f;
            return this;
        }

        /* renamed from: tx */
        public Builder m34290tx(Float f) {
            this.f38295tx = f;
            return this;
        }

        /* renamed from: ty */
        public Builder m34289ty(Float f) {
            this.f38296ty = f;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.Message.Builder
        public Transform build() {
            return new Transform(this.f38291a, this.f38292b, this.f38293c, this.f38294d, this.f38295tx, this.f38296ty, super.buildUnknownFields());
        }
    }

    /* loaded from: classes4.dex */
    private static final class ProtoAdapter_Transform extends ProtoAdapter<Transform> {
        ProtoAdapter_Transform() {
            super(FieldEncoding.LENGTH_DELIMITED, Transform.class);
        }

        public int encodedSize(Transform transform) {
            int i = 0;
            int encodedSizeWithTag = (transform.f38285a != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(1, transform.f38285a) : 0) + (transform.f38286b != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(2, transform.f38286b) : 0) + (transform.f38287c != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(3, transform.f38287c) : 0) + (transform.f38288d != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(4, transform.f38288d) : 0) + (transform.f38289tx != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(5, transform.f38289tx) : 0);
            if (transform.f38290ty != null) {
                i = ProtoAdapter.FLOAT.encodedSizeWithTag(6, transform.f38290ty);
            }
            return encodedSizeWithTag + i + transform.unknownFields().size();
        }

        public void encode(ProtoWriter protoWriter, Transform transform) throws IOException {
            if (transform.f38285a != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 1, transform.f38285a);
            }
            if (transform.f38286b != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, transform.f38286b);
            }
            if (transform.f38287c != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 3, transform.f38287c);
            }
            if (transform.f38288d != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 4, transform.f38288d);
            }
            if (transform.f38289tx != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 5, transform.f38289tx);
            }
            if (transform.f38290ty != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 6, transform.f38290ty);
            }
            protoWriter.writeBytes(transform.unknownFields());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public Transform decode(ProtoReader protoReader) throws IOException {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    switch (nextTag) {
                        case 1:
                            builder.m34294a(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        case 2:
                            builder.m34293b(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        case 3:
                            builder.m34292c(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        case 4:
                            builder.m34291d(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        case 5:
                            builder.m34290tx(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        case 6:
                            builder.m34289ty(ProtoAdapter.FLOAT.decode(protoReader));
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

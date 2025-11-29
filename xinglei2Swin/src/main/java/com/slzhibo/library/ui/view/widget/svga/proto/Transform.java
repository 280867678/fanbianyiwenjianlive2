package com.slzhibo.library.ui.view.widget.svga.proto;

import com.slzhibo.library.ui.view.widget.svga.wire.Message;
import com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.ui.view.widget.svga.wire.WireField;
import com.slzhibo.library.ui.view.widget.svga.wire.internal.Internal;
import okio.ByteString;

public final class Transform extends Message<Transform, Transform$Builder> {
    public static final ProtoAdapter<Transform> ADAPTER = new Transform$ProtoAdapter_Transform();
    public static final Float DEFAULT_A;
    public static final Float DEFAULT_B;
    public static final Float DEFAULT_C;
    public static final Float DEFAULT_D;
    public static final Float DEFAULT_TX;
    public static final Float DEFAULT_TY;
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 1)
    public final Float a;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 2)
    public final Float b;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 3)
    public final Float c;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 4)
    public final Float d;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 5)
    public final Float tx;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 6)
    public final Float ty;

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
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.tx = f5;
        this.ty = f6;
    }

    public Transform$Builder newBuilder() {
        Message$Builder transform$Builder = new Transform$Builder();
        transform$Builder.a = this.a;
        transform$Builder.b = this.b;
        transform$Builder.c = this.c;
        transform$Builder.d = this.d;
        transform$Builder.tx = this.tx;
        transform$Builder.ty = this.ty;
        transform$Builder.addUnknownFields(unknownFields());
        return transform$Builder;
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Transform)) {
            return false;
        }
        Transform transform = (Transform) obj;
        if (!unknownFields().equals(transform.unknownFields()) || !Internal.equals(this.a, transform.a) || !Internal.equals(this.b, transform.b) || !Internal.equals(this.c, transform.c) || !Internal.equals(this.d, transform.d) || !Internal.equals(this.tx, transform.tx) || Internal.equals(this.ty, transform.ty) == null) {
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
        Float f = this.a;
        int i2 = 0;
        i = (i + (f != null ? f.hashCode() : 0)) * 37;
        f = this.b;
        i = (i + (f != null ? f.hashCode() : 0)) * 37;
        f = this.c;
        i = (i + (f != null ? f.hashCode() : 0)) * 37;
        f = this.d;
        i = (i + (f != null ? f.hashCode() : 0)) * 37;
        f = this.tx;
        i = (i + (f != null ? f.hashCode() : 0)) * 37;
        f = this.ty;
        if (f != null) {
            i2 = f.hashCode();
        }
        i += i2;
        this.hashCode = i;
        return i;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        if (this.a != null) {
            stringBuilder.append(", a=");
            stringBuilder.append(this.a);
        }
        if (this.b != null) {
            stringBuilder.append(", b=");
            stringBuilder.append(this.b);
        }
        if (this.c != null) {
            stringBuilder.append(", c=");
            stringBuilder.append(this.c);
        }
        if (this.d != null) {
            stringBuilder.append(", d=");
            stringBuilder.append(this.d);
        }
        if (this.tx != null) {
            stringBuilder.append(", tx=");
            stringBuilder.append(this.tx);
        }
        if (this.ty != null) {
            stringBuilder.append(", ty=");
            stringBuilder.append(this.ty);
        }
        stringBuilder = stringBuilder.replace(0, 2, "Transform{");
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

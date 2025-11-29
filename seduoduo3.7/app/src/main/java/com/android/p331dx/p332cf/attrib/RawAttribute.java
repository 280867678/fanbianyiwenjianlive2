package com.android.p331dx.p332cf.attrib;

import com.android.p331dx.rop.cst.ConstantPool;
import com.android.p331dx.util.ByteArray;

/* renamed from: com.android.dx.cf.attrib.RawAttribute */
/* loaded from: classes.dex */
public final class RawAttribute extends BaseAttribute {

    /* renamed from: b */
    public final ByteArray f9299b;

    /* renamed from: c */
    public final ConstantPool f9300c;

    public RawAttribute(String str, ByteArray byteArray, ConstantPool constantPool) {
        super(str);
        if (byteArray != null) {
            this.f9299b = byteArray;
            this.f9300c = constantPool;
            return;
        }
        throw new NullPointerException("data == null");
    }

    @Override // com.android.p331dx.p332cf.iface.Attribute
    /* renamed from: a */
    public int mo34655a() {
        return this.f9299b.m33351c() + 6;
    }

    public RawAttribute(String str, ByteArray byteArray, int i, int i2, ConstantPool constantPool) {
        this(str, byteArray.m33353b(i, i2 + i), constantPool);
    }
}

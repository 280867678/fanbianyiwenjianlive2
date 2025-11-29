package com.android.p331dx.p332cf.attrib;

import com.android.p331dx.p332cf.code.ByteCatchList;
import com.android.p331dx.p332cf.code.BytecodeArray;
import com.android.p331dx.p332cf.iface.AttributeList;
import com.android.p331dx.util.MutabilityException;

/* renamed from: com.android.dx.cf.attrib.AttCode */
/* loaded from: classes.dex */
public final class AttCode extends BaseAttribute {

    /* renamed from: b */
    public final int f9275b;

    /* renamed from: c */
    public final int f9276c;

    /* renamed from: d */
    public final BytecodeArray f9277d;

    /* renamed from: e */
    public final ByteCatchList f9278e;

    /* renamed from: f */
    public final AttributeList f9279f;

    public AttCode(int i, int i2, BytecodeArray bytecodeArray, ByteCatchList byteCatchList, AttributeList attributeList) {
        super("Code");
        if (i < 0) {
            throw new IllegalArgumentException("maxStack < 0");
        } else if (i2 < 0) {
            throw new IllegalArgumentException("maxLocals < 0");
        } else if (bytecodeArray != null) {
            try {
                if (!byteCatchList.m33275h()) {
                    try {
                        if (!attributeList.m34654h()) {
                            this.f9275b = i;
                            this.f9276c = i2;
                            this.f9277d = bytecodeArray;
                            this.f9278e = byteCatchList;
                            this.f9279f = attributeList;
                            return;
                        }
                        throw new MutabilityException("attributes.isMutable()");
                    } catch (NullPointerException unused) {
                        throw new NullPointerException("attributes == null");
                    }
                } else {
                    throw new MutabilityException("catches.isMutable()");
                }
            } catch (NullPointerException unused2) {
                throw new NullPointerException("catches == null");
            }
        } else {
            throw new NullPointerException("code == null");
        }
    }

    @Override // com.android.p331dx.p332cf.iface.Attribute
    /* renamed from: a */
    public int mo34655a() {
        return this.f9277d.m34971a() + 10 + this.f9278e.m34985a() + this.f9279f.mo34651a();
    }

    /* renamed from: b */
    public AttributeList m35041b() {
        return this.f9279f;
    }

    /* renamed from: c */
    public ByteCatchList m35040c() {
        return this.f9278e;
    }

    /* renamed from: d */
    public BytecodeArray m35039d() {
        return this.f9277d;
    }

    /* renamed from: e */
    public int m35038e() {
        return this.f9276c;
    }

    /* renamed from: f */
    public int m35037f() {
        return this.f9275b;
    }
}

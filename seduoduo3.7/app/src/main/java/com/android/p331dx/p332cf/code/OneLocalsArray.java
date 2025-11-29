package com.android.p331dx.p332cf.code;

import com.android.dex.util.ExceptionWithContext;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.rop.type.TypeBearer;
import com.android.p331dx.util.Hex;

/* renamed from: com.android.dx.cf.code.OneLocalsArray */
/* loaded from: classes.dex */
public class OneLocalsArray extends LocalsArray {

    /* renamed from: b */
    public final TypeBearer[] f9368b;

    public OneLocalsArray(int i) {
        super(i != 0);
        this.f9368b = new TypeBearer[i];
    }

    @Override // com.android.p331dx.p332cf.code.LocalsArray
    /* renamed from: a */
    public void mo34875a(ExceptionWithContext exceptionWithContext) {
        int i = 0;
        while (true) {
            TypeBearer[] typeBearerArr = this.f9368b;
            if (i < typeBearerArr.length) {
                TypeBearer typeBearer = typeBearerArr[i];
                String obj = typeBearer == null ? "<invalid>" : typeBearer.toString();
                exceptionWithContext.m35148a("locals[" + Hex.m33308e(i) + "]: " + obj);
                i++;
            } else {
                return;
            }
        }
    }

    @Override // com.android.p331dx.p332cf.code.LocalsArray
    /* renamed from: b */
    public void mo34870b(Type type) {
        int length = this.f9368b.length;
        if (length != 0) {
            m33272k();
            Type p = type.m33719p();
            for (int i = 0; i < length; i++) {
                TypeBearer[] typeBearerArr = this.f9368b;
                if (typeBearerArr[i] == type) {
                    typeBearerArr[i] = p;
                }
            }
        }
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            TypeBearer[] typeBearerArr = this.f9368b;
            if (i >= typeBearerArr.length) {
                return sb.toString();
            }
            TypeBearer typeBearer = typeBearerArr[i];
            String obj = typeBearer == null ? "<invalid>" : typeBearer.toString();
            sb.append("locals[" + Hex.m33308e(i) + "]: " + obj + "\n");
            i++;
        }
    }

    @Override // com.android.p331dx.p332cf.code.LocalsArray
    public TypeBearer get(int i) {
        TypeBearer typeBearer = this.f9368b[i];
        if (typeBearer != null) {
            return typeBearer;
        }
        m34876a(i, "invalid");
        throw null;
    }

    @Override // com.android.p331dx.p332cf.code.LocalsArray
    /* renamed from: r */
    public OneLocalsArray mo34867r() {
        return this;
    }

    /* renamed from: s */
    public int m34866s() {
        return this.f9368b.length;
    }

    @Override // com.android.p331dx.p332cf.code.LocalsArray
    /* renamed from: q */
    public OneLocalsArray mo34868q() {
        OneLocalsArray oneLocalsArray = new OneLocalsArray(this.f9368b.length);
        TypeBearer[] typeBearerArr = this.f9368b;
        System.arraycopy(typeBearerArr, 0, oneLocalsArray.f9368b, 0, typeBearerArr.length);
        return oneLocalsArray;
    }

    @Override // com.android.p331dx.p332cf.code.LocalsArray
    /* renamed from: a */
    public void mo34877a(int i, TypeBearer typeBearer) {
        int i2;
        TypeBearer typeBearer2;
        m33272k();
        try {
            TypeBearer f = typeBearer.mo33707f();
            if (i >= 0) {
                if (f.getType().m33714u()) {
                    this.f9368b[i + 1] = null;
                }
                TypeBearer[] typeBearerArr = this.f9368b;
                typeBearerArr[i] = f;
                if (i != 0 && (typeBearer2 = typeBearerArr[i - 1]) != null && typeBearer2.getType().m33714u()) {
                    this.f9368b[i2] = null;
                    return;
                }
                return;
            }
            throw new IndexOutOfBoundsException("idx < 0");
        } catch (NullPointerException unused) {
            throw new NullPointerException("type == null");
        }
    }

    /* renamed from: c */
    public void m34869c(int i) {
        m33272k();
        this.f9368b[i] = null;
    }

    @Override // com.android.p331dx.p332cf.code.LocalsArray
    /* renamed from: a */
    public void mo34871a(RegisterSpec registerSpec) {
        mo34877a(registerSpec.m33959j(), registerSpec);
    }

    /* renamed from: a */
    public TypeBearer m34878a(int i) {
        return this.f9368b[i];
    }

    @Override // com.android.p331dx.p332cf.code.LocalsArray
    /* renamed from: a */
    public LocalsArray mo34874a(LocalsArray localsArray) {
        if (localsArray instanceof OneLocalsArray) {
            return m34872a((OneLocalsArray) localsArray);
        }
        return localsArray.mo34874a(this);
    }

    /* renamed from: a */
    public OneLocalsArray m34872a(OneLocalsArray oneLocalsArray) {
        try {
            return Merger.m34881a(this, oneLocalsArray);
        } catch (SimException e) {
            e.m35148a("underlay locals:");
            mo34875a(e);
            e.m35148a("overlay locals:");
            oneLocalsArray.mo34875a(e);
            throw e;
        }
    }

    @Override // com.android.p331dx.p332cf.code.LocalsArray
    /* renamed from: a */
    public LocalsArraySet mo34873a(LocalsArray localsArray, int i) {
        return new LocalsArraySet(m34866s()).mo34873a(localsArray, i);
    }

    /* renamed from: a */
    public static TypeBearer m34876a(int i, String str) {
        throw new SimException("local " + Hex.m33308e(i) + ": " + str);
    }
}

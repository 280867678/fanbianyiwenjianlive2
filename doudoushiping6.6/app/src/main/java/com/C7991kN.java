package com;

import arm.oa;
import arm.q6;
import arm.t7;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ۢۢۖۖۖۖۢۖۖۖۖۖۖۖۖۖۢۖۢۖۖۢۢۖۢۢۖۢۖۖ */
/* renamed from: com.kN */
/* loaded from: classes6.dex */
public final class C7991kN<Data> implements t7<Data> {

    /* renamed from: a */
    public final String f26093a;

    /* renamed from: b */
    public final oa.a<Data> f26094b;

    /* renamed from: c */
    public Data f26095c;

    public C7991kN(String str, oa.a<Data> aVar) {
        this.f26093a = str;
        this.f26094b = aVar;
    }

    /* renamed from: a */
    public Class<Data> m43646a() {
        if (this.f26094b != null) {
            return InputStream.class;
        }
        throw null;
    }

    /* renamed from: a */
    public void m43645a(q6 q6Var, t7.a<? super Data> aVar) {
        try {
            Data data = (Data) this.f26094b.m43641a(this.f26093a);
            this.f26095c = data;
            aVar.m68462a(data);
        } catch (IllegalArgumentException e) {
            aVar.m68463a(e);
        }
    }

    /* renamed from: b */
    public void m43644b() {
        try {
            C7992kO kOVar = this.f26094b;
            Data data = this.f26095c;
            if (kOVar != null) {
                ((InputStream) data).close();
                return;
            }
            throw null;
        } catch (IOException unused) {
        }
    }

    /* renamed from: c */
    public void m43643c() {
    }

    /* renamed from: d */
    public EnumC4534do m43642d() {
        return EnumC4534do.LOCAL;
    }
}

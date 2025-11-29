package com;

import android.util.Log;
import arm.pa;
import arm.q6;
import arm.t7;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* compiled from: ۖۢۖۖۢۖۖۢۢۢۢۢۖۖۢۖۢۖۖۢۖۢۖۢۢۖۖۖۢۢ */
/* renamed from: com.lE */
/* loaded from: classes6.dex */
public final class C8035lE<Data> implements t7<Data> {

    /* renamed from: a */
    public final File f26171a;

    /* renamed from: b */
    public final pa.d<Data> f26172b;

    /* renamed from: c */
    public Data f26173c;

    public C8035lE(File file, pa.d<Data> dVar) {
        this.f26171a = file;
        this.f26172b = dVar;
    }

    /* renamed from: a */
    public Class<Data> m43569a() {
        return this.f26172b.m43575a();
    }

    /* renamed from: a */
    public void m43568a(q6 q6Var, t7.a<? super Data> aVar) {
        try {
            Data data = (Data) this.f26172b.m43574a(this.f26171a);
            this.f26173c = data;
            aVar.m68462a(data);
        } catch (FileNotFoundException e) {
            Log.isLoggable("FileLoader", 3);
            aVar.m68463a(e);
        }
    }

    /* renamed from: b */
    public void m43567b() {
        Data data = this.f26173c;
        if (data != null) {
            try {
                this.f26172b.m43573a(data);
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: c */
    public void m43566c() {
    }

    /* renamed from: d */
    public EnumC4534do m43565d() {
        return EnumC4534do.LOCAL;
    }
}

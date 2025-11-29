package com;

import android.content.res.AssetManager;
import android.util.Log;
import arm.q6;
import arm.t7;
import java.io.IOException;

/* compiled from: ۖۢۢۢۖۢۖۢۢۢۢۖۖۢۖۢۢۢۖۖۖۢۢۖۢۖۢۢۖۖ */
/* renamed from: com.cC */
/* loaded from: classes6.dex */
public abstract class AbstractC3936cC<T> implements t7<T> {

    /* renamed from: a */
    public final String f11612a;

    /* renamed from: b */
    public final AssetManager f11613b;

    /* renamed from: c */
    public T f11614c;

    public AbstractC3936cC(AssetManager assetManager, String str) {
        this.f11613b = assetManager;
        this.f11612a = str;
    }

    /* renamed from: a */
    public abstract T m57233a(AssetManager assetManager, String str);

    /* renamed from: a */
    public void m57232a(q6 q6Var, t7.a<? super T> aVar) {
        try {
            T a = m57233a(this.f11613b, this.f11612a);
            this.f11614c = a;
            aVar.m68462a(a);
        } catch (IOException e) {
            Log.isLoggable("AssetPathFetcher", 3);
            aVar.m68463a(e);
        }
    }

    /* renamed from: a */
    public abstract void m57231a(T t);

    /* renamed from: b */
    public void m57230b() {
        T t = this.f11614c;
        if (t != null) {
            try {
                m57231a(t);
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: c */
    public void m57229c() {
    }

    /* renamed from: d */
    public EnumC4534do m57228d() {
        return EnumC4534do.LOCAL;
    }
}

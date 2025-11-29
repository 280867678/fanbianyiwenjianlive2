package com;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import arm.q6;
import arm.t7;
import java.io.FileNotFoundException;
import java.io.IOException;

/* compiled from: ۢۖۢۖۢۢۖۢۖۢۢۢۢۢۖۖۖۢۖۢۖۢۢۖۖۢۢۢۢۖ */
/* renamed from: com.aw */
/* loaded from: classes6.dex */
public abstract class AbstractC3453aw<T> implements t7<T> {

    /* renamed from: a */
    public final Uri f10321a;

    /* renamed from: b */
    public final ContentResolver f10322b;

    /* renamed from: c */
    public T f10323c;

    public AbstractC3453aw(ContentResolver contentResolver, Uri uri) {
        this.f10322b = contentResolver;
        this.f10321a = uri;
    }

    /* renamed from: a */
    public abstract T m60416a(Uri uri, ContentResolver contentResolver);

    /* renamed from: a */
    public final void m60415a(q6 q6Var, t7.a<? super T> aVar) {
        try {
            T a = m60416a(this.f10321a, this.f10322b);
            this.f10323c = a;
            aVar.m68462a(a);
        } catch (FileNotFoundException e) {
            Log.isLoggable("LocalUriFetcher", 3);
            aVar.m68463a(e);
        }
    }

    /* renamed from: a */
    public abstract void m60414a(T t);

    /* renamed from: b */
    public void m60413b() {
        T t = this.f10323c;
        if (t != null) {
            try {
                m60414a(t);
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: c */
    public void m60412c() {
    }

    /* renamed from: d */
    public EnumC4534do m60411d() {
        return EnumC4534do.LOCAL;
    }
}

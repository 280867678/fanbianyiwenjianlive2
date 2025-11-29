package com;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import arm.l7;
import arm.q6;
import arm.t7;
import arm.xa;
import java.io.File;
import java.io.FileNotFoundException;

/* compiled from: ۢۖۖۢۖۢۖۖۖۢۢۢۖۢۢۖۖۖۢۢۖۢۖۢۖۖۖۖۢۢ */
/* renamed from: com.jy */
/* loaded from: classes6.dex */
public final class C7975jy<DataT> implements t7<DataT> {

    /* renamed from: k */
    public static final String[] f26051k = {"_data"};

    /* renamed from: a */
    public final Context f26052a;

    /* renamed from: b */
    public final xa<File, DataT> f26053b;

    /* renamed from: c */
    public final xa<Uri, DataT> f26054c;

    /* renamed from: d */
    public final Uri f26055d;

    /* renamed from: e */
    public final int f26056e;

    /* renamed from: f */
    public final int f26057f;

    /* renamed from: g */
    public final C7637iC f26058g;

    /* renamed from: h */
    public final Class<DataT> f26059h;

    /* renamed from: i */
    public volatile boolean f26060i;

    /* renamed from: j */
    public volatile t7<DataT> f26061j;

    public C7975jy(Context context, xa<File, DataT> xaVar, xa<Uri, DataT> xaVar2, Uri uri, int i, int i2, l7 l7Var, Class<DataT> cls) {
        this.f26052a = context.getApplicationContext();
        this.f26053b = xaVar;
        this.f26054c = xaVar2;
        this.f26055d = uri;
        this.f26056e = i;
        this.f26057f = i2;
        this.f26058g = l7Var;
        this.f26059h = cls;
    }

    /* renamed from: a */
    public Class<DataT> m43674a() {
        return this.f26059h;
    }

    /* renamed from: a */
    public void m43673a(q6 q6Var, t7.a<? super DataT> aVar) {
        try {
            t7<DataT> e = m43669e();
            if (e == null) {
                aVar.m68463a(new IllegalArgumentException("Failed to build fetcher for: " + this.f26055d));
                return;
            }
            this.f26061j = e;
            if (this.f26060i) {
                m43671c();
            } else {
                e.m68467a(q6Var, aVar);
            }
        } catch (FileNotFoundException e2) {
            aVar.m68463a(e2);
        }
    }

    /* renamed from: b */
    public void m43672b() {
        t7<DataT> t7Var = this.f26061j;
        if (t7Var != null) {
            t7Var.m68466b();
        }
    }

    /* renamed from: c */
    public void m43671c() {
        this.f26060i = true;
        t7<DataT> t7Var = this.f26061j;
        if (t7Var != null) {
            t7Var.m68465c();
        }
    }

    /* renamed from: d */
    public EnumC4534do m43670d() {
        return EnumC4534do.LOCAL;
    }

    /* renamed from: e */
    public final t7<DataT> m43669e() {
        C11437rQ rQVar;
        Throwable th;
        Cursor cursor = null;
        if (Environment.isExternalStorageLegacy()) {
            xa<File, DataT> xaVar = this.f26053b;
            Uri uri = this.f26055d;
            try {
                Cursor query = this.f26052a.getContentResolver().query(uri, f26051k, null, null, null);
                if (query != null) {
                    try {
                        if (query.moveToFirst()) {
                            String string = query.getString(query.getColumnIndexOrThrow("_data"));
                            if (!TextUtils.isEmpty(string)) {
                                File file = new File(string);
                                query.close();
                                rQVar = xaVar.m68452a(file, this.f26056e, this.f26057f, this.f26058g);
                            } else {
                                throw new FileNotFoundException("File path was empty in media store for: " + uri);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = query;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                throw new FileNotFoundException("Failed to media store entry for: " + uri);
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            rQVar = this.f26054c.m68452a(this.f26052a.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0 ? MediaStore.setRequireOriginal(this.f26055d) : this.f26055d, this.f26056e, this.f26057f, this.f26058g);
        }
        if (rQVar != null) {
            return (t7<DataT>) rQVar.f39161c;
        }
        return null;
    }
}

package tencent.p465o7;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import java.util.HashMap;
import javax.annotation.Nullable;
import tencent.p147e0.AppOpsManagerCompat;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.r5 */
/* loaded from: classes.dex */
public final class C3927r5 {

    /* renamed from: c */
    public static C3927r5 f16041c;
    @Nullable

    /* renamed from: a */
    public final Context f16042a;
    @Nullable

    /* renamed from: b */
    public final ContentObserver f16043b;

    public C3927r5() {
        this.f16042a = null;
        this.f16043b = null;
    }

    public C3927r5(Context context) {
        this.f16042a = context;
        C3912q5 q5Var = new C3912q5();
        this.f16043b = q5Var;
        context.getContentResolver().registerContentObserver(C3777h5.f15676a, true, q5Var);
    }

    /* renamed from: a */
    public static C3927r5 m5742a(Context context) {
        C3927r5 r5Var;
        C3927r5 r5Var2;
        synchronized (C3927r5.class) {
            if (f16041c == null) {
                if (AppOpsManagerCompat.m9002f(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0) {
                    r5Var2 = new C3927r5(context);
                } else {
                    r5Var2 = new C3927r5();
                }
                f16041c = r5Var2;
            }
            r5Var = f16041c;
        }
        return r5Var;
    }

    @Nullable
    /* renamed from: b */
    public final String m5741b(final String str) {
        if (this.f16042a == null) {
            return null;
        }
        try {
            return (String) C5817h0.m2413x0(new AbstractC3882o5() { // from class: tencent.o7.p5
                @Override // tencent.p465o7.AbstractC3882o5
                /* renamed from: c */
                public final Object mo5811c() {
                    String str2;
                    C3927r5 r5Var = C3927r5.this;
                    String str3 = str;
                    ContentResolver contentResolver = r5Var.f16042a.getContentResolver();
                    Uri uri = C3777h5.f15676a;
                    synchronized (C3777h5.class) {
                        if (C3777h5.f15681f == null) {
                            C3777h5.f15680e.set(false);
                            C3777h5.f15681f = new HashMap();
                            C3777h5.f15686k = new Object();
                            contentResolver.registerContentObserver(C3777h5.f15676a, true, new C3762g5());
                        } else if (C3777h5.f15680e.getAndSet(false)) {
                            C3777h5.f15681f.clear();
                            C3777h5.f15682g.clear();
                            C3777h5.f15683h.clear();
                            C3777h5.f15684i.clear();
                            C3777h5.f15685j.clear();
                            C3777h5.f15686k = new Object();
                        }
                        Object obj = C3777h5.f15686k;
                        str2 = null;
                        if (C3777h5.f15681f.containsKey(str3)) {
                            String str4 = (String) C3777h5.f15681f.get(str3);
                            if (str4 != null) {
                                str2 = str4;
                            }
                        } else {
                            int length = C3777h5.f15687l.length;
                            Cursor query = contentResolver.query(C3777h5.f15676a, null, null, new String[]{str3}, null);
                            if (query != null) {
                                try {
                                    if (!query.moveToFirst()) {
                                        C3777h5.m6177a(obj, str3, null);
                                    } else {
                                        String string = query.getString(1);
                                        if (string != null && string.equals(null)) {
                                            string = null;
                                        }
                                        C3777h5.m6177a(obj, str3, string);
                                        if (string != null) {
                                            str2 = string;
                                        }
                                    }
                                } finally {
                                    query.close();
                                }
                            }
                        }
                    }
                    return str2;
                }
            });
        } catch (IllegalStateException | NullPointerException | SecurityException e) {
            Log.e("GservicesLoader", "Unable to read GServices for: ".concat(String.valueOf(str)), e);
            return null;
        }
    }
}

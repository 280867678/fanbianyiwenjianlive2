package com.umeng.socialize.net.dplus.cache;

import android.content.Context;
import android.os.Handler;

/* renamed from: com.umeng.socialize.net.dplus.cache.b */
/* loaded from: classes5.dex */
public class C16418b {

    /* renamed from: a */
    private static String f51408a = "b";

    /* renamed from: e */
    private static C16418b f51409e;

    /* renamed from: b */
    private Handler f51410b;

    /* renamed from: c */
    private C16419c f51411c = new C16419c(m22884a());

    /* renamed from: d */
    private Context f51412d;

    /* renamed from: a */
    public static C16418b m22883a(Context context) {
        if (f51409e == null) {
            f51409e = new C16418b(context);
        }
        return f51409e;
    }

    private C16418b(Context context) {
        this.f51412d = context;
    }

    /* renamed from: a */
    public boolean m22880a(String str, String str2) {
        C16419c cVar = this.f51411c;
        if (cVar == null) {
            return false;
        }
        return cVar.m22871a(str, str2);
    }

    /* renamed from: a */
    public double m22882a(String str) {
        C16419c cVar = this.f51411c;
        if (cVar == null) {
            return 0.0d;
        }
        return cVar.m22873a(str);
    }

    /* renamed from: a */
    public AbstractC16428f m22881a(String str, Class cls) {
        C16419c cVar = this.f51411c;
        if (cVar == null) {
            return null;
        }
        return cVar.m22872a(str, cls);
    }

    /* renamed from: b */
    public boolean m22879b(String str) {
        C16419c cVar = this.f51411c;
        if (cVar == null) {
            return false;
        }
        return cVar.m22868b(str);
    }

    /* renamed from: a */
    private String m22884a() {
        Context context = this.f51412d;
        if (context == null) {
            return null;
        }
        return context.getFilesDir().getPath();
    }
}

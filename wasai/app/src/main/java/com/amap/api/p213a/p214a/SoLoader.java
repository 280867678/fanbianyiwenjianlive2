package com.amap.api.p213a.p214a;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.p213a.p214a.AuthConfigManager;
import java.lang.ref.WeakReference;
import java.util.List;

/* renamed from: com.amap.api.a.a.hx */
/* loaded from: classes.dex */
public class SoLoader {

    /* renamed from: a */
    private WeakReference<Context> f10131a;

    /* renamed from: b */
    private SoManager f10132b = new SoManager();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SoLoader.java */
    /* renamed from: com.amap.api.a.a.hx$a */
    /* loaded from: classes.dex */
    public static class C2130a {

        /* renamed from: a */
        public static SoLoader f10133a = new SoLoader();
    }

    /* renamed from: a */
    public static SoLoader m14614a() {
        return C2130a.f10133a;
    }

    /* renamed from: a */
    public boolean m14610a(Context context, SoLoaderEntity hyVar, String str) {
        if (hyVar == null || TextUtils.isEmpty(str) || context == null) {
            return false;
        }
        boolean b = hyVar.m14607b();
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (context == null || hyVar == null) {
            m14609a(str);
            return false;
        }
        m14613a(context);
        return this.f10132b.m14517a(context, hyVar, str, b);
    }

    /* renamed from: a */
    private static boolean m14609a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            System.loadLibrary(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    public void m14611a(Context context, SoLoaderEntity hyVar, AuthConfigManager.C2089a.C2095f fVar) {
        if (fVar != null && hyVar != null && context != null) {
            m14613a(context);
            this.f10132b.m14516a(context, hyVar, fVar.f9862a, fVar.f9863b, fVar.f9866e, fVar.f9867f, fVar.f9865d, fVar.f9864c);
        }
    }

    /* renamed from: a */
    public static void m14612a(Context context, SDKInfo glVar, String str, List<String> list) {
        FileProvider.m14602a(context, list);
        m14614a().f10132b.m14515a(glVar, list);
    }

    /* renamed from: a */
    private void m14613a(Context context) {
        if (context != null && context.getApplicationContext() != null) {
            this.f10131a = null;
            this.f10131a = new WeakReference<>(context.getApplicationContext());
        }
    }
}

package com.umeng.p412qq.p413a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.smtt.sdk.TbsConfig;
import com.umeng.socialize.utils.C16503b;

/* renamed from: com.umeng.qq.a.j */
/* loaded from: classes5.dex */
public class C16241j {

    /* renamed from: a */
    private static C16241j f50542a;

    /* renamed from: b */
    private C16236e f50543b;

    private C16241j(String str, Context context) {
        this.f50543b = C16236e.m23516a(str, context);
    }

    /* renamed from: a */
    public static synchronized C16241j m23487a(String str, Context context) {
        C16241j jVar;
        synchronized (C16241j.class) {
            if (f50542a == null) {
                f50542a = new C16241j(str, context);
            } else if (!str.equals(f50542a.m23494a())) {
                f50542a.m23485b();
                f50542a = new C16241j(str, context);
            }
            jVar = f50542a;
        }
        return jVar;
    }

    /* renamed from: a */
    public void m23491a(Activity activity, Bundle bundle, AbstractC16235d dVar) {
        new C16238g(activity, this.f50543b.m23519a()).m23506a(activity, bundle, dVar);
    }

    /* renamed from: b */
    public void m23484b(Activity activity, Bundle bundle, AbstractC16235d dVar) {
        new C16240i(activity, this.f50543b.m23519a()).m23497a(activity, bundle, dVar);
    }

    /* renamed from: a */
    public String m23494a() {
        return this.f50543b.m23519a().m23500b();
    }

    /* renamed from: b */
    public void m23485b() {
        String str = null;
        this.f50543b.m23519a().m23501a(str, "0");
        this.f50543b.m23519a().m23502a(str);
    }

    /* renamed from: a */
    public static boolean m23493a(int i, int i2, Intent intent, AbstractC16235d dVar) {
        return C16242k.m23481a().m23479a(i, i2, intent, dVar);
    }

    /* renamed from: a */
    public static void m23489a(Intent intent, AbstractC16235d dVar) {
        C16242k.m23481a().m23477a(intent, dVar);
    }

    /* renamed from: a */
    public void m23486a(String str, String str2) {
        this.f50543b.m23519a().m23501a(str, str2);
    }

    /* renamed from: a */
    public void m23488a(String str) {
        this.f50543b.m23519a().m23502a(str);
    }

    /* renamed from: a */
    public boolean m23492a(Activity activity) {
        if (C16237f.m23510c(activity) && C16503b.m22590b("com.tencent.minihd.qq", activity) != null) {
            return true;
        }
        if (C16503b.m22590b(TbsConfig.APP_QQ, activity) == null) {
            return false;
        }
        return C16245m.m23467b(activity);
    }

    /* renamed from: a */
    public int m23490a(Activity activity, String str, AbstractC16235d dVar) {
        return this.f50543b.m23518a(activity, str, dVar);
    }

    /* renamed from: c */
    public C16239h m23483c() {
        return this.f50543b.m23519a();
    }

    /* renamed from: d */
    public void m23482d() {
        f50542a = null;
        this.f50543b = null;
    }
}

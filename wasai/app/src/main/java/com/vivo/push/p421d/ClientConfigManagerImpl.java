package com.vivo.push.p421d;

import android.content.Context;
import android.text.TextUtils;
import com.vivo.push.p423f.ConfigItem;
import com.vivo.push.p424g.ContextDelegate;

/* renamed from: com.vivo.push.d.a */
/* loaded from: classes2.dex */
public class ClientConfigManagerImpl implements IConfigManager {

    /* renamed from: a */
    private static volatile ClientConfigManagerImpl f19134a;

    /* renamed from: b */
    private Context f19135b;

    /* renamed from: c */
    private AppConfigSettings f19136c;

    /* renamed from: d */
    private PushConfigSettings f19137d;

    private ClientConfigManagerImpl(Context context) {
        this.f19135b = ContextDelegate.m5205a(context);
        this.f19136c = new AppConfigSettings(this.f19135b);
        this.f19137d = new PushConfigSettings(this.f19135b);
    }

    /* renamed from: a */
    public static synchronized ClientConfigManagerImpl m5316a(Context context) {
        ClientConfigManagerImpl aVar;
        synchronized (ClientConfigManagerImpl.class) {
            if (f19134a == null) {
                f19134a = new ClientConfigManagerImpl(context);
            }
            aVar = f19134a;
        }
        return aVar;
    }

    /* renamed from: a */
    public boolean m5318a() {
        m5311f();
        ConfigItem c = this.f19136c.m5307c(this.f19135b.getPackageName());
        if (c != null) {
            return "1".equals(c.m5236b());
        }
        return true;
    }

    /* renamed from: f */
    private void m5311f() {
        AppConfigSettings bVar = this.f19136c;
        if (bVar == null) {
            this.f19136c = new AppConfigSettings(this.f19135b);
        } else {
            bVar.m5303c();
        }
    }

    /* renamed from: b */
    public void m5315b() {
        this.f19136c.m5301d();
    }

    @Override // com.vivo.push.p421d.IConfigManager
    /* renamed from: a */
    public boolean mo5297a(long j) {
        String[] split;
        String c = m5310g().m5293c("BL");
        if (!TextUtils.isEmpty(c)) {
            for (String str : c.split(",")) {
                try {
                    if (!TextUtils.isEmpty(str) && Long.parseLong(str) == j) {
                        return true;
                    }
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public int m5314c() {
        try {
            String c = m5310g().m5293c("DPL");
            if (!TextUtils.isEmpty(c)) {
                try {
                    return Integer.parseInt(c);
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                }
            }
        } catch (NumberFormatException e2) {
            e2.printStackTrace();
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0021 A[RETURN] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m5313d() {
        /*
            r3 = this;
            com.vivo.push.d.f r0 = r3.m5310g()
            java.lang.String r1 = "PSM"
            java.lang.String r0 = r0.m5293c(r1)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            r2 = 0
            if (r1 != 0) goto L_0x001a
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: NumberFormatException -> 0x0016
            goto L_0x001b
        L_0x0016:
            r0 = move-exception
            r0.printStackTrace()
        L_0x001a:
            r0 = 0
        L_0x001b:
            r0 = r0 & 4
            if (r0 == 0) goto L_0x0021
            r0 = 1
            return r0
        L_0x0021:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.push.p421d.ClientConfigManagerImpl.m5313d():boolean");
    }

    /* renamed from: g */
    private PushConfigSettings m5310g() {
        PushConfigSettings fVar = this.f19137d;
        if (fVar == null) {
            this.f19137d = new PushConfigSettings(this.f19135b);
        } else {
            fVar.m5303c();
        }
        return this.f19137d;
    }

    /* renamed from: e */
    public boolean m5312e() {
        this.f19136c.m5303c();
        return AppConfigSettings.m5309a(this.f19136c.m5308b());
    }

    /* renamed from: a */
    public boolean m5317a(int i) {
        return AppConfigSettings.m5309a(i);
    }
}

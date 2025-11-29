package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.service.C6665aq;
import com.xiaomi.push.service.XMPushService;
import java.io.File;

/* renamed from: com.xiaomi.push.ha */
/* loaded from: classes2.dex */
public class C6538ha implements XMPushService.AbstractC6635l {

    /* renamed from: a */
    private static boolean f24831a = false;

    /* renamed from: a */
    private int f24832a;

    /* renamed from: a */
    private Context f24833a;

    /* renamed from: b */
    private boolean f24834b;

    public C6538ha(Context context) {
        this.f24833a = context;
    }

    /* renamed from: a */
    private String m1662a(String str) {
        return "com.xiaomi.xmsf".equals(str) ? "1000271" : this.f24833a.getSharedPreferences("pref_registered_pkg_names", 0).getString(str, null);
    }

    /* renamed from: a */
    private void m1664a(Context context) {
        this.f24834b = C6665aq.m676a(context).m677a(EnumC6549hk.TinyDataUploadSwitch.m1596a(), true);
        this.f24832a = C6665aq.m676a(context).m679a(EnumC6549hk.TinyDataUploadFrequency.m1596a(), 7200);
        this.f24832a = Math.max(60, this.f24832a);
    }

    /* renamed from: a */
    public static void m1661a(boolean z) {
        f24831a = z;
    }

    /* renamed from: a */
    private boolean m1665a() {
        return Math.abs((System.currentTimeMillis() / 1000) - this.f24833a.getSharedPreferences("mipush_extra", 4).getLong("last_tiny_data_upload_timestamp", -1L)) > ((long) this.f24832a);
    }

    /* renamed from: a */
    private boolean m1663a(AbstractC6543he heVar) {
        if (C6337bg.m2563b(this.f24833a) && heVar != null && !TextUtils.isEmpty(m1662a(this.f24833a.getPackageName())) && new File(this.f24833a.getFilesDir(), "tiny_data.data").exists() && !f24831a) {
            return !C6665aq.m676a(this.f24833a).m677a(EnumC6549hk.ScreenOnOrChargingTinyDataUploadSwitch.m1596a(), false) || C6565i.m1363a(this.f24833a) || C6565i.m1353b(this.f24833a);
        }
        return false;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6635l
    /* renamed from: a */
    public void mo825a() {
        m1664a(this.f24833a);
        if (this.f24834b && m1665a()) {
            AbstractC6188c.m3173a("TinyData TinyDataCacheProcessor.pingFollowUpAction ts:" + System.currentTimeMillis());
            AbstractC6543he a = C6542hd.m1648a(this.f24833a).m1650a();
            if (!m1663a(a)) {
                AbstractC6188c.m3173a("TinyData TinyDataCacheProcessor.pingFollowUpAction !canUpload(uploader) ts:" + System.currentTimeMillis());
                return;
            }
            f24831a = true;
            C6539hb.m1659a(this.f24833a, a);
        }
    }
}

package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.service.C17219s;
import com.xiaomi.push.service.XMPushService;
import java.io.File;

/* renamed from: com.xiaomi.push.gj */
/* loaded from: classes5.dex */
public class C16994gj implements XMPushService.AbstractC17113l {

    /* renamed from: a */
    private static boolean f53501a;

    /* renamed from: b */
    private Context f53502b;

    /* renamed from: c */
    private boolean f53503c;

    /* renamed from: d */
    private int f53504d;

    public C16994gj(Context context) {
        this.f53502b = context;
    }

    /* renamed from: a */
    private String m20400a(String str) {
        return "com.xiaomi.xmsf".equals(str) ? "1000271" : this.f53502b.getSharedPreferences("pref_registered_pkg_names", 0).getString(str, null);
    }

    /* renamed from: a */
    private void m20402a(Context context) {
        this.f53503c = C17219s.m19098a(context).m19099a(EnumC17027hk.TinyDataUploadSwitch.m20262a(), true);
        this.f53504d = C17219s.m19098a(context).m19101a(EnumC17027hk.TinyDataUploadFrequency.m20262a(), 7200);
        this.f53504d = Math.max(60, this.f53504d);
    }

    /* renamed from: a */
    public static void m20399a(boolean z) {
        f53501a = z;
    }

    /* renamed from: a */
    private boolean m20401a(AbstractC16999gn gnVar) {
        if (C16790am.m21398c(this.f53502b) && gnVar != null && !TextUtils.isEmpty(m20400a(this.f53502b.getPackageName())) && new File(this.f53502b.getFilesDir(), "tiny_data.data").exists() && !f53501a) {
            return !C17219s.m19098a(this.f53502b).m19099a(EnumC17027hk.ScreenOnOrChargingTinyDataUploadSwitch.m20262a(), false) || C17000go.m20348n(this.f53502b) || C17000go.m20347o(this.f53502b);
        }
        return false;
    }

    /* renamed from: b */
    private boolean m20398b() {
        return Math.abs((System.currentTimeMillis() / 1000) - this.f53502b.getSharedPreferences("mipush_extra", 4).getLong("last_tiny_data_upload_timestamp", -1L)) > ((long) this.f53504d);
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17113l
    /* renamed from: a */
    public void mo19515a() {
        m20402a(this.f53502b);
        if (this.f53503c && m20398b()) {
            AbstractC16662c.m22023a("TinyData TinyDataCacheProcessor.pingFollowUpAction ts:" + System.currentTimeMillis());
            AbstractC16999gn a = C16998gm.m20386a(this.f53502b).m20387a();
            if (!m20401a(a)) {
                AbstractC16662c.m22023a("TinyData TinyDataCacheProcessor.pingFollowUpAction !canUpload(uploader) ts:" + System.currentTimeMillis());
                return;
            }
            f53501a = true;
            C16995gk.m20396a(this.f53502b, a);
        }
    }
}

package d.l.c;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.h;
import d.l.a.a.a.c;
import java.io.File;

/* loaded from: classes.dex */
public class j6 implements XMPushService.l {

    /* renamed from: d  reason: collision with root package name */
    private static boolean f10485d;

    /* renamed from: a  reason: collision with root package name */
    private Context f10486a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f10487b;

    /* renamed from: c  reason: collision with root package name */
    private int f10488c;

    public j6(Context context) {
        this.f10486a = context;
    }

    private String a(String str) {
        return "com.xiaomi.xmsf".equals(str) ? "1000271" : this.f10486a.getSharedPreferences("pref_registered_pkg_names", 0).getString(str, null);
    }

    private void a(Context context) {
        this.f10487b = h.a(context).a(t6.TinyDataUploadSwitch.a(), true);
        this.f10488c = h.a(context).a(t6.TinyDataUploadFrequency.a(), 7200);
        this.f10488c = Math.max(60, this.f10488c);
    }

    public static void a(boolean z) {
        f10485d = z;
    }

    private boolean a() {
        return Math.abs((System.currentTimeMillis() / 1000) - this.f10486a.getSharedPreferences("mipush_extra", 4).getLong("last_tiny_data_upload_timestamp", -1L)) > ((long) this.f10488c);
    }

    private boolean a(n6 n6Var) {
        return t.b(this.f10486a) && n6Var != null && !TextUtils.isEmpty(a(this.f10486a.getPackageName())) && new File(this.f10486a.getFilesDir(), "tiny_data.data").exists() && !f10485d;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5805a() {
        a(this.f10486a);
        if (this.f10487b && a()) {
            c.m5604a("TinyData TinyDataCacheProcessor.pingFollowUpAction ts:" + System.currentTimeMillis());
            n6 a2 = m6.a(this.f10486a).a();
            if (!a(a2)) {
                c.m5604a("TinyData TinyDataCacheProcessor.pingFollowUpAction !canUpload(uploader) ts:" + System.currentTimeMillis());
                return;
            }
            f10485d = true;
            k6.a(this.f10486a, a2);
        }
    }
}

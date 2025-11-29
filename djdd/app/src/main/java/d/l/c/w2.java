package d.l.c;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.duoduo.util.t;
import com.stub.StubApp;
import com.xiaomi.push.service.h;
import d.l.a.a.a.c;

/* loaded from: classes.dex */
public class w2 {

    /* renamed from: b  reason: collision with root package name */
    private static volatile w2 f10966b;

    /* renamed from: a  reason: collision with root package name */
    private Context f10967a;

    private w2(Context context) {
        this.f10967a = context;
    }

    private int a(int i2) {
        return Math.max(60, i2);
    }

    public static w2 a(Context context) {
        if (f10966b == null) {
            synchronized (w2.class) {
                if (f10966b == null) {
                    f10966b = new w2(context);
                }
            }
        }
        return f10966b;
    }

    private boolean a() {
        if (Build.VERSION.SDK_INT >= 14) {
            try {
                ((Application) (this.f10967a instanceof Application ? this.f10967a : StubApp.getOrigApplicationContext(this.f10967a.getApplicationContext()))).registerActivityLifecycleCallbacks(new n2(this.f10967a, String.valueOf(System.currentTimeMillis() / 1000)));
                return true;
            } catch (Exception e2) {
                c.a(e2);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        j a2 = j.a(this.f10967a);
        h a3 = h.a(this.f10967a);
        SharedPreferences sharedPreferences = this.f10967a.getSharedPreferences("mipush_extra", 0);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = sharedPreferences.getLong("first_try_ts", currentTimeMillis);
        if (j2 == currentTimeMillis) {
            sharedPreferences.edit().putLong("first_try_ts", currentTimeMillis).commit();
        }
        if (Math.abs(currentTimeMillis - j2) >= 172800000) {
            boolean a4 = a3.a(t6.ScreenSizeCollectionSwitch.a(), true);
            boolean a5 = a3.a(t6.AndroidVnCollectionSwitch.a(), true);
            boolean a6 = a3.a(t6.AndroidVcCollectionSwitch.a(), true);
            boolean a7 = a3.a(t6.AndroidIdCollectionSwitch.a(), true);
            boolean a8 = a3.a(t6.OperatorSwitch.a(), true);
            if (a4 || a5 || a6 || a7 || a8) {
                int a9 = a(a3.a(t6.DeviceInfoCollectionFrequency.a(), 1209600));
                a2.a(new d3(this.f10967a, a9, a4, a5, a6, a7, a8), a9, 30);
            }
            boolean a10 = a3.a(t6.MacCollectionSwitch.a(), false);
            boolean a11 = a3.a(t6.IMSICollectionSwitch.a(), false);
            boolean a12 = a3.a(t6.IccidCollectionSwitch.a(), false);
            boolean a13 = a3.a(t6.DeviceIdSwitch.a(), false);
            if (a10 || a11 || a12 || a13) {
                int a14 = a(a3.a(t6.DeviceBaseInfoCollectionFrequency.a(), 1209600));
                a2.a(new c3(this.f10967a, a14, a10, a11, a12, a13), a14, 30);
            }
            if (Build.VERSION.SDK_INT < 21 && a3.a(t6.AppActiveListCollectionSwitch.a(), false)) {
                int a15 = a(a3.a(t6.AppActiveListCollectionFrequency.a(), 900));
                a2.a(new y2(this.f10967a, a15), a15, 30);
            }
            if (a3.a(t6.StorageCollectionSwitch.a(), true)) {
                int a16 = a(a3.a(t6.StorageCollectionFrequency.a(), (int) t.T_DAY));
                a2.a(new f3(this.f10967a, a16), a16, 30);
            }
            if (a3.a(t6.TopAppCollectionSwitch.a(), false)) {
                int a17 = a(a3.a(t6.TopAppCollectionFrequency.a(), 300));
                a2.a(new g3(this.f10967a, a17), a17, 30);
            }
            if (a3.a(t6.BroadcastActionCollectionSwitch.a(), true)) {
                int a18 = a(a3.a(t6.BroadcastActionCollectionFrequency.a(), 900));
                a2.a(new a3(this.f10967a, a18), a18, 30);
            }
            if (a3.a(t6.ActivityTSSwitch.a(), false)) {
                a();
            }
            if (a3.a(t6.UploadSwitch.a(), true)) {
                a2.a(new h3(this.f10967a), a(a3.a(t6.UploadFrequency.a(), (int) t.T_DAY)), 60);
            }
            if (a3.a(t6.BatteryCollectionSwitch.a(), false)) {
                int a19 = a(a3.a(t6.BatteryCollectionFrequency.a(), (int) t.T_HOUR));
                a2.a(new z2(this.f10967a, a19), a19, 30);
            }
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5961a() {
        j.a(this.f10967a).a(new x2(this), 30);
    }
}

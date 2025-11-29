package cn.jiguang.p103bi;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import cn.jiguang.p097bc.C1037c;
import cn.jpush.android.service.AlarmReceiver;
import com.p416ut.device.AidConstants;

/* renamed from: cn.jiguang.bi.a */
/* loaded from: classes.dex */
public class C1098a {
    /* renamed from: a */
    public static void m19996a(Context context) {
        try {
            ((AlarmManager) context.getSystemService("alarm")).cancel(PendingIntent.getBroadcast(context, 0, new Intent(context, AlarmReceiver.class), 0));
        } catch (Throwable unused) {
            C1037c.m20337g("AlarmHelper", "Cancel heartbeat alarm failed.");
        }
    }

    /* renamed from: b */
    public static void m19995b(Context context) {
        C1106h.m19962a().m19937e();
        long h = C1106h.m19962a().m19931h() * AidConstants.EVENT_REQUEST_STARTED;
        long currentTimeMillis = System.currentTimeMillis() + h;
        C1037c.m20340e("AlarmHelper", "Reset heartbeat alarm, wait " + h + "ms.");
        try {
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, new Intent(context, AlarmReceiver.class), 0);
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            if (Build.VERSION.SDK_INT >= 19) {
                alarmManager.setWindow(0, currentTimeMillis, 0L, broadcast);
            } else {
                alarmManager.setInexactRepeating(0, currentTimeMillis, h, broadcast);
            }
        } catch (Throwable th) {
            C1037c.m20336h("AlarmHelper", "can't trigger alarm cause by exception:" + th);
        }
    }
}

package d.l.c;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.duoduo.util.g;
import com.stub.StubApp;
import com.xiaomi.push.service.y0;
import d.l.a.a.a.c;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class w3 implements s3 {
    private void a(Service service, Intent intent) {
        if ("com.xiaomi.mipush.sdk.WAKEUP".equals(intent.getAction())) {
            String stringExtra = intent.getStringExtra("waker_pkgname");
            String stringExtra2 = intent.getStringExtra("awake_info");
            if (TextUtils.isEmpty(stringExtra)) {
                l3.a(StubApp.getOrigApplicationContext(service.getApplicationContext()), "service", 1007, "old version message");
            } else if (!TextUtils.isEmpty(stringExtra2)) {
                String b2 = k3.b(stringExtra2);
                boolean isEmpty = TextUtils.isEmpty(b2);
                Context origApplicationContext = StubApp.getOrigApplicationContext(service.getApplicationContext());
                if (!isEmpty) {
                    l3.a(origApplicationContext, b2, 1007, "old version message ");
                } else {
                    l3.a(origApplicationContext, "service", 1008, "B get a incorrect message");
                }
            } else {
                l3.a(StubApp.getOrigApplicationContext(service.getApplicationContext()), stringExtra, 1007, "play with service ");
            }
        }
    }

    private void a(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str3)) {
                l3.a(context, "service", 1008, "argument error");
            } else {
                l3.a(context, str3, 1008, "argument error");
            }
        } else if (!y0.a(context, str)) {
            l3.a(context, str3, g.REPORT_ABUSE_ID, "B is not ready");
        } else {
            l3.a(context, str3, g.REPORT_ILLEGAL_ID, "B is ready");
            l3.a(context, str3, 1004, "A is ready");
            try {
                Intent intent = new Intent();
                intent.setClassName(str, str2);
                intent.setAction("com.xiaomi.mipush.sdk.WAKEUP");
                intent.putExtra("waker_pkgname", context.getPackageName());
                intent.putExtra("awake_info", k3.a(str3));
                if (context.startService(intent) != null) {
                    l3.a(context, str3, 1005, "A is successful");
                    l3.a(context, str3, 1006, "The job is finished");
                    return;
                }
                l3.a(context, str3, 1008, "A is fail to help B's service");
            } catch (Exception e2) {
                c.a(e2);
                l3.a(context, str3, 1008, "A meet a exception when help B's service");
            }
        }
    }

    @Override // d.l.c.s3
    public void a(Context context, Intent intent, String str) {
        if (context != null && (context instanceof Service)) {
            a((Service) context, intent);
        }
    }

    @Override // d.l.c.s3
    public void a(Context context, o3 o3Var) {
        if (o3Var != null) {
            a(context, o3Var.a(), o3Var.c(), o3Var.d());
        }
    }
}

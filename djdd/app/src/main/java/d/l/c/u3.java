package d.l.c;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.duoduo.util.g;
import com.github.mjdev.libaums.e.e;
import com.xiaomi.push.service.y0;
import d.l.a.a.a.c;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class u3 implements s3 {
    private void a(Context context, String str) {
        try {
            if (!TextUtils.isEmpty(str) && context != null) {
                String[] split = str.split(e.separator);
                if (split.length > 0 && !TextUtils.isEmpty(split[split.length - 1])) {
                    String str2 = split[split.length - 1];
                    if (TextUtils.isEmpty(str2)) {
                        l3.a(context, "provider", 1008, "B get a incorrect message");
                        return;
                    }
                    String decode = Uri.decode(str2);
                    if (TextUtils.isEmpty(decode)) {
                        l3.a(context, "provider", 1008, "B get a incorrect message");
                        return;
                    }
                    String b2 = k3.b(decode);
                    if (!TextUtils.isEmpty(b2)) {
                        l3.a(context, b2, 1007, "play with provider successfully");
                        return;
                    }
                }
            }
            l3.a(context, "provider", 1008, "B get a incorrect message");
        } catch (Exception e2) {
            l3.a(context, "provider", 1008, "B meet a exception" + e2.getMessage());
        }
    }

    private void a(Context context, String str, String str2) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str2)) {
                l3.a(context, "provider", 1008, "argument error");
            } else {
                l3.a(context, str2, 1008, "argument error");
            }
        } else if (!y0.b(context, str)) {
            l3.a(context, str2, g.REPORT_ABUSE_ID, "B is not ready");
        } else {
            l3.a(context, str2, g.REPORT_ILLEGAL_ID, "B is ready");
            l3.a(context, str2, 1004, "A is ready");
            String a2 = k3.a(str2);
            try {
                if (!TextUtils.isEmpty(a2)) {
                    String type = context.getContentResolver().getType(k3.a(str, a2));
                    if (TextUtils.isEmpty(type) || !"success".equals(type)) {
                        l3.a(context, str2, 1008, "A is fail to help B's provider");
                        return;
                    }
                    l3.a(context, str2, 1005, "A is successful");
                    l3.a(context, str2, 1006, "The job is finished");
                    return;
                }
                l3.a(context, str2, 1008, "info is empty");
            } catch (Exception e2) {
                c.a(e2);
                l3.a(context, str2, 1008, "A meet a exception when help B's provider");
            }
        }
    }

    @Override // d.l.c.s3
    public void a(Context context, Intent intent, String str) {
        a(context, str);
    }

    @Override // d.l.c.s3
    public void a(Context context, o3 o3Var) {
        if (o3Var != null) {
            a(context, o3Var.b(), o3Var.d());
        } else {
            l3.a(context, "provider", 1008, "A receive incorrect message");
        }
    }
}

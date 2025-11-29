package d.l.c;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.xiaomi.push.service.h;

/* loaded from: classes.dex */
final class r2 implements v2 {
    private void a(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            try {
                if (h.a(context, String.valueOf(12), 1L)) {
                    w6 w6Var = new w6();
                    w6Var.a(str + ":" + str2);
                    w6Var.a(System.currentTimeMillis());
                    w6Var.a(q6.BroadcastAction);
                    b3.a(context, w6Var);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Context context, Intent intent) {
        int a2;
        try {
            String dataString = intent.getDataString();
            if (!TextUtils.isEmpty(dataString)) {
                String[] split = dataString.split(":");
                if (split.length >= 2 && !TextUtils.isEmpty(split[1])) {
                    String str = split[1];
                    long currentTimeMillis = System.currentTimeMillis();
                    boolean a3 = h.a(context).a(t6.BroadcastActionCollectionSwitch.a(), true);
                    if (TextUtils.equals("android.intent.action.PACKAGE_RESTARTED", intent.getAction())) {
                        if (h.a(context, String.valueOf(12), 1L) && a3) {
                            if (TextUtils.isEmpty(a3.f10044a)) {
                                a3.f10044a += u2.f46a + ":";
                            }
                            a3.f10044a += str + "(" + currentTimeMillis + "),";
                        }
                    } else if (TextUtils.equals("android.intent.action.PACKAGE_CHANGED", intent.getAction())) {
                        if (h.a(context, String.valueOf(12), 1L) && a3) {
                            if (TextUtils.isEmpty(a3.f10045b)) {
                                a3.f10045b += u2.f10910b + ":";
                            }
                            a3.f10045b += str + "(" + currentTimeMillis + "),";
                        }
                    } else {
                        if (TextUtils.equals("android.intent.action.PACKAGE_ADDED", intent.getAction())) {
                            if (!intent.getExtras().getBoolean("android.intent.extra.REPLACING") && a3) {
                                a2 = q6.BroadcastActionAdded.a();
                            } else {
                                return;
                            }
                        } else if (TextUtils.equals("android.intent.action.PACKAGE_REMOVED", intent.getAction())) {
                            if (!intent.getExtras().getBoolean("android.intent.extra.REPLACING") && a3) {
                                a2 = q6.BroadcastActionRemoved.a();
                            } else {
                                return;
                            }
                        } else if (TextUtils.equals("android.intent.action.PACKAGE_REPLACED", intent.getAction())) {
                            if (a3) {
                                a2 = q6.BroadcastActionReplaced.a();
                            } else {
                                return;
                            }
                        } else if (TextUtils.equals("android.intent.action.PACKAGE_DATA_CLEARED", intent.getAction()) && a3) {
                            a2 = q6.BroadcastActionDataCleared.a();
                        } else {
                            return;
                        }
                        a(context, String.valueOf(a2), str);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // d.l.c.v2
    public void a(Context context, Intent intent) {
        if (intent != null) {
            j.a(context).a(new s2(this, context, intent));
        }
    }
}

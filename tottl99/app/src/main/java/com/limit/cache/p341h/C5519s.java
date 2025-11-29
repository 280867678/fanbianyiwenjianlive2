package com.limit.cache.p341h;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.appcompat.app.DialogInterfaceC0055b;
import androidx.core.app.C0445j;
import com.p486fq.p000x2d5a7ca1.R;

/* renamed from: com.limit.cache.h.s */
/* loaded from: classes.dex */
public class C5519s {
    /* renamed from: a */
    public static boolean m24487a(Context context) {
        return C0445j.m2448b(context.getApplicationContext()).mo2661a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static /* synthetic */ void m24488b(Activity activity, DialogInterface dialogInterface, int i) {
        m24489c(activity);
        dialogInterface.dismiss();
    }

    /* renamed from: c */
    public static void m24489c(Activity activity) {
        if (Build.VERSION.SDK_INT < 26) {
            m24492f(activity);
            return;
        }
        Intent intent = new Intent();
        intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
        intent.putExtra("android.provider.extra.APP_PACKAGE", activity.getPackageName());
        intent.putExtra("android.provider.extra.CHANNEL_ID", activity.getApplicationInfo().uid);
        activity.startActivity(intent);
    }

    /* renamed from: d */
    public static void m24490d(final Activity activity) {
        if (!m24487a(activity)) {
            new DialogInterfaceC0055b.C0056a(activity).mo260e("打开通知权限体验更优，请去设置中开启权限").setTitle("请打开通知权限").mo265i(activity.getString(R.string.commit), new DialogInterface.OnClickListener() { // from class: com.limit.cache.h.e
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    C5519s.m24488b(activity, dialogInterface, i);
                }
            }).mo256b(false).mo261f(activity.getString(R.string.cancel), null).mo268l();
        }
    }

    /* renamed from: e */
    public static void m24491e(Activity activity) {
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", activity.getPackageName(), null));
        activity.startActivity(intent);
    }

    /* renamed from: f */
    public static void m24492f(Activity activity) {
        if (Build.VERSION.SDK_INT > 22) {
            try {
                m24491e(activity);
                return;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        m24493g(activity);
    }

    /* renamed from: g */
    public static void m24493g(Activity activity) {
        try {
            activity.startActivity(new Intent("android.settings.SETTINGS"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

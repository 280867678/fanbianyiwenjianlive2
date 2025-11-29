package com.limit.cache.p346h;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.appcompat.app.DialogInterfaceC0065b;
import androidx.core.app.C0456j;
import com.p490wr.p491xf0493707.R;

/* renamed from: com.limit.cache.h.x */
/* loaded from: classes.dex */
public class C5688x {
    /* renamed from: a */
    public static boolean m7612a(Context context) {
        return C0456j.m25697b(context.getApplicationContext()).m25698a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static /* synthetic */ void m7611b(Activity activity, DialogInterface dialogInterface, int i) {
        m7610c(activity);
        dialogInterface.dismiss();
    }

    /* renamed from: c */
    public static void m7610c(Activity activity) {
        if (Build.VERSION.SDK_INT < 26) {
            m7607f(activity);
            return;
        }
        Intent intent = new Intent();
        intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
        intent.putExtra("android.provider.extra.APP_PACKAGE", activity.getPackageName());
        intent.putExtra("android.provider.extra.CHANNEL_ID", activity.getApplicationInfo().uid);
        activity.startActivity(intent);
    }

    /* renamed from: d */
    public static void m7609d(final Activity activity) {
        if (!m7612a(activity)) {
            new DialogInterfaceC0065b.C0066a(activity).m27460e("打开通知权限体验更优，请去设置中开启权限").setTitle("请打开通知权限").m27456i(activity.getString(R.string.commit), new DialogInterface.OnClickListener() { // from class: com.limit.cache.h.j
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    C5688x.m7611b(activity, dialogInterface, i);
                }
            }).m27463b(false).m27459f(activity.getString(R.string.cancel), null).m27453l();
        }
    }

    /* renamed from: e */
    public static void m7608e(Activity activity) {
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", activity.getPackageName(), null));
        activity.startActivity(intent);
    }

    /* renamed from: f */
    public static void m7607f(Activity activity) {
        if (Build.VERSION.SDK_INT > 22) {
            try {
                m7608e(activity);
                return;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        m7606g(activity);
    }

    /* renamed from: g */
    public static void m7606g(Activity activity) {
        try {
            activity.startActivity(new Intent("android.settings.SETTINGS"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}5456);
            context.startActivity(intent);
            return;
        }
        Intent dataAndType = new Intent("android.intent.action.VIEW").setDataAndType(FileProvider.getUriForFile(context, "com.wr.h1812e6ae8aa74cd2b6ebff763a677839.fileProvider", file), "application/vnd.android.package-archive");
        dataAndType.addFlags(268435456);
        dataAndType.addFlags(1);
        context.startActivity(dataAndType);
    }

    /* renamed from: g */
    private static void m7599g(Activity activity) {
        Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + activity.getPackageName()));
        intent.addFlags(268435456);
        activity.startActivityForResult(intent, 1);
    }
}

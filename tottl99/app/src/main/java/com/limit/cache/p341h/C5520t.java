package com.limit.cache.p341h;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import androidx.appcompat.app.DialogInterfaceC0055b;
import androidx.core.content.FileProvider;
import com.p486fq.p000x2d5a7ca1.R;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.limit.cache.h.t */
/* loaded from: classes.dex */
public class C5520t {
    /* renamed from: a */
    public static int m24494a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        AtomicInteger atomicInteger = new AtomicInteger();
        try {
            atomicInteger.set(packageManager.getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        return atomicInteger.get();
    }

    /* renamed from: b */
    public static String m24495b(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            return "V" + packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "V";
        }
    }

    /* renamed from: c */
    public static boolean m24496c(final Activity activity) {
        if (Build.VERSION.SDK_INT < 26 || activity.getPackageManager().canRequestPackageInstalls()) {
            return true;
        }
        new DialogInterfaceC0055b.C0056a(activity).mo260e("安装应用需要打开未知来源权限，请去设置中开启权限").setTitle("请打开安装权限").mo265i(activity.getString(R.string.commit), new DialogInterface.OnClickListener() { // from class: com.limit.cache.h.f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                C5520t.m24498e(activity, dialogInterface, i);
            }
        }).mo256b(false).mo261f(activity.getString(R.string.cancel), null).mo268l();
        return false;
    }

    /* renamed from: d */
    public static void m24497d(Activity activity, File file) {
        if (m24496c(activity)) {
            m24499f(activity, file);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static /* synthetic */ void m24498e(Activity activity, DialogInterface dialogInterface, int i) {
        m24500g(activity);
        dialogInterface.dismiss();
    }

    /* renamed from: f */
    public static void m24499f(Context context, File file) {
        if (Build.VERSION.SDK_INT < 24) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(Uri.fromFile(file), "application/vnd.android.package-archive");
            intent.setFlags(268435456);
            context.startActivity(intent);
            return;
        }
        Intent dataAndType = new Intent("android.intent.action.VIEW").setDataAndType(FileProvider.getUriForFile(context, "com.fq.t818fcbb7f657490f9c585d20e87f745a.fileProvider", file), "application/vnd.android.package-archive");
        dataAndType.addFlags(268435456);
        dataAndType.addFlags(1);
        context.startActivity(dataAndType);
    }

    /* renamed from: g */
    private static void m24500g(Activity activity) {
        Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + activity.getPackageName()));
        intent.addFlags(268435456);
        activity.startActivityForResult(intent, 1);
    }
}

package com.blankj.utilcode.util;

import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.RequiresPermission;
import androidx.core.content.FileProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.blankj.utilcode.util.ac */
/* loaded from: classes.dex */
public final class IntentUtils {
    private IntentUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m30848a(Intent intent) {
        return C1973bg.m29992a().getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }

    /* renamed from: a */
    public static Intent m30844a(String str) {
        return m30845a(UtilsBridge.m29878f(str));
    }

    /* renamed from: a */
    public static Intent m30845a(File file) {
        Uri uri;
        if (!UtilsBridge.m29901b(file)) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 24) {
            uri = Uri.fromFile(file);
        } else {
            uri = FileProvider.m39753a(C1973bg.m29992a(), C1973bg.m29992a().getPackageName() + ".utilcode.provider", file);
        }
        return m30846a(uri);
    }

    /* renamed from: a */
    public static Intent m30846a(Uri uri) {
        if (uri == null) {
            return null;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(uri, "application/vnd.android.package-archive");
        if (Build.VERSION.SDK_INT >= 24) {
            intent.setFlags(1);
        }
        return intent.addFlags(268435456);
    }

    /* renamed from: b */
    public static Intent m30832b(String str) {
        Intent intent = new Intent("android.intent.action.DELETE");
        intent.setData(Uri.parse("package:" + str));
        return intent.addFlags(268435456);
    }

    /* renamed from: c */
    public static Intent m30830c(String str) {
        String a = UtilsBridge.m29924a(str);
        if (UtilsBridge.m29853o(a)) {
            return null;
        }
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setClassName(str, a);
        return intent.addFlags(268435456);
    }

    /* renamed from: d */
    public static Intent m30828d(String str) {
        return m30834a(str, false);
    }

    /* renamed from: a */
    public static Intent m30834a(String str, boolean z) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + str));
        return m30847a(intent, z);
    }

    /* renamed from: e */
    public static Intent m30827e(String str) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", str);
        return m30847a(intent, true);
    }

    /* renamed from: a */
    public static Intent m30841a(String str, String str2) {
        if (UtilsBridge.m29853o(str2)) {
            return null;
        }
        return m30842a(str, new File(str2));
    }

    /* renamed from: a */
    public static Intent m30842a(String str, File file) {
        if (file == null || !file.isFile()) {
            return null;
        }
        return m30843a(str, UtilsBridge.m29867i(file));
    }

    /* renamed from: a */
    public static Intent m30843a(String str, Uri uri) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.putExtra("android.intent.extra.STREAM", uri);
        intent.setType("image/*");
        return m30847a(intent, true);
    }

    /* renamed from: a */
    public static Intent m30836a(String str, LinkedList<String> linkedList) {
        if (linkedList == null || linkedList.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = linkedList.iterator();
        while (it.hasNext()) {
            arrayList.add(new File(it.next()));
        }
        return m30835a(str, (List<File>) arrayList);
    }

    /* renamed from: a */
    public static Intent m30835a(String str, List<File> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (File file : list) {
            if (file.isFile()) {
                arrayList.add(UtilsBridge.m29867i(file));
            }
        }
        return m30837a(str, (ArrayList<Uri>) arrayList);
    }

    /* renamed from: a */
    public static Intent m30837a(String str, ArrayList<Uri> arrayList) {
        Intent intent = new Intent("android.intent.action.SEND_MULTIPLE");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
        intent.setType("image/*");
        return m30847a(intent, true);
    }

    /* renamed from: b */
    public static Intent m30831b(String str, String str2) {
        return m30839a(str, str2, null, false);
    }

    /* renamed from: a */
    public static Intent m30838a(String str, String str2, boolean z) {
        return m30839a(str, str2, null, z);
    }

    /* renamed from: a */
    public static Intent m30840a(String str, String str2, Bundle bundle) {
        return m30839a(str, str2, bundle, false);
    }

    /* renamed from: a */
    public static Intent m30839a(String str, String str2, Bundle bundle, boolean z) {
        Intent intent = new Intent();
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        intent.setComponent(new ComponentName(str, str2));
        return m30847a(intent, z);
    }

    /* renamed from: a */
    public static Intent m30849a() {
        Intent intent;
        if (Build.VERSION.SDK_INT >= 26) {
            intent = new Intent("android.intent.action.ACTION_SHUTDOWN");
        } else {
            intent = new Intent("com.android.internal.intent.action.REQUEST_SHUTDOWN");
        }
        intent.putExtra("android.intent.extra.KEY_CONFIRM", false);
        return intent.addFlags(268435456);
    }

    /* renamed from: f */
    public static Intent m30826f(String str) {
        return m30847a(new Intent("android.intent.action.DIAL", Uri.parse("tel:" + str)), true);
    }

    @RequiresPermission("android.permission.CALL_PHONE")
    /* renamed from: g */
    public static Intent m30825g(String str) {
        return m30847a(new Intent("android.intent.action.CALL", Uri.parse("tel:" + str)), true);
    }

    /* renamed from: c */
    public static Intent m30829c(String str, String str2) {
        Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + str));
        intent.putExtra("sms_body", str2);
        return m30847a(intent, true);
    }

    /* renamed from: b */
    public static Intent m30833b(Uri uri) {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", uri);
        intent.addFlags(1);
        return m30847a(intent, true);
    }

    /* renamed from: a */
    private static Intent m30847a(Intent intent, boolean z) {
        return z ? intent.addFlags(268435456) : intent;
    }
}

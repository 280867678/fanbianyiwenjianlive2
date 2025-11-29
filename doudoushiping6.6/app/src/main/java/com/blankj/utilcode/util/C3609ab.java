package com.blankj.utilcode.util;

import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.AbstractC0215am;
import android.support.p019v4.content.FileProvider;
import com.umeng.socialize.net.dplus.C16398a;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.blankj.utilcode.util.ab */
/* loaded from: classes2.dex */
public final class C3609ab {
    private C3609ab() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m59550a(Intent intent) {
        return Utils.m59791a().getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }

    /* renamed from: a */
    public static Intent m59544a(String str) {
        return m59545a(m59510h(str), false);
    }

    /* renamed from: a */
    public static Intent m59546a(File file) {
        return m59545a(file, false);
    }

    /* renamed from: a */
    public static Intent m59529a(String str, boolean z) {
        return m59545a(m59510h(str), z);
    }

    /* renamed from: a */
    public static Intent m59545a(File file, boolean z) {
        Uri uri;
        if (file == null) {
            return null;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        if (Build.VERSION.SDK_INT < 24) {
            uri = Uri.fromFile(file);
        } else {
            intent.setFlags(1);
            uri = FileProvider.getUriForFile(Utils.m59791a(), Utils.m59791a().getPackageName() + ".utilcode.provider", file);
        }
        intent.setDataAndType(uri, "application/vnd.android.package-archive");
        return m59549a(intent, z);
    }

    /* renamed from: b */
    public static Intent m59526b(String str) {
        return m59523b(str, false);
    }

    /* renamed from: b */
    public static Intent m59523b(String str, boolean z) {
        Intent intent = new Intent("android.intent.action.DELETE");
        intent.setData(Uri.parse("package:" + str));
        return m59549a(intent, z);
    }

    /* renamed from: c */
    public static Intent m59522c(String str) {
        return m59519c(str, false);
    }

    /* renamed from: c */
    public static Intent m59519c(String str, boolean z) {
        Intent launchIntentForPackage = Utils.m59791a().getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return null;
        }
        return m59549a(launchIntentForPackage, z);
    }

    /* renamed from: d */
    public static Intent m59518d(String str) {
        return m59517d(str, false);
    }

    /* renamed from: d */
    public static Intent m59517d(String str, boolean z) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + str));
        return m59549a(intent, z);
    }

    /* renamed from: e */
    public static Intent m59516e(String str) {
        return m59515e(str, false);
    }

    /* renamed from: e */
    public static Intent m59515e(String str, boolean z) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", str);
        return m59549a(intent, z);
    }

    /* renamed from: a */
    public static Intent m59539a(String str, String str2) {
        return m59536a(str, str2, false);
    }

    /* renamed from: a */
    public static Intent m59536a(String str, String str2, boolean z) {
        if (str2 == null || str2.length() == 0) {
            return null;
        }
        return m59540a(str, new File(str2), z);
    }

    /* renamed from: a */
    public static Intent m59541a(String str, File file) {
        return m59540a(str, file, false);
    }

    /* renamed from: a */
    public static Intent m59540a(String str, File file, boolean z) {
        if (file == null || !file.isFile()) {
            return null;
        }
        return m59542a(str, m59527b(file), z);
    }

    /* renamed from: a */
    public static Intent m59543a(String str, Uri uri) {
        return m59542a(str, uri, false);
    }

    /* renamed from: a */
    public static Intent m59542a(String str, Uri uri, boolean z) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.putExtra("android.intent.extra.STREAM", uri);
        intent.setType("image/*");
        return m59549a(intent, z);
    }

    /* renamed from: a */
    public static Intent m59533a(String str, LinkedList<String> linkedList) {
        return m59532a(str, linkedList, false);
    }

    /* renamed from: a */
    public static Intent m59532a(String str, LinkedList<String> linkedList, boolean z) {
        if (linkedList == null || linkedList.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it2 = linkedList.iterator();
        while (it2.hasNext()) {
            arrayList.add(new File(it2.next()));
        }
        return m59530a(str, (List<File>) arrayList, z);
    }

    /* renamed from: a */
    public static Intent m59531a(String str, List<File> list) {
        return m59530a(str, list, false);
    }

    /* renamed from: a */
    public static Intent m59530a(String str, List<File> list, boolean z) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (File file : list) {
            if (file.isFile()) {
                arrayList.add(m59527b(file));
            }
        }
        return m59534a(str, (ArrayList<Uri>) arrayList, z);
    }

    /* renamed from: a */
    public static Intent m59535a(String str, ArrayList<Uri> arrayList) {
        return m59534a(str, arrayList, false);
    }

    /* renamed from: a */
    public static Intent m59534a(String str, ArrayList<Uri> arrayList, boolean z) {
        Intent intent = new Intent("android.intent.action.SEND_MULTIPLE");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
        intent.setType("image/*");
        return m59549a(intent, z);
    }

    /* renamed from: b */
    public static Intent m59525b(String str, String str2) {
        return m59537a(str, str2, null, false);
    }

    /* renamed from: b */
    public static Intent m59524b(String str, String str2, boolean z) {
        return m59537a(str, str2, null, z);
    }

    /* renamed from: a */
    public static Intent m59538a(String str, String str2, Bundle bundle) {
        return m59537a(str, str2, bundle, false);
    }

    /* renamed from: a */
    public static Intent m59537a(String str, String str2, Bundle bundle, boolean z) {
        Intent intent = new Intent("android.intent.action.VIEW");
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        intent.setComponent(new ComponentName(str, str2));
        return m59549a(intent, z);
    }

    /* renamed from: a */
    public static Intent m59551a() {
        return m59528a(false);
    }

    /* renamed from: a */
    public static Intent m59528a(boolean z) {
        Intent intent = new Intent("android.intent.action.ACTION_REQUEST_SHUTDOWN");
        intent.putExtra("android.intent.extra.KEY_CONFIRM", false);
        return m59549a(intent, z);
    }

    /* renamed from: f */
    public static Intent m59514f(String str) {
        return m59513f(str, false);
    }

    /* renamed from: f */
    public static Intent m59513f(String str, boolean z) {
        return m59549a(new Intent("android.intent.action.DIAL", Uri.parse("tel:" + str)), z);
    }

    @AbstractC0215am(m72225a = "android.permission.CALL_PHONE")
    /* renamed from: g */
    public static Intent m59512g(String str) {
        return m59511g(str, false);
    }

    @AbstractC0215am(m72225a = "android.permission.CALL_PHONE")
    /* renamed from: g */
    public static Intent m59511g(String str, boolean z) {
        return m59549a(new Intent("android.intent.action.CALL", Uri.parse("tel:" + str)), z);
    }

    /* renamed from: c */
    public static Intent m59521c(String str, String str2) {
        return m59520c(str, str2, false);
    }

    /* renamed from: c */
    public static Intent m59520c(String str, String str2, boolean z) {
        Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + str));
        intent.putExtra("sms_body", str2);
        return m59549a(intent, z);
    }

    /* renamed from: a */
    public static Intent m59548a(Uri uri) {
        return m59547a(uri, false);
    }

    /* renamed from: a */
    public static Intent m59547a(Uri uri, boolean z) {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", uri);
        intent.addFlags(1);
        return m59549a(intent, z);
    }

    /* renamed from: a */
    private static Intent m59549a(Intent intent, boolean z) {
        return z ? intent.addFlags(C16398a.f51297ad) : intent;
    }

    /* renamed from: h */
    private static File m59510h(String str) {
        if (m59509i(str)) {
            return null;
        }
        return new File(str);
    }

    /* renamed from: i */
    private static boolean m59509i(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    private static Uri m59527b(File file) {
        if (file == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 24) {
            return Uri.fromFile(file);
        }
        return FileProvider.getUriForFile(Utils.m59791a(), Utils.m59791a().getPackageName() + ".utilcode.provider", file);
    }
}

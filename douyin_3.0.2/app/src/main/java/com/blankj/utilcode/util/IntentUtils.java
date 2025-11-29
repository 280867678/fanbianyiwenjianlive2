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

/* renamed from: com.blankj.utilcode.util.ab */
/* loaded from: classes.dex */
public final class IntentUtils {
    private IntentUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m27201a(Intent intent) {
        return Utils.m27424a().getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }

    /* renamed from: a */
    public static Intent m27195a(String str) {
        return m27196a(m27161h(str), false);
    }

    /* renamed from: a */
    public static Intent m27197a(File file) {
        return m27196a(file, false);
    }

    /* renamed from: a */
    public static Intent m27180a(String str, boolean z) {
        return m27196a(m27161h(str), z);
    }

    /* renamed from: a */
    public static Intent m27196a(File file, boolean z) {
        Uri uri;
        if (file == null) {
            return null;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        if (Build.VERSION.SDK_INT < 24) {
            uri = Uri.fromFile(file);
        } else {
            intent.setFlags(1);
            uri = FileProvider.m35956a(Utils.m27424a(), Utils.m27424a().getPackageName() + ".utilcode.provider", file);
        }
        intent.setDataAndType(uri, "application/vnd.android.package-archive");
        return m27200a(intent, z);
    }

    /* renamed from: b */
    public static Intent m27177b(String str) {
        return m27174b(str, false);
    }

    /* renamed from: b */
    public static Intent m27174b(String str, boolean z) {
        Intent intent = new Intent("android.intent.action.DELETE");
        intent.setData(Uri.parse("package:" + str));
        return m27200a(intent, z);
    }

    /* renamed from: c */
    public static Intent m27173c(String str) {
        return m27170c(str, false);
    }

    /* renamed from: c */
    public static Intent m27170c(String str, boolean z) {
        Intent launchIntentForPackage = Utils.m27424a().getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return null;
        }
        return m27200a(launchIntentForPackage, z);
    }

    /* renamed from: d */
    public static Intent m27169d(String str) {
        return m27168d(str, false);
    }

    /* renamed from: d */
    public static Intent m27168d(String str, boolean z) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + str));
        return m27200a(intent, z);
    }

    /* renamed from: e */
    public static Intent m27167e(String str) {
        return m27166e(str, false);
    }

    /* renamed from: e */
    public static Intent m27166e(String str, boolean z) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", str);
        return m27200a(intent, z);
    }

    /* renamed from: a */
    public static Intent m27190a(String str, String str2) {
        return m27187a(str, str2, false);
    }

    /* renamed from: a */
    public static Intent m27187a(String str, String str2, boolean z) {
        if (str2 == null || str2.length() == 0) {
            return null;
        }
        return m27191a(str, new File(str2), z);
    }

    /* renamed from: a */
    public static Intent m27192a(String str, File file) {
        return m27191a(str, file, false);
    }

    /* renamed from: a */
    public static Intent m27191a(String str, File file, boolean z) {
        if (file == null || !file.isFile()) {
            return null;
        }
        return m27193a(str, m27178b(file), z);
    }

    /* renamed from: a */
    public static Intent m27194a(String str, Uri uri) {
        return m27193a(str, uri, false);
    }

    /* renamed from: a */
    public static Intent m27193a(String str, Uri uri, boolean z) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.putExtra("android.intent.extra.STREAM", uri);
        intent.setType("image/*");
        return m27200a(intent, z);
    }

    /* renamed from: a */
    public static Intent m27184a(String str, LinkedList<String> linkedList) {
        return m27183a(str, linkedList, false);
    }

    /* renamed from: a */
    public static Intent m27183a(String str, LinkedList<String> linkedList, boolean z) {
        if (linkedList == null || linkedList.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = linkedList.iterator();
        while (it.hasNext()) {
            arrayList.add(new File(it.next()));
        }
        return m27181a(str, (List<File>) arrayList, z);
    }

    /* renamed from: a */
    public static Intent m27182a(String str, List<File> list) {
        return m27181a(str, list, false);
    }

    /* renamed from: a */
    public static Intent m27181a(String str, List<File> list, boolean z) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (File file : list) {
            if (file.isFile()) {
                arrayList.add(m27178b(file));
            }
        }
        return m27185a(str, (ArrayList<Uri>) arrayList, z);
    }

    /* renamed from: a */
    public static Intent m27186a(String str, ArrayList<Uri> arrayList) {
        return m27185a(str, arrayList, false);
    }

    /* renamed from: a */
    public static Intent m27185a(String str, ArrayList<Uri> arrayList, boolean z) {
        Intent intent = new Intent("android.intent.action.SEND_MULTIPLE");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
        intent.setType("image/*");
        return m27200a(intent, z);
    }

    /* renamed from: b */
    public static Intent m27176b(String str, String str2) {
        return m27188a(str, str2, null, false);
    }

    /* renamed from: b */
    public static Intent m27175b(String str, String str2, boolean z) {
        return m27188a(str, str2, null, z);
    }

    /* renamed from: a */
    public static Intent m27189a(String str, String str2, Bundle bundle) {
        return m27188a(str, str2, bundle, false);
    }

    /* renamed from: a */
    public static Intent m27188a(String str, String str2, Bundle bundle, boolean z) {
        Intent intent = new Intent("android.intent.action.VIEW");
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        intent.setComponent(new ComponentName(str, str2));
        return m27200a(intent, z);
    }

    /* renamed from: a */
    public static Intent m27202a() {
        return m27179a(false);
    }

    /* renamed from: a */
    public static Intent m27179a(boolean z) {
        Intent intent = new Intent("android.intent.action.ACTION_REQUEST_SHUTDOWN");
        intent.putExtra("android.intent.extra.KEY_CONFIRM", false);
        return m27200a(intent, z);
    }

    /* renamed from: f */
    public static Intent m27165f(String str) {
        return m27164f(str, false);
    }

    /* renamed from: f */
    public static Intent m27164f(String str, boolean z) {
        return m27200a(new Intent("android.intent.action.DIAL", Uri.parse("tel:" + str)), z);
    }

    @RequiresPermission("android.permission.CALL_PHONE")
    /* renamed from: g */
    public static Intent m27163g(String str) {
        return m27162g(str, false);
    }

    @RequiresPermission("android.permission.CALL_PHONE")
    /* renamed from: g */
    public static Intent m27162g(String str, boolean z) {
        return m27200a(new Intent("android.intent.action.CALL", Uri.parse("tel:" + str)), z);
    }

    /* renamed from: c */
    public static Intent m27172c(String str, String str2) {
        return m27171c(str, str2, false);
    }

    /* renamed from: c */
    public static Intent m27171c(String str, String str2, boolean z) {
        Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + str));
        intent.putExtra("sms_body", str2);
        return m27200a(intent, z);
    }

    /* renamed from: a */
    public static Intent m27199a(Uri uri) {
        return m27198a(uri, false);
    }

    /* renamed from: a */
    public static Intent m27198a(Uri uri, boolean z) {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", uri);
        intent.addFlags(1);
        return m27200a(intent, z);
    }

    /* renamed from: a */
    private static Intent m27200a(Intent intent, boolean z) {
        return z ? intent.addFlags(268435456) : intent;
    }

    /* renamed from: h */
    private static File m27161h(String str) {
        if (m27160i(str)) {
            return null;
        }
        return new File(str);
    }

    /* renamed from: i */
    private static boolean m27160i(String str) {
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
    private static Uri m27178b(File file) {
        if (file == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 24) {
            return Uri.fromFile(file);
        }
        return FileProvider.m35956a(Utils.m27424a(), Utils.m27424a().getPackageName() + ".utilcode.provider", file);
    }
}

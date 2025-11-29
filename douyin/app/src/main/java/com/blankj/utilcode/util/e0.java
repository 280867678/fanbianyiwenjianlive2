package com.blankj.utilcode.util;

import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import androidx.core.content.FileProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* compiled from: IntentUtils.java */
/* loaded from: classes.dex */
public final class e0 {
    private e0() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static boolean a(Intent intent) {
        return g1.a().getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }

    public static Intent b(Uri uri) {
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

    public static Intent c(String str) {
        return a(i1.d(str));
    }

    public static Intent d(String str) {
        return a(str, false);
    }

    public static Intent e(String str) {
        String h = i1.h(str);
        if (i1.n(h)) {
            return null;
        }
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setClassName(str, h);
        return intent.addFlags(268435456);
    }

    public static Intent f(String str) {
        return c("", str);
    }

    public static Intent g(String str) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", str);
        return a(Intent.createChooser(intent, ""), true);
    }

    public static Intent h(String str) {
        Intent intent = new Intent("android.intent.action.DELETE");
        intent.setData(Uri.parse("package:" + str));
        return intent.addFlags(268435456);
    }

    public static Intent c(Uri uri) {
        return a("", uri);
    }

    public static Intent c(@Nullable String str, String str2) {
        return a(str, i1.d(str2));
    }

    public static Intent a(File file) {
        Uri uri;
        if (!i1.g(file)) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 24) {
            uri = Uri.fromFile(file);
        } else {
            uri = FileProvider.a(g1.a(), g1.a().getPackageName() + ".utilcode.provider", file);
        }
        return b(uri);
    }

    public static Intent b(File file) {
        return a("", file);
    }

    public static Intent b(@NonNull String str) {
        if (str != null) {
            return a(new Intent("android.intent.action.DIAL", Uri.parse("tel:" + Uri.encode(str))), true);
        }
        throw new NullPointerException("Argument 'phoneNumber' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static Intent b(@NonNull String str, String str2) {
        if (str != null) {
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + Uri.encode(str)));
            intent.putExtra("sms_body", str2);
            return a(intent, true);
        }
        throw new NullPointerException("Argument 'phoneNumber' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static Intent a(String str, boolean z) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + str));
        return a(intent, z);
    }

    public static Intent a(@Nullable String str, File file) {
        return a(str, i1.e(file));
    }

    public static Intent a(@Nullable String str, Uri uri) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.putExtra("android.intent.extra.STREAM", uri);
        intent.setType("image/*");
        return a(Intent.createChooser(intent, ""), true);
    }

    public static Intent a(LinkedList<String> linkedList) {
        return a("", linkedList);
    }

    public static Intent a(List<File> list) {
        return a("", list);
    }

    public static Intent a(ArrayList<Uri> arrayList) {
        return a("", arrayList);
    }

    public static Intent a(@Nullable String str, LinkedList<String> linkedList) {
        ArrayList arrayList = new ArrayList();
        if (linkedList != null) {
            Iterator<String> it = linkedList.iterator();
            while (it.hasNext()) {
                File d2 = i1.d(it.next());
                if (d2 != null) {
                    arrayList.add(d2);
                }
            }
        }
        return a(str, (List<File>) arrayList);
    }

    public static Intent a(@Nullable String str, List<File> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (File file : list) {
                Uri e = i1.e(file);
                if (e != null) {
                    arrayList.add(e);
                }
            }
        }
        return a(str, (ArrayList<Uri>) arrayList);
    }

    public static Intent a(@Nullable String str, ArrayList<Uri> arrayList) {
        Intent intent = new Intent("android.intent.action.SEND_MULTIPLE");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
        intent.setType("image/*");
        return a(Intent.createChooser(intent, ""), true);
    }

    public static Intent a(String str, String str2) {
        return a(str, str2, null, false);
    }

    public static Intent a(String str, String str2, boolean z) {
        return a(str, str2, null, z);
    }

    public static Intent a(String str, String str2, Bundle bundle) {
        return a(str, str2, bundle, false);
    }

    public static Intent a(String str, String str2, Bundle bundle, boolean z) {
        Intent intent = new Intent();
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        intent.setComponent(new ComponentName(str, str2));
        return a(intent, z);
    }

    public static Intent a() {
        Intent intent;
        if (Build.VERSION.SDK_INT >= 26) {
            intent = new Intent("com.android.internal.intent.action.REQUEST_SHUTDOWN");
        } else {
            intent = new Intent("android.intent.action.ACTION_REQUEST_SHUTDOWN");
        }
        intent.putExtra("android.intent.extra.KEY_CONFIRM", false);
        return intent.addFlags(268435456);
    }

    @RequiresPermission("android.permission.CALL_PHONE")
    public static Intent a(@NonNull String str) {
        if (str != null) {
            return a(new Intent("android.intent.action.CALL", Uri.parse("tel:" + Uri.encode(str))), true);
        }
        throw new NullPointerException("Argument 'phoneNumber' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static Intent a(Uri uri) {
        return a(uri, false);
    }

    public static Intent a(Uri uri, boolean z) {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", uri);
        intent.addFlags(1);
        return a(intent, z);
    }

    private static Intent a(Intent intent, boolean z) {
        return z ? intent.addFlags(268435456) : intent;
    }
}

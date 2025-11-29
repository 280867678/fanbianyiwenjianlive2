package com.blankj.utilcode.util;

import android.content.Intent;
import android.net.Uri;
import com.arialyy.aria.util.BufferedRandomAccessFile;

/* renamed from: com.blankj.utilcode.util.j */
/* loaded from: classes.dex */
public final class C3458j {
    /* renamed from: a */
    private static Intent m15289a(Intent intent, boolean z) {
        return z ? intent.addFlags(268435456) : intent;
    }

    /* renamed from: b */
    public static Intent m15288b(String str, boolean z) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + str));
        return m15289a(intent, z);
    }

    /* renamed from: c */
    public static boolean m15287c(Intent intent) {
        return C3438a0.m15386a().getPackageManager().queryIntentActivities(intent, BufferedRandomAccessFile.BuffSz_).size() > 0;
    }
}

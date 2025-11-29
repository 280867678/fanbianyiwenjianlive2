package com.blankj.utilcode.util;

import android.content.Intent;
import android.net.Uri;
import com.arialyy.aria.util.BufferedRandomAccessFile;

/* renamed from: com.blankj.utilcode.util.j */
/* loaded from: classes.dex */
public final class C3367j {
    /* renamed from: a */
    private static Intent m15446a(Intent intent, boolean z) {
        return z ? intent.addFlags(268435456) : intent;
    }

    /* renamed from: b */
    public static Intent m15447b(String str, boolean z) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + str));
        return m15446a(intent, z);
    }

    /* renamed from: c */
    public static boolean m15448c(Intent intent) {
        return C3347a0.m15347a().getPackageManager().queryIntentActivities(intent, BufferedRandomAccessFile.BuffSz_).size() > 0;
    }
}

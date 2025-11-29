package com.google.android.gms.common.util;

import android.content.Context;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.wrappers.Wrappers;

@KeepForSdk
/* loaded from: classes.dex */
public class ClientLibraryUtils {
    /* renamed from: a */
    public static boolean m24763a(Context context, String str) {
        "com.google.android.gms".equals(str);
        return (Wrappers.m24714a(context).m24717a(str, 0).flags & 2097152) != 0;
    }
}

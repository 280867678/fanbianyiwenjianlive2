package com.gen.mh.webapp_extensions.utils;

import android.util.Base64;

/* loaded from: classes.dex */
public final class d {
    public static String a(byte[] bArr) {
        return (bArr == null || bArr.length == 0) ? "" : Base64.encodeToString(bArr, 2);
    }
}

package com.gen.p172mh.webapp_extensions.utils;

import android.util.Base64;

/* renamed from: com.gen.mh.webapp_extensions.utils.d */
/* loaded from: classes4.dex */
public final class C5451d {
    /* renamed from: a */
    public static String m52101a(byte[] bArr) {
        return (bArr == null || bArr.length == 0) ? "" : Base64.encodeToString(bArr, 2);
    }
}

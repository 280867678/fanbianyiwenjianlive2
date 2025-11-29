package defpackage;

import android.text.TextUtils;
import android.util.Base64;

/* compiled from: Base64Util.java */
/* renamed from: ql  reason: default package */
/* loaded from: classes2.dex */
public class ql {
    public static String a(String str) {
        return TextUtils.isEmpty(str) ? "" : Base64.encodeToString(str.getBytes(), 2);
    }

    public static byte[] b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return Base64.decode(str, 2);
    }

    public static String a(String str, int i) {
        return TextUtils.isEmpty(str) ? "" : Base64.encodeToString(str.getBytes(), i);
    }

    public static String a(byte[] bArr) {
        return Base64.encodeToString(bArr, 2);
    }
}

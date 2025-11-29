package android.support.p016h.p017a.p018a;

import android.os.Build;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.view.inputmethod.EditorInfo;

/* renamed from: android.support.h.a.a.a */
/* loaded from: classes3.dex */
public final class C0501a {

    /* renamed from: a */
    public static final int f2277a = 16777216;

    /* renamed from: b */
    public static final int f2278b = Integer.MIN_VALUE;

    /* renamed from: c */
    private static final String[] f2279c = new String[0];

    /* renamed from: d */
    private static final String f2280d = "android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES";

    /* renamed from: a */
    public static void m70938a(@AbstractC0208af EditorInfo editorInfo, @AbstractC0209ag String[] strArr) {
        if (Build.VERSION.SDK_INT >= 25) {
            editorInfo.contentMimeTypes = strArr;
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putStringArray(f2280d, strArr);
    }

    @AbstractC0208af
    /* renamed from: a */
    public static String[] m70939a(EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 25) {
            String[] strArr = editorInfo.contentMimeTypes;
            return strArr != null ? strArr : f2279c;
        } else if (editorInfo.extras == null) {
            return f2279c;
        } else {
            String[] stringArray = editorInfo.extras.getStringArray(f2280d);
            return stringArray != null ? stringArray : f2279c;
        }
    }
}

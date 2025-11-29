package a.b.u.a.c;

import a.b.a.g0;
import a.b.a.h0;
import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.EditorInfo;

/* compiled from: EditorInfoCompat.java */
/* loaded from: classes.dex */
public final class a {
    public static final int IME_FLAG_FORCE_ASCII = Integer.MIN_VALUE;
    public static final int IME_FLAG_NO_PERSONALIZED_LEARNING = 16777216;

    /* renamed from: a  reason: collision with root package name */
    private static final String[] f316a = new String[0];

    /* renamed from: b  reason: collision with root package name */
    private static final String f317b = "android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES";

    public static void a(@g0 EditorInfo editorInfo, @h0 String[] strArr) {
        if (Build.VERSION.SDK_INT >= 25) {
            editorInfo.contentMimeTypes = strArr;
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putStringArray(f317b, strArr);
    }

    @g0
    public static String[] a(EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 25) {
            String[] strArr = editorInfo.contentMimeTypes;
            return strArr != null ? strArr : f316a;
        }
        Bundle bundle = editorInfo.extras;
        if (bundle == null) {
            return f316a;
        }
        String[] stringArray = bundle.getStringArray(f317b);
        return stringArray != null ? stringArray : f316a;
    }
}

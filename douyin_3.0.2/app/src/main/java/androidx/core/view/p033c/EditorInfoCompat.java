package androidx.core.view.p033c;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.EditorInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: androidx.core.view.c.a */
/* loaded from: classes.dex */
public final class EditorInfoCompat {

    /* renamed from: a */
    public static final int f4001a = 16777216;

    /* renamed from: b */
    public static final int f4002b = Integer.MIN_VALUE;

    /* renamed from: c */
    private static final String[] f4003c = new String[0];

    /* renamed from: d */
    private static final String f4004d = "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES";

    /* renamed from: e */
    private static final String f4005e = "android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES";

    /* renamed from: a */
    public static void m34742a(@NonNull EditorInfo editorInfo, @Nullable String[] strArr) {
        if (Build.VERSION.SDK_INT >= 25) {
            editorInfo.contentMimeTypes = strArr;
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putStringArray(f4004d, strArr);
        editorInfo.extras.putStringArray(f4005e, strArr);
    }

    @NonNull
    /* renamed from: a */
    public static String[] m34743a(EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 25) {
            String[] strArr = editorInfo.contentMimeTypes;
            return strArr != null ? strArr : f4003c;
        } else if (editorInfo.extras == null) {
            return f4003c;
        } else {
            String[] stringArray = editorInfo.extras.getStringArray(f4004d);
            if (stringArray == null) {
                stringArray = editorInfo.extras.getStringArray(f4005e);
            }
            return stringArray != null ? stringArray : f4003c;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m34741b(EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 25) {
            return 1;
        }
        if (editorInfo.extras == null) {
            return 0;
        }
        boolean containsKey = editorInfo.extras.containsKey(f4004d);
        boolean containsKey2 = editorInfo.extras.containsKey(f4005e);
        if (containsKey && containsKey2) {
            return 4;
        }
        if (containsKey) {
            return 3;
        }
        return containsKey2 ? 2 : 0;
    }
}

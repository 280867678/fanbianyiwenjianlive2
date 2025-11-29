package androidx.core.view.p036c;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.EditorInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: androidx.core.view.c.a */
/* loaded from: classes.dex */
public final class EditorInfoCompat {

    /* renamed from: a */
    public static final int f5428a = 16777216;

    /* renamed from: b */
    public static final int f5429b = Integer.MIN_VALUE;

    /* renamed from: c */
    private static final String[] f5430c = new String[0];

    /* renamed from: d */
    private static final String f5431d = "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES";

    /* renamed from: e */
    private static final String f5432e = "android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES";

    /* renamed from: a */
    public static void m38456a(@NonNull EditorInfo editorInfo, @Nullable String[] strArr) {
        if (Build.VERSION.SDK_INT >= 25) {
            editorInfo.contentMimeTypes = strArr;
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putStringArray(f5431d, strArr);
        editorInfo.extras.putStringArray(f5432e, strArr);
    }

    @NonNull
    /* renamed from: a */
    public static String[] m38457a(EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 25) {
            String[] strArr = editorInfo.contentMimeTypes;
            return strArr != null ? strArr : f5430c;
        } else if (editorInfo.extras == null) {
            return f5430c;
        } else {
            String[] stringArray = editorInfo.extras.getStringArray(f5431d);
            if (stringArray == null) {
                stringArray = editorInfo.extras.getStringArray(f5432e);
            }
            return stringArray != null ? stringArray : f5430c;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m38454b(EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 25) {
            return 1;
        }
        if (editorInfo.extras == null) {
            return 0;
        }
        boolean containsKey = editorInfo.extras.containsKey(f5431d);
        boolean containsKey2 = editorInfo.extras.containsKey(f5432e);
        if (containsKey && containsKey2) {
            return 4;
        }
        if (containsKey) {
            return 3;
        }
        return containsKey2 ? 2 : 0;
    }
}

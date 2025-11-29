package androidx.core.view.q0;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.EditorInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: EditorInfoCompat.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final int f1188a = 16777216;

    /* renamed from: b  reason: collision with root package name */
    public static final int f1189b = Integer.MIN_VALUE;

    /* renamed from: c  reason: collision with root package name */
    private static final String[] f1190c = new String[0];

    /* renamed from: d  reason: collision with root package name */
    private static final String f1191d = "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES";
    private static final String e = "android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES";

    public static void a(@NonNull EditorInfo editorInfo, @Nullable String[] strArr) {
        if (Build.VERSION.SDK_INT >= 25) {
            editorInfo.contentMimeTypes = strArr;
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putStringArray(f1191d, strArr);
        editorInfo.extras.putStringArray(e, strArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 25) {
            return 1;
        }
        Bundle bundle = editorInfo.extras;
        if (bundle == null) {
            return 0;
        }
        boolean containsKey = bundle.containsKey(f1191d);
        boolean containsKey2 = editorInfo.extras.containsKey(e);
        if (containsKey && containsKey2) {
            return 4;
        }
        if (containsKey) {
            return 3;
        }
        return containsKey2 ? 2 : 0;
    }

    @NonNull
    public static String[] a(EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 25) {
            String[] strArr = editorInfo.contentMimeTypes;
            return strArr != null ? strArr : f1190c;
        }
        Bundle bundle = editorInfo.extras;
        if (bundle == null) {
            return f1190c;
        }
        String[] stringArray = bundle.getStringArray(f1191d);
        if (stringArray == null) {
            stringArray = editorInfo.extras.getStringArray(e);
        }
        return stringArray != null ? stringArray : f1190c;
    }
}

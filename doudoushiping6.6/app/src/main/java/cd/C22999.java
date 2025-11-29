package cd;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.EditorInfo;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̙̙̗̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public final class C22999 {
    public static final int IME_FLAG_FORCE_ASCII = Integer.MIN_VALUE;
    public static final int IME_FLAG_NO_PERSONALIZED_LEARNING = 16777216;

    /* renamed from: ̙̙̗̖̙̖  reason: not valid java name and contains not printable characters */
    private static final String[] f69717 = new String[0];

    /* renamed from: ̙̙̗̙̗̖  reason: not valid java name and contains not printable characters */
    private static final String f69718 = "android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES";

    /* renamed from: ̗ */
    public static void m68714(@AbstractC22905 EditorInfo editorInfo, @AbstractC22926 String[] strArr) {
        if (Build.VERSION.SDK_INT >= 25) {
            editorInfo.contentMimeTypes = strArr;
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putStringArray(CryptoBox.decrypt("F955D6CD6E76262A70248D5F5D7B37FF410CC0E063B71D924B4A4A8AF26D6A6D1EAA493A2F9B2BB046577A982BB7CB1624E8D6A53099675E6591D916A5FBE006EF623EB0DCA3A112050B18D5A9777B1B"), strArr);
    }

    @AbstractC22905
    /* renamed from: ̗ */
    public static String[] m68715(EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 25) {
            String[] strArr = editorInfo.contentMimeTypes;
            return strArr != null ? strArr : f69717;
        } else if (editorInfo.extras == null) {
            return f69717;
        } else {
            String[] stringArray = editorInfo.extras.getStringArray(CryptoBox.decrypt("F955D6CD6E76262A70248D5F5D7B37FF410CC0E063B71D924B4A4A8AF26D6A6D1EAA493A2F9B2BB046577A982BB7CB1624E8D6A53099675E6591D916A5FBE006EF623EB0DCA3A112050B18D5A9777B1B"));
            return stringArray != null ? stringArray : f69717;
        }
    }
}

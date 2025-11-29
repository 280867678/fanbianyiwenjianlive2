package com.google.android.exoplayer2.util;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.collection.ArrayMap;
import com.google.android.exoplayer2.source.dash.manifest.UrlTemplate;
import java.util.Collections;
import java.util.Map;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: com.google.android.exoplayer2.util.h8 */
/* loaded from: classes6.dex */
public class C1457h8 {
    public static void OooO00o(Bundle bundle, Map<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            bundle.putString(entry.getKey(), entry.getValue());
        }
    }

    public static String OooO0O0(String str) {
        return str == null ? "" : str;
    }

    @NonNull
    public static Map<String, String> OooO0OO(Uri uri) {
        if (uri == null) {
            return Collections.emptyMap();
        }
        return OooO0Oo(uri.toString());
    }

    @NonNull
    public static Map<String, String> OooO0Oo(String str) {
        if (str == null) {
            return Collections.emptyMap();
        }
        int indexOf = str.indexOf("?");
        if (indexOf != -1) {
            str = str.substring(indexOf + 1);
        }
        int indexOf2 = str.indexOf("#");
        int i = 0;
        if (indexOf2 != -1) {
            str = str.substring(0, indexOf2);
        }
        ArrayMap arrayMap = new ArrayMap();
        do {
            int indexOf3 = str.indexOf(38, i);
            if (indexOf3 == -1) {
                indexOf3 = str.length();
            }
            int indexOf4 = str.indexOf(61, i);
            if (indexOf4 > indexOf3 || indexOf4 == -1) {
                indexOf4 = indexOf3;
            }
            String substring = str.substring(i, indexOf4);
            if (!TextUtils.isEmpty(substring)) {
                arrayMap.put(substring, indexOf4 == indexOf3 ? "" : str.substring(indexOf4 + 1, indexOf3));
            }
            i = indexOf3 + 1;
        } while (i < str.length());
        return Collections.unmodifiableMap(arrayMap);
    }

    public static boolean OooO0o(@Nullable CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    @NonNull
    public static String OooO0o0(Uri uri) {
        if (uri == null) {
            return "@@$$";
        }
        return OooO0O0(uri.getScheme()) + "@@" + OooO0O0(uri.getHost()) + UrlTemplate.ESCAPED_DOLLAR + OooO0O0(uri.getPath());
    }

    public static boolean OooO0oO(String str) {
        return str != null && !str.matches("[\\w/]*");
    }
}

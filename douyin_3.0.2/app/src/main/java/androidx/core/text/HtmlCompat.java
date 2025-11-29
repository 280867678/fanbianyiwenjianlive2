package androidx.core.text;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

@SuppressLint({"InlinedApi"})
/* renamed from: androidx.core.text.b */
/* loaded from: classes.dex */
public final class HtmlCompat {

    /* renamed from: a */
    public static final int f3677a = 0;

    /* renamed from: b */
    public static final int f3678b = 1;

    /* renamed from: c */
    public static final int f3679c = 1;

    /* renamed from: d */
    public static final int f3680d = 2;

    /* renamed from: e */
    public static final int f3681e = 4;

    /* renamed from: f */
    public static final int f3682f = 8;

    /* renamed from: g */
    public static final int f3683g = 16;

    /* renamed from: h */
    public static final int f3684h = 32;

    /* renamed from: i */
    public static final int f3685i = 256;

    /* renamed from: j */
    public static final int f3686j = 0;

    /* renamed from: k */
    public static final int f3687k = 63;

    @NonNull
    /* renamed from: a */
    public static Spanned m35408a(@NonNull String str, int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            return Html.fromHtml(str, i);
        }
        return Html.fromHtml(str);
    }

    @NonNull
    /* renamed from: a */
    public static Spanned m35407a(@NonNull String str, int i, @Nullable Html.ImageGetter imageGetter, @Nullable Html.TagHandler tagHandler) {
        if (Build.VERSION.SDK_INT >= 24) {
            return Html.fromHtml(str, i, imageGetter, tagHandler);
        }
        return Html.fromHtml(str, imageGetter, tagHandler);
    }

    @NonNull
    /* renamed from: a */
    public static String m35409a(@NonNull Spanned spanned, int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            return Html.toHtml(spanned, i);
        }
        return Html.toHtml(spanned);
    }

    private HtmlCompat() {
    }
}

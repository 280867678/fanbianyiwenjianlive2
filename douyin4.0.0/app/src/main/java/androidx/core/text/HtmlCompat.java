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
    public static final int f5057a = 0;

    /* renamed from: b */
    public static final int f5058b = 1;

    /* renamed from: c */
    public static final int f5059c = 1;

    /* renamed from: d */
    public static final int f5060d = 2;

    /* renamed from: e */
    public static final int f5061e = 4;

    /* renamed from: f */
    public static final int f5062f = 8;

    /* renamed from: g */
    public static final int f5063g = 16;

    /* renamed from: h */
    public static final int f5064h = 32;

    /* renamed from: i */
    public static final int f5065i = 256;

    /* renamed from: j */
    public static final int f5066j = 0;

    /* renamed from: k */
    public static final int f5067k = 63;

    @NonNull
    /* renamed from: a */
    public static Spanned m39176a(@NonNull String str, int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            return Html.fromHtml(str, i);
        }
        return Html.fromHtml(str);
    }

    @NonNull
    /* renamed from: a */
    public static Spanned m39175a(@NonNull String str, int i, @Nullable Html.ImageGetter imageGetter, @Nullable Html.TagHandler tagHandler) {
        if (Build.VERSION.SDK_INT >= 24) {
            return Html.fromHtml(str, i, imageGetter, tagHandler);
        }
        return Html.fromHtml(str, imageGetter, tagHandler);
    }

    @NonNull
    /* renamed from: a */
    public static String m39177a(@NonNull Spanned spanned, int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            return Html.toHtml(spanned, i);
        }
        return Html.toHtml(spanned);
    }

    private HtmlCompat() {
    }
}

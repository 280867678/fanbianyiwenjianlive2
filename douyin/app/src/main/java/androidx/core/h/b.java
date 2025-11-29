package androidx.core.h;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: HtmlCompat.java */
@SuppressLint({"InlinedApi"})
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static final int f940a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f941b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f942c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f943d = 2;
    public static final int e = 4;
    public static final int f = 8;
    public static final int g = 16;
    public static final int h = 32;
    public static final int i = 256;
    public static final int j = 0;
    public static final int k = 63;

    private b() {
    }

    @NonNull
    public static Spanned a(@NonNull String str, int i2) {
        if (Build.VERSION.SDK_INT >= 24) {
            return Html.fromHtml(str, i2);
        }
        return Html.fromHtml(str);
    }

    @NonNull
    public static Spanned a(@NonNull String str, int i2, @Nullable Html.ImageGetter imageGetter, @Nullable Html.TagHandler tagHandler) {
        if (Build.VERSION.SDK_INT >= 24) {
            return Html.fromHtml(str, i2, imageGetter, tagHandler);
        }
        return Html.fromHtml(str, imageGetter, tagHandler);
    }

    @NonNull
    public static String a(@NonNull Spanned spanned, int i2) {
        if (Build.VERSION.SDK_INT >= 24) {
            return Html.toHtml(spanned, i2);
        }
        return Html.toHtml(spanned);
    }
}

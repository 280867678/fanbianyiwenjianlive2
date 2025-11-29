package com.google.android.exoplayer2.text.ttml;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableSet;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class TextEmphasis {

    /* renamed from: a */
    public static final Pattern f18282a = Pattern.compile("\\s+");

    /* renamed from: b */
    public static final ImmutableSet<String> f18283b = ImmutableSet.m18366a("auto", "none");

    /* renamed from: c */
    public static final ImmutableSet<String> f18284c = ImmutableSet.m18365a("dot", "sesame", "circle");

    /* renamed from: d */
    public static final ImmutableSet<String> f18285d = ImmutableSet.m18366a("filled", "open");

    /* renamed from: e */
    public static final ImmutableSet<String> f18286e = ImmutableSet.m18365a("after", "before", "outside");

    /* renamed from: f */
    public final int f18287f;

    /* renamed from: g */
    public final int f18288g;

    /* renamed from: h */
    public final int f18289h;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Position {
    }

    public TextEmphasis(int i, int i2, int i3) {
        this.f18287f = i;
        this.f18288g = i2;
        this.f18289h = i3;
    }

    @Nullable
    /* renamed from: a */
    public static TextEmphasis m26782a(@Nullable String str) {
        if (str == null) {
            return null;
        }
        String a = Ascii.m19140a(str.trim());
        if (a.isEmpty()) {
            return null;
        }
        return m26783a(ImmutableSet.m18362a(TextUtils.split(a, f18282a)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0081, code lost:
        if (r9.equals("auto") != false) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0115  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.text.ttml.TextEmphasis m26783a(com.google.common.collect.ImmutableSet<java.lang.String> r9) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.ttml.TextEmphasis.m26783a(com.google.common.collect.ImmutableSet):com.google.android.exoplayer2.text.ttml.TextEmphasis");
    }
}

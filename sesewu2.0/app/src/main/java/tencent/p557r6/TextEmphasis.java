package tencent.p557r6;

import java.util.regex.Pattern;
import tencent.p092c9.ImmutableSet;

/* renamed from: tencent.r6.b */
/* loaded from: classes.dex */
public final class TextEmphasis {

    /* renamed from: d */
    public static final Pattern f18560d = Pattern.compile("\\s+");

    /* renamed from: e */
    public static final ImmutableSet<String> f18561e = ImmutableSet.m9394p(2, "auto", "none");

    /* renamed from: f */
    public static final ImmutableSet<String> f18562f = ImmutableSet.m9391v("dot", "sesame", "circle");

    /* renamed from: g */
    public static final ImmutableSet<String> f18563g = ImmutableSet.m9394p(2, "filled", "open");

    /* renamed from: h */
    public static final ImmutableSet<String> f18564h = ImmutableSet.m9391v("after", "before", "outside");

    /* renamed from: a */
    public final int f18565a;

    /* renamed from: b */
    public final int f18566b;

    /* renamed from: c */
    public final int f18567c;

    static {
        int i = ImmutableSet.f6764c;
    }

    public TextEmphasis(int i, int i2, int i3) {
        this.f18565a = i;
        this.f18566b = i2;
        this.f18567c = i3;
    }
}

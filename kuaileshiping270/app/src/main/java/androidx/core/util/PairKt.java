package androidx.core.util;

import android.annotation.SuppressLint;
import android.util.Pair;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class PairKt {
    @SuppressLint({"UnknownNullness"})
    public static final <F, S> F component1(Pair<F, S> pair) {
        C1907tw.OooO0o0(pair, "<this>");
        return pair.first;
    }

    @SuppressLint({"UnknownNullness"})
    public static final <F, S> S component2(Pair<F, S> pair) {
        C1907tw.OooO0o0(pair, "<this>");
        return pair.second;
    }

    public static final <F, S> Pair<F, S> toAndroidPair(C1795qs<? extends F, ? extends S> qsVar) {
        C1907tw.OooO0o0(qsVar, "<this>");
        return new Pair<>(qsVar.OooO0OO(), qsVar.OooO0Oo());
    }

    public static final <F, S> Pair<F, S> toAndroidXPair(C1795qs<? extends F, ? extends S> qsVar) {
        C1907tw.OooO0o0(qsVar, "<this>");
        return new Pair<>(qsVar.OooO0OO(), qsVar.OooO0Oo());
    }

    public static final <F, S> C1795qs<F, S> toKotlinPair(Pair<F, S> pair) {
        C1907tw.OooO0o0(pair, "<this>");
        return new C1795qs<>(pair.first, pair.second);
    }

    @SuppressLint({"UnknownNullness"})
    public static final <F, S> F component1(Pair<F, S> pair) {
        C1907tw.OooO0o0(pair, "<this>");
        return (F) pair.first;
    }

    @SuppressLint({"UnknownNullness"})
    public static final <F, S> S component2(Pair<F, S> pair) {
        C1907tw.OooO0o0(pair, "<this>");
        return (S) pair.second;
    }

    public static final <F, S> C1795qs<F, S> toKotlinPair(Pair<F, S> pair) {
        C1907tw.OooO0o0(pair, "<this>");
        return new C1795qs<>(pair.first, pair.second);
    }
}

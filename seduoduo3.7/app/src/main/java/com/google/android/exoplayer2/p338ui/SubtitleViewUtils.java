package com.google.android.exoplayer2.p338ui;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.span.LanguageFeatureSpan;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.base.Predicate;
import p013c.p017b.p018a.p019a.p053n.C0990t;
import p013c.p017b.p018a.p019a.p053n.C0991u;

/* renamed from: com.google.android.exoplayer2.ui.SubtitleViewUtils */
/* loaded from: classes.dex */
public final class SubtitleViewUtils {
    /* renamed from: a */
    public static float m26060a(int i, float f, int i2, int i3) {
        float f2;
        if (f == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        if (i == 0) {
            f2 = i3;
        } else if (i == 1) {
            f2 = i2;
        } else if (i != 2) {
            return -3.4028235E38f;
        } else {
            return f;
        }
        return f * f2;
    }

    /* renamed from: a */
    public static void m26058a(Cue.Builder builder) {
        builder.m26969b();
        if (builder.m26958e() instanceof Spanned) {
            if (!(builder.m26958e() instanceof Spannable)) {
                builder.m26970a(SpannableString.valueOf(builder.m26958e()));
            }
            CharSequence e = builder.m26958e();
            Assertions.m25717a(e);
            m26059a((Spannable) e, C0990t.f6915a);
        }
        m26056b(builder);
    }

    /* renamed from: b */
    public static void m26056b(Cue.Builder builder) {
        builder.m26967b(-3.4028235E38f, Integer.MIN_VALUE);
        if (builder.m26958e() instanceof Spanned) {
            if (!(builder.m26958e() instanceof Spannable)) {
                builder.m26970a(SpannableString.valueOf(builder.m26958e()));
            }
            CharSequence e = builder.m26958e();
            Assertions.m25717a(e);
            m26059a((Spannable) e, C0991u.f6916a);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ boolean m26055b(Object obj) {
        return (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan);
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m26057a(Object obj) {
        return !(obj instanceof LanguageFeatureSpan);
    }

    /* renamed from: a */
    public static void m26059a(Spannable spannable, Predicate<Object> predicate) {
        Object[] spans;
        for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
            if (predicate.apply(obj)) {
                spannable.removeSpan(obj);
            }
        }
    }
}

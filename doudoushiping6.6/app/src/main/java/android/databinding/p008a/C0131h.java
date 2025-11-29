package android.databinding.p008a;

import android.databinding.AbstractC0170d;
import android.databinding.AbstractC0173g;
import android.databinding.AbstractC0174h;
import android.support.annotation.RestrictTo;
import android.support.p022v7.widget.CardView;

@AbstractC0174h(m72308a = {@AbstractC0173g(m72311a = CardView.class, m72310b = "cardCornerRadius", m72309c = "setRadius"), @AbstractC0173g(m72311a = CardView.class, m72310b = "cardMaxElevation", m72309c = "setMaxCardElevation"), @AbstractC0173g(m72311a = CardView.class, m72310b = "cardPreventCornerOverlap", m72309c = "setPreventCornerOverlap"), @AbstractC0173g(m72311a = CardView.class, m72310b = "cardUseCompatPadding", m72309c = "setUseCompatPadding")})
@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
/* renamed from: android.databinding.a.h */
/* loaded from: classes3.dex */
public class C0131h {
    @AbstractC0170d(m72314a = {"contentPadding"})
    /* renamed from: a */
    public static void m72350a(CardView cardView, int i) {
        cardView.setContentPadding(i, i, i, i);
    }

    @AbstractC0170d(m72314a = {"contentPaddingLeft"})
    /* renamed from: b */
    public static void m72349b(CardView cardView, int i) {
        cardView.setContentPadding(i, cardView.getContentPaddingTop(), cardView.getContentPaddingRight(), cardView.getContentPaddingBottom());
    }

    @AbstractC0170d(m72314a = {"contentPaddingTop"})
    /* renamed from: c */
    public static void m72348c(CardView cardView, int i) {
        cardView.setContentPadding(cardView.getContentPaddingLeft(), i, cardView.getContentPaddingRight(), cardView.getContentPaddingBottom());
    }

    @AbstractC0170d(m72314a = {"contentPaddingRight"})
    /* renamed from: d */
    public static void m72347d(CardView cardView, int i) {
        cardView.setContentPadding(cardView.getContentPaddingLeft(), cardView.getContentPaddingTop(), i, cardView.getContentPaddingBottom());
    }

    @AbstractC0170d(m72314a = {"contentPaddingBottom"})
    /* renamed from: e */
    public static void m72346e(CardView cardView, int i) {
        cardView.setContentPadding(cardView.getContentPaddingLeft(), cardView.getContentPaddingTop(), cardView.getContentPaddingRight(), i);
    }
}

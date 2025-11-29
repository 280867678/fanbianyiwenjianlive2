package tencent.p612t;

import androidx.cardview.widget.CardView;

/* renamed from: tencent.t.a */
/* loaded from: classes.dex */
public class CardViewApi21Impl implements CardViewImpl {
    /* renamed from: a */
    public final RoundRectDrawable m3432a(CardViewDelegate bVar) {
        return (RoundRectDrawable) ((CardView.C0087a) bVar).f511a;
    }

    /* renamed from: b */
    public void m3431b(CardViewDelegate bVar, float f) {
        RoundRectDrawable a = m3432a(bVar);
        CardView.C0087a aVar = (CardView.C0087a) bVar;
        boolean useCompatPadding = CardView.this.getUseCompatPadding();
        boolean a2 = aVar.m12433a();
        if (!(f == a.f20419e && a.f20420f == useCompatPadding && a.f20421g == a2)) {
            a.f20419e = f;
            a.f20420f = useCompatPadding;
            a.f20421g = a2;
            a.m3427c(null);
            a.invalidateSelf();
        }
        m3430c(bVar);
    }

    /* renamed from: c */
    public void m3430c(CardViewDelegate bVar) {
        CardView.C0087a aVar = (CardView.C0087a) bVar;
        if (!CardView.this.getUseCompatPadding()) {
            aVar.m12432b(0, 0, 0, 0);
            return;
        }
        float f = m3432a(bVar).f20419e;
        float f2 = m3432a(bVar).f20415a;
        int ceil = (int) Math.ceil(RoundRectDrawableWithShadow.m3426a(f, f2, aVar.m12433a()));
        int ceil2 = (int) Math.ceil(RoundRectDrawableWithShadow.m3425b(f, f2, aVar.m12433a()));
        aVar.m12432b(ceil, ceil2, ceil, ceil2);
    }
}

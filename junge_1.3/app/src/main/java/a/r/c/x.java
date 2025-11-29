package a.r.c;

import a.r.c.k;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public abstract class x extends RecyclerView.i {

    /* renamed from: g  reason: collision with root package name */
    public boolean f1360g = true;

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public boolean a(RecyclerView.z zVar, RecyclerView.z zVar2, RecyclerView.i.c cVar, RecyclerView.i.c cVar2) {
        int i;
        int i2;
        int i3 = cVar.f1842a;
        int i4 = cVar.f1843b;
        if (zVar2.t()) {
            i2 = cVar.f1842a;
            i = cVar.f1843b;
        } else {
            i2 = cVar2.f1842a;
            i = cVar2.f1843b;
        }
        k kVar = (k) this;
        if (zVar == zVar2) {
            return kVar.i(zVar, i3, i4, i2, i);
        }
        float translationX = zVar.f1904a.getTranslationX();
        float translationY = zVar.f1904a.getTranslationY();
        float alpha = zVar.f1904a.getAlpha();
        kVar.n(zVar);
        zVar.f1904a.setTranslationX(translationX);
        zVar.f1904a.setTranslationY(translationY);
        zVar.f1904a.setAlpha(alpha);
        kVar.n(zVar2);
        zVar2.f1904a.setTranslationX(-((int) ((i2 - i3) - translationX)));
        zVar2.f1904a.setTranslationY(-((int) ((i - i4) - translationY)));
        zVar2.f1904a.setAlpha(0.0f);
        kVar.k.add(new k.a(zVar, zVar2, i3, i4, i2, i));
        return true;
    }

    public abstract boolean i(RecyclerView.z zVar, int i, int i2, int i3, int i4);
}

package a.b.i.i;

import com.yalantis.ucrop.view.CropImageView;

/* compiled from: CutCornerTreatment.java */
@android.support.design.internal.b("The shapes API is currently experimental and subject to change")
/* loaded from: classes.dex */
public class b extends a {

    /* renamed from: a  reason: collision with root package name */
    private final float f154a;

    public b(float f2) {
        this.f154a = f2;
    }

    @Override // a.b.i.i.a
    public void a(float f2, float f3, g gVar) {
        gVar.b(CropImageView.DEFAULT_ASPECT_RATIO, this.f154a * f3);
        double d2 = f2;
        double sin = Math.sin(d2);
        double d3 = this.f154a;
        Double.isNaN(d3);
        double d4 = f3;
        Double.isNaN(d4);
        double cos = Math.cos(d2);
        double d5 = this.f154a;
        Double.isNaN(d5);
        Double.isNaN(d4);
        gVar.a((float) (sin * d3 * d4), (float) (cos * d5 * d4));
    }
}

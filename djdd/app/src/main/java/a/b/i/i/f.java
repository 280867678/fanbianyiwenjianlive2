package a.b.i.i;

import android.support.design.internal.b;
import com.yalantis.ucrop.view.CropImageView;

/* compiled from: RoundedCornerTreatment.java */
@b("The shapes API is currently experimental and subject to change")
/* loaded from: classes.dex */
public class f extends a {

    /* renamed from: a  reason: collision with root package name */
    private final float f173a;

    public f(float f2) {
        this.f173a = f2;
    }

    @Override // a.b.i.i.a
    public void a(float f2, float f3, g gVar) {
        gVar.b(CropImageView.DEFAULT_ASPECT_RATIO, this.f173a * f3);
        float f4 = this.f173a;
        gVar.a(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, f4 * 2.0f * f3, f4 * 2.0f * f3, f2 + 180.0f, 90.0f);
    }
}

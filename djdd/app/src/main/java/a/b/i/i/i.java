package a.b.i.i;

import android.support.design.internal.b;
import com.yalantis.ucrop.view.CropImageView;

/* compiled from: TriangleEdgeTreatment.java */
@b("The shapes API is currently experimental and subject to change")
/* loaded from: classes.dex */
public class i extends c {

    /* renamed from: a  reason: collision with root package name */
    private final float f203a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f204b;

    public i(float f2, boolean z) {
        this.f203a = f2;
        this.f204b = z;
    }

    @Override // a.b.i.i.c
    public void a(float f2, float f3, g gVar) {
        float f4 = f2 / 2.0f;
        gVar.a(f4 - (this.f203a * f3), CropImageView.DEFAULT_ASPECT_RATIO);
        gVar.a(f4, (this.f204b ? this.f203a : -this.f203a) * f3);
        gVar.a(f4 + (this.f203a * f3), CropImageView.DEFAULT_ASPECT_RATIO);
        gVar.a(f2, CropImageView.DEFAULT_ASPECT_RATIO);
    }
}

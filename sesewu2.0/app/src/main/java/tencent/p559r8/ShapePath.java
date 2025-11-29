package tencent.p559r8;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.List;
import tencent.p528q8.ShadowRenderer;
import tencent.p559r8.C5082o;

/* renamed from: tencent.r8.n */
/* loaded from: classes.dex */
public class ShapePath extends C5082o.AbstractC5088f {

    /* renamed from: b */
    public final /* synthetic */ List f19700b;

    /* renamed from: c */
    public final /* synthetic */ Matrix f19701c;

    public ShapePath(C5082o oVar, List list, Matrix matrix) {
        this.f19700b = list;
        this.f19701c = matrix;
    }

    @Override // tencent.p559r8.C5082o.AbstractC5088f
    /* renamed from: a */
    public void mo3826a(Matrix matrix, ShadowRenderer aVar, int i, Canvas canvas) {
        for (C5082o.AbstractC5088f fVar : this.f19700b) {
            fVar.mo3826a(this.f19701c, aVar, i, canvas);
        }
    }
}

package tencent.p516pr;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import tencent.p516pr.C4382a;
import tencent.p583s1.outline;

/* compiled from: MaterialProgressDrawable.java */
/* renamed from: tencent.pr.b */
/* loaded from: classes.dex */
public class C4388b extends Animation {

    /* renamed from: a */
    public final /* synthetic */ C4382a.C4386d f17370a;

    public C4388b(C4382a aVar, C4382a.C4386d dVar) {
        this.f17370a = dVar;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f, Transformation transformation) {
        float floor = (float) (Math.floor(this.f17370a.f17361o / 0.8f) + 1.0d);
        C4382a.C4386d dVar = this.f17370a;
        float f2 = dVar.f17359m;
        dVar.f17352f = outline.m3639a(dVar.f17360n, f2, f, f2);
        dVar.m4894a();
        C4382a.C4386d dVar2 = this.f17370a;
        float f3 = dVar2.f17361o;
        dVar2.f17354h = outline.m3639a(floor, f3, f, f3);
        dVar2.m4894a();
        C4382a.C4386d dVar3 = this.f17370a;
        float f4 = 1.0f - f;
        if (f4 != dVar3.f17364r) {
            dVar3.f17364r = f4;
            dVar3.m4894a();
        }
    }
}

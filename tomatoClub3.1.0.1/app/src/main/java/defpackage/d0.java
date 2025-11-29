package defpackage;

import com.airbnb.lottie.model.content.c;
import java.util.List;

/* compiled from: GradientColorKeyframeAnimation.java */
/* renamed from: d0  reason: default package */
/* loaded from: classes.dex */
public class d0 extends f0<c> {
    private final c g;

    public d0(List<e3<c>> list) {
        super(list);
        int i = 0;
        c cVar = list.get(0).b;
        i = cVar != null ? cVar.c() : i;
        this.g = new c(new float[i], new int[i]);
    }

    @Override // defpackage.a0
    c a(e3<c> e3Var, float f) {
        this.g.a(e3Var.b, e3Var.c, f);
        return this.g;
    }
}

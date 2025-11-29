package com.airbnb.lottie.p048a.p049a;

import android.graphics.Path;
import android.support.annotation.AbstractC0209ag;
import com.airbnb.lottie.C2537g;
import com.airbnb.lottie.model.content.C2588k;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.AbstractC2594a;
import com.airbnb.lottie.p048a.p050b.AbstractC2452a;
import com.airbnb.lottie.p053d.C2520f;
import java.util.List;

/* renamed from: com.airbnb.lottie.a.a.q */
/* loaded from: classes2.dex */
public class C2448q implements AbstractC2443m, AbstractC2452a.AbstractC2453a {

    /* renamed from: a */
    private final Path f4705a = new Path();

    /* renamed from: b */
    private final String f4706b;

    /* renamed from: c */
    private final C2537g f4707c;

    /* renamed from: d */
    private final AbstractC2452a<?, Path> f4708d;

    /* renamed from: e */
    private boolean f4709e;
    @AbstractC0209ag

    /* renamed from: f */
    private C2450s f4710f;

    public C2448q(C2537g gVar, AbstractC2594a aVar, C2588k kVar) {
        this.f4706b = kVar.m67279a();
        this.f4707c = gVar;
        this.f4708d = kVar.m67277b().mo67358a();
        aVar.m67233a(this.f4708d);
        this.f4708d.m67697a(this);
    }

    @Override // com.airbnb.lottie.p048a.p050b.AbstractC2452a.AbstractC2453a
    /* renamed from: a */
    public void mo67215a() {
        m67705c();
    }

    /* renamed from: c */
    private void m67705c() {
        this.f4709e = false;
        this.f4707c.invalidateSelf();
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2431b
    /* renamed from: a */
    public void mo67228a(List<AbstractC2431b> list, List<AbstractC2431b> list2) {
        for (int i = 0; i < list.size(); i++) {
            AbstractC2431b bVar = list.get(i);
            if (bVar instanceof C2450s) {
                C2450s sVar = (C2450s) bVar;
                if (sVar.m67702c() == ShapeTrimPath.Type.Simultaneously) {
                    this.f4710f = sVar;
                    this.f4710f.m67703a(this);
                }
            }
        }
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2443m
    /* renamed from: e */
    public Path mo67704e() {
        if (this.f4709e) {
            return this.f4705a;
        }
        this.f4705a.reset();
        this.f4705a.set(this.f4708d.mo67662e());
        this.f4705a.setFillType(Path.FillType.EVEN_ODD);
        C2520f.m67528a(this.f4705a, this.f4710f);
        this.f4709e = true;
        return this.f4705a;
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2431b
    /* renamed from: b */
    public String mo67226b() {
        return this.f4706b;
    }
}

package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import com.airbnb.lottie.C2537g;
import com.airbnb.lottie.model.layer.AbstractC2594a;
import com.airbnb.lottie.model.p055a.AbstractC2572m;
import com.airbnb.lottie.model.p055a.C2561b;
import com.airbnb.lottie.model.p055a.C2565f;
import com.airbnb.lottie.p048a.p049a.AbstractC2431b;
import com.airbnb.lottie.p048a.p049a.C2446o;

/* renamed from: com.airbnb.lottie.model.content.f */
/* loaded from: classes2.dex */
public class C2583f implements AbstractC2579b {

    /* renamed from: a */
    private final String f5020a;

    /* renamed from: b */
    private final AbstractC2572m<PointF, PointF> f5021b;

    /* renamed from: c */
    private final C2565f f5022c;

    /* renamed from: d */
    private final C2561b f5023d;

    public C2583f(String str, AbstractC2572m<PointF, PointF> mVar, C2565f fVar, C2561b bVar) {
        this.f5020a = str;
        this.f5021b = mVar;
        this.f5022c = fVar;
        this.f5023d = bVar;
    }

    /* renamed from: a */
    public String m67298a() {
        return this.f5020a;
    }

    /* renamed from: b */
    public C2561b m67297b() {
        return this.f5023d;
    }

    /* renamed from: c */
    public C2565f m67296c() {
        return this.f5022c;
    }

    /* renamed from: d */
    public AbstractC2572m<PointF, PointF> m67295d() {
        return this.f5021b;
    }

    @Override // com.airbnb.lottie.model.content.AbstractC2579b
    /* renamed from: a */
    public AbstractC2431b mo67278a(C2537g gVar, AbstractC2594a aVar) {
        return new C2446o(gVar, aVar, this);
    }

    public String toString() {
        return "RectangleShape{position=" + this.f5021b + ", size=" + this.f5022c + '}';
    }
}

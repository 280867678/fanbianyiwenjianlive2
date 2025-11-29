package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import com.airbnb.lottie.C2537g;
import com.airbnb.lottie.model.layer.AbstractC2594a;
import com.airbnb.lottie.model.p055a.AbstractC2572m;
import com.airbnb.lottie.model.p055a.C2565f;
import com.airbnb.lottie.p048a.p049a.AbstractC2431b;
import com.airbnb.lottie.p048a.p049a.C2434e;

/* renamed from: com.airbnb.lottie.model.content.a */
/* loaded from: classes2.dex */
public class C2578a implements AbstractC2579b {

    /* renamed from: a */
    private final String f4994a;

    /* renamed from: b */
    private final AbstractC2572m<PointF, PointF> f4995b;

    /* renamed from: c */
    private final C2565f f4996c;

    /* renamed from: d */
    private final boolean f4997d;

    public C2578a(String str, AbstractC2572m<PointF, PointF> mVar, C2565f fVar, boolean z) {
        this.f4994a = str;
        this.f4995b = mVar;
        this.f4996c = fVar;
        this.f4997d = z;
    }

    @Override // com.airbnb.lottie.model.content.AbstractC2579b
    /* renamed from: a */
    public AbstractC2431b mo67278a(C2537g gVar, AbstractC2594a aVar) {
        return new C2434e(gVar, aVar, this);
    }

    /* renamed from: a */
    public String m67326a() {
        return this.f4994a;
    }

    /* renamed from: b */
    public AbstractC2572m<PointF, PointF> m67325b() {
        return this.f4995b;
    }

    /* renamed from: c */
    public C2565f m67324c() {
        return this.f4996c;
    }

    /* renamed from: d */
    public boolean m67323d() {
        return this.f4997d;
    }
}

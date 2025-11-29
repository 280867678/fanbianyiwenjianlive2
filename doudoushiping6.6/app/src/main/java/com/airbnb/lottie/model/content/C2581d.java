package com.airbnb.lottie.model.content;

import android.graphics.Path;
import android.support.annotation.AbstractC0209ag;
import com.airbnb.lottie.C2537g;
import com.airbnb.lottie.model.layer.AbstractC2594a;
import com.airbnb.lottie.model.p055a.C2561b;
import com.airbnb.lottie.model.p055a.C2562c;
import com.airbnb.lottie.model.p055a.C2563d;
import com.airbnb.lottie.model.p055a.C2565f;
import com.airbnb.lottie.p048a.p049a.AbstractC2431b;
import com.airbnb.lottie.p048a.p049a.C2436g;

/* renamed from: com.airbnb.lottie.model.content.d */
/* loaded from: classes2.dex */
public class C2581d implements AbstractC2579b {

    /* renamed from: a */
    private final GradientType f5000a;

    /* renamed from: b */
    private final Path.FillType f5001b;

    /* renamed from: c */
    private final C2562c f5002c;

    /* renamed from: d */
    private final C2563d f5003d;

    /* renamed from: e */
    private final C2565f f5004e;

    /* renamed from: f */
    private final C2565f f5005f;

    /* renamed from: g */
    private final String f5006g;
    @AbstractC0209ag

    /* renamed from: h */
    private final C2561b f5007h;
    @AbstractC0209ag

    /* renamed from: i */
    private final C2561b f5008i;

    public C2581d(String str, GradientType gradientType, Path.FillType fillType, C2562c cVar, C2563d dVar, C2565f fVar, C2565f fVar2, C2561b bVar, C2561b bVar2) {
        this.f5000a = gradientType;
        this.f5001b = fillType;
        this.f5002c = cVar;
        this.f5003d = dVar;
        this.f5004e = fVar;
        this.f5005f = fVar2;
        this.f5006g = str;
        this.f5007h = bVar;
        this.f5008i = bVar2;
    }

    /* renamed from: a */
    public String m67318a() {
        return this.f5006g;
    }

    /* renamed from: b */
    public GradientType m67317b() {
        return this.f5000a;
    }

    /* renamed from: c */
    public Path.FillType m67316c() {
        return this.f5001b;
    }

    /* renamed from: d */
    public C2562c m67315d() {
        return this.f5002c;
    }

    /* renamed from: e */
    public C2563d m67314e() {
        return this.f5003d;
    }

    /* renamed from: f */
    public C2565f m67313f() {
        return this.f5004e;
    }

    /* renamed from: g */
    public C2565f m67312g() {
        return this.f5005f;
    }

    @AbstractC0209ag
    /* renamed from: h */
    C2561b m67311h() {
        return this.f5007h;
    }

    @AbstractC0209ag
    /* renamed from: i */
    C2561b m67310i() {
        return this.f5008i;
    }

    @Override // com.airbnb.lottie.model.content.AbstractC2579b
    /* renamed from: a */
    public AbstractC2431b mo67278a(C2537g gVar, AbstractC2594a aVar) {
        return new C2436g(gVar, aVar, this);
    }
}

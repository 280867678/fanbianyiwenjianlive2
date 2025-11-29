package com.airbnb.lottie.model.content;

import android.graphics.Path;
import android.support.annotation.AbstractC0209ag;
import com.airbnb.lottie.C2537g;
import com.airbnb.lottie.model.layer.AbstractC2594a;
import com.airbnb.lottie.model.p055a.C2560a;
import com.airbnb.lottie.model.p055a.C2563d;
import com.airbnb.lottie.p048a.p049a.AbstractC2431b;
import com.airbnb.lottie.p048a.p049a.C2435f;

/* renamed from: com.airbnb.lottie.model.content.i */
/* loaded from: classes2.dex */
public class C2586i implements AbstractC2579b {

    /* renamed from: a */
    private final boolean f5031a;

    /* renamed from: b */
    private final Path.FillType f5032b;

    /* renamed from: c */
    private final String f5033c;
    @AbstractC0209ag

    /* renamed from: d */
    private final C2560a f5034d;
    @AbstractC0209ag

    /* renamed from: e */
    private final C2563d f5035e;

    public C2586i(String str, boolean z, Path.FillType fillType, @AbstractC0209ag C2560a aVar, @AbstractC0209ag C2563d dVar) {
        this.f5033c = str;
        this.f5031a = z;
        this.f5032b = fillType;
        this.f5034d = aVar;
        this.f5035e = dVar;
    }

    /* renamed from: a */
    public String m67285a() {
        return this.f5033c;
    }

    @AbstractC0209ag
    /* renamed from: b */
    public C2560a m67284b() {
        return this.f5034d;
    }

    @AbstractC0209ag
    /* renamed from: c */
    public C2563d m67283c() {
        return this.f5035e;
    }

    /* renamed from: d */
    public Path.FillType m67282d() {
        return this.f5032b;
    }

    @Override // com.airbnb.lottie.model.content.AbstractC2579b
    /* renamed from: a */
    public AbstractC2431b mo67278a(C2537g gVar, AbstractC2594a aVar) {
        return new C2435f(gVar, aVar, this);
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.f5031a + '}';
    }
}

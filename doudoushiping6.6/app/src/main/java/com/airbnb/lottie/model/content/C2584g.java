package com.airbnb.lottie.model.content;

import android.support.annotation.AbstractC0209ag;
import com.airbnb.lottie.C2537g;
import com.airbnb.lottie.model.layer.AbstractC2594a;
import com.airbnb.lottie.model.p055a.C2561b;
import com.airbnb.lottie.model.p055a.C2571l;
import com.airbnb.lottie.p048a.p049a.AbstractC2431b;
import com.airbnb.lottie.p048a.p049a.C2447p;

/* renamed from: com.airbnb.lottie.model.content.g */
/* loaded from: classes2.dex */
public class C2584g implements AbstractC2579b {

    /* renamed from: a */
    private final String f5024a;

    /* renamed from: b */
    private final C2561b f5025b;

    /* renamed from: c */
    private final C2561b f5026c;

    /* renamed from: d */
    private final C2571l f5027d;

    public C2584g(String str, C2561b bVar, C2561b bVar2, C2571l lVar) {
        this.f5024a = str;
        this.f5025b = bVar;
        this.f5026c = bVar2;
        this.f5027d = lVar;
    }

    /* renamed from: a */
    public String m67294a() {
        return this.f5024a;
    }

    /* renamed from: b */
    public C2561b m67293b() {
        return this.f5025b;
    }

    /* renamed from: c */
    public C2561b m67292c() {
        return this.f5026c;
    }

    /* renamed from: d */
    public C2571l m67291d() {
        return this.f5027d;
    }

    @Override // com.airbnb.lottie.model.content.AbstractC2579b
    @AbstractC0209ag
    /* renamed from: a */
    public AbstractC2431b mo67278a(C2537g gVar, AbstractC2594a aVar) {
        return new C2447p(gVar, aVar, this);
    }
}

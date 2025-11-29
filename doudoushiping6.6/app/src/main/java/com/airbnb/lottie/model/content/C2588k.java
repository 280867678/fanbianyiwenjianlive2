package com.airbnb.lottie.model.content;

import com.airbnb.lottie.C2537g;
import com.airbnb.lottie.model.layer.AbstractC2594a;
import com.airbnb.lottie.model.p055a.C2567h;
import com.airbnb.lottie.p048a.p049a.AbstractC2431b;
import com.airbnb.lottie.p048a.p049a.C2448q;

/* renamed from: com.airbnb.lottie.model.content.k */
/* loaded from: classes2.dex */
public class C2588k implements AbstractC2579b {

    /* renamed from: a */
    private final String f5038a;

    /* renamed from: b */
    private final int f5039b;

    /* renamed from: c */
    private final C2567h f5040c;

    public C2588k(String str, int i, C2567h hVar) {
        this.f5038a = str;
        this.f5039b = i;
        this.f5040c = hVar;
    }

    /* renamed from: a */
    public String m67279a() {
        return this.f5038a;
    }

    /* renamed from: b */
    public C2567h m67277b() {
        return this.f5040c;
    }

    @Override // com.airbnb.lottie.model.content.AbstractC2579b
    /* renamed from: a */
    public AbstractC2431b mo67278a(C2537g gVar, AbstractC2594a aVar) {
        return new C2448q(gVar, aVar, this);
    }

    public String toString() {
        return "ShapePath{name=" + this.f5038a + ", index=" + this.f5039b + '}';
    }
}

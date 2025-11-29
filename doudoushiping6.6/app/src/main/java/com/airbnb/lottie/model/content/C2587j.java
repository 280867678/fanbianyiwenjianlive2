package com.airbnb.lottie.model.content;

import com.airbnb.lottie.C2537g;
import com.airbnb.lottie.model.layer.AbstractC2594a;
import com.airbnb.lottie.p048a.p049a.AbstractC2431b;
import com.airbnb.lottie.p048a.p049a.C2432c;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.airbnb.lottie.model.content.j */
/* loaded from: classes2.dex */
public class C2587j implements AbstractC2579b {

    /* renamed from: a */
    private final String f5036a;

    /* renamed from: b */
    private final List<AbstractC2579b> f5037b;

    public C2587j(String str, List<AbstractC2579b> list) {
        this.f5036a = str;
        this.f5037b = list;
    }

    /* renamed from: a */
    public String m67281a() {
        return this.f5036a;
    }

    /* renamed from: b */
    public List<AbstractC2579b> m67280b() {
        return this.f5037b;
    }

    @Override // com.airbnb.lottie.model.content.AbstractC2579b
    /* renamed from: a */
    public AbstractC2431b mo67278a(C2537g gVar, AbstractC2594a aVar) {
        return new C2432c(gVar, aVar, this);
    }

    public String toString() {
        return "ShapeGroup{name='" + this.f5036a + "' Shapes: " + Arrays.toString(this.f5037b.toArray()) + '}';
    }
}

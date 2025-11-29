package com.airbnb.lottie.model.content;

import com.airbnb.lottie.C2537g;
import com.airbnb.lottie.model.layer.AbstractC2594a;
import com.airbnb.lottie.model.p055a.C2561b;
import com.airbnb.lottie.p048a.p049a.AbstractC2431b;
import com.airbnb.lottie.p048a.p049a.C2450s;
import com.alipay.sdk.util.C2794j;

/* loaded from: classes2.dex */
public class ShapeTrimPath implements AbstractC2579b {

    /* renamed from: a */
    private final String f4988a;

    /* renamed from: b */
    private final Type f4989b;

    /* renamed from: c */
    private final C2561b f4990c;

    /* renamed from: d */
    private final C2561b f4991d;

    /* renamed from: e */
    private final C2561b f4992e;

    /* loaded from: classes2.dex */
    public enum Type {
        Simultaneously,
        Individually;

        public static Type forId(int i) {
            if (i == 1) {
                return Simultaneously;
            }
            if (i == 2) {
                return Individually;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i);
        }
    }

    public ShapeTrimPath(String str, Type type, C2561b bVar, C2561b bVar2, C2561b bVar3) {
        this.f4988a = str;
        this.f4989b = type;
        this.f4990c = bVar;
        this.f4991d = bVar2;
        this.f4992e = bVar3;
    }

    /* renamed from: a */
    public String m67331a() {
        return this.f4988a;
    }

    /* renamed from: b */
    public Type m67330b() {
        return this.f4989b;
    }

    /* renamed from: c */
    public C2561b m67329c() {
        return this.f4991d;
    }

    /* renamed from: d */
    public C2561b m67328d() {
        return this.f4990c;
    }

    /* renamed from: e */
    public C2561b m67327e() {
        return this.f4992e;
    }

    @Override // com.airbnb.lottie.model.content.AbstractC2579b
    /* renamed from: a */
    public AbstractC2431b mo67278a(C2537g gVar, AbstractC2594a aVar) {
        return new C2450s(aVar, this);
    }

    public String toString() {
        return "Trim Path: {start: " + this.f4990c + ", end: " + this.f4991d + ", offset: " + this.f4992e + C2794j.f5766d;
    }
}

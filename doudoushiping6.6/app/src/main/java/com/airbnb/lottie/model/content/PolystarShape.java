package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import com.airbnb.lottie.C2537g;
import com.airbnb.lottie.model.layer.AbstractC2594a;
import com.airbnb.lottie.model.p055a.AbstractC2572m;
import com.airbnb.lottie.model.p055a.C2561b;
import com.airbnb.lottie.p048a.p049a.AbstractC2431b;
import com.airbnb.lottie.p048a.p049a.C2444n;

/* loaded from: classes2.dex */
public class PolystarShape implements AbstractC2579b {

    /* renamed from: a */
    private final String f4966a;

    /* renamed from: b */
    private final Type f4967b;

    /* renamed from: c */
    private final C2561b f4968c;

    /* renamed from: d */
    private final AbstractC2572m<PointF, PointF> f4969d;

    /* renamed from: e */
    private final C2561b f4970e;

    /* renamed from: f */
    private final C2561b f4971f;

    /* renamed from: g */
    private final C2561b f4972g;

    /* renamed from: h */
    private final C2561b f4973h;

    /* renamed from: i */
    private final C2561b f4974i;

    /* loaded from: classes2.dex */
    public enum Type {
        Star(1),
        Polygon(2);
        
        private final int value;

        Type(int i) {
            this.value = i;
        }

        public static Type forValue(int i) {
            Type[] values;
            for (Type type : values()) {
                if (type.value == i) {
                    return type;
                }
            }
            return null;
        }
    }

    public PolystarShape(String str, Type type, C2561b bVar, AbstractC2572m<PointF, PointF> mVar, C2561b bVar2, C2561b bVar3, C2561b bVar4, C2561b bVar5, C2561b bVar6) {
        this.f4966a = str;
        this.f4967b = type;
        this.f4968c = bVar;
        this.f4969d = mVar;
        this.f4970e = bVar2;
        this.f4971f = bVar3;
        this.f4972g = bVar4;
        this.f4973h = bVar5;
        this.f4974i = bVar6;
    }

    /* renamed from: a */
    public String m67348a() {
        return this.f4966a;
    }

    /* renamed from: b */
    public Type m67347b() {
        return this.f4967b;
    }

    /* renamed from: c */
    public C2561b m67346c() {
        return this.f4968c;
    }

    /* renamed from: d */
    public AbstractC2572m<PointF, PointF> m67345d() {
        return this.f4969d;
    }

    /* renamed from: e */
    public C2561b m67344e() {
        return this.f4970e;
    }

    /* renamed from: f */
    public C2561b m67343f() {
        return this.f4971f;
    }

    /* renamed from: g */
    public C2561b m67342g() {
        return this.f4972g;
    }

    /* renamed from: h */
    public C2561b m67341h() {
        return this.f4973h;
    }

    /* renamed from: i */
    public C2561b m67340i() {
        return this.f4974i;
    }

    @Override // com.airbnb.lottie.model.content.AbstractC2579b
    /* renamed from: a */
    public AbstractC2431b mo67278a(C2537g gVar, AbstractC2594a aVar) {
        return new C2444n(gVar, aVar, this);
    }
}

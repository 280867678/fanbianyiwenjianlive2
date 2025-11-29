package com.airbnb.lottie.model.content;

import android.support.annotation.AbstractC0209ag;
import com.airbnb.lottie.C2537g;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.model.layer.AbstractC2594a;
import com.airbnb.lottie.model.p055a.C2561b;
import com.airbnb.lottie.model.p055a.C2562c;
import com.airbnb.lottie.model.p055a.C2563d;
import com.airbnb.lottie.model.p055a.C2565f;
import com.airbnb.lottie.p048a.p049a.AbstractC2431b;
import com.airbnb.lottie.p048a.p049a.C2437h;
import java.util.List;

/* renamed from: com.airbnb.lottie.model.content.e */
/* loaded from: classes2.dex */
public class C2582e implements AbstractC2579b {

    /* renamed from: a */
    private final String f5009a;

    /* renamed from: b */
    private final GradientType f5010b;

    /* renamed from: c */
    private final C2562c f5011c;

    /* renamed from: d */
    private final C2563d f5012d;

    /* renamed from: e */
    private final C2565f f5013e;

    /* renamed from: f */
    private final C2565f f5014f;

    /* renamed from: g */
    private final C2561b f5015g;

    /* renamed from: h */
    private final ShapeStroke.LineCapType f5016h;

    /* renamed from: i */
    private final ShapeStroke.LineJoinType f5017i;

    /* renamed from: j */
    private final List<C2561b> f5018j;
    @AbstractC0209ag

    /* renamed from: k */
    private final C2561b f5019k;

    public C2582e(String str, GradientType gradientType, C2562c cVar, C2563d dVar, C2565f fVar, C2565f fVar2, C2561b bVar, ShapeStroke.LineCapType lineCapType, ShapeStroke.LineJoinType lineJoinType, List<C2561b> list, @AbstractC0209ag C2561b bVar2) {
        this.f5009a = str;
        this.f5010b = gradientType;
        this.f5011c = cVar;
        this.f5012d = dVar;
        this.f5013e = fVar;
        this.f5014f = fVar2;
        this.f5015g = bVar;
        this.f5016h = lineCapType;
        this.f5017i = lineJoinType;
        this.f5018j = list;
        this.f5019k = bVar2;
    }

    /* renamed from: a */
    public String m67309a() {
        return this.f5009a;
    }

    /* renamed from: b */
    public GradientType m67308b() {
        return this.f5010b;
    }

    /* renamed from: c */
    public C2562c m67307c() {
        return this.f5011c;
    }

    /* renamed from: d */
    public C2563d m67306d() {
        return this.f5012d;
    }

    /* renamed from: e */
    public C2565f m67305e() {
        return this.f5013e;
    }

    /* renamed from: f */
    public C2565f m67304f() {
        return this.f5014f;
    }

    /* renamed from: g */
    public C2561b m67303g() {
        return this.f5015g;
    }

    /* renamed from: h */
    public ShapeStroke.LineCapType m67302h() {
        return this.f5016h;
    }

    /* renamed from: i */
    public ShapeStroke.LineJoinType m67301i() {
        return this.f5017i;
    }

    /* renamed from: j */
    public List<C2561b> m67300j() {
        return this.f5018j;
    }

    @AbstractC0209ag
    /* renamed from: k */
    public C2561b m67299k() {
        return this.f5019k;
    }

    @Override // com.airbnb.lottie.model.content.AbstractC2579b
    /* renamed from: a */
    public AbstractC2431b mo67278a(C2537g gVar, AbstractC2594a aVar) {
        return new C2437h(gVar, aVar, this);
    }
}

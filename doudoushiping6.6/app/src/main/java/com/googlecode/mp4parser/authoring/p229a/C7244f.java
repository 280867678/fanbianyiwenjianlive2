package com.googlecode.mp4parser.authoring.p229a;

import com.googlecode.mp4parser.authoring.AbstractC7259h;
import java.util.Map;

/* renamed from: com.googlecode.mp4parser.authoring.a.f */
/* loaded from: classes4.dex */
public class C7244f implements AbstractC7239c {

    /* renamed from: a */
    Map<AbstractC7259h, long[]> f23896a;

    public C7244f(Map<AbstractC7259h, long[]> map) {
        this.f23896a = map;
    }

    @Override // com.googlecode.mp4parser.authoring.p229a.AbstractC7239c
    /* renamed from: a */
    public long[] mo45900a(AbstractC7259h hVar) {
        return this.f23896a.get(hVar);
    }
}

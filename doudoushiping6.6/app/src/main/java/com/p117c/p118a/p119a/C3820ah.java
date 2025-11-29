package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.C7315b;
import java.util.List;

/* renamed from: com.c.a.a.ah */
/* loaded from: classes2.dex */
public class C3820ah extends C7315b {

    /* renamed from: a */
    public static final String f11226a = "moov";

    public C3820ah() {
        super(f11226a);
    }

    /* renamed from: a */
    public int m57795a() {
        return mo45090a(C3853bf.class).size();
    }

    /* renamed from: b */
    public long[] m57794b() {
        List a = mo45090a(C3853bf.class);
        long[] jArr = new long[a.size()];
        for (int i = 0; i < a.size(); i++) {
            jArr[i] = ((C3853bf) a.get(i)).m57654a().m57635j();
        }
        return jArr;
    }

    /* renamed from: d */
    public C3821ai m57793d() {
        for (AbstractC3879d dVar : mo45220c()) {
            if (dVar instanceof C3821ai) {
                return (C3821ai) dVar;
            }
        }
        return null;
    }
}

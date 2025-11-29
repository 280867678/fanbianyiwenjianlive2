package com.googlecode.mp4parser;

/* renamed from: com.googlecode.mp4parser.j */
/* loaded from: classes4.dex */
public class C7485j {
    /* renamed from: a */
    public void m45076a(Object obj) {
        if (obj instanceof AbstractC7231a) {
            AbstractC7231a aVar = (AbstractC7231a) obj;
            if (!aVar.m45971x()) {
                aVar.m45972v();
                return;
            }
            return;
        }
        throw new RuntimeException("Only methods in subclasses of " + AbstractC7231a.class.getName() + " can  be annotated with ParseDetail");
    }
}

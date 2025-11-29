package com.beloo.widget.chipslayoutmanager.p124b.p125a;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.a.n */
/* loaded from: classes.dex */
public class LTRRowBreakerFactory implements IBreakerFactory {
    @Override // com.beloo.widget.chipslayoutmanager.p124b.p125a.IBreakerFactory
    /* renamed from: a */
    public ILayoutRowBreaker mo32181a() {
        return new LTRBackwardRowBreaker();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.p125a.IBreakerFactory
    /* renamed from: b */
    public ILayoutRowBreaker mo32180b() {
        return new LTRForwardRowBreaker();
    }
}

package com.beloo.widget.chipslayoutmanager.p124b.p125a;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.a.r */
/* loaded from: classes.dex */
public class RTLRowBreakerFactory implements IBreakerFactory {
    @Override // com.beloo.widget.chipslayoutmanager.p124b.p125a.IBreakerFactory
    /* renamed from: a */
    public ILayoutRowBreaker mo32181a() {
        return new RTLBackwardRowBreaker();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.p125a.IBreakerFactory
    /* renamed from: b */
    public ILayoutRowBreaker mo32180b() {
        return new RTLForwardRowBreaker();
    }
}

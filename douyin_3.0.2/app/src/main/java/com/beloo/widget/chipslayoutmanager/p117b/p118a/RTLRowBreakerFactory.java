package com.beloo.widget.chipslayoutmanager.p117b.p118a;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.a.r */
/* loaded from: classes.dex */
public class RTLRowBreakerFactory implements IBreakerFactory {
    @Override // com.beloo.widget.chipslayoutmanager.p117b.p118a.IBreakerFactory
    /* renamed from: a */
    public ILayoutRowBreaker mo28333a() {
        return new RTLBackwardRowBreaker();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.p118a.IBreakerFactory
    /* renamed from: b */
    public ILayoutRowBreaker mo28332b() {
        return new RTLForwardRowBreaker();
    }
}

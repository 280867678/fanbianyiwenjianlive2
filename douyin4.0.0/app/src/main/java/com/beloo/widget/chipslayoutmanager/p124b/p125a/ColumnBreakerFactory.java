package com.beloo.widget.chipslayoutmanager.p124b.p125a;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.a.c */
/* loaded from: classes.dex */
public class ColumnBreakerFactory implements IBreakerFactory {
    @Override // com.beloo.widget.chipslayoutmanager.p124b.p125a.IBreakerFactory
    /* renamed from: a */
    public ILayoutRowBreaker mo32181a() {
        return new LTRBackwardColumnBreaker();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.p125a.IBreakerFactory
    /* renamed from: b */
    public ILayoutRowBreaker mo32180b() {
        return new LTRForwardColumnBreaker();
    }
}

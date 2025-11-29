package com.scwang.smartrefresh.layout.p393b;

/* renamed from: com.scwang.smartrefresh.layout.b.a */
/* loaded from: classes.dex */
public enum DimensionStatus {
    DefaultUnNotify(false),
    Default(true),
    XmlWrapUnNotify(false),
    XmlWrap(true),
    XmlExactUnNotify(false),
    XmlExact(true),
    XmlLayoutUnNotify(false),
    XmlLayout(true),
    CodeExactUnNotify(false),
    CodeExact(true),
    DeadLockUnNotify(false),
    DeadLock(true);
    

    /* renamed from: m */
    public final boolean f17696m;

    DimensionStatus(boolean z) {
        this.f17696m = z;
    }

    /* renamed from: a */
    public DimensionStatus m6522a() {
        if (!this.f17696m) {
            return this;
        }
        DimensionStatus aVar = values()[ordinal() - 1];
        return !aVar.f17696m ? aVar : DefaultUnNotify;
    }

    /* renamed from: b */
    public DimensionStatus m6520b() {
        return !this.f17696m ? values()[ordinal() + 1] : this;
    }

    /* renamed from: a */
    public boolean m6521a(DimensionStatus aVar) {
        return ordinal() < aVar.ordinal() || ((!this.f17696m || CodeExact == this) && ordinal() == aVar.ordinal());
    }

    /* renamed from: b */
    public boolean m6519b(DimensionStatus aVar) {
        return ordinal() >= aVar.ordinal();
    }
}

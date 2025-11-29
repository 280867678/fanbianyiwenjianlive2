package org.aspectj.p543b.p544a;

import org.aspectj.lang.AbstractC20327d;

/* renamed from: org.aspectj.b.a.a */
/* loaded from: classes.dex */
public abstract class AbstractC20267a {

    /* renamed from: a */
    protected Object[] f62566a;

    /* renamed from: b */
    protected int f62567b = 1048576;

    /* renamed from: c */
    protected Object[] f62568c;

    /* renamed from: a */
    public abstract Object m7244a(Object[] objArr) throws Throwable;

    public AbstractC20267a() {
    }

    public AbstractC20267a(Object[] objArr) {
        this.f62566a = objArr;
    }

    /* renamed from: a */
    public int m7246a() {
        return this.f62567b;
    }

    /* renamed from: b */
    public Object[] m7243b() {
        return this.f62566a;
    }

    /* renamed from: c */
    public Object[] m7242c() {
        return this.f62568c;
    }

    /* renamed from: d */
    public AbstractC20327d m7241d() {
        Object[] objArr = this.f62566a;
        AbstractC20327d dVar = (AbstractC20327d) objArr[objArr.length - 1];
        dVar.mo7039a(this);
        return dVar;
    }

    /* renamed from: a */
    public AbstractC20327d m7245a(int i) {
        Object[] objArr = this.f62566a;
        AbstractC20327d dVar = (AbstractC20327d) objArr[objArr.length - 1];
        dVar.mo7039a(this);
        this.f62567b = i;
        return dVar;
    }
}

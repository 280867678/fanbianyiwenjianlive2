package com.trend.lazyinject.annotation;

import java.lang.annotation.Annotation;

/* loaded from: classes2.dex */
public class InjectComponentInfo implements InjectComponent {

    /* renamed from: a */
    public String f33950a;

    /* renamed from: b */
    public boolean f33951b;

    /* renamed from: c */
    public boolean f33952c;

    @Override // java.lang.annotation.Annotation
    public Class<? extends Annotation> annotationType() {
        return InjectComponent.class;
    }

    @Override // java.lang.annotation.Annotation
    public String toString() {
        return "InjectComponentInfo{value='" + this.f33950a + "', alwaysRefresh=" + this.f33951b + ", nullProtect=" + this.f33952c + '}';
    }
}

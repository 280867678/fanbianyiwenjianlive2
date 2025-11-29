package com.trend.lazyinject.annotation;

import java.lang.annotation.Annotation;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class InjectInfo implements Inject {

    /* renamed from: a */
    public Class f33953a;

    /* renamed from: b */
    public boolean f33954b;

    /* renamed from: c */
    public boolean f33955c;

    /* renamed from: d */
    public String[] f33956d;

    @Override // java.lang.annotation.Annotation
    public Class<? extends Annotation> annotationType() {
        return Inject.class;
    }

    @Override // java.lang.annotation.Annotation
    public String toString() {
        return "InjectInfo{component=" + this.f33953a + ", alwaysRefresh=" + this.f33954b + ", nullProtect=" + this.f33955c + ", args=" + Arrays.toString(this.f33956d) + '}';
    }
}

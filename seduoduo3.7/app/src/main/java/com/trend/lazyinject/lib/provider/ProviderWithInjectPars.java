package com.trend.lazyinject.lib.provider;

import com.trend.lazyinject.annotation.Inject;
import com.trend.lazyinject.annotation.InjectComponent;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* loaded from: classes2.dex */
public class ProviderWithInjectPars extends DefaultProvider {

    /* renamed from: e */
    public ProviderInfo[] f33994e;

    /* loaded from: classes2.dex */
    public static class FakeInject implements Inject {

        /* renamed from: a */
        public Class<?> f33995a;

        public FakeInject(Class<?> cls) {
            this.f33995a = cls;
        }

        @Override // java.lang.annotation.Annotation
        public Class<? extends Annotation> annotationType() {
            return Inject.class;
        }
    }

    /* loaded from: classes2.dex */
    public enum ProviderType {
        String,
        Inject,
        InjectComponent
    }

    public ProviderWithInjectPars(Class cls, Method method, ProviderInfo[] providerInfoArr) {
        super(cls, method);
        this.f33994e = providerInfoArr;
    }

    /* loaded from: classes2.dex */
    public static class ProviderInfo {

        /* renamed from: a */
        public ProviderType f33996a;

        /* renamed from: b */
        public Type f33997b;

        /* renamed from: c */
        public Inject f33998c;

        /* renamed from: d */
        public InjectComponent f33999d;

        public ProviderInfo() {
            this.f33996a = ProviderType.Inject;
            this.f33996a = ProviderType.String;
        }

        public ProviderInfo(Type type, InjectComponent injectComponent) {
            this.f33996a = ProviderType.Inject;
            this.f33996a = ProviderType.InjectComponent;
            this.f33997b = type;
            this.f33999d = injectComponent;
        }

        public ProviderInfo(Type type, Inject inject) {
            ProviderType providerType = ProviderType.Inject;
            this.f33996a = providerType;
            this.f33996a = providerType;
            this.f33997b = type;
            this.f33998c = inject;
        }
    }
}

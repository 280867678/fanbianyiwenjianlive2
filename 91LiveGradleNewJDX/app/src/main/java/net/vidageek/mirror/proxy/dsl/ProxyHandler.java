package net.vidageek.mirror.proxy.dsl;

/* loaded from: classes.dex */
public interface ProxyHandler<T> {
    T interceptingWith(MethodInterceptor... methodInterceptorArr);
}

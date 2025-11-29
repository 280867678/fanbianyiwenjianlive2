package net.vidageek.mirror.provider;

/* loaded from: classes2.dex */
public interface ConstructorReflectionProvider<T> extends ReflectionElementReflectionProvider {
    Class<?>[] getParameters();

    T instantiate(Object... objArr);
}

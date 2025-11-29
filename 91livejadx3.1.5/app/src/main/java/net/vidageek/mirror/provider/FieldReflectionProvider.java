package net.vidageek.mirror.provider;

/* loaded from: classes.dex */
public interface FieldReflectionProvider extends ReflectionElementReflectionProvider {
    Object getValue();

    void setValue(Object obj);
}

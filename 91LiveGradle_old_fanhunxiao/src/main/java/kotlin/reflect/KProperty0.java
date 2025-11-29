package kotlin.reflect;

import kotlin.jvm.functions.Functions;
import kotlin.reflect.KProperty;

/* compiled from: KProperty.kt */
public interface KProperty0<R> extends KProperty<R>, Functions<R> {

    /* compiled from: KProperty.kt */
    public interface Getter<R> extends KProperty.Getter<R>, Functions<R> {
    }

    R get();

    Object getDelegate();

    Getter<R> getGetter();
}

package kotlin.reflect;

import kotlin.jvm.functions.Functions;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: KProperty.kt */
/* loaded from: classes.dex */
public interface KProperty0<V> extends KProperty<V>, Functions<V> {

    /* compiled from: KProperty.kt */
    /* loaded from: classes.dex */
    public interface Getter<V> extends KProperty.Getter<V>, Functions<V> {
    }

    @NotNull
    /* renamed from: b */
    Getter<V> mo3828b();

    V get();
}

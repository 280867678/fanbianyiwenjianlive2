package io.reactivex.processors;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.annotations.AbstractC17756c;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.annotations.AbstractC17759f;
import org.p551b.AbstractC20358a;

/* renamed from: io.reactivex.processors.a */
/* loaded from: classes3.dex */
public abstract class AbstractC18569a<T> extends AbstractC18536j<T> implements AbstractC18541o<T>, AbstractC20358a<T, T> {
    /* renamed from: U */
    public abstract boolean mo15816U();

    /* renamed from: V */
    public abstract boolean mo15815V();

    /* renamed from: W */
    public abstract boolean mo15814W();

    @AbstractC17759f
    /* renamed from: X */
    public abstract Throwable mo15813X();

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: ac */
    public final AbstractC18569a<T> m15818ac() {
        return this instanceof C18570b ? this : new C18570b(this);
    }
}

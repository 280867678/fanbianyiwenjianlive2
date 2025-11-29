package io.reactivex.subjects;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.annotations.AbstractC17759f;

/* renamed from: io.reactivex.subjects.c */
/* loaded from: classes.dex */
public abstract class AbstractC18578c<T> extends AbstractC18590z<T> implements AbstractC17742ag<T> {
    /* renamed from: R */
    public abstract boolean mo15574R();

    @AbstractC17759f
    /* renamed from: S */
    public abstract Throwable mo15573S();

    /* renamed from: b */
    public abstract boolean mo15571b();

    /* renamed from: c */
    public abstract boolean mo15570c();

    @AbstractC17758e
    /* renamed from: aa */
    public final AbstractC18578c<T> m15572aa() {
        return this instanceof C18577b ? this : new C18577b(this);
    }
}

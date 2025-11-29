package io1.reactivex.subjects;

import io1.reactivex.Observable;
import io1.reactivex.Observer;

/* renamed from: f.a.g0.c */
/* loaded from: classes2.dex */
public abstract class Subject<T> extends Observable<T> implements Observer<T> {
    /* renamed from: l */
    public final Subject<T> m537l() {
        return this instanceof SerializedSubject ? this : new SerializedSubject(this);
    }
}

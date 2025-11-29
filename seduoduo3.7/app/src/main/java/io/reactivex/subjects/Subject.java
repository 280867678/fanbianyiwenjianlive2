package io.reactivex.subjects;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.annotations.NonNull;

/* loaded from: classes2.dex */
public abstract class Subject<T> extends Observable<T> implements Observer<T> {
    @NonNull
    /* renamed from: k */
    public final Subject<T> m4471k() {
        return this instanceof SerializedSubject ? this : new SerializedSubject(this);
    }
}

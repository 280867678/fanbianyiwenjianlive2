package p481f.p482a.p502g0;

import p481f.p482a.Observable;
import p481f.p482a.Observer;

/* renamed from: f.a.g0.c */
/* loaded from: classes2.dex */
public abstract class Subject<T> extends Observable<T> implements Observer<T> {
    /* renamed from: l */
    public final Subject<T> m537l() {
        return this instanceof SerializedSubject ? this : new SerializedSubject(this);
    }
}

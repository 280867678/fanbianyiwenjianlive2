package cd;

import rxc.Observable;
import rxc.Observer;
import rxc.schedulers.Schedulers;

/* renamed from: cd.̖̖̗̙̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22381<T> extends Observable<T> {
    public C22381(Observable.OnSubscribe<T> onSubscribe) {
        super(onSubscribe);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ̗ */
    public void m69592(Observable<T> observable, Observer<T> observer) {
        observable.subscribeOn(Schedulers.m232io()).observeOn(C22514.m72913()).subscribe(observer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ̗ */
    public void m69591(Observer<T> observer) {
        subscribeOn(Schedulers.m232io()).observeOn(C22514.m72913()).subscribe(observer);
    }
}

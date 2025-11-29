package defpackage;

import io.reactivex.n;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.c;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RxBus.java */
/* renamed from: ki  reason: default package */
/* loaded from: classes.dex */
public class ki {
    private static volatile ki b;
    private final c<Object> a = PublishSubject.b().a();

    public ki() {
        new ConcurrentHashMap();
    }

    public static ki a() {
        if (b == null) {
            synchronized (ki.class) {
                if (b == null) {
                    b = new ki();
                }
            }
        }
        return b;
    }

    public void a(Object obj) {
        this.a.onNext(obj);
    }

    public <T> n<T> a(Class<T> cls) {
        return (n<T>) this.a.ofType(cls);
    }
}

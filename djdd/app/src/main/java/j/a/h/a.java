package j.a.h;

import java.util.ArrayList;

/* compiled from: SkinObservable.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<b> f12853a = new ArrayList<>();

    public synchronized void a(b bVar) {
        if (bVar == null) {
            throw new NullPointerException();
        } else if (!this.f12853a.contains(bVar)) {
            this.f12853a.add(bVar);
        }
    }

    public synchronized void b(b bVar) {
        this.f12853a.remove(bVar);
    }

    public void c() {
        a((Object) null);
    }

    public synchronized void b() {
        this.f12853a.clear();
    }

    public void a(Object obj) {
        b[] bVarArr;
        synchronized (this) {
            bVarArr = (b[]) this.f12853a.toArray(new b[this.f12853a.size()]);
        }
        for (int length = bVarArr.length - 1; length >= 0; length--) {
            bVarArr[length].a(this, obj);
        }
    }

    public synchronized int a() {
        return this.f12853a.size();
    }
}

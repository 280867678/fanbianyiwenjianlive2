package a.d.a.i;

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: ResolutionNode.java */
/* loaded from: classes.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    public HashSet<l> f817a = new HashSet<>(2);

    /* renamed from: b  reason: collision with root package name */
    public int f818b = 0;

    public void a() {
        this.f818b = 1;
        Iterator<l> it = this.f817a.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
    }

    public void b() {
        this.f818b = 0;
        Iterator<l> it = this.f817a.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    public boolean c() {
        return this.f818b == 1;
    }

    public void d() {
    }
}

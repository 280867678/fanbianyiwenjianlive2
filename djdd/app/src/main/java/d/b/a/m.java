package d.b.a;

import a.b.a.g0;
import d.b.a.m;
import d.b.a.u.l.e;
import d.b.a.u.l.g;
import d.b.a.u.l.h;
import d.b.a.u.l.i;
import d.b.a.u.l.j;

/* compiled from: TransitionOptions.java */
/* loaded from: classes.dex */
public abstract class m<CHILD extends m<CHILD, TranscodeType>, TranscodeType> implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    private g<? super TranscodeType> f6320a = e.b();

    private CHILD c() {
        return this;
    }

    @g0
    public final CHILD a() {
        return a(e.b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final g<? super TranscodeType> b() {
        return this.f6320a;
    }

    @g0
    public final CHILD a(int i2) {
        return a(new h(i2));
    }

    public final CHILD clone() {
        try {
            return (CHILD) ((m) super.clone());
        } catch (CloneNotSupportedException e2) {
            throw new RuntimeException(e2);
        }
    }

    @g0
    public final CHILD a(@g0 j.a aVar) {
        return a(new i(aVar));
    }

    @g0
    public final CHILD a(@g0 g<? super TranscodeType> gVar) {
        this.f6320a = (g) d.b.a.w.j.a(gVar);
        return c();
    }
}

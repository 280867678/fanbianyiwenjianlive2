package b.b.b;

import b.b.b.y.a;
import b.b.b.y.b;
import b.b.b.y.c;

/* loaded from: classes.dex */
public class s extends t<T> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t f2431a;

    public s(t tVar) {
        this.f2431a = tVar;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Object] */
    @Override // b.b.b.t
    public T a(a aVar) {
        if (aVar.T() != b.NULL) {
            return this.f2431a.a(aVar);
        }
        aVar.P();
        return null;
    }

    @Override // b.b.b.t
    public void b(c cVar, T t) {
        if (t == 0) {
            cVar.G();
        } else {
            this.f2431a.b(cVar, t);
        }
    }
}

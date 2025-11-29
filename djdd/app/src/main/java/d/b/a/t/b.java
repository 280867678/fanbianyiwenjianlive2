package d.b.a.t;

import a.b.a.g0;
import d.b.a.q.f;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ImageHeaderParserRegistry.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final List<f> f7130a = new ArrayList();

    @g0
    public synchronized List<f> a() {
        return this.f7130a;
    }

    public synchronized void a(@g0 f fVar) {
        this.f7130a.add(fVar);
    }
}

package e.a.m;

import com.amazonaws.util.AWSRequestMetrics;
import e.a.a;
import e.a.j.u;
import e.a.l.c;
import java.net.URI;
import java.util.List;

/* compiled from: ExecutionContext.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public final AWSRequestMetrics f7605a;

    /* renamed from: b  reason: collision with root package name */
    public final List<c> f7606b;

    /* renamed from: c  reason: collision with root package name */
    public String f7607c;

    /* renamed from: d  reason: collision with root package name */
    public e.a.j.c f7608d;

    public b(List<c> list, boolean z, a aVar) {
        this.f7606b = list;
        this.f7605a = z ? new e.a.w.a() : new AWSRequestMetrics();
    }

    @Deprecated
    public AWSRequestMetrics a() {
        return this.f7605a;
    }

    public u a(URI uri) {
        throw null;
    }

    public void a(u uVar) {
        throw null;
    }

    public String b() {
        return this.f7607c;
    }

    public e.a.j.c c() {
        return this.f7608d;
    }

    public List<c> d() {
        return this.f7606b;
    }

    public void a(e.a.j.c cVar) {
        this.f7608d = cVar;
    }
}

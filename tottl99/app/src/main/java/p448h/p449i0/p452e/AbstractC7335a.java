package p448h.p449i0.p452e;

import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: h.i0.e.a */
/* loaded from: classes2.dex */
public abstract class AbstractC7335a {

    /* renamed from: a */
    private C7338d f26800a;

    /* renamed from: b */
    private long f26801b;

    /* renamed from: c */
    private final String f26802c;

    /* renamed from: d */
    private final boolean f26803d;

    public AbstractC7335a(String str, boolean z) {
        C7234l.m30617e(str, "name");
        this.f26802c = str;
        this.f26803d = z;
        this.f26801b = -1L;
    }

    public /* synthetic */ AbstractC7335a(String str, boolean z, int i, C7229g c7229g) {
        this(str, (i & 2) != 0 ? true : z);
    }

    /* renamed from: a */
    public final boolean mo25385a() {
        return this.f26803d;
    }

    /* renamed from: b */
    public final String mo25386b() {
        return this.f26802c;
    }

    /* renamed from: c */
    public final long mo25387c() {
        return this.f26801b;
    }

    /* renamed from: d */
    public final C7338d mo25388d() {
        return this.f26800a;
    }

    /* renamed from: e */
    public final void mo25389e(C7338d c7338d) {
        C7234l.m30617e(c7338d, "queue");
        C7338d c7338d2 = this.f26800a;
        if (c7338d2 == c7338d) {
            return;
        }
        if (!(c7338d2 == null)) {
            throw new IllegalStateException("task is in multiple queues".toString());
        }
        this.f26800a = c7338d;
    }

    /* renamed from: f */
    public abstract long mo25381f();

    /* renamed from: g */
    public final void mo25390g(long j) {
        this.f26801b = j;
    }

    public String toString() {
        return this.f26802c;
    }
}

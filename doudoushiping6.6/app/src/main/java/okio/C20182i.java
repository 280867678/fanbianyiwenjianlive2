package okio;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* renamed from: okio.i */
/* loaded from: classes.dex */
public class C20182i extends C20205x {

    /* renamed from: a */
    private C20205x f62407a;

    public C20182i(C20205x xVar) {
        if (xVar != null) {
            this.f62407a = xVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    /* renamed from: a */
    public final C20205x m7437a() {
        return this.f62407a;
    }

    /* renamed from: a */
    public final C20182i m7436a(C20205x xVar) {
        if (xVar != null) {
            this.f62407a = xVar;
            return this;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    @Override // okio.C20205x
    /* renamed from: a */
    public C20205x mo7306a(long j, TimeUnit timeUnit) {
        return this.f62407a.mo7306a(j, timeUnit);
    }

    @Override // okio.C20205x
    /* renamed from: D_ */
    public long mo7314D_() {
        return this.f62407a.mo7314D_();
    }

    @Override // okio.C20205x
    /* renamed from: E_ */
    public boolean mo7313E_() {
        return this.f62407a.mo7313E_();
    }

    @Override // okio.C20205x
    /* renamed from: d */
    public long mo7309d() {
        return this.f62407a.mo7309d();
    }

    @Override // okio.C20205x
    /* renamed from: a */
    public C20205x mo7307a(long j) {
        return this.f62407a.mo7307a(j);
    }

    @Override // okio.C20205x
    /* renamed from: F_ */
    public C20205x mo7312F_() {
        return this.f62407a.mo7312F_();
    }

    @Override // okio.C20205x
    /* renamed from: f */
    public C20205x mo7308f() {
        return this.f62407a.mo7308f();
    }

    @Override // okio.C20205x
    /* renamed from: g */
    public void mo7305g() throws IOException {
        this.f62407a.mo7305g();
    }
}

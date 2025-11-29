package okio;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* renamed from: okio.i */
/* loaded from: classes2.dex */
public class ForwardingTimeout extends C7608y {

    /* renamed from: a */
    private C7608y f37458a;

    public ForwardingTimeout(C7608y yVar) {
        if (yVar != null) {
            this.f37458a = yVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    /* renamed from: a */
    public final C7608y m743a() {
        return this.f37458a;
    }

    /* renamed from: a */
    public final ForwardingTimeout m742a(C7608y yVar) {
        if (yVar != null) {
            this.f37458a = yVar;
            return this;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    @Override // okio.C7608y
    /* renamed from: a */
    public C7608y mo607a(long j, TimeUnit timeUnit) {
        return this.f37458a.mo607a(j, timeUnit);
    }

    @Override // okio.C7608y
    public long ax_() {
        return this.f37458a.ax_();
    }

    @Override // okio.C7608y
    public boolean av_() {
        return this.f37458a.av_();
    }

    @Override // okio.C7608y
    /* renamed from: d */
    public long mo610d() {
        return this.f37458a.mo610d();
    }

    @Override // okio.C7608y
    /* renamed from: a */
    public C7608y mo608a(long j) {
        return this.f37458a.mo608a(j);
    }

    @Override // okio.C7608y
    public C7608y aw_() {
        return this.f37458a.aw_();
    }

    @Override // okio.C7608y
    /* renamed from: f */
    public C7608y mo609f() {
        return this.f37458a.mo609f();
    }

    @Override // okio.C7608y
    /* renamed from: g */
    public void mo606g() throws IOException {
        this.f37458a.mo606g();
    }
}

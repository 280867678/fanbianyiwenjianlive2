package okio;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* renamed from: okio.i */
/* loaded from: classes2.dex */
public class ForwardingTimeout extends C6540y {

    /* renamed from: a */
    private C6540y f33940a;

    public ForwardingTimeout(C6540y yVar) {
        if (yVar != null) {
            this.f33940a = yVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    /* renamed from: a */
    public final C6540y m743a() {
        return this.f33940a;
    }

    /* renamed from: a */
    public final ForwardingTimeout m742a(C6540y yVar) {
        if (yVar != null) {
            this.f33940a = yVar;
            return this;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    @Override // okio.C6540y
    /* renamed from: a */
    public C6540y mo607a(long j, TimeUnit timeUnit) {
        return this.f33940a.mo607a(j, timeUnit);
    }

    @Override // okio.C6540y
    public long av_() {
        return this.f33940a.av_();
    }

    @Override // okio.C6540y
    public boolean at_() {
        return this.f33940a.at_();
    }

    @Override // okio.C6540y
    /* renamed from: d */
    public long mo610d() {
        return this.f33940a.mo610d();
    }

    @Override // okio.C6540y
    /* renamed from: a */
    public C6540y mo608a(long j) {
        return this.f33940a.mo608a(j);
    }

    @Override // okio.C6540y
    public C6540y au_() {
        return this.f33940a.au_();
    }

    @Override // okio.C6540y
    /* renamed from: f */
    public C6540y mo609f() {
        return this.f33940a.mo609f();
    }

    @Override // okio.C6540y
    /* renamed from: g */
    public void mo606g() throws IOException {
        this.f33940a.mo606g();
    }
}

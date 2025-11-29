package com.google.android.exoplayer2.text;

import com.google.android.exoplayer2.p194c.AbstractC6035f;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.i */
/* loaded from: classes4.dex */
public abstract class AbstractC6666i extends AbstractC6035f implements AbstractC6632e {

    /* renamed from: c */
    private AbstractC6632e f21714c;

    /* renamed from: d */
    private long f21715d;

    @Override // com.google.android.exoplayer2.p194c.AbstractC6035f
    /* renamed from: e */
    public abstract void mo48450e();

    /* renamed from: a */
    public void m48453a(long j, AbstractC6632e eVar, long j2) {
        this.f17828a = j;
        this.f21714c = eVar;
        if (j2 == Long.MAX_VALUE) {
            j2 = this.f17828a;
        }
        this.f21715d = j2;
    }

    @Override // com.google.android.exoplayer2.text.AbstractC6632e
    /* renamed from: b */
    public int mo48452b() {
        return this.f21714c.mo48452b();
    }

    @Override // com.google.android.exoplayer2.text.AbstractC6632e
    /* renamed from: a */
    public long mo48455a(int i) {
        return this.f21714c.mo48455a(i) + this.f21715d;
    }

    @Override // com.google.android.exoplayer2.text.AbstractC6632e
    /* renamed from: a */
    public int mo48454a(long j) {
        return this.f21714c.mo48454a(j - this.f21715d);
    }

    @Override // com.google.android.exoplayer2.text.AbstractC6632e
    /* renamed from: b */
    public List<C6610b> mo48451b(long j) {
        return this.f21714c.mo48451b(j - this.f21715d);
    }

    @Override // com.google.android.exoplayer2.p194c.AbstractC6027a
    /* renamed from: a */
    public void mo48456a() {
        super.mo48456a();
        this.f21714c = null;
    }
}

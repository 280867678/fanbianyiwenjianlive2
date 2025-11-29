package com.p232b;

/* compiled from: LogJsonDataStrategy.java */
/* renamed from: com.b.bg */
/* loaded from: classes.dex */
public final class C2567bg extends AbstractC2570bj {

    /* renamed from: a */
    private StringBuilder f12559a = new StringBuilder();

    /* renamed from: b */
    private boolean f12560b = true;

    public C2567bg() {
    }

    public C2567bg(AbstractC2570bj bjVar) {
        super(bjVar);
    }

    @Override // com.p232b.AbstractC2570bj
    /* renamed from: a */
    protected final byte[] mo12406a(byte[] bArr) {
        byte[] a = C2653do.m11724a(this.f12559a.toString());
        this.f12565d = a;
        this.f12560b = true;
        StringBuilder sb = this.f12559a;
        sb.delete(0, sb.length());
        return a;
    }

    @Override // com.p232b.AbstractC2570bj
    /* renamed from: b */
    public final void mo12407b(byte[] bArr) {
        String a = C2653do.m11720a(bArr);
        if (this.f12560b) {
            this.f12560b = false;
        } else {
            this.f12559a.append(",");
        }
        StringBuilder sb = this.f12559a;
        sb.append("{\"log\":\"");
        sb.append(a);
        sb.append("\"}");
    }
}

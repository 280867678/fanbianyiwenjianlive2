package androidx.recyclerview.widget;

import androidx.annotation.NonNull;

/* renamed from: androidx.recyclerview.widget.f */
/* loaded from: classes.dex */
public class BatchingListUpdateCallback implements ListUpdateCallback {

    /* renamed from: f */
    private static final int f7758f = 0;

    /* renamed from: g */
    private static final int f7759g = 1;

    /* renamed from: h */
    private static final int f7760h = 2;

    /* renamed from: i */
    private static final int f7761i = 3;

    /* renamed from: a */
    final ListUpdateCallback f7762a;

    /* renamed from: b */
    int f7763b = 0;

    /* renamed from: c */
    int f7764c = -1;

    /* renamed from: d */
    int f7765d = -1;

    /* renamed from: e */
    Object f7766e = null;

    public BatchingListUpdateCallback(@NonNull ListUpdateCallback tVar) {
        this.f7762a = tVar;
    }

    /* renamed from: a */
    public void m36300a() {
        int i = this.f7763b;
        if (i != 0) {
            switch (i) {
                case 1:
                    this.f7762a.mo27026a(this.f7764c, this.f7765d);
                    break;
                case 2:
                    this.f7762a.mo27024b(this.f7764c, this.f7765d);
                    break;
                case 3:
                    this.f7762a.mo27025a(this.f7764c, this.f7765d, this.f7766e);
                    break;
            }
            this.f7766e = null;
            this.f7763b = 0;
        }
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: a */
    public void mo27026a(int i, int i2) {
        int i3;
        if (this.f7763b == 1 && i >= (i3 = this.f7764c)) {
            int i4 = this.f7765d;
            if (i <= i3 + i4) {
                this.f7765d = i4 + i2;
                this.f7764c = Math.min(i, i3);
                return;
            }
        }
        m36300a();
        this.f7764c = i;
        this.f7765d = i2;
        this.f7763b = 1;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: b */
    public void mo27024b(int i, int i2) {
        int i3;
        if (this.f7763b != 2 || (i3 = this.f7764c) < i || i3 > i + i2) {
            m36300a();
            this.f7764c = i;
            this.f7765d = i2;
            this.f7763b = 2;
            return;
        }
        this.f7765d += i2;
        this.f7764c = i;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: c */
    public void mo27023c(int i, int i2) {
        m36300a();
        this.f7762a.mo27023c(i, i2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: a */
    public void mo27025a(int i, int i2, Object obj) {
        int i3;
        if (this.f7763b == 3) {
            int i4 = this.f7764c;
            int i5 = this.f7765d;
            if (i <= i4 + i5 && (i3 = i + i2) >= i4 && this.f7766e == obj) {
                this.f7764c = Math.min(i, i4);
                this.f7765d = Math.max(i5 + i4, i3) - this.f7764c;
                return;
            }
        }
        m36300a();
        this.f7764c = i;
        this.f7765d = i2;
        this.f7766e = obj;
        this.f7763b = 3;
    }
}

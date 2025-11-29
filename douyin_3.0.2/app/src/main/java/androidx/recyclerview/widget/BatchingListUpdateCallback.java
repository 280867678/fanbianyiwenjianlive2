package androidx.recyclerview.widget;

import androidx.annotation.NonNull;

/* renamed from: androidx.recyclerview.widget.f */
/* loaded from: classes.dex */
public class BatchingListUpdateCallback implements ListUpdateCallback {

    /* renamed from: f */
    private static final int f6474f = 0;

    /* renamed from: g */
    private static final int f6475g = 1;

    /* renamed from: h */
    private static final int f6476h = 2;

    /* renamed from: i */
    private static final int f6477i = 3;

    /* renamed from: a */
    final ListUpdateCallback f6478a;

    /* renamed from: b */
    int f6479b = 0;

    /* renamed from: c */
    int f6480c = -1;

    /* renamed from: d */
    int f6481d = -1;

    /* renamed from: e */
    Object f6482e = null;

    public BatchingListUpdateCallback(@NonNull ListUpdateCallback tVar) {
        this.f6478a = tVar;
    }

    /* renamed from: a */
    public void m32239a() {
        int i = this.f6479b;
        if (i != 0) {
            switch (i) {
                case 1:
                    this.f6478a.mo32017a(this.f6480c, this.f6481d);
                    break;
                case 2:
                    this.f6478a.mo32015b(this.f6480c, this.f6481d);
                    break;
                case 3:
                    this.f6478a.mo32016a(this.f6480c, this.f6481d, this.f6482e);
                    break;
            }
            this.f6482e = null;
            this.f6479b = 0;
        }
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: a */
    public void mo32017a(int i, int i2) {
        int i3;
        if (this.f6479b == 1 && i >= (i3 = this.f6480c)) {
            int i4 = this.f6481d;
            if (i <= i3 + i4) {
                this.f6481d = i4 + i2;
                this.f6480c = Math.min(i, i3);
                return;
            }
        }
        m32239a();
        this.f6480c = i;
        this.f6481d = i2;
        this.f6479b = 1;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: b */
    public void mo32015b(int i, int i2) {
        int i3;
        if (this.f6479b != 2 || (i3 = this.f6480c) < i || i3 > i + i2) {
            m32239a();
            this.f6480c = i;
            this.f6481d = i2;
            this.f6479b = 2;
            return;
        }
        this.f6481d += i2;
        this.f6480c = i;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: c */
    public void mo32014c(int i, int i2) {
        m32239a();
        this.f6478a.mo32014c(i, i2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: a */
    public void mo32016a(int i, int i2, Object obj) {
        int i3;
        if (this.f6479b == 3) {
            int i4 = this.f6480c;
            int i5 = this.f6481d;
            if (i <= i4 + i5 && (i3 = i + i2) >= i4 && this.f6482e == obj) {
                this.f6480c = Math.min(i, i4);
                this.f6481d = Math.max(i5 + i4, i3) - this.f6480c;
                return;
            }
        }
        m32239a();
        this.f6480c = i;
        this.f6481d = i2;
        this.f6482e = obj;
        this.f6479b = 3;
    }
}

package androidx.recyclerview.widget;

import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class BatchingListUpdateCallback implements ListUpdateCallback {

    /* renamed from: a */
    public final ListUpdateCallback f4980a;

    /* renamed from: b */
    public int f4981b = 0;

    /* renamed from: c */
    public int f4982c = -1;

    /* renamed from: d */
    public int f4983d = -1;

    /* renamed from: e */
    public Object f4984e = null;

    public BatchingListUpdateCallback(@NonNull ListUpdateCallback listUpdateCallback) {
        this.f4980a = listUpdateCallback;
    }

    /* renamed from: a */
    public void m37902a() {
        int i = this.f4981b;
        if (i != 0) {
            if (i == 1) {
                this.f4980a.mo31889a(this.f4982c, this.f4983d);
            } else if (i == 2) {
                this.f4980a.mo31887b(this.f4982c, this.f4983d);
            } else if (i == 3) {
                this.f4980a.mo31888a(this.f4982c, this.f4983d, this.f4984e);
            }
            this.f4984e = null;
            this.f4981b = 0;
        }
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: b */
    public void mo31887b(int i, int i2) {
        int i3;
        if (this.f4981b != 2 || (i3 = this.f4982c) < i || i3 > i + i2) {
            m37902a();
            this.f4982c = i;
            this.f4983d = i2;
            this.f4981b = 2;
            return;
        }
        this.f4983d += i2;
        this.f4982c = i;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: c */
    public void mo31886c(int i, int i2) {
        m37902a();
        this.f4980a.mo31886c(i, i2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: a */
    public void mo31889a(int i, int i2) {
        int i3;
        if (this.f4981b == 1 && i >= (i3 = this.f4982c)) {
            int i4 = this.f4983d;
            if (i <= i3 + i4) {
                this.f4983d = i4 + i2;
                this.f4982c = Math.min(i, i3);
                return;
            }
        }
        m37902a();
        this.f4982c = i;
        this.f4983d = i2;
        this.f4981b = 1;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: a */
    public void mo31888a(int i, int i2, Object obj) {
        int i3;
        if (this.f4981b == 3) {
            int i4 = this.f4982c;
            int i5 = this.f4983d;
            if (i <= i4 + i5 && (i3 = i + i2) >= i4 && this.f4984e == obj) {
                this.f4982c = Math.min(i, i4);
                this.f4983d = Math.max(i5 + i4, i3) - this.f4982c;
                return;
            }
        }
        m37902a();
        this.f4982c = i;
        this.f4983d = i2;
        this.f4984e = obj;
        this.f4981b = 3;
    }
}

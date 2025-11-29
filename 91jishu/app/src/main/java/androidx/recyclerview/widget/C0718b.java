package androidx.recyclerview.widget;

/* renamed from: androidx.recyclerview.widget.b */
/* loaded from: classes.dex */
public class C0718b implements AbstractC0761m {

    /* renamed from: a */
    final AbstractC0761m f3682a;

    /* renamed from: b */
    int f3683b = 0;

    /* renamed from: c */
    int f3684c = -1;

    /* renamed from: d */
    int f3685d = -1;

    /* renamed from: e */
    Object f3686e = null;

    public C0718b(AbstractC0761m abstractC0761m) {
        this.f3682a = abstractC0761m;
    }

    /* renamed from: a */
    public void m23297a() {
        int i = this.f3683b;
        if (i == 0) {
            return;
        }
        if (i == 1) {
            this.f3682a.onInserted(this.f3684c, this.f3685d);
        } else if (i == 2) {
            this.f3682a.onRemoved(this.f3684c, this.f3685d);
        } else if (i == 3) {
            this.f3682a.onChanged(this.f3684c, this.f3685d, this.f3686e);
        }
        this.f3686e = null;
        this.f3683b = 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC0761m
    public void onChanged(int i, int i2, Object obj) {
        int i3;
        if (this.f3683b == 3) {
            int i4 = this.f3684c;
            int i5 = this.f3685d;
            if (i <= i4 + i5 && (i3 = i + i2) >= i4 && this.f3686e == obj) {
                this.f3684c = Math.min(i, i4);
                this.f3685d = Math.max(i5 + i4, i3) - this.f3684c;
                return;
            }
        }
        m23297a();
        this.f3684c = i;
        this.f3685d = i2;
        this.f3686e = obj;
        this.f3683b = 3;
    }

    @Override // androidx.recyclerview.widget.AbstractC0761m
    public void onInserted(int i, int i2) {
        int i3;
        if (this.f3683b == 1 && i >= (i3 = this.f3684c)) {
            int i4 = this.f3685d;
            if (i <= i3 + i4) {
                this.f3685d = i4 + i2;
                this.f3684c = Math.min(i, i3);
                return;
            }
        }
        m23297a();
        this.f3684c = i;
        this.f3685d = i2;
        this.f3683b = 1;
    }

    @Override // androidx.recyclerview.widget.AbstractC0761m
    public void onMoved(int i, int i2) {
        m23297a();
        this.f3682a.onMoved(i, i2);
    }

    @Override // androidx.recyclerview.widget.AbstractC0761m
    public void onRemoved(int i, int i2) {
        int i3;
        if (this.f3683b == 2 && (i3 = this.f3684c) >= i && i3 <= i + i2) {
            this.f3685d += i2;
            this.f3684c = i;
            return;
        }
        m23297a();
        this.f3684c = i;
        this.f3685d = i2;
        this.f3683b = 2;
    }
}

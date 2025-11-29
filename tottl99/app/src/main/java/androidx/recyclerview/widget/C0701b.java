package androidx.recyclerview.widget;

/* renamed from: androidx.recyclerview.widget.b */
/* loaded from: classes.dex */
public class C0701b implements AbstractC0744m {

    /* renamed from: a */
    final AbstractC0744m f3679a;

    /* renamed from: b */
    int f3680b = 0;

    /* renamed from: c */
    int f3681c = -1;

    /* renamed from: d */
    int f3682d = -1;

    /* renamed from: e */
    Object f3683e = null;

    public C0701b(AbstractC0744m abstractC0744m) {
        this.f3679a = abstractC0744m;
    }

    /* renamed from: a */
    public void mo4381a() {
        int i = this.f3680b;
        if (i == 0) {
            return;
        }
        if (i == 1) {
            this.f3679a.onInserted(this.f3681c, this.f3682d);
        } else if (i == 2) {
            this.f3679a.onRemoved(this.f3681c, this.f3682d);
        } else if (i == 3) {
            this.f3679a.onChanged(this.f3681c, this.f3682d, this.f3683e);
        }
        this.f3683e = null;
        this.f3680b = 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC0744m
    public void onChanged(int i, int i2, Object obj) {
        int i3;
        if (this.f3680b == 3) {
            int i4 = this.f3681c;
            int i5 = this.f3682d;
            if (i <= i4 + i5 && (i3 = i + i2) >= i4 && this.f3683e == obj) {
                this.f3681c = Math.min(i, i4);
                this.f3682d = Math.max(i5 + i4, i3) - this.f3681c;
                return;
            }
        }
        mo4381a();
        this.f3681c = i;
        this.f3682d = i2;
        this.f3683e = obj;
        this.f3680b = 3;
    }

    @Override // androidx.recyclerview.widget.AbstractC0744m
    public void onInserted(int i, int i2) {
        int i3;
        if (this.f3680b == 1 && i >= (i3 = this.f3681c)) {
            int i4 = this.f3682d;
            if (i <= i3 + i4) {
                this.f3682d = i4 + i2;
                this.f3681c = Math.min(i, i3);
                return;
            }
        }
        mo4381a();
        this.f3681c = i;
        this.f3682d = i2;
        this.f3680b = 1;
    }

    @Override // androidx.recyclerview.widget.AbstractC0744m
    public void onMoved(int i, int i2) {
        mo4381a();
        this.f3679a.onMoved(i, i2);
    }

    @Override // androidx.recyclerview.widget.AbstractC0744m
    public void onRemoved(int i, int i2) {
        int i3;
        if (this.f3680b == 2 && (i3 = this.f3681c) >= i && i3 <= i + i2) {
            this.f3682d += i2;
            this.f3681c = i;
            return;
        }
        mo4381a();
        this.f3681c = i;
        this.f3682d = i2;
        this.f3680b = 2;
    }
}

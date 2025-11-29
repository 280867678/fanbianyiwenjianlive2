package cd;

/* renamed from: cd.̗̖̗̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22739 extends C22735 {
    float value = 0.0f;

    @Override // cd.C22735
    public void reset() {
        super.reset();
        this.value = 0.0f;
    }

    /* renamed from: ̗̖̗̙  reason: not valid java name and contains not printable characters */
    public void m73138(int i) {
        if (this.state == 0 || this.value != i) {
            this.value = i;
            if (this.state == 1) {
                invalidate();
            }
            m73136();
        }
    }

    public void remove() {
        this.state = 2;
    }
}

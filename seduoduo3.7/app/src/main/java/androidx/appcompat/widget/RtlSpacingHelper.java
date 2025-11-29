package androidx.appcompat.widget;

/* loaded from: classes.dex */
public class RtlSpacingHelper {

    /* renamed from: a */
    public int f1176a = 0;

    /* renamed from: b */
    public int f1177b = 0;

    /* renamed from: c */
    public int f1178c = Integer.MIN_VALUE;

    /* renamed from: d */
    public int f1179d = Integer.MIN_VALUE;

    /* renamed from: e */
    public int f1180e = 0;

    /* renamed from: f */
    public int f1181f = 0;

    /* renamed from: g */
    public boolean f1182g = false;

    /* renamed from: h */
    public boolean f1183h = false;

    /* renamed from: a */
    public int m41795a() {
        return this.f1182g ? this.f1176a : this.f1177b;
    }

    /* renamed from: b */
    public int m41792b() {
        return this.f1176a;
    }

    /* renamed from: c */
    public int m41790c() {
        return this.f1177b;
    }

    /* renamed from: d */
    public int m41789d() {
        return this.f1182g ? this.f1177b : this.f1176a;
    }

    /* renamed from: a */
    public void m41794a(int i, int i2) {
        this.f1183h = false;
        if (i != Integer.MIN_VALUE) {
            this.f1180e = i;
            this.f1176a = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f1181f = i2;
            this.f1177b = i2;
        }
    }

    /* renamed from: b */
    public void m41791b(int i, int i2) {
        this.f1178c = i;
        this.f1179d = i2;
        this.f1183h = true;
        if (this.f1182g) {
            if (i2 != Integer.MIN_VALUE) {
                this.f1176a = i2;
            }
            if (i != Integer.MIN_VALUE) {
                this.f1177b = i;
                return;
            }
            return;
        }
        if (i != Integer.MIN_VALUE) {
            this.f1176a = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f1177b = i2;
        }
    }

    /* renamed from: a */
    public void m41793a(boolean z) {
        if (z != this.f1182g) {
            this.f1182g = z;
            if (!this.f1183h) {
                this.f1176a = this.f1180e;
                this.f1177b = this.f1181f;
            } else if (z) {
                int i = this.f1179d;
                if (i == Integer.MIN_VALUE) {
                    i = this.f1180e;
                }
                this.f1176a = i;
                int i2 = this.f1178c;
                if (i2 == Integer.MIN_VALUE) {
                    i2 = this.f1181f;
                }
                this.f1177b = i2;
            } else {
                int i3 = this.f1178c;
                if (i3 == Integer.MIN_VALUE) {
                    i3 = this.f1180e;
                }
                this.f1176a = i3;
                int i4 = this.f1179d;
                if (i4 == Integer.MIN_VALUE) {
                    i4 = this.f1181f;
                }
                this.f1177b = i4;
            }
        }
    }
}

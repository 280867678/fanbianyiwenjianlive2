package androidx.appcompat.widget;

/* renamed from: androidx.appcompat.widget.z */
/* loaded from: classes.dex */
class C0294z {

    /* renamed from: a */
    private int f1333a = 0;

    /* renamed from: b */
    private int f1334b = 0;

    /* renamed from: c */
    private int f1335c = Integer.MIN_VALUE;

    /* renamed from: d */
    private int f1336d = Integer.MIN_VALUE;

    /* renamed from: e */
    private int f1337e = 0;

    /* renamed from: f */
    private int f1338f = 0;

    /* renamed from: g */
    private boolean f1339g = false;

    /* renamed from: h */
    private boolean f1340h = false;

    /* renamed from: a */
    public int m26480a() {
        return this.f1339g ? this.f1333a : this.f1334b;
    }

    /* renamed from: b */
    public int m26479b() {
        return this.f1333a;
    }

    /* renamed from: c */
    public int m26478c() {
        return this.f1334b;
    }

    /* renamed from: d */
    public int m26477d() {
        return this.f1339g ? this.f1334b : this.f1333a;
    }

    /* renamed from: e */
    public void m26476e(int i, int i2) {
        this.f1340h = false;
        if (i != Integer.MIN_VALUE) {
            this.f1337e = i;
            this.f1333a = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f1338f = i2;
            this.f1334b = i2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001a, code lost:
        if (r2 != Integer.MIN_VALUE) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0028, code lost:
        if (r2 != Integer.MIN_VALUE) goto L15;
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m26475f(boolean z) {
        int i;
        if (z == this.f1339g) {
            return;
        }
        this.f1339g = z;
        if (!this.f1340h) {
            this.f1333a = this.f1337e;
        } else if (z) {
            int i2 = this.f1336d;
            if (i2 == Integer.MIN_VALUE) {
                i2 = this.f1337e;
            }
            this.f1333a = i2;
            i = this.f1335c;
        } else {
            int i3 = this.f1335c;
            if (i3 == Integer.MIN_VALUE) {
                i3 = this.f1337e;
            }
            this.f1333a = i3;
            i = this.f1336d;
        }
        i = this.f1338f;
        this.f1334b = i;
    }

    /* renamed from: g */
    public void m26474g(int i, int i2) {
        this.f1335c = i;
        this.f1336d = i2;
        this.f1340h = true;
        if (this.f1339g) {
            if (i2 != Integer.MIN_VALUE) {
                this.f1333a = i2;
            }
            if (i == Integer.MIN_VALUE) {
                return;
            }
            this.f1334b = i;
            return;
        }
        if (i != Integer.MIN_VALUE) {
            this.f1333a = i;
        }
        if (i2 == Integer.MIN_VALUE) {
            return;
        }
        this.f1334b = i2;
    }
}

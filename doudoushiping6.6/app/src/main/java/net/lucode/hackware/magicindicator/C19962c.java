package net.lucode.hackware.magicindicator;

import android.util.SparseArray;
import android.util.SparseBooleanArray;

/* renamed from: net.lucode.hackware.magicindicator.c */
/* loaded from: classes.dex */
public class C19962c {

    /* renamed from: a */
    private SparseBooleanArray f61303a = new SparseBooleanArray();

    /* renamed from: b */
    private SparseArray<Float> f61304b = new SparseArray<>();

    /* renamed from: c */
    private int f61305c;

    /* renamed from: d */
    private int f61306d;

    /* renamed from: e */
    private int f61307e;

    /* renamed from: f */
    private float f61308f;

    /* renamed from: g */
    private int f61309g;

    /* renamed from: h */
    private boolean f61310h;

    /* renamed from: i */
    private AbstractC19963a f61311i;

    /* renamed from: net.lucode.hackware.magicindicator.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC19963a {
        /* renamed from: a */
        void mo8602a(int i, int i2);

        /* renamed from: a */
        void mo8601a(int i, int i2, float f, boolean z);

        /* renamed from: b */
        void mo8600b(int i, int i2);

        /* renamed from: b */
        void mo8599b(int i, int i2, float f, boolean z);
    }

    /* renamed from: a */
    public void m8612a(int i, float f, int i2) {
        boolean z;
        float f2 = i + f;
        boolean z2 = this.f61308f <= f2;
        if (this.f61309g == 0) {
            for (int i3 = 0; i3 < this.f61305c; i3++) {
                if (i3 != this.f61306d) {
                    if (!this.f61303a.get(i3)) {
                        m8603e(i3);
                    }
                    if (this.f61304b.get(i3, Float.valueOf(0.0f)).floatValue() != 1.0f) {
                        m8607b(i3, 1.0f, false, true);
                    }
                }
            }
            m8611a(this.f61306d, 1.0f, false, true);
            m8604d(this.f61306d);
        } else if (f2 != this.f61308f) {
            int i4 = i + 1;
            if (f != 0.0f || !z2) {
                z = true;
            } else {
                i4 = i - 1;
                z = false;
            }
            for (int i5 = 0; i5 < this.f61305c; i5++) {
                if (!(i5 == i || i5 == i4 || this.f61304b.get(i5, Float.valueOf(0.0f)).floatValue() == 1.0f)) {
                    m8607b(i5, 1.0f, z2, true);
                }
            }
            if (!z) {
                float f3 = 1.0f - f;
                m8607b(i4, f3, true, false);
                m8611a(i, f3, true, false);
            } else if (z2) {
                m8607b(i, f, true, false);
                m8611a(i4, f, true, false);
            } else {
                float f4 = 1.0f - f;
                m8607b(i4, f4, false, false);
                m8611a(i, f4, false, false);
            }
        } else {
            return;
        }
        this.f61308f = f2;
    }

    /* renamed from: a */
    private void m8611a(int i, float f, boolean z, boolean z2) {
        if (this.f61310h || i == this.f61306d || this.f61309g == 1 || z2) {
            AbstractC19963a aVar = this.f61311i;
            if (aVar != null) {
                aVar.mo8601a(i, this.f61305c, f, z);
            }
            this.f61304b.put(i, Float.valueOf(1.0f - f));
        }
    }

    /* renamed from: b */
    private void m8607b(int i, float f, boolean z, boolean z2) {
        if (!(this.f61310h || i == this.f61307e || this.f61309g == 1)) {
            int i2 = this.f61306d;
            if ((!(i == i2 - 1 || i == i2 + 1) || this.f61304b.get(i, Float.valueOf(0.0f)).floatValue() == 1.0f) && !z2) {
                return;
            }
        }
        AbstractC19963a aVar = this.f61311i;
        if (aVar != null) {
            aVar.mo8599b(i, this.f61305c, f, z);
        }
        this.f61304b.put(i, Float.valueOf(f));
    }

    /* renamed from: d */
    private void m8604d(int i) {
        AbstractC19963a aVar = this.f61311i;
        if (aVar != null) {
            aVar.mo8602a(i, this.f61305c);
        }
        this.f61303a.put(i, false);
    }

    /* renamed from: e */
    private void m8603e(int i) {
        AbstractC19963a aVar = this.f61311i;
        if (aVar != null) {
            aVar.mo8600b(i, this.f61305c);
        }
        this.f61303a.put(i, true);
    }

    /* renamed from: a */
    public void m8613a(int i) {
        this.f61307e = this.f61306d;
        this.f61306d = i;
        m8604d(this.f61306d);
        for (int i2 = 0; i2 < this.f61305c; i2++) {
            if (i2 != this.f61306d && !this.f61303a.get(i2)) {
                m8603e(i2);
            }
        }
    }

    /* renamed from: b */
    public void m8608b(int i) {
        this.f61309g = i;
    }

    public void setNavigatorScrollListener(AbstractC19963a aVar) {
        this.f61311i = aVar;
    }

    /* renamed from: a */
    public void m8610a(boolean z) {
        this.f61310h = z;
    }

    /* renamed from: a */
    public int m8614a() {
        return this.f61305c;
    }

    /* renamed from: c */
    public void m8605c(int i) {
        this.f61305c = i;
        this.f61303a.clear();
        this.f61304b.clear();
    }

    /* renamed from: b */
    public int m8609b() {
        return this.f61306d;
    }

    /* renamed from: c */
    public int m8606c() {
        return this.f61309g;
    }
}

package tencent.p774y6;

import android.util.SparseBooleanArray;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.y6.q */
/* loaded from: classes.dex */
public final class ExoFlags {

    /* renamed from: a */
    public final SparseBooleanArray f26372a;

    /* compiled from: ExoFlags.java */
    /* renamed from: tencent.y6.q$b */
    /* loaded from: classes.dex */
    public static final class C6962b {

        /* renamed from: a */
        public final SparseBooleanArray f26373a = new SparseBooleanArray();

        /* renamed from: b */
        public boolean f26374b;

        /* renamed from: a */
        public C6962b m595a(int i) {
            C5817h0.m2426r(!this.f26374b);
            this.f26373a.append(i, true);
            return this;
        }

        /* renamed from: b */
        public ExoFlags m594b() {
            C5817h0.m2426r(!this.f26374b);
            this.f26374b = true;
            return new ExoFlags(this.f26373a, null);
        }
    }

    public ExoFlags(SparseBooleanArray sparseBooleanArray, C6961a aVar) {
        this.f26372a = sparseBooleanArray;
    }

    /* renamed from: a */
    public boolean m597a(int i) {
        return this.f26372a.get(i);
    }

    /* renamed from: b */
    public int m596b() {
        return this.f26372a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExoFlags)) {
            return false;
        }
        return this.f26372a.equals(((ExoFlags) obj).f26372a);
    }

    public int hashCode() {
        return this.f26372a.hashCode();
    }
}

package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.LayoutManager implements RecyclerView.AbstractC0703z.AbstractC0705b {

    /* renamed from: B */
    private BitSet f3615B;

    /* renamed from: I */
    private boolean f3620I;

    /* renamed from: J */
    private boolean f3621J;

    /* renamed from: K */
    private C0712e f3622K;

    /* renamed from: L */
    private int f3623L;

    /* renamed from: Q */
    private int[] f3628Q;

    /* renamed from: t */
    C0714f[] f3631t;

    /* renamed from: u */
    AbstractC0764o f3632u;

    /* renamed from: v */
    AbstractC0764o f3633v;

    /* renamed from: w */
    private int f3634w;

    /* renamed from: x */
    private int f3635x;

    /* renamed from: s */
    private int f3630s = -1;

    /* renamed from: z */
    boolean f3637z = false;

    /* renamed from: A */
    boolean f3614A = false;

    /* renamed from: C */
    int f3616C = -1;

    /* renamed from: D */
    int f3617D = Integer.MIN_VALUE;

    /* renamed from: G */
    C0709d f3618G = new C0709d();

    /* renamed from: H */
    private int f3619H = 2;

    /* renamed from: M */
    private final Rect f3624M = new Rect();

    /* renamed from: N */
    private final C0707b f3625N = new C0707b();

    /* renamed from: O */
    private boolean f3626O = false;

    /* renamed from: P */
    private boolean f3627P = true;

    /* renamed from: R */
    private final Runnable f3629R = new RunnableC0706a();

    /* renamed from: y */
    private final C0759k f3636y = new C0759k();

    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$a */
    /* loaded from: classes.dex */
    class RunnableC0706a implements Runnable {
        RunnableC0706a() {
            StaggeredGridLayoutManager.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.m23410d2();
        }
    }

    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$b */
    /* loaded from: classes.dex */
    public class C0707b {

        /* renamed from: a */
        int f3639a;

        /* renamed from: b */
        int f3640b;

        /* renamed from: c */
        boolean f3641c;

        /* renamed from: d */
        boolean f3642d;

        /* renamed from: e */
        boolean f3643e;

        /* renamed from: f */
        int[] f3644f;

        C0707b() {
            StaggeredGridLayoutManager.this = r1;
            m23380c();
        }

        /* renamed from: a */
        void m23382a() {
            this.f3640b = this.f3641c ? StaggeredGridLayoutManager.this.f3632u.mo23143i() : StaggeredGridLayoutManager.this.f3632u.mo23139m();
        }

        /* renamed from: b */
        void m23381b(int i) {
            this.f3640b = this.f3641c ? StaggeredGridLayoutManager.this.f3632u.mo23143i() - i : StaggeredGridLayoutManager.this.f3632u.mo23139m() + i;
        }

        /* renamed from: c */
        void m23380c() {
            this.f3639a = -1;
            this.f3640b = Integer.MIN_VALUE;
            this.f3641c = false;
            this.f3642d = false;
            this.f3643e = false;
            int[] iArr = this.f3644f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        /* renamed from: d */
        void m23379d(C0714f[] c0714fArr) {
            int length = c0714fArr.length;
            int[] iArr = this.f3644f;
            if (iArr == null || iArr.length < length) {
                this.f3644f = new int[StaggeredGridLayoutManager.this.f3631t.length];
            }
            for (int i = 0; i < length; i++) {
                this.f3644f[i] = c0714fArr[i].m23337r(Integer.MIN_VALUE);
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$c */
    /* loaded from: classes.dex */
    public static class C0708c extends RecyclerView.C0691p {

        /* renamed from: e */
        C0714f f3646e;

        /* renamed from: f */
        boolean f3647f;

        public C0708c(int i, int i2) {
            super(i, i2);
        }

        public C0708c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0708c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public C0708c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        /* renamed from: F */
        public boolean m23378F() {
            return this.f3647f;
        }

        /* renamed from: G */
        public void m23377G(boolean z) {
            this.f3647f = z;
        }
    }

    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d */
    /* loaded from: classes.dex */
    public static class C0709d {

        /* renamed from: a */
        int[] f3648a;

        /* renamed from: b */
        List<C0710a> f3649b;

        @SuppressLint({"BanParcelableUsage"})
        /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a */
        /* loaded from: classes.dex */
        public static class C0710a implements Parcelable {
            public static final Parcelable.Creator<C0710a> CREATOR = new C0711a();

            /* renamed from: a */
            int f3650a;

            /* renamed from: b */
            int f3651b;

            /* renamed from: c */
            int[] f3652c;

            /* renamed from: d */
            boolean f3653d;

            /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a */
            /* loaded from: classes.dex */
            class C0711a implements Parcelable.Creator<C0710a> {
                C0711a() {
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: a */
                public C0710a createFromParcel(Parcel parcel) {
                    return new C0710a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: b */
                public C0710a[] newArray(int i) {
                    return new C0710a[i];
                }
            }

            C0710a() {
            }

            C0710a(Parcel parcel) {
                this.f3650a = parcel.readInt();
                this.f3651b = parcel.readInt();
                this.f3653d = parcel.readInt() != 1 ? false : true;
                int readInt = parcel.readInt();
                if (readInt > 0) {
                    int[] iArr = new int[readInt];
                    this.f3652c = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            /* renamed from: l */
            int m23361l(int i) {
                int[] iArr = this.f3652c;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i];
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f3650a + ", mGapDir=" + this.f3651b + ", mHasUnwantedGapAfter=" + this.f3653d + ", mGapPerSpan=" + Arrays.toString(this.f3652c) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.f3650a);
                parcel.writeInt(this.f3651b);
                parcel.writeInt(this.f3653d ? 1 : 0);
                int[] iArr = this.f3652c;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                    return;
                }
                parcel.writeInt(iArr.length);
                parcel.writeIntArray(this.f3652c);
            }
        }

        C0709d() {
        }

        /* renamed from: i */
        private int m23368i(int i) {
            if (this.f3649b == null) {
                return -1;
            }
            C0710a m23371f = m23371f(i);
            if (m23371f != null) {
                this.f3649b.remove(m23371f);
            }
            int size = this.f3649b.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    i2 = -1;
                    break;
                } else if (this.f3649b.get(i2).f3650a >= i) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 == -1) {
                return -1;
            }
            this.f3649b.remove(i2);
            return this.f3649b.get(i2).f3650a;
        }

        /* renamed from: l */
        private void m23365l(int i, int i2) {
            List<C0710a> list = this.f3649b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                C0710a c0710a = this.f3649b.get(size);
                int i3 = c0710a.f3650a;
                if (i3 >= i) {
                    c0710a.f3650a = i3 + i2;
                }
            }
        }

        /* renamed from: m */
        private void m23364m(int i, int i2) {
            List<C0710a> list = this.f3649b;
            if (list == null) {
                return;
            }
            int i3 = i + i2;
            for (int size = list.size() - 1; size >= 0; size--) {
                C0710a c0710a = this.f3649b.get(size);
                int i4 = c0710a.f3650a;
                if (i4 >= i) {
                    if (i4 < i3) {
                        this.f3649b.remove(size);
                    } else {
                        c0710a.f3650a = i4 - i2;
                    }
                }
            }
        }

        /* renamed from: a */
        public void m23376a(C0710a c0710a) {
            if (this.f3649b == null) {
                this.f3649b = new ArrayList();
            }
            int size = this.f3649b.size();
            for (int i = 0; i < size; i++) {
                C0710a c0710a2 = this.f3649b.get(i);
                if (c0710a2.f3650a == c0710a.f3650a) {
                    this.f3649b.remove(i);
                }
                if (c0710a2.f3650a >= c0710a.f3650a) {
                    this.f3649b.add(i, c0710a);
                    return;
                }
            }
            this.f3649b.add(c0710a);
        }

        /* renamed from: b */
        void m23375b() {
            int[] iArr = this.f3648a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f3649b = null;
        }

        /* renamed from: c */
        void m23374c(int i) {
            int[] iArr = this.f3648a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i, 10) + 1];
                this.f3648a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i < iArr.length) {
            } else {
                int[] iArr3 = new int[m23362o(i)];
                this.f3648a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f3648a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        /* renamed from: d */
        int m23373d(int i) {
            List<C0710a> list = this.f3649b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.f3649b.get(size).f3650a >= i) {
                        this.f3649b.remove(size);
                    }
                }
            }
            return m23369h(i);
        }

        /* renamed from: e */
        public C0710a m23372e(int i, int i2, int i3, boolean z) {
            List<C0710a> list = this.f3649b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                C0710a c0710a = this.f3649b.get(i4);
                int i5 = c0710a.f3650a;
                if (i5 >= i2) {
                    return null;
                }
                if (i5 >= i && (i3 == 0 || c0710a.f3651b == i3 || (z && c0710a.f3653d))) {
                    return c0710a;
                }
            }
            return null;
        }

        /* renamed from: f */
        public C0710a m23371f(int i) {
            List<C0710a> list = this.f3649b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                C0710a c0710a = this.f3649b.get(size);
                if (c0710a.f3650a == i) {
                    return c0710a;
                }
            }
            return null;
        }

        /* renamed from: g */
        int m23370g(int i) {
            int[] iArr = this.f3648a;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            return iArr[i];
        }

        /* renamed from: h */
        int m23369h(int i) {
            int[] iArr = this.f3648a;
            if (iArr != null && i < iArr.length) {
                int m23368i = m23368i(i);
                if (m23368i == -1) {
                    int[] iArr2 = this.f3648a;
                    Arrays.fill(iArr2, i, iArr2.length, -1);
                    return this.f3648a.length;
                }
                int min = Math.min(m23368i + 1, this.f3648a.length);
                Arrays.fill(this.f3648a, i, min, -1);
                return min;
            }
            return -1;
        }

        /* renamed from: j */
        void m23367j(int i, int i2) {
            int[] iArr = this.f3648a;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            m23374c(i3);
            int[] iArr2 = this.f3648a;
            System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
            Arrays.fill(this.f3648a, i, i3, -1);
            m23365l(i, i2);
        }

        /* renamed from: k */
        void m23366k(int i, int i2) {
            int[] iArr = this.f3648a;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            m23374c(i3);
            int[] iArr2 = this.f3648a;
            System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
            int[] iArr3 = this.f3648a;
            Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
            m23364m(i, i2);
        }

        /* renamed from: n */
        void m23363n(int i, C0714f c0714f) {
            m23374c(i);
            this.f3648a[i] = c0714f.f3668e;
        }

        /* renamed from: o */
        int m23362o(int i) {
            int length = this.f3648a.length;
            while (length <= i) {
                length *= 2;
            }
            return length;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$e */
    /* loaded from: classes.dex */
    public static class C0712e implements Parcelable {
        public static final Parcelable.Creator<C0712e> CREATOR = new C0713a();

        /* renamed from: a */
        int f3654a;

        /* renamed from: b */
        int f3655b;

        /* renamed from: c */
        int f3656c;

        /* renamed from: d */
        int[] f3657d;

        /* renamed from: e */
        int f3658e;

        /* renamed from: f */
        int[] f3659f;

        /* renamed from: g */
        List<C0709d.C0710a> f3660g;

        /* renamed from: h */
        boolean f3661h;

        /* renamed from: i */
        boolean f3662i;

        /* renamed from: j */
        boolean f3663j;

        /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$e$a */
        /* loaded from: classes.dex */
        class C0713a implements Parcelable.Creator<C0712e> {
            C0713a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0712e createFromParcel(Parcel parcel) {
                return new C0712e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C0712e[] newArray(int i) {
                return new C0712e[i];
            }
        }

        public C0712e() {
        }

        C0712e(Parcel parcel) {
            this.f3654a = parcel.readInt();
            this.f3655b = parcel.readInt();
            int readInt = parcel.readInt();
            this.f3656c = readInt;
            if (readInt > 0) {
                int[] iArr = new int[readInt];
                this.f3657d = iArr;
                parcel.readIntArray(iArr);
            }
            int readInt2 = parcel.readInt();
            this.f3658e = readInt2;
            if (readInt2 > 0) {
                int[] iArr2 = new int[readInt2];
                this.f3659f = iArr2;
                parcel.readIntArray(iArr2);
            }
            boolean z = false;
            this.f3661h = parcel.readInt() == 1;
            this.f3662i = parcel.readInt() == 1;
            this.f3663j = parcel.readInt() == 1 ? true : z;
            this.f3660g = parcel.readArrayList(C0709d.C0710a.class.getClassLoader());
        }

        public C0712e(C0712e c0712e) {
            this.f3656c = c0712e.f3656c;
            this.f3654a = c0712e.f3654a;
            this.f3655b = c0712e.f3655b;
            this.f3657d = c0712e.f3657d;
            this.f3658e = c0712e.f3658e;
            this.f3659f = c0712e.f3659f;
            this.f3661h = c0712e.f3661h;
            this.f3662i = c0712e.f3662i;
            this.f3663j = c0712e.f3663j;
            this.f3660g = c0712e.f3660g;
        }

        /* renamed from: C */
        void m23358C() {
            this.f3657d = null;
            this.f3656c = 0;
            this.f3658e = 0;
            this.f3659f = null;
            this.f3660g = null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* renamed from: l */
        void m23357l() {
            this.f3657d = null;
            this.f3656c = 0;
            this.f3654a = -1;
            this.f3655b = -1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f3654a);
            parcel.writeInt(this.f3655b);
            parcel.writeInt(this.f3656c);
            if (this.f3656c > 0) {
                parcel.writeIntArray(this.f3657d);
            }
            parcel.writeInt(this.f3658e);
            if (this.f3658e > 0) {
                parcel.writeIntArray(this.f3659f);
            }
            parcel.writeInt(this.f3661h ? 1 : 0);
            parcel.writeInt(this.f3662i ? 1 : 0);
            parcel.writeInt(this.f3663j ? 1 : 0);
            parcel.writeList(this.f3660g);
        }
    }

    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$f */
    /* loaded from: classes.dex */
    public class C0714f {

        /* renamed from: a */
        ArrayList<View> f3664a = new ArrayList<>();

        /* renamed from: b */
        int f3665b = Integer.MIN_VALUE;

        /* renamed from: c */
        int f3666c = Integer.MIN_VALUE;

        /* renamed from: d */
        int f3667d = 0;

        /* renamed from: e */
        final int f3668e;

        C0714f(int i) {
            StaggeredGridLayoutManager.this = r1;
            this.f3668e = i;
        }

        /* renamed from: a */
        void m23354a(View view) {
            C0708c m23339p = m23339p(view);
            m23339p.f3646e = this;
            this.f3664a.add(view);
            this.f3666c = Integer.MIN_VALUE;
            if (this.f3664a.size() == 1) {
                this.f3665b = Integer.MIN_VALUE;
            }
            if (m23339p.m23533D() || m23339p.m23534C()) {
                this.f3667d += StaggeredGridLayoutManager.this.f3632u.mo23147e(view);
            }
        }

        /* renamed from: b */
        void m23353b(boolean z, int i) {
            int m23341n = z ? m23341n(Integer.MIN_VALUE) : m23337r(Integer.MIN_VALUE);
            m23350e();
            if (m23341n == Integer.MIN_VALUE) {
                return;
            }
            if (z && m23341n < StaggeredGridLayoutManager.this.f3632u.mo23143i()) {
                return;
            }
            if (!z && m23341n > StaggeredGridLayoutManager.this.f3632u.mo23139m()) {
                return;
            }
            if (i != Integer.MIN_VALUE) {
                m23341n += i;
            }
            this.f3666c = m23341n;
            this.f3665b = m23341n;
        }

        /* renamed from: c */
        void m23352c() {
            C0709d.C0710a m23371f;
            ArrayList<View> arrayList = this.f3664a;
            View view = arrayList.get(arrayList.size() - 1);
            C0708c m23339p = m23339p(view);
            this.f3666c = StaggeredGridLayoutManager.this.f3632u.mo23148d(view);
            if (!m23339p.f3647f || (m23371f = StaggeredGridLayoutManager.this.f3618G.m23371f(m23339p.m23531l())) == null || m23371f.f3651b != 1) {
                return;
            }
            this.f3666c += m23371f.m23361l(this.f3668e);
        }

        /* renamed from: d */
        void m23351d() {
            C0709d.C0710a m23371f;
            View view = this.f3664a.get(0);
            C0708c m23339p = m23339p(view);
            this.f3665b = StaggeredGridLayoutManager.this.f3632u.mo23145g(view);
            if (!m23339p.f3647f || (m23371f = StaggeredGridLayoutManager.this.f3618G.m23371f(m23339p.m23531l())) == null || m23371f.f3651b != -1) {
                return;
            }
            this.f3665b -= m23371f.m23361l(this.f3668e);
        }

        /* renamed from: e */
        void m23350e() {
            this.f3664a.clear();
            m23336s();
            this.f3667d = 0;
        }

        /* renamed from: f */
        public int m23349f() {
            int i;
            int size;
            if (StaggeredGridLayoutManager.this.f3637z) {
                i = this.f3664a.size() - 1;
                size = -1;
            } else {
                i = 0;
                size = this.f3664a.size();
            }
            return m23345j(i, size, true);
        }

        /* renamed from: g */
        public int m23348g() {
            int size;
            int i;
            if (StaggeredGridLayoutManager.this.f3637z) {
                size = 0;
                i = this.f3664a.size();
            } else {
                size = this.f3664a.size() - 1;
                i = -1;
            }
            return m23344k(size, i, true);
        }

        /* renamed from: h */
        public int m23347h() {
            int size;
            int i;
            if (StaggeredGridLayoutManager.this.f3637z) {
                size = 0;
                i = this.f3664a.size();
            } else {
                size = this.f3664a.size() - 1;
                i = -1;
            }
            return m23345j(size, i, true);
        }

        /* renamed from: i */
        int m23346i(int i, int i2, boolean z, boolean z2, boolean z3) {
            int mo23139m = StaggeredGridLayoutManager.this.f3632u.mo23139m();
            int mo23143i = StaggeredGridLayoutManager.this.f3632u.mo23143i();
            int i3 = i2 > i ? 1 : -1;
            while (i != i2) {
                View view = this.f3664a.get(i);
                int mo23145g = StaggeredGridLayoutManager.this.f3632u.mo23145g(view);
                int mo23148d = StaggeredGridLayoutManager.this.f3632u.mo23148d(view);
                boolean z4 = false;
                boolean z5 = !z3 ? mo23145g < mo23143i : mo23145g <= mo23143i;
                if (!z3 ? mo23148d > mo23139m : mo23148d >= mo23139m) {
                    z4 = true;
                }
                if (z5 && z4) {
                    if (!z || !z2) {
                        if (!z2 && mo23145g >= mo23139m && mo23148d <= mo23143i) {
                        }
                        return StaggeredGridLayoutManager.this.m23605o0(view);
                    } else if (mo23145g >= mo23139m && mo23148d <= mo23143i) {
                        return StaggeredGridLayoutManager.this.m23605o0(view);
                    }
                }
                i += i3;
            }
            return -1;
        }

        /* renamed from: j */
        int m23345j(int i, int i2, boolean z) {
            return m23346i(i, i2, false, false, z);
        }

        /* renamed from: k */
        int m23344k(int i, int i2, boolean z) {
            return m23346i(i, i2, z, true, false);
        }

        /* renamed from: l */
        public int m23343l() {
            return this.f3667d;
        }

        /* renamed from: m */
        int m23342m() {
            int i = this.f3666c;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            m23352c();
            return this.f3666c;
        }

        /* renamed from: n */
        int m23341n(int i) {
            int i2 = this.f3666c;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f3664a.size() == 0) {
                return i;
            }
            m23352c();
            return this.f3666c;
        }

        /* renamed from: o */
        public View m23340o(int i, int i2) {
            View view = null;
            if (i2 != -1) {
                int size = this.f3664a.size() - 1;
                while (size >= 0) {
                    View view2 = this.f3664a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f3637z && staggeredGridLayoutManager.m23605o0(view2) >= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f3637z && staggeredGridLayoutManager2.m23605o0(view2) <= i) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = this.f3664a.size();
                int i3 = 0;
                while (i3 < size2) {
                    View view3 = this.f3664a.get(i3);
                    StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager3.f3637z && staggeredGridLayoutManager3.m23605o0(view3) <= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager4.f3637z && staggeredGridLayoutManager4.m23605o0(view3) >= i) || !view3.hasFocusable()) {
                        break;
                    }
                    i3++;
                    view = view3;
                }
            }
            return view;
        }

        /* renamed from: p */
        C0708c m23339p(View view) {
            return (C0708c) view.getLayoutParams();
        }

        /* renamed from: q */
        int m23338q() {
            int i = this.f3665b;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            m23351d();
            return this.f3665b;
        }

        /* renamed from: r */
        int m23337r(int i) {
            int i2 = this.f3665b;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f3664a.size() == 0) {
                return i;
            }
            m23351d();
            return this.f3665b;
        }

        /* renamed from: s */
        void m23336s() {
            this.f3665b = Integer.MIN_VALUE;
            this.f3666c = Integer.MIN_VALUE;
        }

        /* renamed from: t */
        void m23335t(int i) {
            int i2 = this.f3665b;
            if (i2 != Integer.MIN_VALUE) {
                this.f3665b = i2 + i;
            }
            int i3 = this.f3666c;
            if (i3 != Integer.MIN_VALUE) {
                this.f3666c = i3 + i;
            }
        }

        /* renamed from: u */
        void m23334u() {
            int size = this.f3664a.size();
            View remove = this.f3664a.remove(size - 1);
            C0708c m23339p = m23339p(remove);
            m23339p.f3646e = null;
            if (m23339p.m23533D() || m23339p.m23534C()) {
                this.f3667d -= StaggeredGridLayoutManager.this.f3632u.mo23147e(remove);
            }
            if (size == 1) {
                this.f3665b = Integer.MIN_VALUE;
            }
            this.f3666c = Integer.MIN_VALUE;
        }

        /* renamed from: v */
        void m23333v() {
            View remove = this.f3664a.remove(0);
            C0708c m23339p = m23339p(remove);
            m23339p.f3646e = null;
            if (this.f3664a.size() == 0) {
                this.f3666c = Integer.MIN_VALUE;
            }
            if (m23339p.m23533D() || m23339p.m23534C()) {
                this.f3667d -= StaggeredGridLayoutManager.this.f3632u.mo23147e(remove);
            }
            this.f3665b = Integer.MIN_VALUE;
        }

        /* renamed from: w */
        void m23332w(View view) {
            C0708c m23339p = m23339p(view);
            m23339p.f3646e = this;
            this.f3664a.add(0, view);
            this.f3665b = Integer.MIN_VALUE;
            if (this.f3664a.size() == 1) {
                this.f3666c = Integer.MIN_VALUE;
            }
            if (m23339p.m23533D() || m23339p.m23534C()) {
                this.f3667d += StaggeredGridLayoutManager.this.f3632u.mo23147e(view);
            }
        }

        /* renamed from: x */
        void m23331x(int i) {
            this.f3665b = i;
            this.f3666c = i;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        RecyclerView.LayoutManager.Properties m23602p0 = RecyclerView.LayoutManager.m23602p0(context, attributeSet, i, i2);
        m23426V2(m23602p0.orientation);
        m23422X2(m23602p0.spanCount);
        m23424W2(m23602p0.reverseLayout);
        m23399l2();
    }

    /* renamed from: A2 */
    private int m23453A2(int i) {
        int m23337r = this.f3631t[0].m23337r(i);
        for (int i2 = 1; i2 < this.f3630s; i2++) {
            int m23337r2 = this.f3631t[i2].m23337r(i);
            if (m23337r2 < m23337r) {
                m23337r = m23337r2;
            }
        }
        return m23337r;
    }

    /* renamed from: B2 */
    private C0714f m23452B2(C0759k c0759k) {
        int i;
        int i2;
        int i3 = -1;
        if (m23441L2(c0759k.f3838e)) {
            i = this.f3630s - 1;
            i2 = -1;
        } else {
            i = 0;
            i3 = this.f3630s;
            i2 = 1;
        }
        C0714f c0714f = null;
        if (c0759k.f3838e == 1) {
            int i4 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            int mo23139m = this.f3632u.mo23139m();
            while (i != i3) {
                C0714f c0714f2 = this.f3631t[i];
                int m23341n = c0714f2.m23341n(mo23139m);
                if (m23341n < i4) {
                    c0714f = c0714f2;
                    i4 = m23341n;
                }
                i += i2;
            }
            return c0714f;
        }
        int i5 = Integer.MIN_VALUE;
        int mo23143i = this.f3632u.mo23143i();
        while (i != i3) {
            C0714f c0714f3 = this.f3631t[i];
            int m23337r = c0714f3.m23337r(mo23143i);
            if (m23337r > i5) {
                c0714f = c0714f3;
                i5 = m23337r;
            }
            i += i2;
        }
        return c0714f;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003c  */
    /* renamed from: E2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m23449E2(int i, int i2, int i3) {
        int i4;
        int i5;
        int m23387w2 = this.f3614A ? m23387w2() : m23388v2();
        if (i3 != 8) {
            i4 = i + i2;
        } else if (i >= i2) {
            i4 = i + 1;
            i5 = i2;
            this.f3618G.m23369h(i5);
            if (i3 != 1) {
                this.f3618G.m23367j(i, i2);
            } else if (i3 == 2) {
                this.f3618G.m23366k(i, i2);
            } else if (i3 == 8) {
                this.f3618G.m23366k(i, 1);
                this.f3618G.m23367j(i2, 1);
            }
            if (i4 > m23387w2) {
                return;
            }
            if (i5 > (this.f3614A ? m23388v2() : m23387w2())) {
                return;
            }
            m23669D1();
            return;
        } else {
            i4 = i2 + 1;
        }
        i5 = i;
        this.f3618G.m23369h(i5);
        if (i3 != 1) {
        }
        if (i4 > m23387w2) {
        }
    }

    /* renamed from: I2 */
    private void m23445I2(View view, int i, int i2, boolean z) {
        m23590u(view, this.f3624M);
        C0708c c0708c = (C0708c) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) c0708c).leftMargin;
        Rect rect = this.f3624M;
        int m23405f3 = m23405f3(i, i3 + rect.left, ((ViewGroup.MarginLayoutParams) c0708c).rightMargin + rect.right);
        int i4 = ((ViewGroup.MarginLayoutParams) c0708c).topMargin;
        Rect rect2 = this.f3624M;
        int m23405f32 = m23405f3(i2, i4 + rect2.top, ((ViewGroup.MarginLayoutParams) c0708c).bottomMargin + rect2.bottom);
        if (z ? m23640S1(view, m23405f3, m23405f32, c0708c) : m23644Q1(view, m23405f3, m23405f32, c0708c)) {
            view.measure(m23405f3, m23405f32);
        }
    }

    /* renamed from: J2 */
    private void m23444J2(View view, C0708c c0708c, boolean z) {
        int m23635V;
        int m23635V2;
        if (c0708c.f3647f) {
            if (this.f3634w != 1) {
                m23445I2(view, RecyclerView.LayoutManager.m23635V(m23587v0(), m23585w0(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) c0708c).width, true), this.f3623L, z);
                return;
            }
            m23635V = this.f3623L;
        } else if (this.f3634w != 1) {
            m23635V = RecyclerView.LayoutManager.m23635V(m23587v0(), m23585w0(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) c0708c).width, true);
            m23635V2 = RecyclerView.LayoutManager.m23635V(this.f3635x, m23617i0(), 0, ((ViewGroup.MarginLayoutParams) c0708c).height, false);
            m23445I2(view, m23635V, m23635V2, z);
        } else {
            m23635V = RecyclerView.LayoutManager.m23635V(this.f3635x, m23585w0(), 0, ((ViewGroup.MarginLayoutParams) c0708c).width, false);
        }
        m23635V2 = RecyclerView.LayoutManager.m23635V(m23618h0(), m23617i0(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) c0708c).height, true);
        m23445I2(view, m23635V, m23635V2, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x014b, code lost:
        if (m23410d2() != false) goto L83;
     */
    /* renamed from: K2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m23443K2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, boolean z) {
        C0712e c0712e;
        C0707b c0707b = this.f3625N;
        if (!(this.f3622K == null && this.f3616C == -1) && c0669a0.m23576b() == 0) {
            m23588u1(c0698v);
            c0707b.m23380c();
            return;
        }
        boolean z2 = true;
        boolean z3 = (c0707b.f3643e && this.f3616C == -1 && this.f3622K == null) ? false : true;
        if (z3) {
            c0707b.m23380c();
            if (this.f3622K != null) {
                m23421Y1(c0707b);
            } else {
                m23430S2();
                c0707b.f3641c = this.f3614A;
            }
            m23413b3(c0669a0, c0707b);
            c0707b.f3643e = true;
        }
        if (this.f3622K == null && this.f3616C == -1 && (c0707b.f3641c != this.f3620I || m23446H2() != this.f3621J)) {
            this.f3618G.m23375b();
            c0707b.f3642d = true;
        }
        if (m23638U() > 0 && ((c0712e = this.f3622K) == null || c0712e.f3656c < 1)) {
            if (c0707b.f3642d) {
                for (int i = 0; i < this.f3630s; i++) {
                    this.f3631t[i].m23350e();
                    int i2 = c0707b.f3640b;
                    if (i2 != Integer.MIN_VALUE) {
                        this.f3631t[i].m23331x(i2);
                    }
                }
            } else if (z3 || this.f3625N.f3644f == null) {
                for (int i3 = 0; i3 < this.f3630s; i3++) {
                    this.f3631t[i3].m23353b(this.f3614A, c0707b.f3640b);
                }
                this.f3625N.m23379d(this.f3631t);
            } else {
                for (int i4 = 0; i4 < this.f3630s; i4++) {
                    C0714f c0714f = this.f3631t[i4];
                    c0714f.m23350e();
                    c0714f.m23331x(this.f3625N.f3644f[i4]);
                }
            }
        }
        m23663H(c0698v);
        this.f3636y.f3834a = false;
        this.f3626O = false;
        m23409d3(this.f3633v.mo23138n());
        m23411c3(c0707b.f3639a, c0669a0);
        if (c0707b.f3641c) {
            m23427U2(-1);
            m23398m2(c0698v, this.f3636y, c0669a0);
            m23427U2(1);
        } else {
            m23427U2(1);
            m23398m2(c0698v, this.f3636y, c0669a0);
            m23427U2(-1);
        }
        C0759k c0759k = this.f3636y;
        c0759k.f3836c = c0707b.f3639a + c0759k.f3837d;
        m23398m2(c0698v, c0759k, c0669a0);
        m23432R2();
        if (m23638U() > 0) {
            if (this.f3614A) {
                m23390t2(c0698v, c0669a0, true);
                m23389u2(c0698v, c0669a0, false);
            } else {
                m23389u2(c0698v, c0669a0, true);
                m23390t2(c0698v, c0669a0, false);
            }
        }
        if (z && !c0669a0.m23573e()) {
            if (this.f3619H != 0 && m23638U() > 0 && (this.f3626O || m23448F2() != null)) {
                m23579y1(this.f3629R);
            }
        }
        z2 = false;
        if (c0669a0.m23573e()) {
            this.f3625N.m23380c();
        }
        this.f3620I = c0707b.f3641c;
        this.f3621J = m23446H2();
        if (!z2) {
            return;
        }
        this.f3625N.m23380c();
        m23443K2(c0698v, c0669a0, false);
    }

    /* renamed from: L2 */
    private boolean m23441L2(int i) {
        if (this.f3634w == 0) {
            return (i == -1) != this.f3614A;
        }
        return ((i == -1) == this.f3614A) == m23446H2();
    }

    /* renamed from: N2 */
    private void m23437N2(View view) {
        for (int i = this.f3630s - 1; i >= 0; i--) {
            this.f3631t[i].m23332w(view);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0010, code lost:
        if (r4.f3838e == (-1)) goto L9;
     */
    /* renamed from: O2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m23436O2(RecyclerView.C0698v c0698v, C0759k c0759k) {
        int min;
        int min2;
        if (!c0759k.f3834a || c0759k.f3842i) {
            return;
        }
        if (c0759k.f3835b != 0) {
            if (c0759k.f3838e == -1) {
                int i = c0759k.f3839f;
                int m23385y2 = i - m23385y2(i);
                if (m23385y2 >= 0) {
                    min2 = c0759k.f3840g - Math.min(m23385y2, c0759k.f3835b);
                    m23435P2(c0698v, min2);
                    return;
                }
                min2 = c0759k.f3840g;
                m23435P2(c0698v, min2);
                return;
            }
            int m23383z2 = m23383z2(c0759k.f3840g) - c0759k.f3840g;
            if (m23383z2 >= 0) {
                min = Math.min(m23383z2, c0759k.f3835b) + c0759k.f3839f;
                m23433Q2(c0698v, min);
            }
            min = c0759k.f3839f;
            m23433Q2(c0698v, min);
        }
    }

    /* renamed from: P2 */
    private void m23435P2(RecyclerView.C0698v c0698v, int i) {
        for (int m23638U = m23638U() - 1; m23638U >= 0; m23638U--) {
            View m23639T = m23639T(m23638U);
            if (this.f3632u.mo23145g(m23639T) < i || this.f3632u.mo23136q(m23639T) < i) {
                return;
            }
            C0708c c0708c = (C0708c) m23639T.getLayoutParams();
            if (c0708c.f3647f) {
                for (int i2 = 0; i2 < this.f3630s; i2++) {
                    if (this.f3631t[i2].f3664a.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.f3630s; i3++) {
                    this.f3631t[i3].m23334u();
                }
            } else if (c0708c.f3646e.f3664a.size() == 1) {
                return;
            } else {
                c0708c.f3646e.m23334u();
            }
            m23584w1(m23639T, c0698v);
        }
    }

    /* renamed from: Q2 */
    private void m23433Q2(RecyclerView.C0698v c0698v, int i) {
        while (m23638U() > 0) {
            View m23639T = m23639T(0);
            if (this.f3632u.mo23148d(m23639T) > i || this.f3632u.mo23137p(m23639T) > i) {
                return;
            }
            C0708c c0708c = (C0708c) m23639T.getLayoutParams();
            if (c0708c.f3647f) {
                for (int i2 = 0; i2 < this.f3630s; i2++) {
                    if (this.f3631t[i2].f3664a.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.f3630s; i3++) {
                    this.f3631t[i3].m23333v();
                }
            } else if (c0708c.f3646e.f3664a.size() == 1) {
                return;
            } else {
                c0708c.f3646e.m23333v();
            }
            m23584w1(m23639T, c0698v);
        }
    }

    /* renamed from: R2 */
    private void m23432R2() {
        if (this.f3633v.mo23141k() == 1073741824) {
            return;
        }
        float f = 0.0f;
        int m23638U = m23638U();
        for (int i = 0; i < m23638U; i++) {
            View m23639T = m23639T(i);
            float mo23147e = this.f3633v.mo23147e(m23639T);
            if (mo23147e >= f) {
                if (((C0708c) m23639T.getLayoutParams()).m23378F()) {
                    mo23147e = (mo23147e * 1.0f) / this.f3630s;
                }
                f = Math.max(f, mo23147e);
            }
        }
        int i2 = this.f3635x;
        int round = Math.round(f * this.f3630s);
        if (this.f3633v.mo23141k() == Integer.MIN_VALUE) {
            round = Math.min(round, this.f3633v.mo23138n());
        }
        m23409d3(round);
        if (this.f3635x == i2) {
            return;
        }
        for (int i3 = 0; i3 < m23638U; i3++) {
            View m23639T2 = m23639T(i3);
            C0708c c0708c = (C0708c) m23639T2.getLayoutParams();
            if (!c0708c.f3647f) {
                if (!m23446H2() || this.f3634w != 1) {
                    int i4 = c0708c.f3646e.f3668e;
                    int i5 = this.f3634w;
                    int i6 = (this.f3635x * i4) - (i4 * i2);
                    if (i5 == 1) {
                        m23639T2.offsetLeftAndRight(i6);
                    } else {
                        m23639T2.offsetTopAndBottom(i6);
                    }
                } else {
                    int i7 = this.f3630s;
                    int i8 = c0708c.f3646e.f3668e;
                    m23639T2.offsetLeftAndRight(((-((i7 - 1) - i8)) * this.f3635x) - ((-((i7 - 1) - i8)) * i2));
                }
            }
        }
    }

    /* renamed from: S2 */
    private void m23430S2() {
        this.f3614A = (this.f3634w == 1 || !m23446H2()) ? this.f3637z : !this.f3637z;
    }

    /* renamed from: U2 */
    private void m23427U2(int i) {
        C0759k c0759k = this.f3636y;
        c0759k.f3838e = i;
        int i2 = 1;
        if (this.f3614A != (i == -1)) {
            i2 = -1;
        }
        c0759k.f3837d = i2;
    }

    /* renamed from: X1 */
    private void m23423X1(View view) {
        for (int i = this.f3630s - 1; i >= 0; i--) {
            this.f3631t[i].m23354a(view);
        }
    }

    /* renamed from: Y1 */
    private void m23421Y1(C0707b c0707b) {
        boolean z;
        C0712e c0712e = this.f3622K;
        int i = c0712e.f3656c;
        if (i > 0) {
            if (i == this.f3630s) {
                for (int i2 = 0; i2 < this.f3630s; i2++) {
                    this.f3631t[i2].m23350e();
                    C0712e c0712e2 = this.f3622K;
                    int i3 = c0712e2.f3657d[i2];
                    if (i3 != Integer.MIN_VALUE) {
                        i3 += c0712e2.f3662i ? this.f3632u.mo23143i() : this.f3632u.mo23139m();
                    }
                    this.f3631t[i2].m23331x(i3);
                }
            } else {
                c0712e.m23358C();
                C0712e c0712e3 = this.f3622K;
                c0712e3.f3654a = c0712e3.f3655b;
            }
        }
        C0712e c0712e4 = this.f3622K;
        this.f3621J = c0712e4.f3663j;
        m23424W2(c0712e4.f3661h);
        m23430S2();
        C0712e c0712e5 = this.f3622K;
        int i4 = c0712e5.f3654a;
        if (i4 != -1) {
            this.f3616C = i4;
            z = c0712e5.f3662i;
        } else {
            z = this.f3614A;
        }
        c0707b.f3641c = z;
        if (c0712e5.f3658e > 1) {
            C0709d c0709d = this.f3618G;
            c0709d.f3648a = c0712e5.f3659f;
            c0709d.f3649b = c0712e5.f3660g;
        }
    }

    /* renamed from: Y2 */
    private void m23420Y2(int i, int i2) {
        for (int i3 = 0; i3 < this.f3630s; i3++) {
            if (!this.f3631t[i3].f3664a.isEmpty()) {
                m23407e3(this.f3631t[i3], i, i2);
            }
        }
    }

    /* renamed from: Z2 */
    private boolean m23418Z2(RecyclerView.C0669a0 c0669a0, C0707b c0707b) {
        boolean z = this.f3620I;
        int m23576b = c0669a0.m23576b();
        c0707b.f3639a = z ? m23391s2(m23576b) : m23397n2(m23576b);
        c0707b.f3640b = Integer.MIN_VALUE;
        return true;
    }

    /* renamed from: b2 */
    private void m23414b2(View view, C0708c c0708c, C0759k c0759k) {
        if (c0759k.f3838e == 1) {
            if (c0708c.f3647f) {
                m23423X1(view);
            } else {
                c0708c.f3646e.m23354a(view);
            }
        } else if (c0708c.f3647f) {
            m23437N2(view);
        } else {
            c0708c.f3646e.m23332w(view);
        }
    }

    /* renamed from: c2 */
    private int m23412c2(int i) {
        if (m23638U() == 0) {
            return this.f3614A ? 1 : -1;
        }
        return (i < m23388v2()) != this.f3614A ? -1 : 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    /* renamed from: c3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m23411c3(int i, RecyclerView.C0669a0 c0669a0) {
        int i2;
        int i3;
        int m23575c;
        C0759k c0759k = this.f3636y;
        boolean z = false;
        c0759k.f3835b = 0;
        c0759k.f3836c = i;
        if (!m23666F0() || (m23575c = c0669a0.m23575c()) == -1) {
            i2 = 0;
        } else {
            if (this.f3614A != (m23575c < i)) {
                i3 = this.f3632u.mo23138n();
                i2 = 0;
                if (!m23631X()) {
                    this.f3636y.f3839f = this.f3632u.mo23139m() - i3;
                    this.f3636y.f3840g = this.f3632u.mo23143i() + i2;
                } else {
                    this.f3636y.f3840g = this.f3632u.mo23144h() + i2;
                    this.f3636y.f3839f = -i3;
                }
                C0759k c0759k2 = this.f3636y;
                c0759k2.f3841h = false;
                c0759k2.f3834a = true;
                if (this.f3632u.mo23141k() == 0 && this.f3632u.mo23144h() == 0) {
                    z = true;
                }
                c0759k2.f3842i = z;
            }
            i2 = this.f3632u.mo23138n();
        }
        i3 = 0;
        if (!m23631X()) {
        }
        C0759k c0759k22 = this.f3636y;
        c0759k22.f3841h = false;
        c0759k22.f3834a = true;
        if (this.f3632u.mo23141k() == 0) {
            z = true;
        }
        c0759k22.f3842i = z;
    }

    /* renamed from: e2 */
    private boolean m23408e2(C0714f c0714f) {
        if (this.f3614A) {
            if (c0714f.m23342m() < this.f3632u.mo23143i()) {
                ArrayList<View> arrayList = c0714f.f3664a;
                return !c0714f.m23339p(arrayList.get(arrayList.size() - 1)).f3647f;
            }
        } else if (c0714f.m23338q() > this.f3632u.mo23139m()) {
            return !c0714f.m23339p(c0714f.f3664a.get(0)).f3647f;
        }
        return false;
    }

    /* renamed from: e3 */
    private void m23407e3(C0714f c0714f, int i, int i2) {
        int m23343l = c0714f.m23343l();
        if (i == -1) {
            if (c0714f.m23338q() + m23343l > i2) {
                return;
            }
        } else if (c0714f.m23342m() - m23343l < i2) {
            return;
        }
        this.f3615B.set(c0714f.f3668e, false);
    }

    /* renamed from: f2 */
    private int m23406f2(RecyclerView.C0669a0 c0669a0) {
        if (m23638U() == 0) {
            return 0;
        }
        return C0771r.m23121a(c0669a0, this.f3632u, m23395p2(!this.f3627P), m23396o2(!this.f3627P), this, this.f3627P);
    }

    /* renamed from: f3 */
    private int m23405f3(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    /* renamed from: g2 */
    private int m23404g2(RecyclerView.C0669a0 c0669a0) {
        if (m23638U() == 0) {
            return 0;
        }
        return C0771r.m23120b(c0669a0, this.f3632u, m23395p2(!this.f3627P), m23396o2(!this.f3627P), this, this.f3627P, this.f3614A);
    }

    /* renamed from: h2 */
    private int m23403h2(RecyclerView.C0669a0 c0669a0) {
        if (m23638U() == 0) {
            return 0;
        }
        return C0771r.m23119c(c0669a0, this.f3632u, m23395p2(!this.f3627P), m23396o2(!this.f3627P), this, this.f3627P);
    }

    /* renamed from: i2 */
    private int m23402i2(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.f3634w == 1) ? 1 : Integer.MIN_VALUE : this.f3634w == 0 ? 1 : Integer.MIN_VALUE : this.f3634w == 1 ? -1 : Integer.MIN_VALUE : this.f3634w == 0 ? -1 : Integer.MIN_VALUE : (this.f3634w != 1 && m23446H2()) ? -1 : 1 : (this.f3634w != 1 && m23446H2()) ? 1 : -1;
    }

    /* renamed from: j2 */
    private C0709d.C0710a m23401j2(int i) {
        C0709d.C0710a c0710a = new C0709d.C0710a();
        c0710a.f3652c = new int[this.f3630s];
        for (int i2 = 0; i2 < this.f3630s; i2++) {
            c0710a.f3652c[i2] = i - this.f3631t[i2].m23341n(i);
        }
        return c0710a;
    }

    /* renamed from: k2 */
    private C0709d.C0710a m23400k2(int i) {
        C0709d.C0710a c0710a = new C0709d.C0710a();
        c0710a.f3652c = new int[this.f3630s];
        for (int i2 = 0; i2 < this.f3630s; i2++) {
            c0710a.f3652c[i2] = this.f3631t[i2].m23337r(i) - i;
        }
        return c0710a;
    }

    /* renamed from: l2 */
    private void m23399l2() {
        this.f3632u = AbstractC0764o.m23152b(this, this.f3634w);
        this.f3633v = AbstractC0764o.m23152b(this, 1 - this.f3634w);
    }

    /* renamed from: m2 */
    private int m23398m2(RecyclerView.C0698v c0698v, C0759k c0759k, RecyclerView.C0669a0 c0669a0) {
        int i;
        C0714f c0714f;
        int mo23147e;
        int i2;
        int i3;
        int mo23147e2;
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        View view;
        int i4;
        int i5;
        boolean z = false;
        this.f3615B.set(0, this.f3630s, true);
        if (this.f3636y.f3842i) {
            i = c0759k.f3838e == 1 ? SubsamplingScaleImageView.TILE_SIZE_AUTO : Integer.MIN_VALUE;
        } else {
            i = c0759k.f3838e == 1 ? c0759k.f3840g + c0759k.f3835b : c0759k.f3839f - c0759k.f3835b;
        }
        m23420Y2(c0759k.f3838e, i);
        int mo23143i = this.f3614A ? this.f3632u.mo23143i() : this.f3632u.mo23139m();
        boolean z2 = false;
        while (c0759k.m23175a(c0669a0) && (this.f3636y.f3842i || !this.f3615B.isEmpty())) {
            View m23174b = c0759k.m23174b(c0698v);
            C0708c c0708c = (C0708c) m23174b.getLayoutParams();
            int m23531l = c0708c.m23531l();
            int m23370g = this.f3618G.m23370g(m23531l);
            boolean z3 = m23370g == -1;
            if (z3) {
                if (c0708c.f3647f) {
                    C0714f[] c0714fArr = this.f3631t;
                    char c = z ? 1 : 0;
                    char c2 = z ? 1 : 0;
                    c0714f = c0714fArr[c];
                } else {
                    c0714f = m23452B2(c0759k);
                }
                this.f3618G.m23363n(m23531l, c0714f);
            } else {
                c0714f = this.f3631t[m23370g];
            }
            C0714f c0714f2 = c0714f;
            c0708c.f3646e = c0714f2;
            if (c0759k.f3838e == 1) {
                m23606o(m23174b);
            } else {
                int i6 = z ? 1 : 0;
                int i7 = z ? 1 : 0;
                m23603p(m23174b, i6);
            }
            m23444J2(m23174b, c0708c, z);
            if (c0759k.f3838e == 1) {
                int m23386x2 = c0708c.f3647f ? m23386x2(mo23143i) : c0714f2.m23341n(mo23143i);
                int mo23147e3 = this.f3632u.mo23147e(m23174b) + m23386x2;
                if (z3 && c0708c.f3647f) {
                    C0709d.C0710a m23401j2 = m23401j2(m23386x2);
                    m23401j2.f3651b = -1;
                    m23401j2.f3650a = m23531l;
                    this.f3618G.m23376a(m23401j2);
                }
                i2 = mo23147e3;
                mo23147e = m23386x2;
            } else {
                int m23453A2 = c0708c.f3647f ? m23453A2(mo23143i) : c0714f2.m23337r(mo23143i);
                mo23147e = m23453A2 - this.f3632u.mo23147e(m23174b);
                if (z3 && c0708c.f3647f) {
                    C0709d.C0710a m23400k2 = m23400k2(m23453A2);
                    m23400k2.f3651b = 1;
                    m23400k2.f3650a = m23531l;
                    this.f3618G.m23376a(m23400k2);
                }
                i2 = m23453A2;
            }
            if (c0708c.f3647f && c0759k.f3837d == -1) {
                if (!z3) {
                    if (!(c0759k.f3838e == 1 ? m23419Z1() : m23417a2())) {
                        C0709d.C0710a m23371f = this.f3618G.m23371f(m23531l);
                        if (m23371f != null) {
                            m23371f.f3653d = true;
                        }
                    }
                }
                this.f3626O = true;
            }
            m23414b2(m23174b, c0708c, c0759k);
            if (!m23446H2() || this.f3634w != 1) {
                int mo23139m = c0708c.f3647f ? this.f3633v.mo23139m() : (c0714f2.f3668e * this.f3635x) + this.f3633v.mo23139m();
                i3 = mo23139m;
                mo23147e2 = this.f3633v.mo23147e(m23174b) + mo23139m;
            } else {
                int mo23143i2 = c0708c.f3647f ? this.f3633v.mo23143i() : this.f3633v.mo23143i() - (((this.f3630s - 1) - c0714f2.f3668e) * this.f3635x);
                mo23147e2 = mo23143i2;
                i3 = mo23143i2 - this.f3633v.mo23147e(m23174b);
            }
            if (this.f3634w == 1) {
                staggeredGridLayoutManager = this;
                view = m23174b;
                i4 = i3;
                i3 = mo23147e;
                i5 = mo23147e2;
            } else {
                staggeredGridLayoutManager = this;
                view = m23174b;
                i4 = mo23147e;
                i5 = i2;
                i2 = mo23147e2;
            }
            staggeredGridLayoutManager.m23660I0(view, i4, i3, i5, i2);
            if (c0708c.f3647f) {
                m23420Y2(this.f3636y.f3838e, i);
            } else {
                m23407e3(c0714f2, this.f3636y.f3838e, i);
            }
            m23436O2(c0698v, this.f3636y);
            if (this.f3636y.f3841h && m23174b.hasFocusable()) {
                if (c0708c.f3647f) {
                    this.f3615B.clear();
                } else {
                    this.f3615B.set(c0714f2.f3668e, false);
                    z2 = true;
                    z = false;
                }
            }
            z2 = true;
            z = false;
        }
        if (!z2) {
            m23436O2(c0698v, this.f3636y);
        }
        int mo23139m2 = this.f3636y.f3838e == -1 ? this.f3632u.mo23139m() - m23453A2(this.f3632u.mo23139m()) : m23386x2(this.f3632u.mo23143i()) - this.f3632u.mo23143i();
        if (mo23139m2 > 0) {
            return Math.min(c0759k.f3835b, mo23139m2);
        }
        return 0;
    }

    /* renamed from: n2 */
    private int m23397n2(int i) {
        int m23638U = m23638U();
        for (int i2 = 0; i2 < m23638U; i2++) {
            int m23605o0 = m23605o0(m23639T(i2));
            if (m23605o0 >= 0 && m23605o0 < i) {
                return m23605o0;
            }
        }
        return 0;
    }

    /* renamed from: s2 */
    private int m23391s2(int i) {
        for (int m23638U = m23638U() - 1; m23638U >= 0; m23638U--) {
            int m23605o0 = m23605o0(m23639T(m23638U));
            if (m23605o0 >= 0 && m23605o0 < i) {
                return m23605o0;
            }
        }
        return 0;
    }

    /* renamed from: t2 */
    private void m23390t2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, boolean z) {
        int mo23143i;
        int m23386x2 = m23386x2(Integer.MIN_VALUE);
        if (m23386x2 != Integer.MIN_VALUE && (mo23143i = this.f3632u.mo23143i() - m23386x2) > 0) {
            int i = mo23143i - (-m23428T2(-mo23143i, c0698v, c0669a0));
            if (!z || i <= 0) {
                return;
            }
            this.f3632u.mo23135r(i);
        }
    }

    /* renamed from: u2 */
    private void m23389u2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, boolean z) {
        int mo23139m;
        int m23453A2 = m23453A2(SubsamplingScaleImageView.TILE_SIZE_AUTO);
        if (m23453A2 != Integer.MAX_VALUE && (mo23139m = m23453A2 - this.f3632u.mo23139m()) > 0) {
            int m23428T2 = mo23139m - m23428T2(mo23139m, c0698v, c0669a0);
            if (!z || m23428T2 <= 0) {
                return;
            }
            this.f3632u.mo23135r(-m23428T2);
        }
    }

    /* renamed from: x2 */
    private int m23386x2(int i) {
        int m23341n = this.f3631t[0].m23341n(i);
        for (int i2 = 1; i2 < this.f3630s; i2++) {
            int m23341n2 = this.f3631t[i2].m23341n(i);
            if (m23341n2 > m23341n) {
                m23341n = m23341n2;
            }
        }
        return m23341n;
    }

    /* renamed from: y2 */
    private int m23385y2(int i) {
        int m23337r = this.f3631t[0].m23337r(i);
        for (int i2 = 1; i2 < this.f3630s; i2++) {
            int m23337r2 = this.f3631t[i2].m23337r(i);
            if (m23337r2 > m23337r) {
                m23337r = m23337r2;
            }
        }
        return m23337r;
    }

    /* renamed from: z2 */
    private int m23383z2(int i) {
        int m23341n = this.f3631t[0].m23341n(i);
        for (int i2 = 1; i2 < this.f3630s; i2++) {
            int m23341n2 = this.f3631t[i2].m23341n(i);
            if (m23341n2 < m23341n) {
                m23341n = m23341n2;
            }
        }
        return m23341n;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: B */
    public int mo10739B(RecyclerView.C0669a0 c0669a0) {
        return m23406f2(c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: C */
    public int mo10737C(RecyclerView.C0669a0 c0669a0) {
        return m23404g2(c0669a0);
    }

    /* renamed from: C2 */
    public int m23451C2() {
        return this.f3634w;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: D */
    public int mo10735D(RecyclerView.C0669a0 c0669a0) {
        return m23403h2(c0669a0);
    }

    /* renamed from: D2 */
    public int m23450D2() {
        return this.f3630s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: E */
    public int mo10733E(RecyclerView.C0669a0 c0669a0) {
        return m23406f2(c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: F */
    public int mo10730F(RecyclerView.C0669a0 c0669a0) {
        return m23404g2(c0669a0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0074, code lost:
        if (r10 == r11) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008a, code lost:
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0088, code lost:
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0086, code lost:
        if (r10 == r11) goto L45;
     */
    /* renamed from: F2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    View m23448F2() {
        int i;
        int i2;
        boolean z;
        int m23638U = m23638U() - 1;
        BitSet bitSet = new BitSet(this.f3630s);
        bitSet.set(0, this.f3630s, true);
        int i3 = -1;
        char c = (this.f3634w != 1 || !m23446H2()) ? (char) 65535 : (char) 1;
        if (this.f3614A) {
            i = -1;
        } else {
            i = m23638U + 1;
            m23638U = 0;
        }
        if (m23638U < i) {
            i3 = 1;
        }
        while (m23638U != i) {
            View m23639T = m23639T(m23638U);
            C0708c c0708c = (C0708c) m23639T.getLayoutParams();
            if (bitSet.get(c0708c.f3646e.f3668e)) {
                if (m23408e2(c0708c.f3646e)) {
                    return m23639T;
                }
                bitSet.clear(c0708c.f3646e.f3668e);
            }
            if (!c0708c.f3647f && (i2 = m23638U + i3) != i) {
                View m23639T2 = m23639T(i2);
                if (this.f3614A) {
                    int mo23148d = this.f3632u.mo23148d(m23639T);
                    int mo23148d2 = this.f3632u.mo23148d(m23639T2);
                    if (mo23148d < mo23148d2) {
                        return m23639T;
                    }
                } else {
                    int mo23145g = this.f3632u.mo23145g(m23639T);
                    int mo23145g2 = this.f3632u.mo23145g(m23639T2);
                    if (mo23145g > mo23145g2) {
                        return m23639T;
                    }
                }
                if (!z) {
                    continue;
                } else {
                    if ((c0708c.f3646e.f3668e - ((C0708c) m23639T2.getLayoutParams()).f3646e.f3668e < 0) != (c < 0)) {
                        return m23639T;
                    }
                }
            }
            m23638U += i3;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G */
    public int mo10728G(RecyclerView.C0669a0 c0669a0) {
        return m23403h2(c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G1 */
    public int mo5196G1(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        return m23428T2(i, c0698v, c0669a0);
    }

    /* renamed from: G2 */
    public void m23447G2() {
        this.f3618G.m23375b();
        m23669D1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: H1 */
    public void mo5319H1(int i) {
        C0712e c0712e = this.f3622K;
        if (c0712e != null && c0712e.f3654a != i) {
            c0712e.m23357l();
        }
        this.f3616C = i;
        this.f3617D = Integer.MIN_VALUE;
        m23669D1();
    }

    /* renamed from: H2 */
    boolean m23446H2() {
        return m23613k0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: I1 */
    public int mo5195I1(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        return m23428T2(i, c0698v, c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: L0 */
    public void mo23442L0(int i) {
        super.mo23442L0(i);
        for (int i2 = 0; i2 < this.f3630s; i2++) {
            this.f3631t[i2].m23335t(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: M0 */
    public void mo23440M0(int i) {
        super.mo23440M0(i);
        for (int i2 = 0; i2 < this.f3630s; i2++) {
            this.f3631t[i2].m23335t(i);
        }
    }

    /* renamed from: M2 */
    void m23439M2(int i, RecyclerView.C0669a0 c0669a0) {
        int m23388v2;
        int i2;
        if (i > 0) {
            m23388v2 = m23387w2();
            i2 = 1;
        } else {
            m23388v2 = m23388v2();
            i2 = -1;
        }
        this.f3636y.f3834a = true;
        m23411c3(m23388v2, c0669a0);
        m23427U2(i2);
        C0759k c0759k = this.f3636y;
        c0759k.f3836c = m23388v2 + c0759k.f3837d;
        c0759k.f3835b = Math.abs(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: N0 */
    public void mo5318N0(RecyclerView.AbstractC0679h abstractC0679h, RecyclerView.AbstractC0679h abstractC0679h2) {
        this.f3618G.m23375b();
        for (int i = 0; i < this.f3630s; i++) {
            this.f3631t[i].m23350e();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: N1 */
    public void mo23438N1(Rect rect, int i, int i2) {
        int m23581y;
        int m23581y2;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.f3634w == 1) {
            m23581y2 = RecyclerView.LayoutManager.m23581y(i2, rect.height() + paddingTop, m23609m0());
            m23581y = RecyclerView.LayoutManager.m23581y(i, (this.f3635x * this.f3630s) + paddingLeft, m23607n0());
        } else {
            m23581y = RecyclerView.LayoutManager.m23581y(i, rect.width() + paddingLeft, m23607n0());
            m23581y2 = RecyclerView.LayoutManager.m23581y(i2, (this.f3635x * this.f3630s) + paddingTop, m23609m0());
        }
        m23650M1(m23581y, m23581y2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: O */
    public RecyclerView.C0691p mo5276O() {
        return this.f3634w == 0 ? new C0708c(-2, -1) : new C0708c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: P */
    public RecyclerView.C0691p mo10718P(Context context, AttributeSet attributeSet) {
        return new C0708c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: Q */
    public RecyclerView.C0691p mo23434Q(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0708c((ViewGroup.MarginLayoutParams) layoutParams) : new C0708c(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: R0 */
    public void mo10714R0(RecyclerView recyclerView, RecyclerView.C0698v c0698v) {
        super.mo10714R0(recyclerView, c0698v);
        m23579y1(this.f3629R);
        for (int i = 0; i < this.f3630s; i++) {
            this.f3631t[i].m23350e();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: S0 */
    public View mo23431S0(View view, int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        View m23651M;
        View m23340o;
        if (m23638U() == 0 || (m23651M = m23651M(view)) == null) {
            return null;
        }
        m23430S2();
        int m23402i2 = m23402i2(i);
        if (m23402i2 == Integer.MIN_VALUE) {
            return null;
        }
        C0708c c0708c = (C0708c) m23651M.getLayoutParams();
        boolean z = c0708c.f3647f;
        C0714f c0714f = c0708c.f3646e;
        int m23387w2 = m23402i2 == 1 ? m23387w2() : m23388v2();
        m23411c3(m23387w2, c0669a0);
        m23427U2(m23402i2);
        C0759k c0759k = this.f3636y;
        c0759k.f3836c = c0759k.f3837d + m23387w2;
        c0759k.f3835b = (int) (this.f3632u.mo23138n() * 0.33333334f);
        C0759k c0759k2 = this.f3636y;
        c0759k2.f3841h = true;
        c0759k2.f3834a = false;
        m23398m2(c0698v, c0759k2, c0669a0);
        this.f3620I = this.f3614A;
        if (!z && (m23340o = c0714f.m23340o(m23387w2, m23402i2)) != null && m23340o != m23651M) {
            return m23340o;
        }
        if (m23441L2(m23402i2)) {
            for (int i2 = this.f3630s - 1; i2 >= 0; i2--) {
                View m23340o2 = this.f3631t[i2].m23340o(m23387w2, m23402i2);
                if (m23340o2 != null && m23340o2 != m23651M) {
                    return m23340o2;
                }
            }
        } else {
            for (int i3 = 0; i3 < this.f3630s; i3++) {
                View m23340o3 = this.f3631t[i3].m23340o(m23387w2, m23402i2);
                if (m23340o3 != null && m23340o3 != m23651M) {
                    return m23340o3;
                }
            }
        }
        boolean z2 = (this.f3637z ^ true) == (m23402i2 == -1);
        if (!z) {
            View mo23649N = mo23649N(z2 ? c0714f.m23349f() : c0714f.m23347h());
            if (mo23649N != null && mo23649N != m23651M) {
                return mo23649N;
            }
        }
        if (m23441L2(m23402i2)) {
            for (int i4 = this.f3630s - 1; i4 >= 0; i4--) {
                if (i4 != c0714f.f3668e) {
                    C0714f[] c0714fArr = this.f3631t;
                    View mo23649N2 = mo23649N(z2 ? c0714fArr[i4].m23349f() : c0714fArr[i4].m23347h());
                    if (mo23649N2 != null && mo23649N2 != m23651M) {
                        return mo23649N2;
                    }
                }
            }
        } else {
            for (int i5 = 0; i5 < this.f3630s; i5++) {
                C0714f[] c0714fArr2 = this.f3631t;
                View mo23649N3 = mo23649N(z2 ? c0714fArr2[i5].m23349f() : c0714fArr2[i5].m23347h());
                if (mo23649N3 != null && mo23649N3 != m23651M) {
                    return mo23649N3;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: T0 */
    public void mo23429T0(AccessibilityEvent accessibilityEvent) {
        super.mo23429T0(accessibilityEvent);
        if (m23638U() > 0) {
            View m23395p2 = m23395p2(false);
            View m23396o2 = m23396o2(false);
            if (m23395p2 == null || m23396o2 == null) {
                return;
            }
            int m23605o0 = m23605o0(m23395p2);
            int m23605o02 = m23605o0(m23396o2);
            if (m23605o0 < m23605o02) {
                accessibilityEvent.setFromIndex(m23605o0);
                accessibilityEvent.setToIndex(m23605o02);
                return;
            }
            accessibilityEvent.setFromIndex(m23605o02);
            accessibilityEvent.setToIndex(m23605o0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: T1 */
    public void mo5317T1(RecyclerView recyclerView, RecyclerView.C0669a0 c0669a0, int i) {
        C0760l c0760l = new C0760l(recyclerView.getContext());
        c0760l.m23461p(i);
        m23636U1(c0760l);
    }

    /* renamed from: T2 */
    int m23428T2(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        if (m23638U() == 0 || i == 0) {
            return 0;
        }
        m23439M2(i, c0669a0);
        int m23398m2 = m23398m2(c0698v, this.f3636y, c0669a0);
        if (this.f3636y.f3835b >= m23398m2) {
            i = i < 0 ? -m23398m2 : m23398m2;
        }
        this.f3632u.mo23135r(-i);
        this.f3620I = this.f3614A;
        C0759k c0759k = this.f3636y;
        c0759k.f3835b = 0;
        m23436O2(c0698v, c0759k);
        return i;
    }

    /* renamed from: V2 */
    public void m23426V2(int i) {
        if (i == 0 || i == 1) {
            mo23393r(null);
            if (i == this.f3634w) {
                return;
            }
            this.f3634w = i;
            AbstractC0764o abstractC0764o = this.f3632u;
            this.f3632u = this.f3633v;
            this.f3633v = abstractC0764o;
            m23669D1();
            return;
        }
        throw new IllegalArgumentException("invalid orientation.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: W1 */
    public boolean mo23425W1() {
        return this.f3622K == null;
    }

    /* renamed from: W2 */
    public void m23424W2(boolean z) {
        mo23393r(null);
        C0712e c0712e = this.f3622K;
        if (c0712e != null && c0712e.f3661h != z) {
            c0712e.f3661h = z;
        }
        this.f3637z = z;
        m23669D1();
    }

    /* renamed from: X2 */
    public void m23422X2(int i) {
        mo23393r(null);
        if (i != this.f3630s) {
            m23447G2();
            this.f3630s = i;
            this.f3615B = new BitSet(this.f3630s);
            this.f3631t = new C0714f[this.f3630s];
            for (int i2 = 0; i2 < this.f3630s; i2++) {
                this.f3631t[i2] = new C0714f(i2);
            }
            m23669D1();
        }
    }

    /* renamed from: Z1 */
    boolean m23419Z1() {
        int m23341n = this.f3631t[0].m23341n(Integer.MIN_VALUE);
        for (int i = 1; i < this.f3630s; i++) {
            if (this.f3631t[i].m23341n(Integer.MIN_VALUE) != m23341n) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0703z.AbstractC0705b
    /* renamed from: a */
    public PointF mo10702a(int i) {
        int m23412c2 = m23412c2(i);
        PointF pointF = new PointF();
        if (m23412c2 == 0) {
            return null;
        }
        if (this.f3634w == 0) {
            pointF.x = m23412c2;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = m23412c2;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a1 */
    public void mo10701a1(RecyclerView recyclerView, int i, int i2) {
        m23449E2(i, i2, 1);
    }

    /* renamed from: a2 */
    boolean m23417a2() {
        int m23337r = this.f3631t[0].m23337r(Integer.MIN_VALUE);
        for (int i = 1; i < this.f3630s; i++) {
            if (this.f3631t[i].m23337r(Integer.MIN_VALUE) != m23337r) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a3 */
    boolean m23416a3(RecyclerView.C0669a0 c0669a0, C0707b c0707b) {
        int i;
        int mo23139m;
        int mo23145g;
        boolean z = false;
        if (!c0669a0.m23573e() && (i = this.f3616C) != -1) {
            if (i >= 0 && i < c0669a0.m23576b()) {
                C0712e c0712e = this.f3622K;
                if (c0712e == null || c0712e.f3654a == -1 || c0712e.f3656c < 1) {
                    View mo23649N = mo23649N(this.f3616C);
                    if (mo23649N != null) {
                        c0707b.f3639a = this.f3614A ? m23387w2() : m23388v2();
                        if (this.f3617D != Integer.MIN_VALUE) {
                            if (c0707b.f3641c) {
                                mo23139m = this.f3632u.mo23143i() - this.f3617D;
                                mo23145g = this.f3632u.mo23148d(mo23649N);
                            } else {
                                mo23139m = this.f3632u.mo23139m() + this.f3617D;
                                mo23145g = this.f3632u.mo23145g(mo23649N);
                            }
                            c0707b.f3640b = mo23139m - mo23145g;
                            return true;
                        } else if (this.f3632u.mo23147e(mo23649N) > this.f3632u.mo23138n()) {
                            c0707b.f3640b = c0707b.f3641c ? this.f3632u.mo23143i() : this.f3632u.mo23139m();
                            return true;
                        } else {
                            int mo23145g2 = this.f3632u.mo23145g(mo23649N) - this.f3632u.mo23139m();
                            if (mo23145g2 < 0) {
                                c0707b.f3640b = -mo23145g2;
                                return true;
                            }
                            int mo23143i = this.f3632u.mo23143i() - this.f3632u.mo23148d(mo23649N);
                            if (mo23143i < 0) {
                                c0707b.f3640b = mo23143i;
                                return true;
                            }
                            c0707b.f3640b = Integer.MIN_VALUE;
                        }
                    } else {
                        int i2 = this.f3616C;
                        c0707b.f3639a = i2;
                        int i3 = this.f3617D;
                        if (i3 == Integer.MIN_VALUE) {
                            if (m23412c2(i2) == 1) {
                                z = true;
                            }
                            c0707b.f3641c = z;
                            c0707b.m23382a();
                        } else {
                            c0707b.m23381b(i3);
                        }
                        c0707b.f3642d = true;
                    }
                } else {
                    c0707b.f3640b = Integer.MIN_VALUE;
                    c0707b.f3639a = this.f3616C;
                }
                return true;
            }
            this.f3616C = -1;
            this.f3617D = Integer.MIN_VALUE;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: b1 */
    public void mo23415b1(RecyclerView recyclerView) {
        this.f3618G.m23375b();
        m23669D1();
    }

    /* renamed from: b3 */
    void m23413b3(RecyclerView.C0669a0 c0669a0, C0707b c0707b) {
        if (!m23416a3(c0669a0, c0707b) && !m23418Z2(c0669a0, c0707b)) {
            c0707b.m23382a();
            c0707b.f3639a = 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: c1 */
    public void mo10698c1(RecyclerView recyclerView, int i, int i2, int i3) {
        m23449E2(i, i2, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: d1 */
    public void mo10696d1(RecyclerView recyclerView, int i, int i2) {
        m23449E2(i, i2, 2);
    }

    /* renamed from: d2 */
    boolean m23410d2() {
        int m23388v2;
        int m23387w2;
        if (m23638U() == 0 || this.f3619H == 0 || !m23580y0()) {
            return false;
        }
        if (this.f3614A) {
            m23388v2 = m23387w2();
            m23387w2 = m23388v2();
        } else {
            m23388v2 = m23388v2();
            m23387w2 = m23387w2();
        }
        if (m23388v2 == 0 && m23448F2() != null) {
            this.f3618G.m23375b();
        } else if (!this.f3626O) {
            return false;
        } else {
            int i = this.f3614A ? -1 : 1;
            int i2 = m23387w2 + 1;
            C0709d.C0710a m23372e = this.f3618G.m23372e(m23388v2, i2, i, true);
            if (m23372e == null) {
                this.f3626O = false;
                this.f3618G.m23373d(i2);
                return false;
            }
            C0709d.C0710a m23372e2 = this.f3618G.m23372e(m23388v2, m23372e.f3650a, i * (-1), true);
            if (m23372e2 == null) {
                this.f3618G.m23373d(m23372e.f3650a);
            } else {
                this.f3618G.m23373d(m23372e2.f3650a + 1);
            }
        }
        m23667E1();
        m23669D1();
        return true;
    }

    /* renamed from: d3 */
    void m23409d3(int i) {
        this.f3635x = i / this.f3630s;
        this.f3623L = View.MeasureSpec.makeMeasureSpec(i, this.f3633v.mo23141k());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: f1 */
    public void mo10692f1(RecyclerView recyclerView, int i, int i2, Object obj) {
        m23449E2(i, i2, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: g1 */
    public void mo5188g1(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        m23443K2(c0698v, c0669a0, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: h1 */
    public void mo10689h1(RecyclerView.C0669a0 c0669a0) {
        super.mo10689h1(c0669a0);
        this.f3616C = -1;
        this.f3617D = Integer.MIN_VALUE;
        this.f3622K = null;
        this.f3625N.m23380c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: l1 */
    public void mo10684l1(Parcelable parcelable) {
        if (parcelable instanceof C0712e) {
            C0712e c0712e = (C0712e) parcelable;
            this.f3622K = c0712e;
            if (this.f3616C != -1) {
                c0712e.m23357l();
                this.f3622K.m23358C();
            }
            m23669D1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: m1 */
    public Parcelable mo10682m1() {
        int m23337r;
        int mo23139m;
        int[] iArr;
        if (this.f3622K != null) {
            return new C0712e(this.f3622K);
        }
        C0712e c0712e = new C0712e();
        c0712e.f3661h = this.f3637z;
        c0712e.f3662i = this.f3620I;
        c0712e.f3663j = this.f3621J;
        C0709d c0709d = this.f3618G;
        if (c0709d == null || (iArr = c0709d.f3648a) == null) {
            c0712e.f3658e = 0;
        } else {
            c0712e.f3659f = iArr;
            c0712e.f3658e = iArr.length;
            c0712e.f3660g = c0709d.f3649b;
        }
        if (m23638U() > 0) {
            c0712e.f3654a = this.f3620I ? m23387w2() : m23388v2();
            c0712e.f3655b = m23394q2();
            int i = this.f3630s;
            c0712e.f3656c = i;
            c0712e.f3657d = new int[i];
            for (int i2 = 0; i2 < this.f3630s; i2++) {
                if (this.f3620I) {
                    m23337r = this.f3631t[i2].m23341n(Integer.MIN_VALUE);
                    if (m23337r != Integer.MIN_VALUE) {
                        mo23139m = this.f3632u.mo23143i();
                        m23337r -= mo23139m;
                        c0712e.f3657d[i2] = m23337r;
                    } else {
                        c0712e.f3657d[i2] = m23337r;
                    }
                } else {
                    m23337r = this.f3631t[i2].m23337r(Integer.MIN_VALUE);
                    if (m23337r != Integer.MIN_VALUE) {
                        mo23139m = this.f3632u.mo23139m();
                        m23337r -= mo23139m;
                        c0712e.f3657d[i2] = m23337r;
                    } else {
                        c0712e.f3657d[i2] = m23337r;
                    }
                }
            }
        } else {
            c0712e.f3654a = -1;
            c0712e.f3655b = -1;
            c0712e.f3656c = 0;
        }
        return c0712e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: n1 */
    public void mo5187n1(int i) {
        if (i == 0) {
            m23410d2();
        }
    }

    /* renamed from: o2 */
    View m23396o2(boolean z) {
        int mo23139m = this.f3632u.mo23139m();
        int mo23143i = this.f3632u.mo23143i();
        View view = null;
        for (int m23638U = m23638U() - 1; m23638U >= 0; m23638U--) {
            View m23639T = m23639T(m23638U);
            int mo23145g = this.f3632u.mo23145g(m23639T);
            int mo23148d = this.f3632u.mo23148d(m23639T);
            if (mo23148d > mo23139m && mo23145g < mo23143i) {
                if (mo23148d <= mo23143i || !z) {
                    return m23639T;
                }
                if (view == null) {
                    view = m23639T;
                }
            }
        }
        return view;
    }

    /* renamed from: p2 */
    View m23395p2(boolean z) {
        int mo23139m = this.f3632u.mo23139m();
        int mo23143i = this.f3632u.mo23143i();
        int m23638U = m23638U();
        View view = null;
        for (int i = 0; i < m23638U; i++) {
            View m23639T = m23639T(i);
            int mo23145g = this.f3632u.mo23145g(m23639T);
            if (this.f3632u.mo23148d(m23639T) > mo23139m && mo23145g < mo23143i) {
                if (mo23145g >= mo23139m || !z) {
                    return m23639T;
                }
                if (view == null) {
                    view = m23639T;
                }
            }
        }
        return view;
    }

    /* renamed from: q2 */
    int m23394q2() {
        View m23396o2 = this.f3614A ? m23396o2(true) : m23395p2(true);
        if (m23396o2 == null) {
            return -1;
        }
        return m23605o0(m23396o2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: r */
    public void mo23393r(String str) {
        if (this.f3622K == null) {
            super.mo23393r(str);
        }
    }

    /* renamed from: r2 */
    public int[] m23392r2(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f3630s];
        } else if (iArr.length < this.f3630s) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f3630s + ", array size:" + iArr.length);
        }
        for (int i = 0; i < this.f3630s; i++) {
            iArr[i] = this.f3631t[i].m23348g();
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: v */
    public boolean mo5292v() {
        return this.f3634w == 0;
    }

    /* renamed from: v2 */
    int m23388v2() {
        if (m23638U() == 0) {
            return 0;
        }
        return m23605o0(m23639T(0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: w */
    public boolean mo5270w() {
        return this.f3634w == 1;
    }

    /* renamed from: w2 */
    int m23387w2() {
        int m23638U = m23638U();
        if (m23638U == 0) {
            return 0;
        }
        return m23605o0(m23639T(m23638U - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: x */
    public boolean mo10670x(RecyclerView.C0691p c0691p) {
        return c0691p instanceof C0708c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: z */
    public void mo5186z(int i, int i2, RecyclerView.C0669a0 c0669a0, RecyclerView.LayoutManager.AbstractC0667c abstractC0667c) {
        int m23341n;
        int i3;
        if (this.f3634w != 0) {
            i = i2;
        }
        if (m23638U() == 0 || i == 0) {
            return;
        }
        m23439M2(i, c0669a0);
        int[] iArr = this.f3628Q;
        if (iArr == null || iArr.length < this.f3630s) {
            this.f3628Q = new int[this.f3630s];
        }
        int i4 = 0;
        for (int i5 = 0; i5 < this.f3630s; i5++) {
            C0759k c0759k = this.f3636y;
            if (c0759k.f3837d == -1) {
                m23341n = c0759k.f3839f;
                i3 = this.f3631t[i5].m23337r(m23341n);
            } else {
                m23341n = this.f3631t[i5].m23341n(c0759k.f3840g);
                i3 = this.f3636y.f3840g;
            }
            int i6 = m23341n - i3;
            if (i6 >= 0) {
                this.f3628Q[i4] = i6;
                i4++;
            }
        }
        Arrays.sort(this.f3628Q, 0, i4);
        for (int i7 = 0; i7 < i4 && this.f3636y.m23175a(c0669a0); i7++) {
            abstractC0667c.mo23189a(this.f3636y.f3836c, this.f3628Q[i7]);
            C0759k c0759k2 = this.f3636y;
            c0759k2.f3836c += c0759k2.f3837d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: z0 */
    public boolean mo23384z0() {
        return this.f3619H != 0;
    }
}

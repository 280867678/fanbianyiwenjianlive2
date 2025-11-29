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
    AbstractC0771o f3632u;

    /* renamed from: v */
    AbstractC0771o f3633v;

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
    private final C0766k f3636y = new C0766k();

    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$a */
    /* loaded from: classes.dex */
    class RunnableC0706a implements Runnable {
        RunnableC0706a() {
            StaggeredGridLayoutManager.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.m24444d2();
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
            m24414c();
        }

        /* renamed from: a */
        void m24416a() {
            this.f3640b = this.f3641c ? StaggeredGridLayoutManager.this.f3632u.mo24145i() : StaggeredGridLayoutManager.this.f3632u.mo24141m();
        }

        /* renamed from: b */
        void m24415b(int i) {
            this.f3640b = this.f3641c ? StaggeredGridLayoutManager.this.f3632u.mo24145i() - i : StaggeredGridLayoutManager.this.f3632u.mo24141m() + i;
        }

        /* renamed from: c */
        void m24414c() {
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
        void m24413d(C0714f[] c0714fArr) {
            int length = c0714fArr.length;
            int[] iArr = this.f3644f;
            if (iArr == null || iArr.length < length) {
                this.f3644f = new int[StaggeredGridLayoutManager.this.f3631t.length];
            }
            for (int i = 0; i < length; i++) {
                this.f3644f[i] = c0714fArr[i].m24371r(Integer.MIN_VALUE);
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
        public boolean m24412F() {
            return this.f3647f;
        }

        /* renamed from: G */
        public void m24411G(boolean z) {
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

            /* renamed from: n */
            int m24395n(int i) {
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
        private int m24402i(int i) {
            if (this.f3649b == null) {
                return -1;
            }
            C0710a m24405f = m24405f(i);
            if (m24405f != null) {
                this.f3649b.remove(m24405f);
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
        private void m24399l(int i, int i2) {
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
        private void m24398m(int i, int i2) {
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
        public void m24410a(C0710a c0710a) {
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
        void m24409b() {
            int[] iArr = this.f3648a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f3649b = null;
        }

        /* renamed from: c */
        void m24408c(int i) {
            int[] iArr = this.f3648a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i, 10) + 1];
                this.f3648a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i < iArr.length) {
            } else {
                int[] iArr3 = new int[m24396o(i)];
                this.f3648a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f3648a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        /* renamed from: d */
        int m24407d(int i) {
            List<C0710a> list = this.f3649b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.f3649b.get(size).f3650a >= i) {
                        this.f3649b.remove(size);
                    }
                }
            }
            return m24403h(i);
        }

        /* renamed from: e */
        public C0710a m24406e(int i, int i2, int i3, boolean z) {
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
        public C0710a m24405f(int i) {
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
        int m24404g(int i) {
            int[] iArr = this.f3648a;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            return iArr[i];
        }

        /* renamed from: h */
        int m24403h(int i) {
            int[] iArr = this.f3648a;
            if (iArr != null && i < iArr.length) {
                int m24402i = m24402i(i);
                if (m24402i == -1) {
                    int[] iArr2 = this.f3648a;
                    Arrays.fill(iArr2, i, iArr2.length, -1);
                    return this.f3648a.length;
                }
                int min = Math.min(m24402i + 1, this.f3648a.length);
                Arrays.fill(this.f3648a, i, min, -1);
                return min;
            }
            return -1;
        }

        /* renamed from: j */
        void m24401j(int i, int i2) {
            int[] iArr = this.f3648a;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            m24408c(i3);
            int[] iArr2 = this.f3648a;
            System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
            Arrays.fill(this.f3648a, i, i3, -1);
            m24399l(i, i2);
        }

        /* renamed from: k */
        void m24400k(int i, int i2) {
            int[] iArr = this.f3648a;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            m24408c(i3);
            int[] iArr2 = this.f3648a;
            System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
            int[] iArr3 = this.f3648a;
            Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
            m24398m(i, i2);
        }

        /* renamed from: n */
        void m24397n(int i, C0714f c0714f) {
            m24408c(i);
            this.f3648a[i] = c0714f.f3668e;
        }

        /* renamed from: o */
        int m24396o(int i) {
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
        void m24392C() {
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

        /* renamed from: n */
        void m24391n() {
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
        void m24388a(View view) {
            C0708c m24373p = m24373p(view);
            m24373p.f3646e = this;
            this.f3664a.add(view);
            this.f3666c = Integer.MIN_VALUE;
            if (this.f3664a.size() == 1) {
                this.f3665b = Integer.MIN_VALUE;
            }
            if (m24373p.m24567D() || m24373p.m24568C()) {
                this.f3667d += StaggeredGridLayoutManager.this.f3632u.mo24149e(view);
            }
        }

        /* renamed from: b */
        void m24387b(boolean z, int i) {
            int m24375n = z ? m24375n(Integer.MIN_VALUE) : m24371r(Integer.MIN_VALUE);
            m24384e();
            if (m24375n == Integer.MIN_VALUE) {
                return;
            }
            if (z && m24375n < StaggeredGridLayoutManager.this.f3632u.mo24145i()) {
                return;
            }
            if (!z && m24375n > StaggeredGridLayoutManager.this.f3632u.mo24141m()) {
                return;
            }
            if (i != Integer.MIN_VALUE) {
                m24375n += i;
            }
            this.f3666c = m24375n;
            this.f3665b = m24375n;
        }

        /* renamed from: c */
        void m24386c() {
            C0709d.C0710a m24405f;
            ArrayList<View> arrayList = this.f3664a;
            View view = arrayList.get(arrayList.size() - 1);
            C0708c m24373p = m24373p(view);
            this.f3666c = StaggeredGridLayoutManager.this.f3632u.mo24150d(view);
            if (!m24373p.f3647f || (m24405f = StaggeredGridLayoutManager.this.f3618G.m24405f(m24373p.m24565n())) == null || m24405f.f3651b != 1) {
                return;
            }
            this.f3666c += m24405f.m24395n(this.f3668e);
        }

        /* renamed from: d */
        void m24385d() {
            C0709d.C0710a m24405f;
            View view = this.f3664a.get(0);
            C0708c m24373p = m24373p(view);
            this.f3665b = StaggeredGridLayoutManager.this.f3632u.mo24147g(view);
            if (!m24373p.f3647f || (m24405f = StaggeredGridLayoutManager.this.f3618G.m24405f(m24373p.m24565n())) == null || m24405f.f3651b != -1) {
                return;
            }
            this.f3665b -= m24405f.m24395n(this.f3668e);
        }

        /* renamed from: e */
        void m24384e() {
            this.f3664a.clear();
            m24370s();
            this.f3667d = 0;
        }

        /* renamed from: f */
        public int m24383f() {
            int i;
            int size;
            if (StaggeredGridLayoutManager.this.f3637z) {
                i = this.f3664a.size() - 1;
                size = -1;
            } else {
                i = 0;
                size = this.f3664a.size();
            }
            return m24379j(i, size, true);
        }

        /* renamed from: g */
        public int m24382g() {
            int size;
            int i;
            if (StaggeredGridLayoutManager.this.f3637z) {
                size = 0;
                i = this.f3664a.size();
            } else {
                size = this.f3664a.size() - 1;
                i = -1;
            }
            return m24378k(size, i, true);
        }

        /* renamed from: h */
        public int m24381h() {
            int size;
            int i;
            if (StaggeredGridLayoutManager.this.f3637z) {
                size = 0;
                i = this.f3664a.size();
            } else {
                size = this.f3664a.size() - 1;
                i = -1;
            }
            return m24379j(size, i, true);
        }

        /* renamed from: i */
        int m24380i(int i, int i2, boolean z, boolean z2, boolean z3) {
            int mo24141m = StaggeredGridLayoutManager.this.f3632u.mo24141m();
            int mo24145i = StaggeredGridLayoutManager.this.f3632u.mo24145i();
            int i3 = i2 > i ? 1 : -1;
            while (i != i2) {
                View view = this.f3664a.get(i);
                int mo24147g = StaggeredGridLayoutManager.this.f3632u.mo24147g(view);
                int mo24150d = StaggeredGridLayoutManager.this.f3632u.mo24150d(view);
                boolean z4 = false;
                boolean z5 = !z3 ? mo24147g < mo24145i : mo24147g <= mo24145i;
                if (!z3 ? mo24150d > mo24141m : mo24150d >= mo24141m) {
                    z4 = true;
                }
                if (z5 && z4) {
                    if (!z || !z2) {
                        if (!z2 && mo24147g >= mo24141m && mo24150d <= mo24145i) {
                        }
                        return StaggeredGridLayoutManager.this.m24639o0(view);
                    } else if (mo24147g >= mo24141m && mo24150d <= mo24145i) {
                        return StaggeredGridLayoutManager.this.m24639o0(view);
                    }
                }
                i += i3;
            }
            return -1;
        }

        /* renamed from: j */
        int m24379j(int i, int i2, boolean z) {
            return m24380i(i, i2, false, false, z);
        }

        /* renamed from: k */
        int m24378k(int i, int i2, boolean z) {
            return m24380i(i, i2, z, true, false);
        }

        /* renamed from: l */
        public int m24377l() {
            return this.f3667d;
        }

        /* renamed from: m */
        int m24376m() {
            int i = this.f3666c;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            m24386c();
            return this.f3666c;
        }

        /* renamed from: n */
        int m24375n(int i) {
            int i2 = this.f3666c;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f3664a.size() == 0) {
                return i;
            }
            m24386c();
            return this.f3666c;
        }

        /* renamed from: o */
        public View m24374o(int i, int i2) {
            View view = null;
            if (i2 != -1) {
                int size = this.f3664a.size() - 1;
                while (size >= 0) {
                    View view2 = this.f3664a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f3637z && staggeredGridLayoutManager.m24639o0(view2) >= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f3637z && staggeredGridLayoutManager2.m24639o0(view2) <= i) || !view2.hasFocusable()) {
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
                    if (staggeredGridLayoutManager3.f3637z && staggeredGridLayoutManager3.m24639o0(view3) <= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager4.f3637z && staggeredGridLayoutManager4.m24639o0(view3) >= i) || !view3.hasFocusable()) {
                        break;
                    }
                    i3++;
                    view = view3;
                }
            }
            return view;
        }

        /* renamed from: p */
        C0708c m24373p(View view) {
            return (C0708c) view.getLayoutParams();
        }

        /* renamed from: q */
        int m24372q() {
            int i = this.f3665b;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            m24385d();
            return this.f3665b;
        }

        /* renamed from: r */
        int m24371r(int i) {
            int i2 = this.f3665b;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f3664a.size() == 0) {
                return i;
            }
            m24385d();
            return this.f3665b;
        }

        /* renamed from: s */
        void m24370s() {
            this.f3665b = Integer.MIN_VALUE;
            this.f3666c = Integer.MIN_VALUE;
        }

        /* renamed from: t */
        void m24369t(int i) {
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
        void m24368u() {
            int size = this.f3664a.size();
            View remove = this.f3664a.remove(size - 1);
            C0708c m24373p = m24373p(remove);
            m24373p.f3646e = null;
            if (m24373p.m24567D() || m24373p.m24568C()) {
                this.f3667d -= StaggeredGridLayoutManager.this.f3632u.mo24149e(remove);
            }
            if (size == 1) {
                this.f3665b = Integer.MIN_VALUE;
            }
            this.f3666c = Integer.MIN_VALUE;
        }

        /* renamed from: v */
        void m24367v() {
            View remove = this.f3664a.remove(0);
            C0708c m24373p = m24373p(remove);
            m24373p.f3646e = null;
            if (this.f3664a.size() == 0) {
                this.f3666c = Integer.MIN_VALUE;
            }
            if (m24373p.m24567D() || m24373p.m24568C()) {
                this.f3667d -= StaggeredGridLayoutManager.this.f3632u.mo24149e(remove);
            }
            this.f3665b = Integer.MIN_VALUE;
        }

        /* renamed from: w */
        void m24366w(View view) {
            C0708c m24373p = m24373p(view);
            m24373p.f3646e = this;
            this.f3664a.add(0, view);
            this.f3665b = Integer.MIN_VALUE;
            if (this.f3664a.size() == 1) {
                this.f3666c = Integer.MIN_VALUE;
            }
            if (m24373p.m24567D() || m24373p.m24568C()) {
                this.f3667d += StaggeredGridLayoutManager.this.f3632u.mo24149e(view);
            }
        }

        /* renamed from: x */
        void m24365x(int i) {
            this.f3665b = i;
            this.f3666c = i;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        RecyclerView.LayoutManager.Properties m24636p0 = RecyclerView.LayoutManager.m24636p0(context, attributeSet, i, i2);
        m24460V2(m24636p0.orientation);
        m24456X2(m24636p0.spanCount);
        m24458W2(m24636p0.reverseLayout);
        m24433l2();
    }

    /* renamed from: A2 */
    private int m24487A2(int i) {
        int m24371r = this.f3631t[0].m24371r(i);
        for (int i2 = 1; i2 < this.f3630s; i2++) {
            int m24371r2 = this.f3631t[i2].m24371r(i);
            if (m24371r2 < m24371r) {
                m24371r = m24371r2;
            }
        }
        return m24371r;
    }

    /* renamed from: B2 */
    private C0714f m24486B2(C0766k c0766k) {
        int i;
        int i2;
        int i3 = -1;
        if (m24475L2(c0766k.f3883e)) {
            i = this.f3630s - 1;
            i2 = -1;
        } else {
            i = 0;
            i3 = this.f3630s;
            i2 = 1;
        }
        C0714f c0714f = null;
        if (c0766k.f3883e == 1) {
            int i4 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            int mo24141m = this.f3632u.mo24141m();
            while (i != i3) {
                C0714f c0714f2 = this.f3631t[i];
                int m24375n = c0714f2.m24375n(mo24141m);
                if (m24375n < i4) {
                    c0714f = c0714f2;
                    i4 = m24375n;
                }
                i += i2;
            }
            return c0714f;
        }
        int i5 = Integer.MIN_VALUE;
        int mo24145i = this.f3632u.mo24145i();
        while (i != i3) {
            C0714f c0714f3 = this.f3631t[i];
            int m24371r = c0714f3.m24371r(mo24145i);
            if (m24371r > i5) {
                c0714f = c0714f3;
                i5 = m24371r;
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
    private void m24483E2(int i, int i2, int i3) {
        int i4;
        int i5;
        int m24421w2 = this.f3614A ? m24421w2() : m24422v2();
        if (i3 != 8) {
            i4 = i + i2;
        } else if (i >= i2) {
            i4 = i + 1;
            i5 = i2;
            this.f3618G.m24403h(i5);
            if (i3 != 1) {
                this.f3618G.m24401j(i, i2);
            } else if (i3 == 2) {
                this.f3618G.m24400k(i, i2);
            } else if (i3 == 8) {
                this.f3618G.m24400k(i, 1);
                this.f3618G.m24401j(i2, 1);
            }
            if (i4 > m24421w2) {
                return;
            }
            if (i5 > (this.f3614A ? m24422v2() : m24421w2())) {
                return;
            }
            m24703D1();
            return;
        } else {
            i4 = i2 + 1;
        }
        i5 = i;
        this.f3618G.m24403h(i5);
        if (i3 != 1) {
        }
        if (i4 > m24421w2) {
        }
    }

    /* renamed from: I2 */
    private void m24479I2(View view, int i, int i2, boolean z) {
        m24624u(view, this.f3624M);
        C0708c c0708c = (C0708c) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) c0708c).leftMargin;
        Rect rect = this.f3624M;
        int m24439f3 = m24439f3(i, i3 + rect.left, ((ViewGroup.MarginLayoutParams) c0708c).rightMargin + rect.right);
        int i4 = ((ViewGroup.MarginLayoutParams) c0708c).topMargin;
        Rect rect2 = this.f3624M;
        int m24439f32 = m24439f3(i2, i4 + rect2.top, ((ViewGroup.MarginLayoutParams) c0708c).bottomMargin + rect2.bottom);
        if (z ? m24674S1(view, m24439f3, m24439f32, c0708c) : m24678Q1(view, m24439f3, m24439f32, c0708c)) {
            view.measure(m24439f3, m24439f32);
        }
    }

    /* renamed from: J2 */
    private void m24478J2(View view, C0708c c0708c, boolean z) {
        int m24669V;
        int m24669V2;
        if (c0708c.f3647f) {
            if (this.f3634w != 1) {
                m24479I2(view, RecyclerView.LayoutManager.m24669V(m24621v0(), m24619w0(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) c0708c).width, true), this.f3623L, z);
                return;
            }
            m24669V = this.f3623L;
        } else if (this.f3634w != 1) {
            m24669V = RecyclerView.LayoutManager.m24669V(m24621v0(), m24619w0(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) c0708c).width, true);
            m24669V2 = RecyclerView.LayoutManager.m24669V(this.f3635x, m24651i0(), 0, ((ViewGroup.MarginLayoutParams) c0708c).height, false);
            m24479I2(view, m24669V, m24669V2, z);
        } else {
            m24669V = RecyclerView.LayoutManager.m24669V(this.f3635x, m24619w0(), 0, ((ViewGroup.MarginLayoutParams) c0708c).width, false);
        }
        m24669V2 = RecyclerView.LayoutManager.m24669V(m24652h0(), m24651i0(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) c0708c).height, true);
        m24479I2(view, m24669V, m24669V2, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x014b, code lost:
        if (m24444d2() != false) goto L83;
     */
    /* renamed from: K2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m24477K2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, boolean z) {
        C0712e c0712e;
        C0707b c0707b = this.f3625N;
        if (!(this.f3622K == null && this.f3616C == -1) && c0669a0.m24610b() == 0) {
            m24622u1(c0698v);
            c0707b.m24414c();
            return;
        }
        boolean z2 = true;
        boolean z3 = (c0707b.f3643e && this.f3616C == -1 && this.f3622K == null) ? false : true;
        if (z3) {
            c0707b.m24414c();
            if (this.f3622K != null) {
                m24455Y1(c0707b);
            } else {
                m24464S2();
                c0707b.f3641c = this.f3614A;
            }
            m24447b3(c0669a0, c0707b);
            c0707b.f3643e = true;
        }
        if (this.f3622K == null && this.f3616C == -1 && (c0707b.f3641c != this.f3620I || m24480H2() != this.f3621J)) {
            this.f3618G.m24409b();
            c0707b.f3642d = true;
        }
        if (m24672U() > 0 && ((c0712e = this.f3622K) == null || c0712e.f3656c < 1)) {
            if (c0707b.f3642d) {
                for (int i = 0; i < this.f3630s; i++) {
                    this.f3631t[i].m24384e();
                    int i2 = c0707b.f3640b;
                    if (i2 != Integer.MIN_VALUE) {
                        this.f3631t[i].m24365x(i2);
                    }
                }
            } else if (z3 || this.f3625N.f3644f == null) {
                for (int i3 = 0; i3 < this.f3630s; i3++) {
                    this.f3631t[i3].m24387b(this.f3614A, c0707b.f3640b);
                }
                this.f3625N.m24413d(this.f3631t);
            } else {
                for (int i4 = 0; i4 < this.f3630s; i4++) {
                    C0714f c0714f = this.f3631t[i4];
                    c0714f.m24384e();
                    c0714f.m24365x(this.f3625N.f3644f[i4]);
                }
            }
        }
        m24697H(c0698v);
        this.f3636y.f3879a = false;
        this.f3626O = false;
        m24443d3(this.f3633v.mo24140n());
        m24445c3(c0707b.f3639a, c0669a0);
        if (c0707b.f3641c) {
            m24461U2(-1);
            m24432m2(c0698v, this.f3636y, c0669a0);
            m24461U2(1);
        } else {
            m24461U2(1);
            m24432m2(c0698v, this.f3636y, c0669a0);
            m24461U2(-1);
        }
        C0766k c0766k = this.f3636y;
        c0766k.f3881c = c0707b.f3639a + c0766k.f3882d;
        m24432m2(c0698v, c0766k, c0669a0);
        m24466R2();
        if (m24672U() > 0) {
            if (this.f3614A) {
                m24424t2(c0698v, c0669a0, true);
                m24423u2(c0698v, c0669a0, false);
            } else {
                m24423u2(c0698v, c0669a0, true);
                m24424t2(c0698v, c0669a0, false);
            }
        }
        if (z && !c0669a0.m24607e()) {
            if (this.f3619H != 0 && m24672U() > 0 && (this.f3626O || m24482F2() != null)) {
                m24613y1(this.f3629R);
            }
        }
        z2 = false;
        if (c0669a0.m24607e()) {
            this.f3625N.m24414c();
        }
        this.f3620I = c0707b.f3641c;
        this.f3621J = m24480H2();
        if (!z2) {
            return;
        }
        this.f3625N.m24414c();
        m24477K2(c0698v, c0669a0, false);
    }

    /* renamed from: L2 */
    private boolean m24475L2(int i) {
        if (this.f3634w == 0) {
            return (i == -1) != this.f3614A;
        }
        return ((i == -1) == this.f3614A) == m24480H2();
    }

    /* renamed from: N2 */
    private void m24471N2(View view) {
        for (int i = this.f3630s - 1; i >= 0; i--) {
            this.f3631t[i].m24366w(view);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0010, code lost:
        if (r4.f3883e == (-1)) goto L9;
     */
    /* renamed from: O2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m24470O2(RecyclerView.C0698v c0698v, C0766k c0766k) {
        int min;
        int min2;
        if (!c0766k.f3879a || c0766k.f3887i) {
            return;
        }
        if (c0766k.f3880b != 0) {
            if (c0766k.f3883e == -1) {
                int i = c0766k.f3884f;
                int m24419y2 = i - m24419y2(i);
                if (m24419y2 >= 0) {
                    min2 = c0766k.f3885g - Math.min(m24419y2, c0766k.f3880b);
                    m24469P2(c0698v, min2);
                    return;
                }
                min2 = c0766k.f3885g;
                m24469P2(c0698v, min2);
                return;
            }
            int m24417z2 = m24417z2(c0766k.f3885g) - c0766k.f3885g;
            if (m24417z2 >= 0) {
                min = Math.min(m24417z2, c0766k.f3880b) + c0766k.f3884f;
                m24467Q2(c0698v, min);
            }
            min = c0766k.f3884f;
            m24467Q2(c0698v, min);
        }
    }

    /* renamed from: P2 */
    private void m24469P2(RecyclerView.C0698v c0698v, int i) {
        for (int m24672U = m24672U() - 1; m24672U >= 0; m24672U--) {
            View m24673T = m24673T(m24672U);
            if (this.f3632u.mo24147g(m24673T) < i || this.f3632u.mo24138q(m24673T) < i) {
                return;
            }
            C0708c c0708c = (C0708c) m24673T.getLayoutParams();
            if (c0708c.f3647f) {
                for (int i2 = 0; i2 < this.f3630s; i2++) {
                    if (this.f3631t[i2].f3664a.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.f3630s; i3++) {
                    this.f3631t[i3].m24368u();
                }
            } else if (c0708c.f3646e.f3664a.size() == 1) {
                return;
            } else {
                c0708c.f3646e.m24368u();
            }
            m24618w1(m24673T, c0698v);
        }
    }

    /* renamed from: Q2 */
    private void m24467Q2(RecyclerView.C0698v c0698v, int i) {
        while (m24672U() > 0) {
            View m24673T = m24673T(0);
            if (this.f3632u.mo24150d(m24673T) > i || this.f3632u.mo24139p(m24673T) > i) {
                return;
            }
            C0708c c0708c = (C0708c) m24673T.getLayoutParams();
            if (c0708c.f3647f) {
                for (int i2 = 0; i2 < this.f3630s; i2++) {
                    if (this.f3631t[i2].f3664a.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.f3630s; i3++) {
                    this.f3631t[i3].m24367v();
                }
            } else if (c0708c.f3646e.f3664a.size() == 1) {
                return;
            } else {
                c0708c.f3646e.m24367v();
            }
            m24618w1(m24673T, c0698v);
        }
    }

    /* renamed from: R2 */
    private void m24466R2() {
        if (this.f3633v.mo24143k() == 1073741824) {
            return;
        }
        float f = 0.0f;
        int m24672U = m24672U();
        for (int i = 0; i < m24672U; i++) {
            View m24673T = m24673T(i);
            float mo24149e = this.f3633v.mo24149e(m24673T);
            if (mo24149e >= f) {
                if (((C0708c) m24673T.getLayoutParams()).m24412F()) {
                    mo24149e = (mo24149e * 1.0f) / this.f3630s;
                }
                f = Math.max(f, mo24149e);
            }
        }
        int i2 = this.f3635x;
        int round = Math.round(f * this.f3630s);
        if (this.f3633v.mo24143k() == Integer.MIN_VALUE) {
            round = Math.min(round, this.f3633v.mo24140n());
        }
        m24443d3(round);
        if (this.f3635x == i2) {
            return;
        }
        for (int i3 = 0; i3 < m24672U; i3++) {
            View m24673T2 = m24673T(i3);
            C0708c c0708c = (C0708c) m24673T2.getLayoutParams();
            if (!c0708c.f3647f) {
                if (!m24480H2() || this.f3634w != 1) {
                    int i4 = c0708c.f3646e.f3668e;
                    int i5 = this.f3634w;
                    int i6 = (this.f3635x * i4) - (i4 * i2);
                    if (i5 == 1) {
                        m24673T2.offsetLeftAndRight(i6);
                    } else {
                        m24673T2.offsetTopAndBottom(i6);
                    }
                } else {
                    int i7 = this.f3630s;
                    int i8 = c0708c.f3646e.f3668e;
                    m24673T2.offsetLeftAndRight(((-((i7 - 1) - i8)) * this.f3635x) - ((-((i7 - 1) - i8)) * i2));
                }
            }
        }
    }

    /* renamed from: S2 */
    private void m24464S2() {
        this.f3614A = (this.f3634w == 1 || !m24480H2()) ? this.f3637z : !this.f3637z;
    }

    /* renamed from: U2 */
    private void m24461U2(int i) {
        C0766k c0766k = this.f3636y;
        c0766k.f3883e = i;
        int i2 = 1;
        if (this.f3614A != (i == -1)) {
            i2 = -1;
        }
        c0766k.f3882d = i2;
    }

    /* renamed from: X1 */
    private void m24457X1(View view) {
        for (int i = this.f3630s - 1; i >= 0; i--) {
            this.f3631t[i].m24388a(view);
        }
    }

    /* renamed from: Y1 */
    private void m24455Y1(C0707b c0707b) {
        boolean z;
        C0712e c0712e = this.f3622K;
        int i = c0712e.f3656c;
        if (i > 0) {
            if (i == this.f3630s) {
                for (int i2 = 0; i2 < this.f3630s; i2++) {
                    this.f3631t[i2].m24384e();
                    C0712e c0712e2 = this.f3622K;
                    int i3 = c0712e2.f3657d[i2];
                    if (i3 != Integer.MIN_VALUE) {
                        i3 += c0712e2.f3662i ? this.f3632u.mo24145i() : this.f3632u.mo24141m();
                    }
                    this.f3631t[i2].m24365x(i3);
                }
            } else {
                c0712e.m24392C();
                C0712e c0712e3 = this.f3622K;
                c0712e3.f3654a = c0712e3.f3655b;
            }
        }
        C0712e c0712e4 = this.f3622K;
        this.f3621J = c0712e4.f3663j;
        m24458W2(c0712e4.f3661h);
        m24464S2();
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
    private void m24454Y2(int i, int i2) {
        for (int i3 = 0; i3 < this.f3630s; i3++) {
            if (!this.f3631t[i3].f3664a.isEmpty()) {
                m24441e3(this.f3631t[i3], i, i2);
            }
        }
    }

    /* renamed from: Z2 */
    private boolean m24452Z2(RecyclerView.C0669a0 c0669a0, C0707b c0707b) {
        boolean z = this.f3620I;
        int m24610b = c0669a0.m24610b();
        c0707b.f3639a = z ? m24425s2(m24610b) : m24431n2(m24610b);
        c0707b.f3640b = Integer.MIN_VALUE;
        return true;
    }

    /* renamed from: b2 */
    private void m24448b2(View view, C0708c c0708c, C0766k c0766k) {
        if (c0766k.f3883e == 1) {
            if (c0708c.f3647f) {
                m24457X1(view);
            } else {
                c0708c.f3646e.m24388a(view);
            }
        } else if (c0708c.f3647f) {
            m24471N2(view);
        } else {
            c0708c.f3646e.m24366w(view);
        }
    }

    /* renamed from: c2 */
    private int m24446c2(int i) {
        if (m24672U() == 0) {
            return this.f3614A ? 1 : -1;
        }
        return (i < m24422v2()) != this.f3614A ? -1 : 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    /* renamed from: c3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m24445c3(int i, RecyclerView.C0669a0 c0669a0) {
        int i2;
        int i3;
        int m24609c;
        C0766k c0766k = this.f3636y;
        boolean z = false;
        c0766k.f3880b = 0;
        c0766k.f3881c = i;
        if (!m24700F0() || (m24609c = c0669a0.m24609c()) == -1) {
            i2 = 0;
        } else {
            if (this.f3614A != (m24609c < i)) {
                i3 = this.f3632u.mo24140n();
                i2 = 0;
                if (!m24665X()) {
                    this.f3636y.f3884f = this.f3632u.mo24141m() - i3;
                    this.f3636y.f3885g = this.f3632u.mo24145i() + i2;
                } else {
                    this.f3636y.f3885g = this.f3632u.mo24146h() + i2;
                    this.f3636y.f3884f = -i3;
                }
                C0766k c0766k2 = this.f3636y;
                c0766k2.f3886h = false;
                c0766k2.f3879a = true;
                if (this.f3632u.mo24143k() == 0 && this.f3632u.mo24146h() == 0) {
                    z = true;
                }
                c0766k2.f3887i = z;
            }
            i2 = this.f3632u.mo24140n();
        }
        i3 = 0;
        if (!m24665X()) {
        }
        C0766k c0766k22 = this.f3636y;
        c0766k22.f3886h = false;
        c0766k22.f3879a = true;
        if (this.f3632u.mo24143k() == 0) {
            z = true;
        }
        c0766k22.f3887i = z;
    }

    /* renamed from: e2 */
    private boolean m24442e2(C0714f c0714f) {
        if (this.f3614A) {
            if (c0714f.m24376m() < this.f3632u.mo24145i()) {
                ArrayList<View> arrayList = c0714f.f3664a;
                return !c0714f.m24373p(arrayList.get(arrayList.size() - 1)).f3647f;
            }
        } else if (c0714f.m24372q() > this.f3632u.mo24141m()) {
            return !c0714f.m24373p(c0714f.f3664a.get(0)).f3647f;
        }
        return false;
    }

    /* renamed from: e3 */
    private void m24441e3(C0714f c0714f, int i, int i2) {
        int m24377l = c0714f.m24377l();
        if (i == -1) {
            if (c0714f.m24372q() + m24377l > i2) {
                return;
            }
        } else if (c0714f.m24376m() - m24377l < i2) {
            return;
        }
        this.f3615B.set(c0714f.f3668e, false);
    }

    /* renamed from: f2 */
    private int m24440f2(RecyclerView.C0669a0 c0669a0) {
        if (m24672U() == 0) {
            return 0;
        }
        return C0778r.m24123a(c0669a0, this.f3632u, m24429p2(!this.f3627P), m24430o2(!this.f3627P), this, this.f3627P);
    }

    /* renamed from: f3 */
    private int m24439f3(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    /* renamed from: g2 */
    private int m24438g2(RecyclerView.C0669a0 c0669a0) {
        if (m24672U() == 0) {
            return 0;
        }
        return C0778r.m24122b(c0669a0, this.f3632u, m24429p2(!this.f3627P), m24430o2(!this.f3627P), this, this.f3627P, this.f3614A);
    }

    /* renamed from: h2 */
    private int m24437h2(RecyclerView.C0669a0 c0669a0) {
        if (m24672U() == 0) {
            return 0;
        }
        return C0778r.m24121c(c0669a0, this.f3632u, m24429p2(!this.f3627P), m24430o2(!this.f3627P), this, this.f3627P);
    }

    /* renamed from: i2 */
    private int m24436i2(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.f3634w == 1) ? 1 : Integer.MIN_VALUE : this.f3634w == 0 ? 1 : Integer.MIN_VALUE : this.f3634w == 1 ? -1 : Integer.MIN_VALUE : this.f3634w == 0 ? -1 : Integer.MIN_VALUE : (this.f3634w != 1 && m24480H2()) ? -1 : 1 : (this.f3634w != 1 && m24480H2()) ? 1 : -1;
    }

    /* renamed from: j2 */
    private C0709d.C0710a m24435j2(int i) {
        C0709d.C0710a c0710a = new C0709d.C0710a();
        c0710a.f3652c = new int[this.f3630s];
        for (int i2 = 0; i2 < this.f3630s; i2++) {
            c0710a.f3652c[i2] = i - this.f3631t[i2].m24375n(i);
        }
        return c0710a;
    }

    /* renamed from: k2 */
    private C0709d.C0710a m24434k2(int i) {
        C0709d.C0710a c0710a = new C0709d.C0710a();
        c0710a.f3652c = new int[this.f3630s];
        for (int i2 = 0; i2 < this.f3630s; i2++) {
            c0710a.f3652c[i2] = this.f3631t[i2].m24371r(i) - i;
        }
        return c0710a;
    }

    /* renamed from: l2 */
    private void m24433l2() {
        this.f3632u = AbstractC0771o.m24154b(this, this.f3634w);
        this.f3633v = AbstractC0771o.m24154b(this, 1 - this.f3634w);
    }

    /* renamed from: m2 */
    private int m24432m2(RecyclerView.C0698v c0698v, C0766k c0766k, RecyclerView.C0669a0 c0669a0) {
        int i;
        C0714f c0714f;
        int mo24149e;
        int i2;
        int i3;
        int mo24149e2;
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        View view;
        int i4;
        int i5;
        boolean z = false;
        this.f3615B.set(0, this.f3630s, true);
        if (this.f3636y.f3887i) {
            i = c0766k.f3883e == 1 ? SubsamplingScaleImageView.TILE_SIZE_AUTO : Integer.MIN_VALUE;
        } else {
            i = c0766k.f3883e == 1 ? c0766k.f3885g + c0766k.f3880b : c0766k.f3884f - c0766k.f3880b;
        }
        m24454Y2(c0766k.f3883e, i);
        int mo24145i = this.f3614A ? this.f3632u.mo24145i() : this.f3632u.mo24141m();
        boolean z2 = false;
        while (c0766k.m24177a(c0669a0) && (this.f3636y.f3887i || !this.f3615B.isEmpty())) {
            View m24176b = c0766k.m24176b(c0698v);
            C0708c c0708c = (C0708c) m24176b.getLayoutParams();
            int m24565n = c0708c.m24565n();
            int m24404g = this.f3618G.m24404g(m24565n);
            boolean z3 = m24404g == -1;
            if (z3) {
                if (c0708c.f3647f) {
                    C0714f[] c0714fArr = this.f3631t;
                    char c = z ? 1 : 0;
                    char c2 = z ? 1 : 0;
                    c0714f = c0714fArr[c];
                } else {
                    c0714f = m24486B2(c0766k);
                }
                this.f3618G.m24397n(m24565n, c0714f);
            } else {
                c0714f = this.f3631t[m24404g];
            }
            C0714f c0714f2 = c0714f;
            c0708c.f3646e = c0714f2;
            if (c0766k.f3883e == 1) {
                m24640o(m24176b);
            } else {
                int i6 = z ? 1 : 0;
                int i7 = z ? 1 : 0;
                m24637p(m24176b, i6);
            }
            m24478J2(m24176b, c0708c, z);
            if (c0766k.f3883e == 1) {
                int m24420x2 = c0708c.f3647f ? m24420x2(mo24145i) : c0714f2.m24375n(mo24145i);
                int mo24149e3 = this.f3632u.mo24149e(m24176b) + m24420x2;
                if (z3 && c0708c.f3647f) {
                    C0709d.C0710a m24435j2 = m24435j2(m24420x2);
                    m24435j2.f3651b = -1;
                    m24435j2.f3650a = m24565n;
                    this.f3618G.m24410a(m24435j2);
                }
                i2 = mo24149e3;
                mo24149e = m24420x2;
            } else {
                int m24487A2 = c0708c.f3647f ? m24487A2(mo24145i) : c0714f2.m24371r(mo24145i);
                mo24149e = m24487A2 - this.f3632u.mo24149e(m24176b);
                if (z3 && c0708c.f3647f) {
                    C0709d.C0710a m24434k2 = m24434k2(m24487A2);
                    m24434k2.f3651b = 1;
                    m24434k2.f3650a = m24565n;
                    this.f3618G.m24410a(m24434k2);
                }
                i2 = m24487A2;
            }
            if (c0708c.f3647f && c0766k.f3882d == -1) {
                if (!z3) {
                    if (!(c0766k.f3883e == 1 ? m24453Z1() : m24451a2())) {
                        C0709d.C0710a m24405f = this.f3618G.m24405f(m24565n);
                        if (m24405f != null) {
                            m24405f.f3653d = true;
                        }
                    }
                }
                this.f3626O = true;
            }
            m24448b2(m24176b, c0708c, c0766k);
            if (!m24480H2() || this.f3634w != 1) {
                int mo24141m = c0708c.f3647f ? this.f3633v.mo24141m() : (c0714f2.f3668e * this.f3635x) + this.f3633v.mo24141m();
                i3 = mo24141m;
                mo24149e2 = this.f3633v.mo24149e(m24176b) + mo24141m;
            } else {
                int mo24145i2 = c0708c.f3647f ? this.f3633v.mo24145i() : this.f3633v.mo24145i() - (((this.f3630s - 1) - c0714f2.f3668e) * this.f3635x);
                mo24149e2 = mo24145i2;
                i3 = mo24145i2 - this.f3633v.mo24149e(m24176b);
            }
            if (this.f3634w == 1) {
                staggeredGridLayoutManager = this;
                view = m24176b;
                i4 = i3;
                i3 = mo24149e;
                i5 = mo24149e2;
            } else {
                staggeredGridLayoutManager = this;
                view = m24176b;
                i4 = mo24149e;
                i5 = i2;
                i2 = mo24149e2;
            }
            staggeredGridLayoutManager.m24694I0(view, i4, i3, i5, i2);
            if (c0708c.f3647f) {
                m24454Y2(this.f3636y.f3883e, i);
            } else {
                m24441e3(c0714f2, this.f3636y.f3883e, i);
            }
            m24470O2(c0698v, this.f3636y);
            if (this.f3636y.f3886h && m24176b.hasFocusable()) {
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
            m24470O2(c0698v, this.f3636y);
        }
        int mo24141m2 = this.f3636y.f3883e == -1 ? this.f3632u.mo24141m() - m24487A2(this.f3632u.mo24141m()) : m24420x2(this.f3632u.mo24145i()) - this.f3632u.mo24145i();
        if (mo24141m2 > 0) {
            return Math.min(c0766k.f3880b, mo24141m2);
        }
        return 0;
    }

    /* renamed from: n2 */
    private int m24431n2(int i) {
        int m24672U = m24672U();
        for (int i2 = 0; i2 < m24672U; i2++) {
            int m24639o0 = m24639o0(m24673T(i2));
            if (m24639o0 >= 0 && m24639o0 < i) {
                return m24639o0;
            }
        }
        return 0;
    }

    /* renamed from: s2 */
    private int m24425s2(int i) {
        for (int m24672U = m24672U() - 1; m24672U >= 0; m24672U--) {
            int m24639o0 = m24639o0(m24673T(m24672U));
            if (m24639o0 >= 0 && m24639o0 < i) {
                return m24639o0;
            }
        }
        return 0;
    }

    /* renamed from: t2 */
    private void m24424t2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, boolean z) {
        int mo24145i;
        int m24420x2 = m24420x2(Integer.MIN_VALUE);
        if (m24420x2 != Integer.MIN_VALUE && (mo24145i = this.f3632u.mo24145i() - m24420x2) > 0) {
            int i = mo24145i - (-m24462T2(-mo24145i, c0698v, c0669a0));
            if (!z || i <= 0) {
                return;
            }
            this.f3632u.mo24137r(i);
        }
    }

    /* renamed from: u2 */
    private void m24423u2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, boolean z) {
        int mo24141m;
        int m24487A2 = m24487A2(SubsamplingScaleImageView.TILE_SIZE_AUTO);
        if (m24487A2 != Integer.MAX_VALUE && (mo24141m = m24487A2 - this.f3632u.mo24141m()) > 0) {
            int m24462T2 = mo24141m - m24462T2(mo24141m, c0698v, c0669a0);
            if (!z || m24462T2 <= 0) {
                return;
            }
            this.f3632u.mo24137r(-m24462T2);
        }
    }

    /* renamed from: x2 */
    private int m24420x2(int i) {
        int m24375n = this.f3631t[0].m24375n(i);
        for (int i2 = 1; i2 < this.f3630s; i2++) {
            int m24375n2 = this.f3631t[i2].m24375n(i);
            if (m24375n2 > m24375n) {
                m24375n = m24375n2;
            }
        }
        return m24375n;
    }

    /* renamed from: y2 */
    private int m24419y2(int i) {
        int m24371r = this.f3631t[0].m24371r(i);
        for (int i2 = 1; i2 < this.f3630s; i2++) {
            int m24371r2 = this.f3631t[i2].m24371r(i);
            if (m24371r2 > m24371r) {
                m24371r = m24371r2;
            }
        }
        return m24371r;
    }

    /* renamed from: z2 */
    private int m24417z2(int i) {
        int m24375n = this.f3631t[0].m24375n(i);
        for (int i2 = 1; i2 < this.f3630s; i2++) {
            int m24375n2 = this.f3631t[i2].m24375n(i);
            if (m24375n2 < m24375n) {
                m24375n = m24375n2;
            }
        }
        return m24375n;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: B */
    public int mo11649B(RecyclerView.C0669a0 c0669a0) {
        return m24440f2(c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: C */
    public int mo11647C(RecyclerView.C0669a0 c0669a0) {
        return m24438g2(c0669a0);
    }

    /* renamed from: C2 */
    public int m24485C2() {
        return this.f3634w;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: D */
    public int mo11645D(RecyclerView.C0669a0 c0669a0) {
        return m24437h2(c0669a0);
    }

    /* renamed from: D2 */
    public int m24484D2() {
        return this.f3630s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: E */
    public int mo11643E(RecyclerView.C0669a0 c0669a0) {
        return m24440f2(c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: F */
    public int mo11640F(RecyclerView.C0669a0 c0669a0) {
        return m24438g2(c0669a0);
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
    View m24482F2() {
        int i;
        int i2;
        boolean z;
        int m24672U = m24672U() - 1;
        BitSet bitSet = new BitSet(this.f3630s);
        bitSet.set(0, this.f3630s, true);
        int i3 = -1;
        char c = (this.f3634w != 1 || !m24480H2()) ? (char) 65535 : (char) 1;
        if (this.f3614A) {
            i = -1;
        } else {
            i = m24672U + 1;
            m24672U = 0;
        }
        if (m24672U < i) {
            i3 = 1;
        }
        while (m24672U != i) {
            View m24673T = m24673T(m24672U);
            C0708c c0708c = (C0708c) m24673T.getLayoutParams();
            if (bitSet.get(c0708c.f3646e.f3668e)) {
                if (m24442e2(c0708c.f3646e)) {
                    return m24673T;
                }
                bitSet.clear(c0708c.f3646e.f3668e);
            }
            if (!c0708c.f3647f && (i2 = m24672U + i3) != i) {
                View m24673T2 = m24673T(i2);
                if (this.f3614A) {
                    int mo24150d = this.f3632u.mo24150d(m24673T);
                    int mo24150d2 = this.f3632u.mo24150d(m24673T2);
                    if (mo24150d < mo24150d2) {
                        return m24673T;
                    }
                } else {
                    int mo24147g = this.f3632u.mo24147g(m24673T);
                    int mo24147g2 = this.f3632u.mo24147g(m24673T2);
                    if (mo24147g > mo24147g2) {
                        return m24673T;
                    }
                }
                if (!z) {
                    continue;
                } else {
                    if ((c0708c.f3646e.f3668e - ((C0708c) m24673T2.getLayoutParams()).f3646e.f3668e < 0) != (c < 0)) {
                        return m24673T;
                    }
                }
            }
            m24672U += i3;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G */
    public int mo11638G(RecyclerView.C0669a0 c0669a0) {
        return m24437h2(c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G1 */
    public int mo5325G1(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        return m24462T2(i, c0698v, c0669a0);
    }

    /* renamed from: G2 */
    public void m24481G2() {
        this.f3618G.m24409b();
        m24703D1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: H1 */
    public void mo5450H1(int i) {
        C0712e c0712e = this.f3622K;
        if (c0712e != null && c0712e.f3654a != i) {
            c0712e.m24391n();
        }
        this.f3616C = i;
        this.f3617D = Integer.MIN_VALUE;
        m24703D1();
    }

    /* renamed from: H2 */
    boolean m24480H2() {
        return m24647k0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: I1 */
    public int mo5324I1(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        return m24462T2(i, c0698v, c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: L0 */
    public void mo24476L0(int i) {
        super.mo24476L0(i);
        for (int i2 = 0; i2 < this.f3630s; i2++) {
            this.f3631t[i2].m24369t(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: M0 */
    public void mo24474M0(int i) {
        super.mo24474M0(i);
        for (int i2 = 0; i2 < this.f3630s; i2++) {
            this.f3631t[i2].m24369t(i);
        }
    }

    /* renamed from: M2 */
    void m24473M2(int i, RecyclerView.C0669a0 c0669a0) {
        int m24422v2;
        int i2;
        if (i > 0) {
            m24422v2 = m24421w2();
            i2 = 1;
        } else {
            m24422v2 = m24422v2();
            i2 = -1;
        }
        this.f3636y.f3879a = true;
        m24445c3(m24422v2, c0669a0);
        m24461U2(i2);
        C0766k c0766k = this.f3636y;
        c0766k.f3881c = m24422v2 + c0766k.f3882d;
        c0766k.f3880b = Math.abs(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: N0 */
    public void mo5449N0(RecyclerView.AbstractC0679h abstractC0679h, RecyclerView.AbstractC0679h abstractC0679h2) {
        this.f3618G.m24409b();
        for (int i = 0; i < this.f3630s; i++) {
            this.f3631t[i].m24384e();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: N1 */
    public void mo24472N1(Rect rect, int i, int i2) {
        int m24615y;
        int m24615y2;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.f3634w == 1) {
            m24615y2 = RecyclerView.LayoutManager.m24615y(i2, rect.height() + paddingTop, m24643m0());
            m24615y = RecyclerView.LayoutManager.m24615y(i, (this.f3635x * this.f3630s) + paddingLeft, m24641n0());
        } else {
            m24615y = RecyclerView.LayoutManager.m24615y(i, rect.width() + paddingLeft, m24641n0());
            m24615y2 = RecyclerView.LayoutManager.m24615y(i2, (this.f3635x * this.f3630s) + paddingTop, m24643m0());
        }
        m24684M1(m24615y, m24615y2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: O */
    public RecyclerView.C0691p mo5406O() {
        return this.f3634w == 0 ? new C0708c(-2, -1) : new C0708c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: P */
    public RecyclerView.C0691p mo11628P(Context context, AttributeSet attributeSet) {
        return new C0708c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: Q */
    public RecyclerView.C0691p mo24468Q(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0708c((ViewGroup.MarginLayoutParams) layoutParams) : new C0708c(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: R0 */
    public void mo11624R0(RecyclerView recyclerView, RecyclerView.C0698v c0698v) {
        super.mo11624R0(recyclerView, c0698v);
        m24613y1(this.f3629R);
        for (int i = 0; i < this.f3630s; i++) {
            this.f3631t[i].m24384e();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: S0 */
    public View mo24465S0(View view, int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        View m24685M;
        View m24374o;
        if (m24672U() == 0 || (m24685M = m24685M(view)) == null) {
            return null;
        }
        m24464S2();
        int m24436i2 = m24436i2(i);
        if (m24436i2 == Integer.MIN_VALUE) {
            return null;
        }
        C0708c c0708c = (C0708c) m24685M.getLayoutParams();
        boolean z = c0708c.f3647f;
        C0714f c0714f = c0708c.f3646e;
        int m24421w2 = m24436i2 == 1 ? m24421w2() : m24422v2();
        m24445c3(m24421w2, c0669a0);
        m24461U2(m24436i2);
        C0766k c0766k = this.f3636y;
        c0766k.f3881c = c0766k.f3882d + m24421w2;
        c0766k.f3880b = (int) (this.f3632u.mo24140n() * 0.33333334f);
        C0766k c0766k2 = this.f3636y;
        c0766k2.f3886h = true;
        c0766k2.f3879a = false;
        m24432m2(c0698v, c0766k2, c0669a0);
        this.f3620I = this.f3614A;
        if (!z && (m24374o = c0714f.m24374o(m24421w2, m24436i2)) != null && m24374o != m24685M) {
            return m24374o;
        }
        if (m24475L2(m24436i2)) {
            for (int i2 = this.f3630s - 1; i2 >= 0; i2--) {
                View m24374o2 = this.f3631t[i2].m24374o(m24421w2, m24436i2);
                if (m24374o2 != null && m24374o2 != m24685M) {
                    return m24374o2;
                }
            }
        } else {
            for (int i3 = 0; i3 < this.f3630s; i3++) {
                View m24374o3 = this.f3631t[i3].m24374o(m24421w2, m24436i2);
                if (m24374o3 != null && m24374o3 != m24685M) {
                    return m24374o3;
                }
            }
        }
        boolean z2 = (this.f3637z ^ true) == (m24436i2 == -1);
        if (!z) {
            View mo24683N = mo24683N(z2 ? c0714f.m24383f() : c0714f.m24381h());
            if (mo24683N != null && mo24683N != m24685M) {
                return mo24683N;
            }
        }
        if (m24475L2(m24436i2)) {
            for (int i4 = this.f3630s - 1; i4 >= 0; i4--) {
                if (i4 != c0714f.f3668e) {
                    C0714f[] c0714fArr = this.f3631t;
                    View mo24683N2 = mo24683N(z2 ? c0714fArr[i4].m24383f() : c0714fArr[i4].m24381h());
                    if (mo24683N2 != null && mo24683N2 != m24685M) {
                        return mo24683N2;
                    }
                }
            }
        } else {
            for (int i5 = 0; i5 < this.f3630s; i5++) {
                C0714f[] c0714fArr2 = this.f3631t;
                View mo24683N3 = mo24683N(z2 ? c0714fArr2[i5].m24383f() : c0714fArr2[i5].m24381h());
                if (mo24683N3 != null && mo24683N3 != m24685M) {
                    return mo24683N3;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: T0 */
    public void mo24463T0(AccessibilityEvent accessibilityEvent) {
        super.mo24463T0(accessibilityEvent);
        if (m24672U() > 0) {
            View m24429p2 = m24429p2(false);
            View m24430o2 = m24430o2(false);
            if (m24429p2 == null || m24430o2 == null) {
                return;
            }
            int m24639o0 = m24639o0(m24429p2);
            int m24639o02 = m24639o0(m24430o2);
            if (m24639o0 < m24639o02) {
                accessibilityEvent.setFromIndex(m24639o0);
                accessibilityEvent.setToIndex(m24639o02);
                return;
            }
            accessibilityEvent.setFromIndex(m24639o02);
            accessibilityEvent.setToIndex(m24639o0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: T1 */
    public void mo5448T1(RecyclerView recyclerView, RecyclerView.C0669a0 c0669a0, int i) {
        C0767l c0767l = new C0767l(recyclerView.getContext());
        c0767l.m24495p(i);
        m24670U1(c0767l);
    }

    /* renamed from: T2 */
    int m24462T2(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        if (m24672U() == 0 || i == 0) {
            return 0;
        }
        m24473M2(i, c0669a0);
        int m24432m2 = m24432m2(c0698v, this.f3636y, c0669a0);
        if (this.f3636y.f3880b >= m24432m2) {
            i = i < 0 ? -m24432m2 : m24432m2;
        }
        this.f3632u.mo24137r(-i);
        this.f3620I = this.f3614A;
        C0766k c0766k = this.f3636y;
        c0766k.f3880b = 0;
        m24470O2(c0698v, c0766k);
        return i;
    }

    /* renamed from: V2 */
    public void m24460V2(int i) {
        if (i == 0 || i == 1) {
            mo24427r(null);
            if (i == this.f3634w) {
                return;
            }
            this.f3634w = i;
            AbstractC0771o abstractC0771o = this.f3632u;
            this.f3632u = this.f3633v;
            this.f3633v = abstractC0771o;
            m24703D1();
            return;
        }
        throw new IllegalArgumentException("invalid orientation.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: W1 */
    public boolean mo24459W1() {
        return this.f3622K == null;
    }

    /* renamed from: W2 */
    public void m24458W2(boolean z) {
        mo24427r(null);
        C0712e c0712e = this.f3622K;
        if (c0712e != null && c0712e.f3661h != z) {
            c0712e.f3661h = z;
        }
        this.f3637z = z;
        m24703D1();
    }

    /* renamed from: X2 */
    public void m24456X2(int i) {
        mo24427r(null);
        if (i != this.f3630s) {
            m24481G2();
            this.f3630s = i;
            this.f3615B = new BitSet(this.f3630s);
            this.f3631t = new C0714f[this.f3630s];
            for (int i2 = 0; i2 < this.f3630s; i2++) {
                this.f3631t[i2] = new C0714f(i2);
            }
            m24703D1();
        }
    }

    /* renamed from: Z1 */
    boolean m24453Z1() {
        int m24375n = this.f3631t[0].m24375n(Integer.MIN_VALUE);
        for (int i = 1; i < this.f3630s; i++) {
            if (this.f3631t[i].m24375n(Integer.MIN_VALUE) != m24375n) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0703z.AbstractC0705b
    /* renamed from: a */
    public PointF mo11612a(int i) {
        int m24446c2 = m24446c2(i);
        PointF pointF = new PointF();
        if (m24446c2 == 0) {
            return null;
        }
        if (this.f3634w == 0) {
            pointF.x = m24446c2;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = m24446c2;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a1 */
    public void mo11611a1(RecyclerView recyclerView, int i, int i2) {
        m24483E2(i, i2, 1);
    }

    /* renamed from: a2 */
    boolean m24451a2() {
        int m24371r = this.f3631t[0].m24371r(Integer.MIN_VALUE);
        for (int i = 1; i < this.f3630s; i++) {
            if (this.f3631t[i].m24371r(Integer.MIN_VALUE) != m24371r) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a3 */
    boolean m24450a3(RecyclerView.C0669a0 c0669a0, C0707b c0707b) {
        int i;
        int mo24141m;
        int mo24147g;
        boolean z = false;
        if (!c0669a0.m24607e() && (i = this.f3616C) != -1) {
            if (i >= 0 && i < c0669a0.m24610b()) {
                C0712e c0712e = this.f3622K;
                if (c0712e == null || c0712e.f3654a == -1 || c0712e.f3656c < 1) {
                    View mo24683N = mo24683N(this.f3616C);
                    if (mo24683N != null) {
                        c0707b.f3639a = this.f3614A ? m24421w2() : m24422v2();
                        if (this.f3617D != Integer.MIN_VALUE) {
                            if (c0707b.f3641c) {
                                mo24141m = this.f3632u.mo24145i() - this.f3617D;
                                mo24147g = this.f3632u.mo24150d(mo24683N);
                            } else {
                                mo24141m = this.f3632u.mo24141m() + this.f3617D;
                                mo24147g = this.f3632u.mo24147g(mo24683N);
                            }
                            c0707b.f3640b = mo24141m - mo24147g;
                            return true;
                        } else if (this.f3632u.mo24149e(mo24683N) > this.f3632u.mo24140n()) {
                            c0707b.f3640b = c0707b.f3641c ? this.f3632u.mo24145i() : this.f3632u.mo24141m();
                            return true;
                        } else {
                            int mo24147g2 = this.f3632u.mo24147g(mo24683N) - this.f3632u.mo24141m();
                            if (mo24147g2 < 0) {
                                c0707b.f3640b = -mo24147g2;
                                return true;
                            }
                            int mo24145i = this.f3632u.mo24145i() - this.f3632u.mo24150d(mo24683N);
                            if (mo24145i < 0) {
                                c0707b.f3640b = mo24145i;
                                return true;
                            }
                            c0707b.f3640b = Integer.MIN_VALUE;
                        }
                    } else {
                        int i2 = this.f3616C;
                        c0707b.f3639a = i2;
                        int i3 = this.f3617D;
                        if (i3 == Integer.MIN_VALUE) {
                            if (m24446c2(i2) == 1) {
                                z = true;
                            }
                            c0707b.f3641c = z;
                            c0707b.m24416a();
                        } else {
                            c0707b.m24415b(i3);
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
    public void mo24449b1(RecyclerView recyclerView) {
        this.f3618G.m24409b();
        m24703D1();
    }

    /* renamed from: b3 */
    void m24447b3(RecyclerView.C0669a0 c0669a0, C0707b c0707b) {
        if (!m24450a3(c0669a0, c0707b) && !m24452Z2(c0669a0, c0707b)) {
            c0707b.m24416a();
            c0707b.f3639a = 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: c1 */
    public void mo11608c1(RecyclerView recyclerView, int i, int i2, int i3) {
        m24483E2(i, i2, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: d1 */
    public void mo11606d1(RecyclerView recyclerView, int i, int i2) {
        m24483E2(i, i2, 2);
    }

    /* renamed from: d2 */
    boolean m24444d2() {
        int m24422v2;
        int m24421w2;
        if (m24672U() == 0 || this.f3619H == 0 || !m24614y0()) {
            return false;
        }
        if (this.f3614A) {
            m24422v2 = m24421w2();
            m24421w2 = m24422v2();
        } else {
            m24422v2 = m24422v2();
            m24421w2 = m24421w2();
        }
        if (m24422v2 == 0 && m24482F2() != null) {
            this.f3618G.m24409b();
        } else if (!this.f3626O) {
            return false;
        } else {
            int i = this.f3614A ? -1 : 1;
            int i2 = m24421w2 + 1;
            C0709d.C0710a m24406e = this.f3618G.m24406e(m24422v2, i2, i, true);
            if (m24406e == null) {
                this.f3626O = false;
                this.f3618G.m24407d(i2);
                return false;
            }
            C0709d.C0710a m24406e2 = this.f3618G.m24406e(m24422v2, m24406e.f3650a, i * (-1), true);
            if (m24406e2 == null) {
                this.f3618G.m24407d(m24406e.f3650a);
            } else {
                this.f3618G.m24407d(m24406e2.f3650a + 1);
            }
        }
        m24701E1();
        m24703D1();
        return true;
    }

    /* renamed from: d3 */
    void m24443d3(int i) {
        this.f3635x = i / this.f3630s;
        this.f3623L = View.MeasureSpec.makeMeasureSpec(i, this.f3633v.mo24143k());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: f1 */
    public void mo11602f1(RecyclerView recyclerView, int i, int i2, Object obj) {
        m24483E2(i, i2, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: g1 */
    public void mo5317g1(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        m24477K2(c0698v, c0669a0, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: h1 */
    public void mo11599h1(RecyclerView.C0669a0 c0669a0) {
        super.mo11599h1(c0669a0);
        this.f3616C = -1;
        this.f3617D = Integer.MIN_VALUE;
        this.f3622K = null;
        this.f3625N.m24414c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: l1 */
    public void mo11594l1(Parcelable parcelable) {
        if (parcelable instanceof C0712e) {
            C0712e c0712e = (C0712e) parcelable;
            this.f3622K = c0712e;
            if (this.f3616C != -1) {
                c0712e.m24391n();
                this.f3622K.m24392C();
            }
            m24703D1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: m1 */
    public Parcelable mo11592m1() {
        int m24371r;
        int mo24141m;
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
        if (m24672U() > 0) {
            c0712e.f3654a = this.f3620I ? m24421w2() : m24422v2();
            c0712e.f3655b = m24428q2();
            int i = this.f3630s;
            c0712e.f3656c = i;
            c0712e.f3657d = new int[i];
            for (int i2 = 0; i2 < this.f3630s; i2++) {
                if (this.f3620I) {
                    m24371r = this.f3631t[i2].m24375n(Integer.MIN_VALUE);
                    if (m24371r != Integer.MIN_VALUE) {
                        mo24141m = this.f3632u.mo24145i();
                        m24371r -= mo24141m;
                        c0712e.f3657d[i2] = m24371r;
                    } else {
                        c0712e.f3657d[i2] = m24371r;
                    }
                } else {
                    m24371r = this.f3631t[i2].m24371r(Integer.MIN_VALUE);
                    if (m24371r != Integer.MIN_VALUE) {
                        mo24141m = this.f3632u.mo24141m();
                        m24371r -= mo24141m;
                        c0712e.f3657d[i2] = m24371r;
                    } else {
                        c0712e.f3657d[i2] = m24371r;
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
    public void mo5316n1(int i) {
        if (i == 0) {
            m24444d2();
        }
    }

    /* renamed from: o2 */
    View m24430o2(boolean z) {
        int mo24141m = this.f3632u.mo24141m();
        int mo24145i = this.f3632u.mo24145i();
        View view = null;
        for (int m24672U = m24672U() - 1; m24672U >= 0; m24672U--) {
            View m24673T = m24673T(m24672U);
            int mo24147g = this.f3632u.mo24147g(m24673T);
            int mo24150d = this.f3632u.mo24150d(m24673T);
            if (mo24150d > mo24141m && mo24147g < mo24145i) {
                if (mo24150d <= mo24145i || !z) {
                    return m24673T;
                }
                if (view == null) {
                    view = m24673T;
                }
            }
        }
        return view;
    }

    /* renamed from: p2 */
    View m24429p2(boolean z) {
        int mo24141m = this.f3632u.mo24141m();
        int mo24145i = this.f3632u.mo24145i();
        int m24672U = m24672U();
        View view = null;
        for (int i = 0; i < m24672U; i++) {
            View m24673T = m24673T(i);
            int mo24147g = this.f3632u.mo24147g(m24673T);
            if (this.f3632u.mo24150d(m24673T) > mo24141m && mo24147g < mo24145i) {
                if (mo24147g >= mo24141m || !z) {
                    return m24673T;
                }
                if (view == null) {
                    view = m24673T;
                }
            }
        }
        return view;
    }

    /* renamed from: q2 */
    int m24428q2() {
        View m24430o2 = this.f3614A ? m24430o2(true) : m24429p2(true);
        if (m24430o2 == null) {
            return -1;
        }
        return m24639o0(m24430o2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: r */
    public void mo24427r(String str) {
        if (this.f3622K == null) {
            super.mo24427r(str);
        }
    }

    /* renamed from: r2 */
    public int[] m24426r2(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f3630s];
        } else if (iArr.length < this.f3630s) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f3630s + ", array size:" + iArr.length);
        }
        for (int i = 0; i < this.f3630s; i++) {
            iArr[i] = this.f3631t[i].m24382g();
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: v */
    public boolean mo5423v() {
        return this.f3634w == 0;
    }

    /* renamed from: v2 */
    int m24422v2() {
        if (m24672U() == 0) {
            return 0;
        }
        return m24639o0(m24673T(0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: w */
    public boolean mo5400w() {
        return this.f3634w == 1;
    }

    /* renamed from: w2 */
    int m24421w2() {
        int m24672U = m24672U();
        if (m24672U == 0) {
            return 0;
        }
        return m24639o0(m24673T(m24672U - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: x */
    public boolean mo11580x(RecyclerView.C0691p c0691p) {
        return c0691p instanceof C0708c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: z */
    public void mo5315z(int i, int i2, RecyclerView.C0669a0 c0669a0, RecyclerView.LayoutManager.AbstractC0667c abstractC0667c) {
        int m24375n;
        int i3;
        if (this.f3634w != 0) {
            i = i2;
        }
        if (m24672U() == 0 || i == 0) {
            return;
        }
        m24473M2(i, c0669a0);
        int[] iArr = this.f3628Q;
        if (iArr == null || iArr.length < this.f3630s) {
            this.f3628Q = new int[this.f3630s];
        }
        int i4 = 0;
        for (int i5 = 0; i5 < this.f3630s; i5++) {
            C0766k c0766k = this.f3636y;
            if (c0766k.f3882d == -1) {
                m24375n = c0766k.f3884f;
                i3 = this.f3631t[i5].m24371r(m24375n);
            } else {
                m24375n = this.f3631t[i5].m24375n(c0766k.f3885g);
                i3 = this.f3636y.f3885g;
            }
            int i6 = m24375n - i3;
            if (i6 >= 0) {
                this.f3628Q[i4] = i6;
                i4++;
            }
        }
        Arrays.sort(this.f3628Q, 0, i4);
        for (int i7 = 0; i7 < i4 && this.f3636y.m24177a(c0669a0); i7++) {
            abstractC0667c.mo24223a(this.f3636y.f3881c, this.f3628Q[i7]);
            C0766k c0766k2 = this.f3636y;
            c0766k2.f3881c += c0766k2.f3882d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: z0 */
    public boolean mo24418z0() {
        return this.f3619H != 0;
    }
}

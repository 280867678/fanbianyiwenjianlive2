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
public class StaggeredGridLayoutManager extends RecyclerView.LayoutManager implements RecyclerView.AbstractC0686z.AbstractC0688b {

    /* renamed from: B */
    private BitSet f3612B;

    /* renamed from: I */
    private boolean f3617I;

    /* renamed from: J */
    private boolean f3618J;

    /* renamed from: K */
    private C0695e f3619K;

    /* renamed from: L */
    private int f3620L;

    /* renamed from: Q */
    private int[] f3625Q;

    /* renamed from: t */
    C0697f[] f3628t;

    /* renamed from: u */
    AbstractC0747o f3629u;

    /* renamed from: v */
    AbstractC0747o f3630v;

    /* renamed from: w */
    private int f3631w;

    /* renamed from: x */
    private int f3632x;

    /* renamed from: s */
    private int f3627s = -1;

    /* renamed from: z */
    boolean f3634z = false;

    /* renamed from: A */
    boolean f3611A = false;

    /* renamed from: C */
    int f3613C = -1;

    /* renamed from: D */
    int f3614D = Integer.MIN_VALUE;

    /* renamed from: G */
    C0692d f3615G = new C0692d();

    /* renamed from: H */
    private int f3616H = 2;

    /* renamed from: M */
    private final Rect f3621M = new Rect();

    /* renamed from: N */
    private final C0690b f3622N = new C0690b();

    /* renamed from: O */
    private boolean f3623O = false;

    /* renamed from: P */
    private boolean f3624P = true;

    /* renamed from: R */
    private final Runnable f3626R = new RunnableC0689a();

    /* renamed from: y */
    private final C0742k f3633y = new C0742k();

    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$a */
    /* loaded from: classes.dex */
    class RunnableC0689a implements Runnable {
        RunnableC0689a() {
            StaggeredGridLayoutManager.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.mo4292d2();
        }
    }

    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$b */
    /* loaded from: classes.dex */
    public class C0690b {

        /* renamed from: a */
        int f3636a;

        /* renamed from: b */
        int f3637b;

        /* renamed from: c */
        boolean f3638c;

        /* renamed from: d */
        boolean f3639d;

        /* renamed from: e */
        boolean f3640e;

        /* renamed from: f */
        int[] f3641f;

        C0690b() {
            StaggeredGridLayoutManager.this = r1;
            mo4303c();
        }

        /* renamed from: a */
        void mo4301a() {
            this.f3637b = this.f3638c ? StaggeredGridLayoutManager.this.f3629u.mo4537i() : StaggeredGridLayoutManager.this.f3629u.mo4541m();
        }

        /* renamed from: b */
        void mo4302b(int i) {
            this.f3637b = this.f3638c ? StaggeredGridLayoutManager.this.f3629u.mo4537i() - i : StaggeredGridLayoutManager.this.f3629u.mo4541m() + i;
        }

        /* renamed from: c */
        void mo4303c() {
            this.f3636a = -1;
            this.f3637b = Integer.MIN_VALUE;
            this.f3638c = false;
            this.f3639d = false;
            this.f3640e = false;
            int[] iArr = this.f3641f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        /* renamed from: d */
        void mo4304d(C0697f[] c0697fArr) {
            int length = c0697fArr.length;
            int[] iArr = this.f3641f;
            if (iArr == null || iArr.length < length) {
                this.f3641f = new int[StaggeredGridLayoutManager.this.f3628t.length];
            }
            for (int i = 0; i < length; i++) {
                this.f3641f[i] = c0697fArr[i].mo4352r(Integer.MIN_VALUE);
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$c */
    /* loaded from: classes.dex */
    public static class C0691c extends RecyclerView.C0674p {

        /* renamed from: e */
        C0697f f3643e;

        /* renamed from: f */
        boolean f3644f;

        public C0691c(int i, int i2) {
            super(i, i2);
        }

        public C0691c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0691c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public C0691c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        /* renamed from: F */
        public boolean mo4305F() {
            return this.f3644f;
        }

        /* renamed from: G */
        public void mo4306G(boolean z) {
            this.f3644f = z;
        }
    }

    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d */
    /* loaded from: classes.dex */
    public static class C0692d {

        /* renamed from: a */
        int[] f3645a;

        /* renamed from: b */
        List<C0693a> f3646b;

        @SuppressLint({"BanParcelableUsage"})
        /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a */
        /* loaded from: classes.dex */
        public static class C0693a implements Parcelable {
            public static final Parcelable.Creator<C0693a> CREATOR = new C0694a();

            /* renamed from: a */
            int f3647a;

            /* renamed from: b */
            int f3648b;

            /* renamed from: c */
            int[] f3649c;

            /* renamed from: d */
            boolean f3650d;

            /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a */
            /* loaded from: classes.dex */
            class C0694a implements Parcelable.Creator<C0693a> {
                C0694a() {
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: a */
                public C0693a createFromParcel(Parcel parcel) {
                    return new C0693a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: b */
                public C0693a[] newArray(int i) {
                    return new C0693a[i];
                }
            }

            C0693a() {
            }

            C0693a(Parcel parcel) {
                this.f3647a = parcel.readInt();
                this.f3648b = parcel.readInt();
                this.f3650d = parcel.readInt() != 1 ? false : true;
                int readInt = parcel.readInt();
                if (readInt > 0) {
                    int[] iArr = new int[readInt];
                    this.f3649c = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            /* renamed from: l */
            int mo4320l(int i) {
                int[] iArr = this.f3649c;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i];
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f3647a + ", mGapDir=" + this.f3648b + ", mHasUnwantedGapAfter=" + this.f3650d + ", mGapPerSpan=" + Arrays.toString(this.f3649c) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.f3647a);
                parcel.writeInt(this.f3648b);
                parcel.writeInt(this.f3650d ? 1 : 0);
                int[] iArr = this.f3649c;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                    return;
                }
                parcel.writeInt(iArr.length);
                parcel.writeIntArray(this.f3649c);
            }
        }

        C0692d() {
        }

        /* renamed from: i */
        private int m4073i(int i) {
            if (this.f3646b == null) {
                return -1;
            }
            C0693a mo4312f = mo4312f(i);
            if (mo4312f != null) {
                this.f3646b.remove(mo4312f);
            }
            int size = this.f3646b.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    i2 = -1;
                    break;
                } else if (this.f3646b.get(i2).f3647a >= i) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 == -1) {
                return -1;
            }
            this.f3646b.remove(i2);
            return this.f3646b.get(i2).f3647a;
        }

        /* renamed from: l */
        private void m4074l(int i, int i2) {
            List<C0693a> list = this.f3646b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                C0693a c0693a = this.f3646b.get(size);
                int i3 = c0693a.f3647a;
                if (i3 >= i) {
                    c0693a.f3647a = i3 + i2;
                }
            }
        }

        /* renamed from: m */
        private void m4075m(int i, int i2) {
            List<C0693a> list = this.f3646b;
            if (list == null) {
                return;
            }
            int i3 = i + i2;
            for (int size = list.size() - 1; size >= 0; size--) {
                C0693a c0693a = this.f3646b.get(size);
                int i4 = c0693a.f3647a;
                if (i4 >= i) {
                    if (i4 < i3) {
                        this.f3646b.remove(size);
                    } else {
                        c0693a.f3647a = i4 - i2;
                    }
                }
            }
        }

        /* renamed from: a */
        public void mo4307a(C0693a c0693a) {
            if (this.f3646b == null) {
                this.f3646b = new ArrayList();
            }
            int size = this.f3646b.size();
            for (int i = 0; i < size; i++) {
                C0693a c0693a2 = this.f3646b.get(i);
                if (c0693a2.f3647a == c0693a.f3647a) {
                    this.f3646b.remove(i);
                }
                if (c0693a2.f3647a >= c0693a.f3647a) {
                    this.f3646b.add(i, c0693a);
                    return;
                }
            }
            this.f3646b.add(c0693a);
        }

        /* renamed from: b */
        void mo4308b() {
            int[] iArr = this.f3645a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f3646b = null;
        }

        /* renamed from: c */
        void mo4309c(int i) {
            int[] iArr = this.f3645a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i, 10) + 1];
                this.f3645a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i < iArr.length) {
            } else {
                int[] iArr3 = new int[mo4318o(i)];
                this.f3645a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f3645a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        /* renamed from: d */
        int mo4310d(int i) {
            List<C0693a> list = this.f3646b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.f3646b.get(size).f3647a >= i) {
                        this.f3646b.remove(size);
                    }
                }
            }
            return mo4314h(i);
        }

        /* renamed from: e */
        public C0693a mo4311e(int i, int i2, int i3, boolean z) {
            List<C0693a> list = this.f3646b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                C0693a c0693a = this.f3646b.get(i4);
                int i5 = c0693a.f3647a;
                if (i5 >= i2) {
                    return null;
                }
                if (i5 >= i && (i3 == 0 || c0693a.f3648b == i3 || (z && c0693a.f3650d))) {
                    return c0693a;
                }
            }
            return null;
        }

        /* renamed from: f */
        public C0693a mo4312f(int i) {
            List<C0693a> list = this.f3646b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                C0693a c0693a = this.f3646b.get(size);
                if (c0693a.f3647a == i) {
                    return c0693a;
                }
            }
            return null;
        }

        /* renamed from: g */
        int mo4313g(int i) {
            int[] iArr = this.f3645a;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            return iArr[i];
        }

        /* renamed from: h */
        int mo4314h(int i) {
            int[] iArr = this.f3645a;
            if (iArr != null && i < iArr.length) {
                int m4073i = m4073i(i);
                if (m4073i == -1) {
                    int[] iArr2 = this.f3645a;
                    Arrays.fill(iArr2, i, iArr2.length, -1);
                    return this.f3645a.length;
                }
                int min = Math.min(m4073i + 1, this.f3645a.length);
                Arrays.fill(this.f3645a, i, min, -1);
                return min;
            }
            return -1;
        }

        /* renamed from: j */
        void mo4315j(int i, int i2) {
            int[] iArr = this.f3645a;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            mo4309c(i3);
            int[] iArr2 = this.f3645a;
            System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
            Arrays.fill(this.f3645a, i, i3, -1);
            m4074l(i, i2);
        }

        /* renamed from: k */
        void mo4316k(int i, int i2) {
            int[] iArr = this.f3645a;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            mo4309c(i3);
            int[] iArr2 = this.f3645a;
            System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
            int[] iArr3 = this.f3645a;
            Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
            m4075m(i, i2);
        }

        /* renamed from: n */
        void mo4317n(int i, C0697f c0697f) {
            mo4309c(i);
            this.f3645a[i] = c0697f.f3665e;
        }

        /* renamed from: o */
        int mo4318o(int i) {
            int length = this.f3645a.length;
            while (length <= i) {
                length *= 2;
            }
            return length;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$e */
    /* loaded from: classes.dex */
    public static class C0695e implements Parcelable {
        public static final Parcelable.Creator<C0695e> CREATOR = new C0696a();

        /* renamed from: a */
        int f3651a;

        /* renamed from: b */
        int f3652b;

        /* renamed from: c */
        int f3653c;

        /* renamed from: d */
        int[] f3654d;

        /* renamed from: e */
        int f3655e;

        /* renamed from: f */
        int[] f3656f;

        /* renamed from: g */
        List<C0692d.C0693a> f3657g;

        /* renamed from: h */
        boolean f3658h;

        /* renamed from: i */
        boolean f3659i;

        /* renamed from: j */
        boolean f3660j;

        /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$e$a */
        /* loaded from: classes.dex */
        class C0696a implements Parcelable.Creator<C0695e> {
            C0696a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0695e createFromParcel(Parcel parcel) {
                return new C0695e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C0695e[] newArray(int i) {
                return new C0695e[i];
            }
        }

        public C0695e() {
        }

        C0695e(Parcel parcel) {
            this.f3651a = parcel.readInt();
            this.f3652b = parcel.readInt();
            int readInt = parcel.readInt();
            this.f3653c = readInt;
            if (readInt > 0) {
                int[] iArr = new int[readInt];
                this.f3654d = iArr;
                parcel.readIntArray(iArr);
            }
            int readInt2 = parcel.readInt();
            this.f3655e = readInt2;
            if (readInt2 > 0) {
                int[] iArr2 = new int[readInt2];
                this.f3656f = iArr2;
                parcel.readIntArray(iArr2);
            }
            boolean z = false;
            this.f3658h = parcel.readInt() == 1;
            this.f3659i = parcel.readInt() == 1;
            this.f3660j = parcel.readInt() == 1 ? true : z;
            this.f3657g = parcel.readArrayList(C0692d.C0693a.class.getClassLoader());
        }

        public C0695e(C0695e c0695e) {
            this.f3653c = c0695e.f3653c;
            this.f3651a = c0695e.f3651a;
            this.f3652b = c0695e.f3652b;
            this.f3654d = c0695e.f3654d;
            this.f3655e = c0695e.f3655e;
            this.f3656f = c0695e.f3656f;
            this.f3658h = c0695e.f3658h;
            this.f3659i = c0695e.f3659i;
            this.f3660j = c0695e.f3660j;
            this.f3657g = c0695e.f3657g;
        }

        /* renamed from: C */
        void mo4327C() {
            this.f3654d = null;
            this.f3653c = 0;
            this.f3655e = 0;
            this.f3656f = null;
            this.f3657g = null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* renamed from: l */
        void mo4329l() {
            this.f3654d = null;
            this.f3653c = 0;
            this.f3651a = -1;
            this.f3652b = -1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f3651a);
            parcel.writeInt(this.f3652b);
            parcel.writeInt(this.f3653c);
            if (this.f3653c > 0) {
                parcel.writeIntArray(this.f3654d);
            }
            parcel.writeInt(this.f3655e);
            if (this.f3655e > 0) {
                parcel.writeIntArray(this.f3656f);
            }
            parcel.writeInt(this.f3658h ? 1 : 0);
            parcel.writeInt(this.f3659i ? 1 : 0);
            parcel.writeInt(this.f3660j ? 1 : 0);
            parcel.writeList(this.f3657g);
        }
    }

    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$f */
    /* loaded from: classes.dex */
    public class C0697f {

        /* renamed from: a */
        ArrayList<View> f3661a = new ArrayList<>();

        /* renamed from: b */
        int f3662b = Integer.MIN_VALUE;

        /* renamed from: c */
        int f3663c = Integer.MIN_VALUE;

        /* renamed from: d */
        int f3664d = 0;

        /* renamed from: e */
        final int f3665e;

        C0697f(int i) {
            StaggeredGridLayoutManager.this = r1;
            this.f3665e = i;
        }

        /* renamed from: a */
        void mo4335a(View view) {
            C0691c mo4350p = mo4350p(view);
            mo4350p.f3643e = this;
            this.f3661a.add(view);
            this.f3663c = Integer.MIN_VALUE;
            if (this.f3661a.size() == 1) {
                this.f3662b = Integer.MIN_VALUE;
            }
            if (mo4350p.mo4190D() || mo4350p.mo4189C()) {
                this.f3664d += StaggeredGridLayoutManager.this.f3629u.mo4533e(view);
            }
        }

        /* renamed from: b */
        void mo4336b(boolean z, int i) {
            int mo4348n = z ? mo4348n(Integer.MIN_VALUE) : mo4352r(Integer.MIN_VALUE);
            mo4339e();
            if (mo4348n == Integer.MIN_VALUE) {
                return;
            }
            if (z && mo4348n < StaggeredGridLayoutManager.this.f3629u.mo4537i()) {
                return;
            }
            if (!z && mo4348n > StaggeredGridLayoutManager.this.f3629u.mo4541m()) {
                return;
            }
            if (i != Integer.MIN_VALUE) {
                mo4348n += i;
            }
            this.f3663c = mo4348n;
            this.f3662b = mo4348n;
        }

        /* renamed from: c */
        void mo4337c() {
            C0692d.C0693a mo4312f;
            ArrayList<View> arrayList = this.f3661a;
            View view = arrayList.get(arrayList.size() - 1);
            C0691c mo4350p = mo4350p(view);
            this.f3663c = StaggeredGridLayoutManager.this.f3629u.mo4532d(view);
            if (!mo4350p.f3644f || (mo4312f = StaggeredGridLayoutManager.this.f3615G.mo4312f(mo4350p.mo4192l())) == null || mo4312f.f3648b != 1) {
                return;
            }
            this.f3663c += mo4312f.mo4320l(this.f3665e);
        }

        /* renamed from: d */
        void mo4338d() {
            C0692d.C0693a mo4312f;
            View view = this.f3661a.get(0);
            C0691c mo4350p = mo4350p(view);
            this.f3662b = StaggeredGridLayoutManager.this.f3629u.mo4535g(view);
            if (!mo4350p.f3644f || (mo4312f = StaggeredGridLayoutManager.this.f3615G.mo4312f(mo4350p.mo4192l())) == null || mo4312f.f3648b != -1) {
                return;
            }
            this.f3662b -= mo4312f.mo4320l(this.f3665e);
        }

        /* renamed from: e */
        void mo4339e() {
            this.f3661a.clear();
            mo4353s();
            this.f3664d = 0;
        }

        /* renamed from: f */
        public int mo4340f() {
            int i;
            int size;
            if (StaggeredGridLayoutManager.this.f3634z) {
                i = this.f3661a.size() - 1;
                size = -1;
            } else {
                i = 0;
                size = this.f3661a.size();
            }
            return mo4344j(i, size, true);
        }

        /* renamed from: g */
        public int mo4341g() {
            int size;
            int i;
            if (StaggeredGridLayoutManager.this.f3634z) {
                size = 0;
                i = this.f3661a.size();
            } else {
                size = this.f3661a.size() - 1;
                i = -1;
            }
            return mo4345k(size, i, true);
        }

        /* renamed from: h */
        public int mo4342h() {
            int size;
            int i;
            if (StaggeredGridLayoutManager.this.f3634z) {
                size = 0;
                i = this.f3661a.size();
            } else {
                size = this.f3661a.size() - 1;
                i = -1;
            }
            return mo4344j(size, i, true);
        }

        /* renamed from: i */
        int mo4343i(int i, int i2, boolean z, boolean z2, boolean z3) {
            int mo4541m = StaggeredGridLayoutManager.this.f3629u.mo4541m();
            int mo4537i = StaggeredGridLayoutManager.this.f3629u.mo4537i();
            int i3 = i2 > i ? 1 : -1;
            while (i != i2) {
                View view = this.f3661a.get(i);
                int mo4535g = StaggeredGridLayoutManager.this.f3629u.mo4535g(view);
                int mo4532d = StaggeredGridLayoutManager.this.f3629u.mo4532d(view);
                boolean z4 = false;
                boolean z5 = !z3 ? mo4535g < mo4537i : mo4535g <= mo4537i;
                if (!z3 ? mo4532d > mo4541m : mo4532d >= mo4541m) {
                    z4 = true;
                }
                if (z5 && z4) {
                    if (!z || !z2) {
                        if (!z2 && mo4535g >= mo4541m && mo4532d <= mo4537i) {
                        }
                        return StaggeredGridLayoutManager.this.mo3994o0(view);
                    } else if (mo4535g >= mo4541m && mo4532d <= mo4537i) {
                        return StaggeredGridLayoutManager.this.mo3994o0(view);
                    }
                }
                i += i3;
            }
            return -1;
        }

        /* renamed from: j */
        int mo4344j(int i, int i2, boolean z) {
            return mo4343i(i, i2, false, false, z);
        }

        /* renamed from: k */
        int mo4345k(int i, int i2, boolean z) {
            return mo4343i(i, i2, z, true, false);
        }

        /* renamed from: l */
        public int mo4346l() {
            return this.f3664d;
        }

        /* renamed from: m */
        int mo4347m() {
            int i = this.f3663c;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            mo4337c();
            return this.f3663c;
        }

        /* renamed from: n */
        int mo4348n(int i) {
            int i2 = this.f3663c;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f3661a.size() == 0) {
                return i;
            }
            mo4337c();
            return this.f3663c;
        }

        /* renamed from: o */
        public View mo4349o(int i, int i2) {
            View view = null;
            if (i2 != -1) {
                int size = this.f3661a.size() - 1;
                while (size >= 0) {
                    View view2 = this.f3661a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f3634z && staggeredGridLayoutManager.mo3994o0(view2) >= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f3634z && staggeredGridLayoutManager2.mo3994o0(view2) <= i) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = this.f3661a.size();
                int i3 = 0;
                while (i3 < size2) {
                    View view3 = this.f3661a.get(i3);
                    StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager3.f3634z && staggeredGridLayoutManager3.mo3994o0(view3) <= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager4.f3634z && staggeredGridLayoutManager4.mo3994o0(view3) >= i) || !view3.hasFocusable()) {
                        break;
                    }
                    i3++;
                    view = view3;
                }
            }
            return view;
        }

        /* renamed from: p */
        C0691c mo4350p(View view) {
            return (C0691c) view.getLayoutParams();
        }

        /* renamed from: q */
        int mo4351q() {
            int i = this.f3662b;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            mo4338d();
            return this.f3662b;
        }

        /* renamed from: r */
        int mo4352r(int i) {
            int i2 = this.f3662b;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f3661a.size() == 0) {
                return i;
            }
            mo4338d();
            return this.f3662b;
        }

        /* renamed from: s */
        void mo4353s() {
            this.f3662b = Integer.MIN_VALUE;
            this.f3663c = Integer.MIN_VALUE;
        }

        /* renamed from: t */
        void mo4354t(int i) {
            int i2 = this.f3662b;
            if (i2 != Integer.MIN_VALUE) {
                this.f3662b = i2 + i;
            }
            int i3 = this.f3663c;
            if (i3 != Integer.MIN_VALUE) {
                this.f3663c = i3 + i;
            }
        }

        /* renamed from: u */
        void mo4355u() {
            int size = this.f3661a.size();
            View remove = this.f3661a.remove(size - 1);
            C0691c mo4350p = mo4350p(remove);
            mo4350p.f3643e = null;
            if (mo4350p.mo4190D() || mo4350p.mo4189C()) {
                this.f3664d -= StaggeredGridLayoutManager.this.f3629u.mo4533e(remove);
            }
            if (size == 1) {
                this.f3662b = Integer.MIN_VALUE;
            }
            this.f3663c = Integer.MIN_VALUE;
        }

        /* renamed from: v */
        void mo4356v() {
            View remove = this.f3661a.remove(0);
            C0691c mo4350p = mo4350p(remove);
            mo4350p.f3643e = null;
            if (this.f3661a.size() == 0) {
                this.f3663c = Integer.MIN_VALUE;
            }
            if (mo4350p.mo4190D() || mo4350p.mo4189C()) {
                this.f3664d -= StaggeredGridLayoutManager.this.f3629u.mo4533e(remove);
            }
            this.f3662b = Integer.MIN_VALUE;
        }

        /* renamed from: w */
        void mo4357w(View view) {
            C0691c mo4350p = mo4350p(view);
            mo4350p.f3643e = this;
            this.f3661a.add(0, view);
            this.f3662b = Integer.MIN_VALUE;
            if (this.f3661a.size() == 1) {
                this.f3663c = Integer.MIN_VALUE;
            }
            if (mo4350p.mo4190D() || mo4350p.mo4189C()) {
                this.f3664d += StaggeredGridLayoutManager.this.f3629u.mo4533e(view);
            }
        }

        /* renamed from: x */
        void mo4358x(int i) {
            this.f3662b = i;
            this.f3663c = i;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        RecyclerView.LayoutManager.Properties m3640p0 = RecyclerView.LayoutManager.m3640p0(context, attributeSet, i, i2);
        mo4285V2(m3640p0.orientation);
        mo4287X2(m3640p0.spanCount);
        mo4286W2(m3640p0.reverseLayout);
        m3998l2();
    }

    /* renamed from: A2 */
    private int m3968A2(int i) {
        int mo4352r = this.f3628t[0].mo4352r(i);
        for (int i2 = 1; i2 < this.f3627s; i2++) {
            int mo4352r2 = this.f3628t[i2].mo4352r(i);
            if (mo4352r2 < mo4352r) {
                mo4352r = mo4352r2;
            }
        }
        return mo4352r;
    }

    /* renamed from: B2 */
    private C0697f m3969B2(C0742k c0742k) {
        int i;
        int i2;
        int i3 = -1;
        if (m3974L2(c0742k.f3832e)) {
            i = this.f3627s - 1;
            i2 = -1;
        } else {
            i = 0;
            i3 = this.f3627s;
            i2 = 1;
        }
        C0697f c0697f = null;
        if (c0742k.f3832e == 1) {
            int i4 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            int mo4541m = this.f3629u.mo4541m();
            while (i != i3) {
                C0697f c0697f2 = this.f3628t[i];
                int mo4348n = c0697f2.mo4348n(mo4541m);
                if (mo4348n < i4) {
                    c0697f = c0697f2;
                    i4 = mo4348n;
                }
                i += i2;
            }
            return c0697f;
        }
        int i5 = Integer.MIN_VALUE;
        int mo4537i = this.f3629u.mo4537i();
        while (i != i3) {
            C0697f c0697f3 = this.f3628t[i];
            int mo4352r = c0697f3.mo4352r(mo4537i);
            if (mo4352r > i5) {
                c0697f = c0697f3;
                i5 = mo4352r;
            }
            i += i2;
        }
        return c0697f;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003c  */
    /* renamed from: E2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m3970E2(int i, int i2, int i3) {
        int i4;
        int i5;
        int mo4299w2 = this.f3611A ? mo4299w2() : mo4298v2();
        if (i3 != 8) {
            i4 = i + i2;
        } else if (i >= i2) {
            i4 = i + 1;
            i5 = i2;
            this.f3615G.mo4314h(i5);
            if (i3 != 1) {
                this.f3615G.mo4315j(i, i2);
            } else if (i3 == 2) {
                this.f3615G.mo4316k(i, i2);
            } else if (i3 == 8) {
                this.f3615G.mo4316k(i, 1);
                this.f3615G.mo4315j(i2, 1);
            }
            if (i4 > mo4299w2) {
                return;
            }
            if (i5 > (this.f3611A ? mo4298v2() : mo4299w2())) {
                return;
            }
            mo3926D1();
            return;
        } else {
            i4 = i2 + 1;
        }
        i5 = i;
        this.f3615G.mo4314h(i5);
        if (i3 != 1) {
        }
        if (i4 > mo4299w2) {
        }
    }

    /* renamed from: I2 */
    private void m3971I2(View view, int i, int i2, boolean z) {
        mo4007u(view, this.f3621M);
        C0691c c0691c = (C0691c) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) c0691c).leftMargin;
        Rect rect = this.f3621M;
        int m3992f3 = m3992f3(i, i3 + rect.left, ((ViewGroup.MarginLayoutParams) c0691c).rightMargin + rect.right);
        int i4 = ((ViewGroup.MarginLayoutParams) c0691c).topMargin;
        Rect rect2 = this.f3621M;
        int m3992f32 = m3992f3(i2, i4 + rect2.top, ((ViewGroup.MarginLayoutParams) c0691c).bottomMargin + rect2.bottom);
        if (z ? mo3954S1(view, m3992f3, m3992f32, c0691c) : mo3951Q1(view, m3992f3, m3992f32, c0691c)) {
            view.measure(m3992f3, m3992f32);
        }
    }

    /* renamed from: J2 */
    private void m3972J2(View view, C0691c c0691c, boolean z) {
        int m3638V;
        int m3638V2;
        if (c0691c.f3644f) {
            if (this.f3631w != 1) {
                m3971I2(view, RecyclerView.LayoutManager.m3638V(mo4010v0(), mo4012w0(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) c0691c).width, true), this.f3620L, z);
                return;
            }
            m3638V = this.f3620L;
        } else if (this.f3631w != 1) {
            m3638V = RecyclerView.LayoutManager.m3638V(mo4010v0(), mo4012w0(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) c0691c).width, true);
            m3638V2 = RecyclerView.LayoutManager.m3638V(this.f3632x, mo3981i0(), 0, ((ViewGroup.MarginLayoutParams) c0691c).height, false);
            m3971I2(view, m3638V, m3638V2, z);
        } else {
            m3638V = RecyclerView.LayoutManager.m3638V(this.f3632x, mo4012w0(), 0, ((ViewGroup.MarginLayoutParams) c0691c).width, false);
        }
        m3638V2 = RecyclerView.LayoutManager.m3638V(mo3980h0(), mo3981i0(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) c0691c).height, true);
        m3971I2(view, m3638V, m3638V2, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x014b, code lost:
        if (mo4292d2() != false) goto L83;
     */
    /* renamed from: K2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m3973K2(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0, boolean z) {
        C0695e c0695e;
        C0690b c0690b = this.f3622N;
        if (!(this.f3619K == null && this.f3613C == -1) && c0652a0.mo4027b() == 0) {
            mo4009u1(c0681v);
            c0690b.mo4303c();
            return;
        }
        boolean z2 = true;
        boolean z3 = (c0690b.f3640e && this.f3613C == -1 && this.f3619K == null) ? false : true;
        if (z3) {
            c0690b.mo4303c();
            if (this.f3619K != null) {
                m3983Y1(c0690b);
            } else {
                m3980S2();
                c0690b.f3638c = this.f3611A;
            }
            mo4291b3(c0652a0, c0690b);
            c0690b.f3640e = true;
        }
        if (this.f3619K == null && this.f3613C == -1 && (c0690b.f3638c != this.f3617I || mo4282H2() != this.f3618J)) {
            this.f3615G.mo4308b();
            c0690b.f3639d = true;
        }
        if (mo3956U() > 0 && ((c0695e = this.f3619K) == null || c0695e.f3653c < 1)) {
            if (c0690b.f3639d) {
                for (int i = 0; i < this.f3627s; i++) {
                    this.f3628t[i].mo4339e();
                    int i2 = c0690b.f3637b;
                    if (i2 != Integer.MIN_VALUE) {
                        this.f3628t[i].mo4358x(i2);
                    }
                }
            } else if (z3 || this.f3622N.f3641f == null) {
                for (int i3 = 0; i3 < this.f3627s; i3++) {
                    this.f3628t[i3].mo4336b(this.f3611A, c0690b.f3637b);
                }
                this.f3622N.mo4304d(this.f3628t);
            } else {
                for (int i4 = 0; i4 < this.f3627s; i4++) {
                    C0697f c0697f = this.f3628t[i4];
                    c0697f.mo4339e();
                    c0697f.mo4358x(this.f3622N.f3641f[i4]);
                }
            }
        }
        mo3930H(c0681v);
        this.f3633y.f3828a = false;
        this.f3623O = false;
        mo4293d3(this.f3630v.mo4542n());
        m3988c3(c0690b.f3636a, c0652a0);
        if (c0690b.f3638c) {
            m3981U2(-1);
            m3999m2(c0681v, this.f3633y, c0652a0);
            m3981U2(1);
        } else {
            m3981U2(1);
            m3999m2(c0681v, this.f3633y, c0652a0);
            m3981U2(-1);
        }
        C0742k c0742k = this.f3633y;
        c0742k.f3830c = c0690b.f3636a + c0742k.f3831d;
        m3999m2(c0681v, c0742k, c0652a0);
        m3979R2();
        if (mo3956U() > 0) {
            if (this.f3611A) {
                m4002t2(c0681v, c0652a0, true);
                m4003u2(c0681v, c0652a0, false);
            } else {
                m4003u2(c0681v, c0652a0, true);
                m4002t2(c0681v, c0652a0, false);
            }
        }
        if (z && !c0652a0.mo4030e()) {
            if (this.f3616H != 0 && mo3956U() > 0 && (this.f3623O || mo4280F2() != null)) {
                mo4017y1(this.f3626R);
            }
        }
        z2 = false;
        if (c0652a0.mo4030e()) {
            this.f3622N.mo4303c();
        }
        this.f3617I = c0690b.f3638c;
        this.f3618J = mo4282H2();
        if (!z2) {
            return;
        }
        this.f3622N.mo4303c();
        m3973K2(c0681v, c0652a0, false);
    }

    /* renamed from: L2 */
    private boolean m3974L2(int i) {
        if (this.f3631w == 0) {
            return (i == -1) != this.f3611A;
        }
        return ((i == -1) == this.f3611A) == mo4282H2();
    }

    /* renamed from: N2 */
    private void m3975N2(View view) {
        for (int i = this.f3627s - 1; i >= 0; i--) {
            this.f3628t[i].mo4357w(view);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0010, code lost:
        if (r4.f3832e == (-1)) goto L9;
     */
    /* renamed from: O2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m3976O2(RecyclerView.C0681v c0681v, C0742k c0742k) {
        int min;
        int min2;
        if (!c0742k.f3828a || c0742k.f3836i) {
            return;
        }
        if (c0742k.f3829b != 0) {
            if (c0742k.f3832e == -1) {
                int i = c0742k.f3833f;
                int m4005y2 = i - m4005y2(i);
                if (m4005y2 >= 0) {
                    min2 = c0742k.f3834g - Math.min(m4005y2, c0742k.f3829b);
                    m3977P2(c0681v, min2);
                    return;
                }
                min2 = c0742k.f3834g;
                m3977P2(c0681v, min2);
                return;
            }
            int m4006z2 = m4006z2(c0742k.f3834g) - c0742k.f3834g;
            if (m4006z2 >= 0) {
                min = Math.min(m4006z2, c0742k.f3829b) + c0742k.f3833f;
                m3978Q2(c0681v, min);
            }
            min = c0742k.f3833f;
            m3978Q2(c0681v, min);
        }
    }

    /* renamed from: P2 */
    private void m3977P2(RecyclerView.C0681v c0681v, int i) {
        for (int mo3956U = mo3956U() - 1; mo3956U >= 0; mo3956U--) {
            View mo3955T = mo3955T(mo3956U);
            if (this.f3629u.mo4535g(mo3955T) < i || this.f3629u.mo4545q(mo3955T) < i) {
                return;
            }
            C0691c c0691c = (C0691c) mo3955T.getLayoutParams();
            if (c0691c.f3644f) {
                for (int i2 = 0; i2 < this.f3627s; i2++) {
                    if (this.f3628t[i2].f3661a.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.f3627s; i3++) {
                    this.f3628t[i3].mo4355u();
                }
            } else if (c0691c.f3643e.f3661a.size() == 1) {
                return;
            } else {
                c0691c.f3643e.mo4355u();
            }
            mo4013w1(mo3955T, c0681v);
        }
    }

    /* renamed from: Q2 */
    private void m3978Q2(RecyclerView.C0681v c0681v, int i) {
        while (mo3956U() > 0) {
            View mo3955T = mo3955T(0);
            if (this.f3629u.mo4532d(mo3955T) > i || this.f3629u.mo4544p(mo3955T) > i) {
                return;
            }
            C0691c c0691c = (C0691c) mo3955T.getLayoutParams();
            if (c0691c.f3644f) {
                for (int i2 = 0; i2 < this.f3627s; i2++) {
                    if (this.f3628t[i2].f3661a.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.f3627s; i3++) {
                    this.f3628t[i3].mo4356v();
                }
            } else if (c0691c.f3643e.f3661a.size() == 1) {
                return;
            } else {
                c0691c.f3643e.mo4356v();
            }
            mo4013w1(mo3955T, c0681v);
        }
    }

    /* renamed from: R2 */
    private void m3979R2() {
        if (this.f3630v.mo4539k() == 1073741824) {
            return;
        }
        float f = 0.0f;
        int mo3956U = mo3956U();
        for (int i = 0; i < mo3956U; i++) {
            View mo3955T = mo3955T(i);
            float mo4533e = this.f3630v.mo4533e(mo3955T);
            if (mo4533e >= f) {
                if (((C0691c) mo3955T.getLayoutParams()).mo4305F()) {
                    mo4533e = (mo4533e * 1.0f) / this.f3627s;
                }
                f = Math.max(f, mo4533e);
            }
        }
        int i2 = this.f3632x;
        int round = Math.round(f * this.f3627s);
        if (this.f3630v.mo4539k() == Integer.MIN_VALUE) {
            round = Math.min(round, this.f3630v.mo4542n());
        }
        mo4293d3(round);
        if (this.f3632x == i2) {
            return;
        }
        for (int i3 = 0; i3 < mo3956U; i3++) {
            View mo3955T2 = mo3955T(i3);
            C0691c c0691c = (C0691c) mo3955T2.getLayoutParams();
            if (!c0691c.f3644f) {
                if (!mo4282H2() || this.f3631w != 1) {
                    int i4 = c0691c.f3643e.f3665e;
                    int i5 = this.f3631w;
                    int i6 = (this.f3632x * i4) - (i4 * i2);
                    if (i5 == 1) {
                        mo3955T2.offsetLeftAndRight(i6);
                    } else {
                        mo3955T2.offsetTopAndBottom(i6);
                    }
                } else {
                    int i7 = this.f3627s;
                    int i8 = c0691c.f3643e.f3665e;
                    mo3955T2.offsetLeftAndRight(((-((i7 - 1) - i8)) * this.f3632x) - ((-((i7 - 1) - i8)) * i2));
                }
            }
        }
    }

    /* renamed from: S2 */
    private void m3980S2() {
        this.f3611A = (this.f3631w == 1 || !mo4282H2()) ? this.f3634z : !this.f3634z;
    }

    /* renamed from: U2 */
    private void m3981U2(int i) {
        C0742k c0742k = this.f3633y;
        c0742k.f3832e = i;
        int i2 = 1;
        if (this.f3611A != (i == -1)) {
            i2 = -1;
        }
        c0742k.f3831d = i2;
    }

    /* renamed from: X1 */
    private void m3982X1(View view) {
        for (int i = this.f3627s - 1; i >= 0; i--) {
            this.f3628t[i].mo4335a(view);
        }
    }

    /* renamed from: Y1 */
    private void m3983Y1(C0690b c0690b) {
        boolean z;
        C0695e c0695e = this.f3619K;
        int i = c0695e.f3653c;
        if (i > 0) {
            if (i == this.f3627s) {
                for (int i2 = 0; i2 < this.f3627s; i2++) {
                    this.f3628t[i2].mo4339e();
                    C0695e c0695e2 = this.f3619K;
                    int i3 = c0695e2.f3654d[i2];
                    if (i3 != Integer.MIN_VALUE) {
                        i3 += c0695e2.f3659i ? this.f3629u.mo4537i() : this.f3629u.mo4541m();
                    }
                    this.f3628t[i2].mo4358x(i3);
                }
            } else {
                c0695e.mo4327C();
                C0695e c0695e3 = this.f3619K;
                c0695e3.f3651a = c0695e3.f3652b;
            }
        }
        C0695e c0695e4 = this.f3619K;
        this.f3618J = c0695e4.f3660j;
        mo4286W2(c0695e4.f3658h);
        m3980S2();
        C0695e c0695e5 = this.f3619K;
        int i4 = c0695e5.f3651a;
        if (i4 != -1) {
            this.f3613C = i4;
            z = c0695e5.f3659i;
        } else {
            z = this.f3611A;
        }
        c0690b.f3638c = z;
        if (c0695e5.f3655e > 1) {
            C0692d c0692d = this.f3615G;
            c0692d.f3645a = c0695e5.f3656f;
            c0692d.f3646b = c0695e5.f3657g;
        }
    }

    /* renamed from: Y2 */
    private void m3984Y2(int i, int i2) {
        for (int i3 = 0; i3 < this.f3627s; i3++) {
            if (!this.f3628t[i3].f3661a.isEmpty()) {
                m3990e3(this.f3628t[i3], i, i2);
            }
        }
    }

    /* renamed from: Z2 */
    private boolean m3985Z2(RecyclerView.C0652a0 c0652a0, C0690b c0690b) {
        boolean z = this.f3617I;
        int mo4027b = c0652a0.mo4027b();
        c0690b.f3636a = z ? m4001s2(mo4027b) : m4000n2(mo4027b);
        c0690b.f3637b = Integer.MIN_VALUE;
        return true;
    }

    /* renamed from: b2 */
    private void m3986b2(View view, C0691c c0691c, C0742k c0742k) {
        if (c0742k.f3832e == 1) {
            if (c0691c.f3644f) {
                m3982X1(view);
            } else {
                c0691c.f3643e.mo4335a(view);
            }
        } else if (c0691c.f3644f) {
            m3975N2(view);
        } else {
            c0691c.f3643e.mo4357w(view);
        }
    }

    /* renamed from: c2 */
    private int m3987c2(int i) {
        if (mo3956U() == 0) {
            return this.f3611A ? 1 : -1;
        }
        return (i < mo4298v2()) != this.f3611A ? -1 : 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    /* renamed from: c3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m3988c3(int i, RecyclerView.C0652a0 c0652a0) {
        int i2;
        int i3;
        int mo4028c;
        C0742k c0742k = this.f3633y;
        boolean z = false;
        c0742k.f3829b = 0;
        c0742k.f3830c = i;
        if (!mo3928F0() || (mo4028c = c0652a0.mo4028c()) == -1) {
            i2 = 0;
        } else {
            if (this.f3611A != (mo4028c < i)) {
                i3 = this.f3629u.mo4542n();
                i2 = 0;
                if (!mo3962X()) {
                    this.f3633y.f3833f = this.f3629u.mo4541m() - i3;
                    this.f3633y.f3834g = this.f3629u.mo4537i() + i2;
                } else {
                    this.f3633y.f3834g = this.f3629u.mo4536h() + i2;
                    this.f3633y.f3833f = -i3;
                }
                C0742k c0742k2 = this.f3633y;
                c0742k2.f3835h = false;
                c0742k2.f3828a = true;
                if (this.f3629u.mo4539k() == 0 && this.f3629u.mo4536h() == 0) {
                    z = true;
                }
                c0742k2.f3836i = z;
            }
            i2 = this.f3629u.mo4542n();
        }
        i3 = 0;
        if (!mo3962X()) {
        }
        C0742k c0742k22 = this.f3633y;
        c0742k22.f3835h = false;
        c0742k22.f3828a = true;
        if (this.f3629u.mo4539k() == 0) {
            z = true;
        }
        c0742k22.f3836i = z;
    }

    /* renamed from: e2 */
    private boolean m3989e2(C0697f c0697f) {
        if (this.f3611A) {
            if (c0697f.mo4347m() < this.f3629u.mo4537i()) {
                ArrayList<View> arrayList = c0697f.f3661a;
                return !c0697f.mo4350p(arrayList.get(arrayList.size() - 1)).f3644f;
            }
        } else if (c0697f.mo4351q() > this.f3629u.mo4541m()) {
            return !c0697f.mo4350p(c0697f.f3661a.get(0)).f3644f;
        }
        return false;
    }

    /* renamed from: e3 */
    private void m3990e3(C0697f c0697f, int i, int i2) {
        int mo4346l = c0697f.mo4346l();
        if (i == -1) {
            if (c0697f.mo4351q() + mo4346l > i2) {
                return;
            }
        } else if (c0697f.mo4347m() - mo4346l < i2) {
            return;
        }
        this.f3612B.set(c0697f.f3665e, false);
    }

    /* renamed from: f2 */
    private int m3991f2(RecyclerView.C0652a0 c0652a0) {
        if (mo3956U() == 0) {
            return 0;
        }
        return C0754r.m4388a(c0652a0, this.f3629u, mo4295p2(!this.f3624P), mo4294o2(!this.f3624P), this, this.f3624P);
    }

    /* renamed from: f3 */
    private int m3992f3(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    /* renamed from: g2 */
    private int m3993g2(RecyclerView.C0652a0 c0652a0) {
        if (mo3956U() == 0) {
            return 0;
        }
        return C0754r.m4389b(c0652a0, this.f3629u, mo4295p2(!this.f3624P), mo4294o2(!this.f3624P), this, this.f3624P, this.f3611A);
    }

    /* renamed from: h2 */
    private int m3994h2(RecyclerView.C0652a0 c0652a0) {
        if (mo3956U() == 0) {
            return 0;
        }
        return C0754r.m4390c(c0652a0, this.f3629u, mo4295p2(!this.f3624P), mo4294o2(!this.f3624P), this, this.f3624P);
    }

    /* renamed from: i2 */
    private int m3995i2(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.f3631w == 1) ? 1 : Integer.MIN_VALUE : this.f3631w == 0 ? 1 : Integer.MIN_VALUE : this.f3631w == 1 ? -1 : Integer.MIN_VALUE : this.f3631w == 0 ? -1 : Integer.MIN_VALUE : (this.f3631w != 1 && mo4282H2()) ? -1 : 1 : (this.f3631w != 1 && mo4282H2()) ? 1 : -1;
    }

    /* renamed from: j2 */
    private C0692d.C0693a m3996j2(int i) {
        C0692d.C0693a c0693a = new C0692d.C0693a();
        c0693a.f3649c = new int[this.f3627s];
        for (int i2 = 0; i2 < this.f3627s; i2++) {
            c0693a.f3649c[i2] = i - this.f3628t[i2].mo4348n(i);
        }
        return c0693a;
    }

    /* renamed from: k2 */
    private C0692d.C0693a m3997k2(int i) {
        C0692d.C0693a c0693a = new C0692d.C0693a();
        c0693a.f3649c = new int[this.f3627s];
        for (int i2 = 0; i2 < this.f3627s; i2++) {
            c0693a.f3649c[i2] = this.f3628t[i2].mo4352r(i) - i;
        }
        return c0693a;
    }

    /* renamed from: l2 */
    private void m3998l2() {
        this.f3629u = AbstractC0747o.m4312b(this, this.f3631w);
        this.f3630v = AbstractC0747o.m4312b(this, 1 - this.f3631w);
    }

    /* renamed from: m2 */
    private int m3999m2(RecyclerView.C0681v c0681v, C0742k c0742k, RecyclerView.C0652a0 c0652a0) {
        int i;
        C0697f c0697f;
        int mo4533e;
        int i2;
        int i3;
        int mo4533e2;
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        View view;
        int i4;
        int i5;
        boolean z = false;
        this.f3612B.set(0, this.f3627s, true);
        if (this.f3633y.f3836i) {
            i = c0742k.f3832e == 1 ? SubsamplingScaleImageView.TILE_SIZE_AUTO : Integer.MIN_VALUE;
        } else {
            i = c0742k.f3832e == 1 ? c0742k.f3834g + c0742k.f3829b : c0742k.f3833f - c0742k.f3829b;
        }
        m3984Y2(c0742k.f3832e, i);
        int mo4537i = this.f3611A ? this.f3629u.mo4537i() : this.f3629u.mo4541m();
        boolean z2 = false;
        while (c0742k.mo4517a(c0652a0) && (this.f3633y.f3836i || !this.f3612B.isEmpty())) {
            View mo4518b = c0742k.mo4518b(c0681v);
            C0691c c0691c = (C0691c) mo4518b.getLayoutParams();
            int mo4192l = c0691c.mo4192l();
            int mo4313g = this.f3615G.mo4313g(mo4192l);
            boolean z3 = mo4313g == -1;
            if (z3) {
                if (c0691c.f3644f) {
                    C0697f[] c0697fArr = this.f3628t;
                    char c = z ? 1 : 0;
                    char c2 = z ? 1 : 0;
                    c0697f = c0697fArr[c];
                } else {
                    c0697f = m3969B2(c0742k);
                }
                this.f3615G.mo4317n(mo4192l, c0697f);
            } else {
                c0697f = this.f3628t[mo4313g];
            }
            C0697f c0697f2 = c0697f;
            c0691c.f3643e = c0697f2;
            if (c0742k.f3832e == 1) {
                mo3993o(mo4518b);
            } else {
                int i6 = z ? 1 : 0;
                int i7 = z ? 1 : 0;
                mo3996p(mo4518b, i6);
            }
            m3972J2(mo4518b, c0691c, z);
            if (c0742k.f3832e == 1) {
                int m4004x2 = c0691c.f3644f ? m4004x2(mo4537i) : c0697f2.mo4348n(mo4537i);
                int mo4533e3 = this.f3629u.mo4533e(mo4518b) + m4004x2;
                if (z3 && c0691c.f3644f) {
                    C0692d.C0693a m3996j2 = m3996j2(m4004x2);
                    m3996j2.f3648b = -1;
                    m3996j2.f3647a = mo4192l;
                    this.f3615G.mo4307a(m3996j2);
                }
                i2 = mo4533e3;
                mo4533e = m4004x2;
            } else {
                int m3968A2 = c0691c.f3644f ? m3968A2(mo4537i) : c0697f2.mo4352r(mo4537i);
                mo4533e = m3968A2 - this.f3629u.mo4533e(mo4518b);
                if (z3 && c0691c.f3644f) {
                    C0692d.C0693a m3997k2 = m3997k2(m3968A2);
                    m3997k2.f3648b = 1;
                    m3997k2.f3647a = mo4192l;
                    this.f3615G.mo4307a(m3997k2);
                }
                i2 = m3968A2;
            }
            if (c0691c.f3644f && c0742k.f3831d == -1) {
                if (!z3) {
                    if (!(c0742k.f3832e == 1 ? mo4288Z1() : mo4289a2())) {
                        C0692d.C0693a mo4312f = this.f3615G.mo4312f(mo4192l);
                        if (mo4312f != null) {
                            mo4312f.f3650d = true;
                        }
                    }
                }
                this.f3623O = true;
            }
            m3986b2(mo4518b, c0691c, c0742k);
            if (!mo4282H2() || this.f3631w != 1) {
                int mo4541m = c0691c.f3644f ? this.f3630v.mo4541m() : (c0697f2.f3665e * this.f3632x) + this.f3630v.mo4541m();
                i3 = mo4541m;
                mo4533e2 = this.f3630v.mo4533e(mo4518b) + mo4541m;
            } else {
                int mo4537i2 = c0691c.f3644f ? this.f3630v.mo4537i() : this.f3630v.mo4537i() - (((this.f3627s - 1) - c0697f2.f3665e) * this.f3632x);
                mo4533e2 = mo4537i2;
                i3 = mo4537i2 - this.f3630v.mo4533e(mo4518b);
            }
            if (this.f3631w == 1) {
                staggeredGridLayoutManager = this;
                view = mo4518b;
                i4 = i3;
                i3 = mo4533e;
                i5 = mo4533e2;
            } else {
                staggeredGridLayoutManager = this;
                view = mo4518b;
                i4 = mo4533e;
                i5 = i2;
                i2 = mo4533e2;
            }
            staggeredGridLayoutManager.mo3933I0(view, i4, i3, i5, i2);
            if (c0691c.f3644f) {
                m3984Y2(this.f3633y.f3832e, i);
            } else {
                m3990e3(c0697f2, this.f3633y.f3832e, i);
            }
            m3976O2(c0681v, this.f3633y);
            if (this.f3633y.f3835h && mo4518b.hasFocusable()) {
                if (c0691c.f3644f) {
                    this.f3612B.clear();
                } else {
                    this.f3612B.set(c0697f2.f3665e, false);
                    z2 = true;
                    z = false;
                }
            }
            z2 = true;
            z = false;
        }
        if (!z2) {
            m3976O2(c0681v, this.f3633y);
        }
        int mo4541m2 = this.f3633y.f3832e == -1 ? this.f3629u.mo4541m() - m3968A2(this.f3629u.mo4541m()) : m4004x2(this.f3629u.mo4537i()) - this.f3629u.mo4537i();
        if (mo4541m2 > 0) {
            return Math.min(c0742k.f3829b, mo4541m2);
        }
        return 0;
    }

    /* renamed from: n2 */
    private int m4000n2(int i) {
        int mo3956U = mo3956U();
        for (int i2 = 0; i2 < mo3956U; i2++) {
            int mo3994o0 = mo3994o0(mo3955T(i2));
            if (mo3994o0 >= 0 && mo3994o0 < i) {
                return mo3994o0;
            }
        }
        return 0;
    }

    /* renamed from: s2 */
    private int m4001s2(int i) {
        for (int mo3956U = mo3956U() - 1; mo3956U >= 0; mo3956U--) {
            int mo3994o0 = mo3994o0(mo3955T(mo3956U));
            if (mo3994o0 >= 0 && mo3994o0 < i) {
                return mo3994o0;
            }
        }
        return 0;
    }

    /* renamed from: t2 */
    private void m4002t2(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0, boolean z) {
        int mo4537i;
        int m4004x2 = m4004x2(Integer.MIN_VALUE);
        if (m4004x2 != Integer.MIN_VALUE && (mo4537i = this.f3629u.mo4537i() - m4004x2) > 0) {
            int i = mo4537i - (-mo4284T2(-mo4537i, c0681v, c0652a0));
            if (!z || i <= 0) {
                return;
            }
            this.f3629u.mo4546r(i);
        }
    }

    /* renamed from: u2 */
    private void m4003u2(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0, boolean z) {
        int mo4541m;
        int m3968A2 = m3968A2(SubsamplingScaleImageView.TILE_SIZE_AUTO);
        if (m3968A2 != Integer.MAX_VALUE && (mo4541m = m3968A2 - this.f3629u.mo4541m()) > 0) {
            int mo4284T2 = mo4541m - mo4284T2(mo4541m, c0681v, c0652a0);
            if (!z || mo4284T2 <= 0) {
                return;
            }
            this.f3629u.mo4546r(-mo4284T2);
        }
    }

    /* renamed from: x2 */
    private int m4004x2(int i) {
        int mo4348n = this.f3628t[0].mo4348n(i);
        for (int i2 = 1; i2 < this.f3627s; i2++) {
            int mo4348n2 = this.f3628t[i2].mo4348n(i);
            if (mo4348n2 > mo4348n) {
                mo4348n = mo4348n2;
            }
        }
        return mo4348n;
    }

    /* renamed from: y2 */
    private int m4005y2(int i) {
        int mo4352r = this.f3628t[0].mo4352r(i);
        for (int i2 = 1; i2 < this.f3627s; i2++) {
            int mo4352r2 = this.f3628t[i2].mo4352r(i);
            if (mo4352r2 > mo4352r) {
                mo4352r = mo4352r2;
            }
        }
        return mo4352r;
    }

    /* renamed from: z2 */
    private int m4006z2(int i) {
        int mo4348n = this.f3628t[0].mo4348n(i);
        for (int i2 = 1; i2 < this.f3627s; i2++) {
            int mo4348n2 = this.f3628t[i2].mo4348n(i);
            if (mo4348n2 < mo4348n) {
                mo4348n = mo4348n2;
            }
        }
        return mo4348n;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: B */
    public int mo3690B(RecyclerView.C0652a0 c0652a0) {
        return m3991f2(c0652a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: C */
    public int mo3643C(RecyclerView.C0652a0 c0652a0) {
        return m3993g2(c0652a0);
    }

    /* renamed from: C2 */
    public int mo4278C2() {
        return this.f3631w;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: D */
    public int mo3644D(RecyclerView.C0652a0 c0652a0) {
        return m3994h2(c0652a0);
    }

    /* renamed from: D2 */
    public int mo4279D2() {
        return this.f3627s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: E */
    public int mo3691E(RecyclerView.C0652a0 c0652a0) {
        return m3991f2(c0652a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: F */
    public int mo3646F(RecyclerView.C0652a0 c0652a0) {
        return m3993g2(c0652a0);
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
    View mo4280F2() {
        int i;
        int i2;
        boolean z;
        int mo3956U = mo3956U() - 1;
        BitSet bitSet = new BitSet(this.f3627s);
        bitSet.set(0, this.f3627s, true);
        int i3 = -1;
        char c = (this.f3631w != 1 || !mo4282H2()) ? (char) 65535 : (char) 1;
        if (this.f3611A) {
            i = -1;
        } else {
            i = mo3956U + 1;
            mo3956U = 0;
        }
        if (mo3956U < i) {
            i3 = 1;
        }
        while (mo3956U != i) {
            View mo3955T = mo3955T(mo3956U);
            C0691c c0691c = (C0691c) mo3955T.getLayoutParams();
            if (bitSet.get(c0691c.f3643e.f3665e)) {
                if (m3989e2(c0691c.f3643e)) {
                    return mo3955T;
                }
                bitSet.clear(c0691c.f3643e.f3665e);
            }
            if (!c0691c.f3644f && (i2 = mo3956U + i3) != i) {
                View mo3955T2 = mo3955T(i2);
                if (this.f3611A) {
                    int mo4532d = this.f3629u.mo4532d(mo3955T);
                    int mo4532d2 = this.f3629u.mo4532d(mo3955T2);
                    if (mo4532d < mo4532d2) {
                        return mo3955T;
                    }
                } else {
                    int mo4535g = this.f3629u.mo4535g(mo3955T);
                    int mo4535g2 = this.f3629u.mo4535g(mo3955T2);
                    if (mo4535g > mo4535g2) {
                        return mo3955T;
                    }
                }
                if (!z) {
                    continue;
                } else {
                    if ((c0691c.f3643e.f3665e - ((C0691c) mo3955T2.getLayoutParams()).f3643e.f3665e < 0) != (c < 0)) {
                        return mo3955T;
                    }
                }
            }
            mo3956U += i3;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G */
    public int mo3647G(RecyclerView.C0652a0 c0652a0) {
        return m3994h2(c0652a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G1 */
    public int mo3648G1(int i, RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0) {
        return mo4284T2(i, c0681v, c0652a0);
    }

    /* renamed from: G2 */
    public void mo4281G2() {
        this.f3615G.mo4308b();
        mo3926D1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: H1 */
    public void mo3692H1(int i) {
        C0695e c0695e = this.f3619K;
        if (c0695e != null && c0695e.f3651a != i) {
            c0695e.mo4329l();
        }
        this.f3613C = i;
        this.f3614D = Integer.MIN_VALUE;
        mo3926D1();
    }

    /* renamed from: H2 */
    boolean mo4282H2() {
        return mo3985k0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: I1 */
    public int mo3649I1(int i, RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0) {
        return mo4284T2(i, c0681v, c0652a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: L0 */
    public void mo3940L0(int i) {
        super.mo3940L0(i);
        for (int i2 = 0; i2 < this.f3627s; i2++) {
            this.f3628t[i2].mo4354t(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: M0 */
    public void mo3943M0(int i) {
        super.mo3943M0(i);
        for (int i2 = 0; i2 < this.f3627s; i2++) {
            this.f3628t[i2].mo4354t(i);
        }
    }

    /* renamed from: M2 */
    void mo4283M2(int i, RecyclerView.C0652a0 c0652a0) {
        int mo4298v2;
        int i2;
        if (i > 0) {
            mo4298v2 = mo4299w2();
            i2 = 1;
        } else {
            mo4298v2 = mo4298v2();
            i2 = -1;
        }
        this.f3633y.f3828a = true;
        m3988c3(mo4298v2, c0652a0);
        m3981U2(i2);
        C0742k c0742k = this.f3633y;
        c0742k.f3830c = mo4298v2 + c0742k.f3831d;
        c0742k.f3829b = Math.abs(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: N0 */
    public void mo3945N0(RecyclerView.AbstractC0662h abstractC0662h, RecyclerView.AbstractC0662h abstractC0662h2) {
        this.f3615G.mo4308b();
        for (int i = 0; i < this.f3627s; i++) {
            this.f3628t[i].mo4339e();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: N1 */
    public void mo3650N1(Rect rect, int i, int i2) {
        int m3642y;
        int m3642y2;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.f3631w == 1) {
            m3642y2 = RecyclerView.LayoutManager.m3642y(i2, rect.height() + paddingTop, mo3989m0());
            m3642y = RecyclerView.LayoutManager.m3642y(i, (this.f3632x * this.f3627s) + paddingLeft, mo3991n0());
        } else {
            m3642y = RecyclerView.LayoutManager.m3642y(i, rect.width() + paddingLeft, mo3991n0());
            m3642y2 = RecyclerView.LayoutManager.m3642y(i2, (this.f3632x * this.f3627s) + paddingTop, mo3989m0());
        }
        mo3944M1(m3642y, m3642y2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: O */
    public RecyclerView.C0674p mo3651O() {
        return this.f3631w == 0 ? new C0691c(-2, -1) : new C0691c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: P */
    public RecyclerView.C0674p mo3653P(Context context, AttributeSet attributeSet) {
        return new C0691c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: Q */
    public RecyclerView.C0674p mo3654Q(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0691c((ViewGroup.MarginLayoutParams) layoutParams) : new C0691c(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: R0 */
    public void mo3699R0(RecyclerView recyclerView, RecyclerView.C0681v c0681v) {
        super.mo3699R0(recyclerView, c0681v);
        mo4017y1(this.f3626R);
        for (int i = 0; i < this.f3627s; i++) {
            this.f3628t[i].mo4339e();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: S0 */
    public View mo3655S0(View view, int i, RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0) {
        View mo3942M;
        View mo4349o;
        if (mo3956U() == 0 || (mo3942M = mo3942M(view)) == null) {
            return null;
        }
        m3980S2();
        int m3995i2 = m3995i2(i);
        if (m3995i2 == Integer.MIN_VALUE) {
            return null;
        }
        C0691c c0691c = (C0691c) mo3942M.getLayoutParams();
        boolean z = c0691c.f3644f;
        C0697f c0697f = c0691c.f3643e;
        int mo4299w2 = m3995i2 == 1 ? mo4299w2() : mo4298v2();
        m3988c3(mo4299w2, c0652a0);
        m3981U2(m3995i2);
        C0742k c0742k = this.f3633y;
        c0742k.f3830c = c0742k.f3831d + mo4299w2;
        c0742k.f3829b = (int) (this.f3629u.mo4542n() * 0.33333334f);
        C0742k c0742k2 = this.f3633y;
        c0742k2.f3835h = true;
        c0742k2.f3828a = false;
        m3999m2(c0681v, c0742k2, c0652a0);
        this.f3617I = this.f3611A;
        if (!z && (mo4349o = c0697f.mo4349o(mo4299w2, m3995i2)) != null && mo4349o != mo3942M) {
            return mo4349o;
        }
        if (m3974L2(m3995i2)) {
            for (int i2 = this.f3627s - 1; i2 >= 0; i2--) {
                View mo4349o2 = this.f3628t[i2].mo4349o(mo4299w2, m3995i2);
                if (mo4349o2 != null && mo4349o2 != mo3942M) {
                    return mo4349o2;
                }
            }
        } else {
            for (int i3 = 0; i3 < this.f3627s; i3++) {
                View mo4349o3 = this.f3628t[i3].mo4349o(mo4299w2, m3995i2);
                if (mo4349o3 != null && mo4349o3 != mo3942M) {
                    return mo4349o3;
                }
            }
        }
        boolean z2 = (this.f3634z ^ true) == (m3995i2 == -1);
        if (!z) {
            View mo3697N = mo3697N(z2 ? c0697f.mo4340f() : c0697f.mo4342h());
            if (mo3697N != null && mo3697N != mo3942M) {
                return mo3697N;
            }
        }
        if (m3974L2(m3995i2)) {
            for (int i4 = this.f3627s - 1; i4 >= 0; i4--) {
                if (i4 != c0697f.f3665e) {
                    C0697f[] c0697fArr = this.f3628t;
                    View mo3697N2 = mo3697N(z2 ? c0697fArr[i4].mo4340f() : c0697fArr[i4].mo4342h());
                    if (mo3697N2 != null && mo3697N2 != mo3942M) {
                        return mo3697N2;
                    }
                }
            }
        } else {
            for (int i5 = 0; i5 < this.f3627s; i5++) {
                C0697f[] c0697fArr2 = this.f3628t;
                View mo3697N3 = mo3697N(z2 ? c0697fArr2[i5].mo4340f() : c0697fArr2[i5].mo4342h());
                if (mo3697N3 != null && mo3697N3 != mo3942M) {
                    return mo3697N3;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: T0 */
    public void mo3701T0(AccessibilityEvent accessibilityEvent) {
        super.mo3701T0(accessibilityEvent);
        if (mo3956U() > 0) {
            View mo4295p2 = mo4295p2(false);
            View mo4294o2 = mo4294o2(false);
            if (mo4295p2 == null || mo4294o2 == null) {
                return;
            }
            int mo3994o0 = mo3994o0(mo4295p2);
            int mo3994o02 = mo3994o0(mo4294o2);
            if (mo3994o0 < mo3994o02) {
                accessibilityEvent.setFromIndex(mo3994o0);
                accessibilityEvent.setToIndex(mo3994o02);
                return;
            }
            accessibilityEvent.setFromIndex(mo3994o02);
            accessibilityEvent.setToIndex(mo3994o0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: T1 */
    public void mo3702T1(RecyclerView recyclerView, RecyclerView.C0652a0 c0652a0, int i) {
        C0743l c0743l = new C0743l(recyclerView.getContext());
        c0743l.mo4271p(i);
        mo3958U1(c0743l);
    }

    /* renamed from: T2 */
    int mo4284T2(int i, RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0) {
        if (mo3956U() == 0 || i == 0) {
            return 0;
        }
        mo4283M2(i, c0652a0);
        int m3999m2 = m3999m2(c0681v, this.f3633y, c0652a0);
        if (this.f3633y.f3829b >= m3999m2) {
            i = i < 0 ? -m3999m2 : m3999m2;
        }
        this.f3629u.mo4546r(-i);
        this.f3617I = this.f3611A;
        C0742k c0742k = this.f3633y;
        c0742k.f3829b = 0;
        m3976O2(c0681v, c0742k);
        return i;
    }

    /* renamed from: V2 */
    public void mo4285V2(int i) {
        if (i == 0 || i == 1) {
            mo3720r(null);
            if (i == this.f3631w) {
                return;
            }
            this.f3631w = i;
            AbstractC0747o abstractC0747o = this.f3629u;
            this.f3629u = this.f3630v;
            this.f3630v = abstractC0747o;
            mo3926D1();
            return;
        }
        throw new IllegalArgumentException("invalid orientation.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: W1 */
    public boolean mo3656W1() {
        return this.f3619K == null;
    }

    /* renamed from: W2 */
    public void mo4286W2(boolean z) {
        mo3720r(null);
        C0695e c0695e = this.f3619K;
        if (c0695e != null && c0695e.f3658h != z) {
            c0695e.f3658h = z;
        }
        this.f3634z = z;
        mo3926D1();
    }

    /* renamed from: X2 */
    public void mo4287X2(int i) {
        mo3720r(null);
        if (i != this.f3627s) {
            mo4281G2();
            this.f3627s = i;
            this.f3612B = new BitSet(this.f3627s);
            this.f3628t = new C0697f[this.f3627s];
            for (int i2 = 0; i2 < this.f3627s; i2++) {
                this.f3628t[i2] = new C0697f(i2);
            }
            mo3926D1();
        }
    }

    /* renamed from: Z1 */
    boolean mo4288Z1() {
        int mo4348n = this.f3628t[0].mo4348n(Integer.MIN_VALUE);
        for (int i = 1; i < this.f3627s; i++) {
            if (this.f3628t[i].mo4348n(Integer.MIN_VALUE) != mo4348n) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0686z.AbstractC0688b
    /* renamed from: a */
    public PointF mo3704a(int i) {
        int m3987c2 = m3987c2(i);
        PointF pointF = new PointF();
        if (m3987c2 == 0) {
            return null;
        }
        if (this.f3631w == 0) {
            pointF.x = m3987c2;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = m3987c2;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a1 */
    public void mo3660a1(RecyclerView recyclerView, int i, int i2) {
        m3970E2(i, i2, 1);
    }

    /* renamed from: a2 */
    boolean mo4289a2() {
        int mo4352r = this.f3628t[0].mo4352r(Integer.MIN_VALUE);
        for (int i = 1; i < this.f3627s; i++) {
            if (this.f3628t[i].mo4352r(Integer.MIN_VALUE) != mo4352r) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a3 */
    boolean mo4290a3(RecyclerView.C0652a0 c0652a0, C0690b c0690b) {
        int i;
        int mo4541m;
        int mo4535g;
        boolean z = false;
        if (!c0652a0.mo4030e() && (i = this.f3613C) != -1) {
            if (i >= 0 && i < c0652a0.mo4027b()) {
                C0695e c0695e = this.f3619K;
                if (c0695e == null || c0695e.f3651a == -1 || c0695e.f3653c < 1) {
                    View mo3697N = mo3697N(this.f3613C);
                    if (mo3697N != null) {
                        c0690b.f3636a = this.f3611A ? mo4299w2() : mo4298v2();
                        if (this.f3614D != Integer.MIN_VALUE) {
                            if (c0690b.f3638c) {
                                mo4541m = this.f3629u.mo4537i() - this.f3614D;
                                mo4535g = this.f3629u.mo4532d(mo3697N);
                            } else {
                                mo4541m = this.f3629u.mo4541m() + this.f3614D;
                                mo4535g = this.f3629u.mo4535g(mo3697N);
                            }
                            c0690b.f3637b = mo4541m - mo4535g;
                            return true;
                        } else if (this.f3629u.mo4533e(mo3697N) > this.f3629u.mo4542n()) {
                            c0690b.f3637b = c0690b.f3638c ? this.f3629u.mo4537i() : this.f3629u.mo4541m();
                            return true;
                        } else {
                            int mo4535g2 = this.f3629u.mo4535g(mo3697N) - this.f3629u.mo4541m();
                            if (mo4535g2 < 0) {
                                c0690b.f3637b = -mo4535g2;
                                return true;
                            }
                            int mo4537i = this.f3629u.mo4537i() - this.f3629u.mo4532d(mo3697N);
                            if (mo4537i < 0) {
                                c0690b.f3637b = mo4537i;
                                return true;
                            }
                            c0690b.f3637b = Integer.MIN_VALUE;
                        }
                    } else {
                        int i2 = this.f3613C;
                        c0690b.f3636a = i2;
                        int i3 = this.f3614D;
                        if (i3 == Integer.MIN_VALUE) {
                            if (m3987c2(i2) == 1) {
                                z = true;
                            }
                            c0690b.f3638c = z;
                            c0690b.mo4301a();
                        } else {
                            c0690b.mo4302b(i3);
                        }
                        c0690b.f3639d = true;
                    }
                } else {
                    c0690b.f3637b = Integer.MIN_VALUE;
                    c0690b.f3636a = this.f3613C;
                }
                return true;
            }
            this.f3613C = -1;
            this.f3614D = Integer.MIN_VALUE;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: b1 */
    public void mo3661b1(RecyclerView recyclerView) {
        this.f3615G.mo4308b();
        mo3926D1();
    }

    /* renamed from: b3 */
    void mo4291b3(RecyclerView.C0652a0 c0652a0, C0690b c0690b) {
        if (!mo4290a3(c0652a0, c0690b) && !m3985Z2(c0652a0, c0690b)) {
            c0690b.mo4301a();
            c0690b.f3636a = 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: c1 */
    public void mo3662c1(RecyclerView recyclerView, int i, int i2, int i3) {
        m3970E2(i, i2, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: d1 */
    public void mo3663d1(RecyclerView recyclerView, int i, int i2) {
        m3970E2(i, i2, 2);
    }

    /* renamed from: d2 */
    boolean mo4292d2() {
        int mo4298v2;
        int mo4299w2;
        if (mo3956U() == 0 || this.f3616H == 0 || !mo4016y0()) {
            return false;
        }
        if (this.f3611A) {
            mo4298v2 = mo4299w2();
            mo4299w2 = mo4298v2();
        } else {
            mo4298v2 = mo4298v2();
            mo4299w2 = mo4299w2();
        }
        if (mo4298v2 == 0 && mo4280F2() != null) {
            this.f3615G.mo4308b();
        } else if (!this.f3623O) {
            return false;
        } else {
            int i = this.f3611A ? -1 : 1;
            int i2 = mo4299w2 + 1;
            C0692d.C0693a mo4311e = this.f3615G.mo4311e(mo4298v2, i2, i, true);
            if (mo4311e == null) {
                this.f3623O = false;
                this.f3615G.mo4310d(i2);
                return false;
            }
            C0692d.C0693a mo4311e2 = this.f3615G.mo4311e(mo4298v2, mo4311e.f3647a, i * (-1), true);
            if (mo4311e2 == null) {
                this.f3615G.mo4310d(mo4311e.f3647a);
            } else {
                this.f3615G.mo4310d(mo4311e2.f3647a + 1);
            }
        }
        mo3927E1();
        mo3926D1();
        return true;
    }

    /* renamed from: d3 */
    void mo4293d3(int i) {
        this.f3632x = i / this.f3627s;
        this.f3620L = View.MeasureSpec.makeMeasureSpec(i, this.f3630v.mo4539k());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: f1 */
    public void mo3664f1(RecyclerView recyclerView, int i, int i2, Object obj) {
        m3970E2(i, i2, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: g1 */
    public void mo3665g1(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0) {
        m3973K2(c0681v, c0652a0, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: h1 */
    public void mo3667h1(RecyclerView.C0652a0 c0652a0) {
        super.mo3667h1(c0652a0);
        this.f3613C = -1;
        this.f3614D = Integer.MIN_VALUE;
        this.f3619K = null;
        this.f3622N.mo4303c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: l1 */
    public void mo3714l1(Parcelable parcelable) {
        if (parcelable instanceof C0695e) {
            C0695e c0695e = (C0695e) parcelable;
            this.f3619K = c0695e;
            if (this.f3613C != -1) {
                c0695e.mo4329l();
                this.f3619K.mo4327C();
            }
            mo3926D1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: m1 */
    public Parcelable mo3716m1() {
        int mo4352r;
        int mo4541m;
        int[] iArr;
        if (this.f3619K != null) {
            return new C0695e(this.f3619K);
        }
        C0695e c0695e = new C0695e();
        c0695e.f3658h = this.f3634z;
        c0695e.f3659i = this.f3617I;
        c0695e.f3660j = this.f3618J;
        C0692d c0692d = this.f3615G;
        if (c0692d == null || (iArr = c0692d.f3645a) == null) {
            c0695e.f3655e = 0;
        } else {
            c0695e.f3656f = iArr;
            c0695e.f3655e = iArr.length;
            c0695e.f3657g = c0692d.f3646b;
        }
        if (mo3956U() > 0) {
            c0695e.f3651a = this.f3617I ? mo4299w2() : mo4298v2();
            c0695e.f3652b = mo4296q2();
            int i = this.f3627s;
            c0695e.f3653c = i;
            c0695e.f3654d = new int[i];
            for (int i2 = 0; i2 < this.f3627s; i2++) {
                if (this.f3617I) {
                    mo4352r = this.f3628t[i2].mo4348n(Integer.MIN_VALUE);
                    if (mo4352r != Integer.MIN_VALUE) {
                        mo4541m = this.f3629u.mo4537i();
                        mo4352r -= mo4541m;
                        c0695e.f3654d[i2] = mo4352r;
                    } else {
                        c0695e.f3654d[i2] = mo4352r;
                    }
                } else {
                    mo4352r = this.f3628t[i2].mo4352r(Integer.MIN_VALUE);
                    if (mo4352r != Integer.MIN_VALUE) {
                        mo4541m = this.f3629u.mo4541m();
                        mo4352r -= mo4541m;
                        c0695e.f3654d[i2] = mo4352r;
                    } else {
                        c0695e.f3654d[i2] = mo4352r;
                    }
                }
            }
        } else {
            c0695e.f3651a = -1;
            c0695e.f3652b = -1;
            c0695e.f3653c = 0;
        }
        return c0695e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: n1 */
    public void mo3992n1(int i) {
        if (i == 0) {
            mo4292d2();
        }
    }

    /* renamed from: o2 */
    View mo4294o2(boolean z) {
        int mo4541m = this.f3629u.mo4541m();
        int mo4537i = this.f3629u.mo4537i();
        View view = null;
        for (int mo3956U = mo3956U() - 1; mo3956U >= 0; mo3956U--) {
            View mo3955T = mo3955T(mo3956U);
            int mo4535g = this.f3629u.mo4535g(mo3955T);
            int mo4532d = this.f3629u.mo4532d(mo3955T);
            if (mo4532d > mo4541m && mo4535g < mo4537i) {
                if (mo4532d <= mo4537i || !z) {
                    return mo3955T;
                }
                if (view == null) {
                    view = mo3955T;
                }
            }
        }
        return view;
    }

    /* renamed from: p2 */
    View mo4295p2(boolean z) {
        int mo4541m = this.f3629u.mo4541m();
        int mo4537i = this.f3629u.mo4537i();
        int mo3956U = mo3956U();
        View view = null;
        for (int i = 0; i < mo3956U; i++) {
            View mo3955T = mo3955T(i);
            int mo4535g = this.f3629u.mo4535g(mo3955T);
            if (this.f3629u.mo4532d(mo3955T) > mo4541m && mo4535g < mo4537i) {
                if (mo4535g >= mo4541m || !z) {
                    return mo3955T;
                }
                if (view == null) {
                    view = mo3955T;
                }
            }
        }
        return view;
    }

    /* renamed from: q2 */
    int mo4296q2() {
        View mo4294o2 = this.f3611A ? mo4294o2(true) : mo4295p2(true);
        if (mo4294o2 == null) {
            return -1;
        }
        return mo3994o0(mo4294o2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: r */
    public void mo3720r(String str) {
        if (this.f3619K == null) {
            super.mo3720r(str);
        }
    }

    /* renamed from: r2 */
    public int[] mo4297r2(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f3627s];
        } else if (iArr.length < this.f3627s) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f3627s + ", array size:" + iArr.length);
        }
        for (int i = 0; i < this.f3627s; i++) {
            iArr[i] = this.f3628t[i].mo4341g();
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: v */
    public boolean mo3721v() {
        return this.f3631w == 0;
    }

    /* renamed from: v2 */
    int mo4298v2() {
        if (mo3956U() == 0) {
            return 0;
        }
        return mo3994o0(mo3955T(0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: w */
    public boolean mo3722w() {
        return this.f3631w == 1;
    }

    /* renamed from: w2 */
    int mo4299w2() {
        int mo3956U = mo3956U();
        if (mo3956U == 0) {
            return 0;
        }
        return mo3994o0(mo3955T(mo3956U - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: x */
    public boolean mo3674x(RecyclerView.C0674p c0674p) {
        return c0674p instanceof C0691c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: z */
    public void mo3725z(int i, int i2, RecyclerView.C0652a0 c0652a0, RecyclerView.LayoutManager.AbstractC0650c abstractC0650c) {
        int mo4348n;
        int i3;
        if (this.f3631w != 0) {
            i = i2;
        }
        if (mo3956U() == 0 || i == 0) {
            return;
        }
        mo4283M2(i, c0652a0);
        int[] iArr = this.f3625Q;
        if (iArr == null || iArr.length < this.f3627s) {
            this.f3625Q = new int[this.f3627s];
        }
        int i4 = 0;
        for (int i5 = 0; i5 < this.f3627s; i5++) {
            C0742k c0742k = this.f3633y;
            if (c0742k.f3831d == -1) {
                mo4348n = c0742k.f3833f;
                i3 = this.f3628t[i5].mo4352r(mo4348n);
            } else {
                mo4348n = this.f3628t[i5].mo4348n(c0742k.f3834g);
                i3 = this.f3633y.f3834g;
            }
            int i6 = mo4348n - i3;
            if (i6 >= 0) {
                this.f3625Q[i4] = i6;
                i4++;
            }
        }
        Arrays.sort(this.f3625Q, 0, i4);
        for (int i7 = 0; i7 < i4 && this.f3633y.mo4517a(c0652a0); i7++) {
            abstractC0650c.mo4024a(this.f3633y.f3830c, this.f3625Q[i7]);
            C0742k c0742k2 = this.f3633y;
            c0742k2.f3830c += c0742k2.f3831d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: z0 */
    public boolean mo3726z0() {
        return this.f3616H != 0;
    }
}

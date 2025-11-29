package com.duoduo.ui.widgets;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: OrientationHelper.java */
/* loaded from: classes.dex */
public abstract class l {
    public static final int HORIZONTAL = 0;
    public static final int VERTICAL = 1;

    /* renamed from: d  reason: collision with root package name */
    private static final int f4673d = Integer.MIN_VALUE;

    /* renamed from: a  reason: collision with root package name */
    protected final RecyclerView.o f4674a;

    /* renamed from: b  reason: collision with root package name */
    private int f4675b;

    /* renamed from: c  reason: collision with root package name */
    final Rect f4676c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OrientationHelper.java */
    /* loaded from: classes.dex */
    public static class a extends l {
        a(RecyclerView.o oVar) {
            super(oVar, null);
        }

        /* renamed from: ًًًًًٌٌٍُْْٟٖٖٟٕٜٜٜٖٓٗٛ٘ٗٗٙٓٚٞٓٚٞٙٚٗ٘٘ٚٞ  reason: not valid java name and contains not printable characters */
        private static String m3771(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 51273));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 23147));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 42019));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍََُُُِِّْٟٕٜٟٟٜٕٜٕٕٕٕٔٔ٘ٔٓٝٝٞٙٚٙٞٔ٘ٚٔ  reason: not valid java name and contains not printable characters */
        private static int m3772(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1774422584);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.duoduo.ui.widgets.l
        public int a() {
            return this.f4674a.t();
        }

        @Override // com.duoduo.ui.widgets.l
        public int b() {
            return this.f4674a.t() - this.f4674a.q();
        }

        @Override // com.duoduo.ui.widgets.l
        public int c(View view) {
            RecyclerView.LayoutParams layoutParams = view.getLayoutParams();
            return this.f4674a.j(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }

        @Override // com.duoduo.ui.widgets.l
        public int d(View view) {
            return this.f4674a.i(view) - ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).leftMargin;
        }

        @Override // com.duoduo.ui.widgets.l
        public int e(View view) {
            this.f4674a.a(view, true, this.f4676c);
            return this.f4676c.right;
        }

        @Override // com.duoduo.ui.widgets.l
        public int f() {
            return this.f4674a.p();
        }

        @Override // com.duoduo.ui.widgets.l
        public int g() {
            this.f4674a.t();
            this.f4674a.p();
            this.f4674a.q();
            return (this.f4674a.t() - this.f4674a.p()) - this.f4674a.q();
        }

        @Override // com.duoduo.ui.widgets.l
        public int i() {
            return (this.f4674a.h() - this.f4674a.s()) - this.f4674a.n();
        }

        @Override // com.duoduo.ui.widgets.l
        public int a(View view) {
            return this.f4674a.l(view) + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin;
        }

        @Override // com.duoduo.ui.widgets.l
        public int b(View view) {
            RecyclerView.LayoutParams layoutParams = view.getLayoutParams();
            return this.f4674a.k(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        }

        @Override // com.duoduo.ui.widgets.l
        public int f(View view) {
            this.f4674a.a(view, true, this.f4676c);
            return this.f4676c.left;
        }

        @Override // com.duoduo.ui.widgets.l
        public int c() {
            return this.f4674a.q();
        }

        @Override // com.duoduo.ui.widgets.l
        public int d() {
            return this.f4674a.u();
        }

        @Override // com.duoduo.ui.widgets.l
        public int e() {
            return this.f4674a.i();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OrientationHelper.java */
    /* loaded from: classes.dex */
    public static class b extends l {
        b(RecyclerView.o oVar) {
            super(oVar, null);
        }

        /* renamed from: ٍََُُُِّّّْٖٟٟٕٜٕٛٝٚٔٗٗٝٞٝٓٛٓ٘ٛٓٚ٘ٚٞٗٓٗٓ  reason: not valid java name and contains not printable characters */
        private static String m3773(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 49128));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 45082));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 65280));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌَُُِّْْْْٜٟٕٕٟٖٛٗٗٝٝٗٝٝٛ٘ٔٛٔٝٝ٘ٗ٘ٙٝٗ  reason: not valid java name and contains not printable characters */
        private static int m3774(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-479043632);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.duoduo.ui.widgets.l
        public int a() {
            return this.f4674a.h();
        }

        @Override // com.duoduo.ui.widgets.l
        public int b() {
            return this.f4674a.h() - this.f4674a.n();
        }

        @Override // com.duoduo.ui.widgets.l
        public int c(View view) {
            RecyclerView.LayoutParams layoutParams = view.getLayoutParams();
            return this.f4674a.k(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        }

        @Override // com.duoduo.ui.widgets.l
        public int d(View view) {
            return this.f4674a.m(view) - ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin;
        }

        @Override // com.duoduo.ui.widgets.l
        public int e(View view) {
            this.f4674a.a(view, true, this.f4676c);
            return this.f4676c.bottom;
        }

        @Override // com.duoduo.ui.widgets.l
        public int f() {
            return this.f4674a.s();
        }

        @Override // com.duoduo.ui.widgets.l
        public int g() {
            return (this.f4674a.h() - this.f4674a.s()) - this.f4674a.n();
        }

        @Override // com.duoduo.ui.widgets.l
        public int i() {
            return (this.f4674a.t() - this.f4674a.p()) - this.f4674a.q();
        }

        @Override // com.duoduo.ui.widgets.l
        public int a(View view) {
            return this.f4674a.h(view) + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        }

        @Override // com.duoduo.ui.widgets.l
        public int b(View view) {
            RecyclerView.LayoutParams layoutParams = view.getLayoutParams();
            return this.f4674a.j(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }

        @Override // com.duoduo.ui.widgets.l
        public int f(View view) {
            this.f4674a.a(view, true, this.f4676c);
            return this.f4676c.top;
        }

        @Override // com.duoduo.ui.widgets.l
        public int c() {
            return this.f4674a.n();
        }

        @Override // com.duoduo.ui.widgets.l
        public int d() {
            return this.f4674a.i();
        }

        @Override // com.duoduo.ui.widgets.l
        public int e() {
            return this.f4674a.u();
        }
    }

    /* synthetic */ l(RecyclerView.o oVar, a aVar) {
        this(oVar);
    }

    public static l a(RecyclerView.o oVar, int i2) {
        if (i2 == 0) {
            return a(oVar);
        }
        if (i2 == 1) {
            return b(oVar);
        }
        throw new IllegalArgumentException(m3770("ﳏ䵍歘ﾞﳊ䵊歊\uffdfﳉ䵑歇ﾚﳈ䵗歏ﾋﳏ䵌歀").intern());
    }

    public static l b(RecyclerView.o oVar) {
        return new b(oVar);
    }

    /* renamed from: ًًًٌٍٍٍَُُِّْٖٜٟٜٖٜ٘ٓٓٛٝ٘ٛٗٔٔٗٞٗٔٞٓٔٓٚ٘ٛ  reason: not valid java name and contains not printable characters */
    private static int m3769(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1539972840;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٌٍِِّّّْْٖٕٟٟٖٖٟٜٖٝٝٔٚ٘ٙٛٚ٘ٙٓٙٔ٘ٗٝٗ  reason: not valid java name and contains not printable characters */
    private static String m3770(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 64678));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 19747));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 27438));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public abstract int a();

    public abstract int a(View view);

    public abstract int b();

    public abstract int b(View view);

    public abstract int c();

    public abstract int c(View view);

    public abstract int d();

    public abstract int d(View view);

    public abstract int e();

    public abstract int e(View view);

    public abstract int f();

    public abstract int f(View view);

    public abstract int g();

    public int h() {
        if (Integer.MIN_VALUE == this.f4675b) {
            return 0;
        }
        return g() - this.f4675b;
    }

    public abstract int i();

    public void j() {
        this.f4675b = g();
    }

    private l(RecyclerView.o oVar) {
        this.f4675b = Integer.MIN_VALUE;
        this.f4676c = new Rect();
        this.f4674a = oVar;
    }

    public static l a(RecyclerView.o oVar) {
        return new a(oVar);
    }
}

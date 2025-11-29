package com.duoduo.ui.widgets;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.AbsListView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.duoduo.dj.App;
import com.duoduo.ui.widgets.h;
import com.duoduo.util.b0;
import com.duoduo.util.k0;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import com.yalantis.ucrop.view.CropImageView;

/* compiled from: PullableView.java */
/* loaded from: classes.dex */
public class o implements h, AbsListView.OnScrollListener, View.OnTouchListener {
    private static final String p = "PullableView";
    private static final int q = 0;
    private static final int r = 1;
    private static final int s = 2;
    public static int state = 0;
    private static final int t = 3;
    private static final int u = 4;
    private static final int v = 5;
    private static final int w = 3;

    /* renamed from: a  reason: collision with root package name */
    private LayoutInflater f4729a;

    /* renamed from: b  reason: collision with root package name */
    private LinearLayout f4730b;

    /* renamed from: c  reason: collision with root package name */
    private TextView f4731c;

    /* renamed from: d  reason: collision with root package name */
    private ImageView f4732d;

    /* renamed from: e  reason: collision with root package name */
    private RotateAnimation f4733e;

    /* renamed from: f  reason: collision with root package name */
    private RotateAnimation f4734f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f4735g;

    /* renamed from: h  reason: collision with root package name */
    private int f4736h;

    /* renamed from: i  reason: collision with root package name */
    private int f4737i;

    /* renamed from: j  reason: collision with root package name */
    private int f4738j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f4739k;
    private h.a l;
    private AbsListView.OnScrollListener m;
    private boolean n = true;
    private AbsListView o;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PullableView.java */
    /* loaded from: classes.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        /* renamed from: ًًٌٍٍٍٍََُُُِّْْٟٜٕٜٜٜٚٓٓٓٞٗٞٝٛٔٔٝ٘ٝ٘ٝٔٛ  reason: not valid java name and contains not printable characters */
        private static int m3843(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 64699564;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍٍٍٍٍَُِِِّّّّْْٕٟٟٖٟٟٝٞٝٙٚٛٓٙٛٔٓٓٞٚٗ٘  reason: not valid java name and contains not printable characters */
        private static String m3844(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 31182));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 48183));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 10435));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            o.this.f4730b.setPadding(0, ((Integer) valueAnimator.getAnimatedValue()).intValue(), 0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PullableView.java */
    /* loaded from: classes.dex */
    public class b extends AnimatorListenerAdapter {
        b() {
        }

        /* renamed from: ًًًًٍٍٍٍََُُُُِِِّّْْٟٜٖٜٖٚٚ٘ٗٗٛٚٚٙٞٚٝ٘ٞ  reason: not valid java name and contains not printable characters */
        private static String m3845(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 56294));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 49996));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 190));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍُُُُُِِِٜٖٟٖٖٕٜٜٜٚٚٛٙٗٝٔٛٔٓٔٗٛٙ٘ٝٔٙ  reason: not valid java name and contains not printable characters */
        private static int m3846(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1460412437);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            o.this.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PullableView.java */
    /* loaded from: classes.dex */
    public class c implements Runnable {
        c() {
        }

        /* renamed from: ًًٌٌََُُُّّّْْْْْٟٕٜٟٜٜٟٜٛٓٝ٘ٙٝٛٓٔ٘ٗٛٞ٘٘  reason: not valid java name and contains not printable characters */
        private static String m3847(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 32061));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 50045));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 63278));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٍُُْْٖٜٜٟٜٖٜٜٟٟٕٝ٘ٝٗ٘ٗٗٓٙٓٔٓٛٗٗٛٚٔٓٞٚ  reason: not valid java name and contains not printable characters */
        private static int m3848(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1553661722);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            o.this.e();
        }
    }

    public o(AbsListView absListView) {
        this.o = absListView;
        this.o.setOnTouchListener(this);
    }

    private void c() {
        int i2 = state;
        String intern = m3842("츐ニ੮ﾓ측ボ੮ﾚ츖プ੧ﾈ").intern();
        if (i2 == 0) {
            this.f4732d.setVisibility(0);
            this.f4731c.setVisibility(0);
            this.f4732d.clearAnimation();
            this.f4732d.startAnimation(this.f4733e);
            this.f4731c.setText(k0.b(m3841(-24214602)));
            Log.v(intern, m3842("鄓拳碴\u9ffeㅌ埀唂귈꯰").intern());
        } else if (i2 == 1) {
            this.f4731c.setVisibility(0);
            this.f4732d.clearAnimation();
            this.f4732d.setVisibility(0);
            if (this.f4739k) {
                this.f4739k = false;
                this.f4732d.startAnimation(this.f4734f);
            }
            this.f4731c.setText(k0.b(m3841(-24214615)));
            Log.v(intern, m3842("鄓拳碴\u9ffeㅌ纵棋귈꯰").intern());
            this.o.setOverScrollMode(2);
        } else if (i2 != 2) {
            int i3 = m3841(-24542358);
            if (i2 == 3) {
                this.f4730b.setPadding(0, this.f4736h * (-1), 0, 0);
                this.f4732d.clearAnimation();
                this.f4732d.setImageResource(i3);
                com.duoduo.util.v0.a.d(intern, m3842("鄓拳碴\u9ffeㅌペ੭ﾑ츥").intern());
                this.o.setOverScrollMode(0);
            } else if (i2 == 5) {
                this.f4730b.setPadding(0, this.f4736h * (-1), 0, 0);
                this.f4732d.clearAnimation();
                this.f4732d.setImageResource(i3);
                this.f4731c.setText(k0.b(m3841(-24214604)));
                Log.v(intern, m3842("鄓拳碴\u9ffeㅌホੰﾍ츯ヌ").intern());
                state = 3;
                this.o.setOverScrollMode(0);
            }
        } else {
            this.f4730b.setPadding(0, 0, 0, 0);
            this.f4732d.clearAnimation();
            this.f4732d.setVisibility(8);
            this.f4731c.setText(k0.b(m3841(-24214601)));
            com.duoduo.util.v0.a.d(intern, m3842("鄓拳碴\u9ffe칬寝崪귈꯰ゐਬ\uffd1").intern());
        }
    }

    private void d() {
        if (this.l != null) {
            b0.a(m3842("츲ホ\u0a64ﾍ츥ネ੪ﾠ츧ヌ੫ﾛ").intern(), 1L);
            this.l.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        state = 2;
        c();
        d();
        com.duoduo.util.v0.a.d(m3842("츐ニ੮ﾓ측ボ੮ﾚ츖プ੧ﾈ").intern(), m3842("뭱埀唂귈꯰䈈樃ó鱰ペ੭ﾑ츥䈈樃").intern());
    }

    /* renamed from: ًًٌٍٍٍٍَِِِّّّّْْٟٟٖٜٖٜٟٖٕٞ٘ٝٗٗٔ٘ٞ٘ٙٓٛٔٞ  reason: not valid java name and contains not printable characters */
    private static int m3841(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 44099969;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٍٍََََِِِّٕٖٟٜٜٟٖٖٟٟٖٟٜٙٚٞٛٔٔٞ٘ٔٓ٘ٔٗٞ  reason: not valid java name and contains not printable characters */
    private static String m3842(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 52800));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 12478));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 2562));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.duoduo.ui.widgets.h
    public ListAdapter getViewAdapter() {
        return (ListAdapter) this.o.getAdapter();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i2, int i3, int i4) {
        this.f4738j = i2;
        AbsListView.OnScrollListener onScrollListener = this.m;
        if (onScrollListener != null) {
            onScrollListener.onScroll(absListView, i2, i3, i4);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i2) {
        AbsListView.OnScrollListener onScrollListener = this.m;
        if (onScrollListener != null) {
            onScrollListener.onScrollStateChanged(absListView, i2);
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.n) {
            return false;
        }
        int action = motionEvent.getAction();
        String intern = m3842("츐ニ੮ﾓ측ボ੮ﾚ츖プ੧ﾈ").intern();
        if (action != 0) {
            if (action == 1) {
                int i2 = state;
                if (!(i2 == 2 || i2 == 4)) {
                    if (i2 == 1) {
                        state = 3;
                        c();
                        Log.v(intern, m3842("뭱纵棋귈꯰䈈樃ó鱰ペ੭ﾑ츥䈈樃").intern());
                    }
                    if (state == 0) {
                        e();
                    }
                }
                this.f4735g = false;
                this.f4739k = false;
            } else if (action == 2) {
                int y = (int) motionEvent.getY();
                if (!this.f4735g && this.f4738j == 0) {
                    Log.v(intern, m3842("饨ビ੭ﾉ츥啈娛瑏鄕纵䕏肑").intern());
                    this.f4735g = true;
                    this.f4737i = y;
                }
                int i3 = state;
                if (!(i3 == 2 || !this.f4735g || i3 == 4)) {
                    if (i3 == 0) {
                        this.o.setSelection(0);
                        int i4 = this.f4737i;
                        if ((y - i4) / 3 < this.f4736h && y - i4 > 0) {
                            state = 1;
                            c();
                            Log.v(intern, m3842("뭱埀唂귈꯰䈈樃炓鶘抎䐉鴶鱷唎碴\u9ffe").intern());
                        } else if (y - this.f4737i <= 0) {
                            state = 3;
                            c();
                            com.duoduo.util.v0.a.d(intern, m3842("뭱埀唂귈꯰䈈樃炓鶘抎੦ﾐ츮ホ碴\u9ffe").intern());
                        }
                    }
                    if (state == 1) {
                        this.o.setSelection(0);
                        int i5 = this.f4737i;
                        if ((y - i5) / 3 >= this.f4736h) {
                            state = 0;
                            this.f4739k = true;
                            c();
                            Log.v(intern, m3842("뭱ペ੭ﾑ츥动訇뇴겉抉澲赉깁뿒姚귏ꤾ澾堵驏").intern());
                        } else if (y - i5 <= 0) {
                            state = 3;
                            c();
                            com.duoduo.util.v0.a.d(intern, m3842("뭱ヺ੍ﾑ츥动訇뇴겉抉澲赉깁뿒姚귏츤パ੬ﾚ볶傿").intern());
                        }
                    }
                    if (state == 3 && y - this.f4737i > 0) {
                        state = 1;
                        c();
                    }
                    if (state == 1) {
                        this.f4730b.setPadding(0, (this.f4736h * (-1)) + ((y - this.f4737i) / 3), 0, 0);
                    }
                    if (state == 0) {
                        this.f4730b.setPadding(0, ((y - this.f4737i) / 3) - this.f4736h, 0, 0);
                    }
                }
            }
        } else if (this.f4738j == 0 && !this.f4735g) {
            this.f4735g = true;
            this.f4737i = (int) motionEvent.getY();
            com.duoduo.util.v0.a.d(intern, m3842("饨ペ੭ﾈ츮啈娛瑏鄕濭塏낲넮Ⴆ").intern());
        }
        return false;
    }

    @Override // com.duoduo.ui.widgets.h
    public void setOnExtScrollListener(AbsListView.OnScrollListener onScrollListener) {
        this.m = onScrollListener;
    }

    @Override // com.duoduo.ui.widgets.h
    public void setOnRefreshListener(h.a aVar) {
        this.l = aVar;
    }

    private void a(Context context) {
        this.f4729a = LayoutInflater.from(context);
        this.f4730b = b();
        a(this.f4730b);
        this.f4736h = this.f4730b.getMeasuredHeight();
        this.f4730b.setPadding(0, this.f4736h * (-1), 0, 0);
        this.f4730b.invalidate();
        this.f4733e = new RotateAnimation(CropImageView.DEFAULT_ASPECT_RATIO, -180.0f, 1, 0.5f, 1, 0.5f);
        this.f4733e.setInterpolator(new LinearInterpolator());
        this.f4733e.setDuration(250L);
        this.f4733e.setFillAfter(true);
        this.f4734f = new RotateAnimation(-180.0f, CropImageView.DEFAULT_ASPECT_RATIO, 1, 0.5f, 1, 0.5f);
        this.f4734f.setInterpolator(new LinearInterpolator());
        this.f4734f.setDuration(200L);
        this.f4734f.setFillAfter(true);
        state = 3;
    }

    protected LinearLayout b() {
        this.f4732d = (ImageView) this.f4730b.findViewById(R.id.head_arrowImageView);
        this.f4732d.setMinimumWidth(70);
        this.f4732d.setMinimumHeight(50);
        this.f4731c = (TextView) this.f4730b.findViewById(R.id.head_tipsTextView);
        return this.f4730b;
    }

    public void b(boolean z) {
        this.n = z;
    }

    public void a() {
        a(500);
    }

    @SuppressLint({"NewApi"})
    public void a(int i2) {
        if (state == 1) {
            c();
        }
        if (Build.VERSION.SDK_INT >= 11) {
            ValueAnimator ofInt = ValueAnimator.ofInt(this.f4736h * (-1), 0);
            ofInt.setStartDelay(i2);
            ofInt.setTarget(this.f4730b);
            ofInt.setDuration(400L).start();
            ofInt.addUpdateListener(new a());
            ofInt.addListener(new b());
            return;
        }
        App.d();
        App.f().postDelayed(new c(), i2);
    }

    @Override // com.duoduo.ui.widgets.h
    public void a(boolean z) {
        if (z) {
            state = 3;
        } else {
            state = 5;
        }
        if (!b0.a(m3842("츲ホ\u0a64ﾍ츥ネ੪ﾠ츧ヌ੫ﾛ").intern(), 800L).booleanValue()) {
            try {
                Thread.sleep(700L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
        }
        c();
    }

    private void a(View view) {
        int i2;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(0, 0, layoutParams.width);
        int i3 = layoutParams.height;
        if (i3 > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        } else {
            i2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        view.measure(childMeasureSpec, i2);
    }
}

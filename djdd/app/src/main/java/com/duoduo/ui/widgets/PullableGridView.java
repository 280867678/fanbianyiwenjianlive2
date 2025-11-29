package com.duoduo.ui.widgets;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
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
import android.widget.ProgressBar;
import android.widget.TextView;
import com.duoduo.dj.App;
import com.duoduo.ui.widgets.h;
import com.duoduo.util.b0;
import com.duoduo.util.k0;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import com.yalantis.ucrop.view.CropImageView;

/* loaded from: classes.dex */
public class PullableGridView extends GridViewWithHeaderAndFooter implements h, AbsListView.OnScrollListener {
    private static final String A = "PullableGridView";
    private static final int B = 0;
    private static final int C = 1;
    private static final int D = 2;
    private static final int E = 3;
    private static final int F = 4;
    private static final int G = 5;
    private static final int H = 3;
    public static int state;

    /* renamed from: k  reason: collision with root package name */
    private LayoutInflater f4561k;
    private LinearLayout l;
    private TextView m;
    private ImageView n;
    private ProgressBar o;
    private ValueAnimator p;
    private RotateAnimation q;
    private RotateAnimation r;
    private boolean s;
    private int t;
    private int u;
    private int v;
    private boolean w;
    private h.a x;
    private AbsListView.OnScrollListener y;
    private boolean z = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        /* renamed from: ًًًٌٌٍٍَُِِِّْْْٜٖٜٕٜٕٔٔٚٛٝٝٙ٘ٗٞٔٗٚٙٚٚٓٞ  reason: not valid java name and contains not printable characters */
        private static String m3643(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 53527));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 37017));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 62000));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍٍٍُِّّْْْٕٖٖٜٖٜٟٟٟٚ٘٘ٞٝ٘ٓٛٚٔٞٔٓٔٚ٘ٛٙٗ  reason: not valid java name and contains not printable characters */
        private static int m3644(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 901188966;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            PullableGridView.this.setPadding(0, ((Integer) valueAnimator.getAnimatedValue()).intValue(), 0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends AnimatorListenerAdapter {
        b() {
        }

        /* renamed from: ًٌٍٍََُِْْْٖٜٟٖٜٟٞٙٔٔٔٓٛٞ٘ٞٗٚٓٓٞٓٗٔٞٙٗٔٛ  reason: not valid java name and contains not printable characters */
        private static String m3645(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 18199));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 56998));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 62435));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٍٍٍَّّّْٜٖٜٖٕٜٜٔٔٝٓٙٔٞٚٛ٘ٗٗٚٔٚٔٔٞ٘ٞٚ  reason: not valid java name and contains not printable characters */
        private static int m3646(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-763589566);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PullableGridView.this.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements Runnable {
        c() {
        }

        /* renamed from: ًٌٌٌٍٍََََُُُِِّْٖٜٟٜٜٖٖٕٕٓٗٓٓٔٔ٘٘ٚٓٙٓٗٛ  reason: not valid java name and contains not printable characters */
        private static int m3647(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 66710408;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٍٍٍََُُّّّّّْٖٕٕٕٕٜٕٜٕٜٗٝٗٞ٘ٞٛٓٝ٘٘ٞ٘ٝ  reason: not valid java name and contains not printable characters */
        private static String m3648(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 34129));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 17667));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 'y'));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.lang.Runnable
        public void run() {
            PullableGridView.this.g();
        }
    }

    public PullableGridView(Context context) {
        super(context);
        a(context);
    }

    private void e() {
        int i2 = state;
        String intern = m3641("剿慪\uf4eeﾓ剎慽\uf4eeﾚ剨慭\uf4ebﾛ剹慶\uf4e7ﾈ").intern();
        if (i2 == 0) {
            this.n.setVisibility(0);
            this.m.setVisibility(0);
            this.o.setVisibility(8);
            this.n.clearAnimation();
            this.n.startAnimation(this.q);
            this.m.setText(k0.b(m3642(-1344285977)));
            Log.v(intern, m3641("ർ㍒蘴\u9ffe괣١\uab82귈㞟").intern());
        } else if (i2 == 1) {
            this.m.setVisibility(0);
            this.o.setVisibility(8);
            this.n.clearAnimation();
            this.n.setVisibility(0);
            if (this.w) {
                this.w = false;
                this.n.startAnimation(this.r);
            }
            this.m.setText(k0.b(m3642(-1344285960)));
            Log.v(intern, m3641("ർ㍒蘴\u9ffe괣⼔陋귈㞟").intern());
            setOverScrollMode(2);
        } else if (i2 != 2) {
            int i3 = m3642(-1344744901);
            if (i2 == 3) {
                setPadding(0, this.t * (-1), 0, 0);
                this.n.clearAnimation();
                this.n.setImageResource(i3);
                com.duoduo.util.v0.a.d(intern, m3641("ർ㍒蘴\u9ffe괣慻\uf4edﾑ削").intern());
                setOverScrollMode(0);
            } else if (i2 == 5) {
                setPadding(0, this.t * (-1), 0, 0);
                this.n.clearAnimation();
                this.n.setImageResource(i3);
                this.m.setText(m3642(-1344285979));
                Log.v(intern, m3641("ർ㍒蘴\u9ffe괣慺\uf4f0ﾍ剀慭").intern());
                state = 3;
                setOverScrollMode(0);
            }
        } else {
            setPadding(0, 0, 0, 0);
            this.n.clearAnimation();
            this.n.setVisibility(8);
            this.o.setVisibility(0);
            this.m.setText(m3642(-1344285978));
            com.duoduo.util.v0.a.d(intern, m3641("ർ㍒蘴\u9ffe刃\u0a7cꎪ귈㞟愱\uf4ac\uffd1").intern());
        }
    }

    private void f() {
        if (this.x != null) {
            b0.a(m3641("剝慺\uf4e4ﾍ削慬\uf4eaﾠ剃慶\uf4f1ﾋ").intern(), 1L);
            this.x.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        state = 2;
        e();
        f();
        com.duoduo.util.v0.a.d(m3641("剿慪\uf4eeﾓ剎慽\uf4eeﾚ剨慭\uf4ebﾛ剹慶\uf4e7ﾈ").intern(), m3641("✞١\uab82귈㞟Ꭹ钃ó\u001f慻\uf4edﾑ削Ꭹ钃").intern());
    }

    /* renamed from: ًًٌٍَِِِّّْْٕٜٕٕٜٖٜٟٜٜٜٝٝٓٛٗٓٔٚٞٙٚٞٞٞٙٙٛ  reason: not valid java name and contains not printable characters */
    private static String m3641(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 21039));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 24863));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 62594));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٌٌٍُُِّّّّْْْٖٕٕٖٕٜٜٖٖٟٞٝٛٝٞٔٔٛٗ٘٘ٓٛ  reason: not valid java name and contains not printable characters */
    private static int m3642(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1527539408;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void c() {
        c(500);
    }

    protected LinearLayout d() {
        this.l = (LinearLayout) this.f4561k.inflate(m3642(-1344482939), (ViewGroup) this, false);
        this.n = (ImageView) this.l.findViewById(R.id.head_arrowImageView);
        this.m = (TextView) this.l.findViewById(R.id.head_tipsTextView);
        this.o = (ProgressBar) this.l.findViewById(R.id.pull_to_refresh_progress);
        return this.l;
    }

    @Override // com.duoduo.ui.widgets.h
    public ListAdapter getViewAdapter() {
        return getAdapter();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i2, int i3, int i4) {
        this.v = i2;
        AbsListView.OnScrollListener onScrollListener = this.y;
        if (onScrollListener != null) {
            onScrollListener.onScroll(absListView, i2, i3, i4);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i2) {
        AbsListView.OnScrollListener onScrollListener = this.y;
        if (onScrollListener != null) {
            onScrollListener.onScrollStateChanged(absListView, i2);
        }
    }

    @Override // android.widget.AbsListView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.z) {
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        String intern = m3641("剿慪\uf4eeﾓ剎慽\uf4eeﾚ剨慭\uf4ebﾛ剹慶\uf4e7ﾈ").intern();
        if (action != 0) {
            if (action == 1) {
                int i2 = state;
                if (!(i2 == 2 || i2 == 4)) {
                    if (i2 == 1) {
                        state = 3;
                        e();
                        Log.v(intern, m3641("✞⼔陋귈㞟Ꭹ钃ó\u001f慻\uf4edﾑ削Ꭹ钃").intern());
                    }
                    if (state == 0) {
                        g();
                    }
                }
                this.s = false;
                this.w = false;
            } else if (action == 2) {
                int y = (int) motionEvent.getY();
                if (!this.s && this.v == 0) {
                    Log.v(intern, m3641("ԇ慲\uf4edﾉ削ө꒛瑏ൺ⼔믏肑").intern());
                    this.s = true;
                    this.u = y;
                }
                int i3 = state;
                if (!(i3 == 2 || !this.s || i3 == 4)) {
                    if (i3 == 0) {
                        setSelection(0);
                        int i4 = this.u;
                        if ((y - i4) / 3 < this.t && y - i4 > 0) {
                            state = 1;
                            e();
                            Log.v(intern, m3641("✞١\uab82귈㞟Ꭹ钃炓Ƿ㌯몉鴶\u0018ү蘴\u9ffe").intern());
                        } else if (y - this.u <= 0) {
                            state = 3;
                            e();
                            com.duoduo.util.v0.a.d(intern, m3641("✞١\uab82귈㞟Ꭹ钃炓Ƿ㌯\uf4e6ﾐ剁慺蘴\u9ffe").intern());
                        }
                    }
                    if (state == 1) {
                        setSelection(0);
                        int i5 = this.u;
                        if ((y - i5) / 3 >= this.t) {
                            state = 0;
                            this.w = true;
                            e();
                            Log.v(intern, m3641("✞慻\uf4edﾑ削̉璇뇴ユ㌨鄲赉㈮\uee73Ꝛ귏㕑㸟ꚵ驏").intern());
                        } else if (y - i5 <= 0) {
                            state = 3;
                            e();
                            com.duoduo.util.v0.a.d(intern, m3641("✞慛\uf4cdﾑ削̉璇뇴ユ㌨鄲赉㈮\uee73Ꝛ귏剋慰\uf4ecﾚₙĞ").intern());
                        }
                    }
                    if (state == 3 && y - this.u > 0) {
                        state = 1;
                        e();
                    }
                    if (state == 1) {
                        int i6 = (this.t * (-1)) + ((y - this.u) / 3);
                        setPadding(0, i6, 0, 0);
                        com.duoduo.util.v0.a.d(intern, m3641("剨慭\uf4ebﾛ剹慶\uf4e7ﾈ刏慬\uf4e7ﾋ刏慯\uf4f7ﾓ剃愿\uf4f2ﾞ剋慻\uf4ebﾑ剈愥\uf4a2").intern() + i6);
                    }
                    if (state == 0) {
                        int i7 = ((y - this.u) / 3) - this.t;
                        setPadding(0, i7, 0, 0);
                        com.duoduo.util.v0.a.d(intern, m3641("剨慭\uf4ebﾛ剹慶\uf4e7ﾈ刏慬\uf4e7ﾋ刏慭\uf4e7ﾓ削慾\uf4f1ﾚ刏慯\uf4e3ﾛ剋慶\uf4ecﾘ刕愿").intern() + i7);
                    }
                }
            }
        } else if (this.v == 0 && !this.s) {
            this.s = true;
            this.u = (int) motionEvent.getY();
            com.duoduo.util.v0.a.d(intern, m3641("ԇ慻\uf4edﾈ剁ө꒛瑏ൺ㹌ꛏ낲ⵁ䄇").intern());
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.duoduo.ui.widgets.h
    public void setOnExtScrollListener(AbsListView.OnScrollListener onScrollListener) {
        this.y = onScrollListener;
    }

    @Override // com.duoduo.ui.widgets.h
    public void setOnRefreshListener(h.a aVar) {
        this.x = aVar;
    }

    public void setRefreshable(boolean z) {
        this.z = z;
    }

    private void a(Context context) {
        this.f4561k = LayoutInflater.from(context);
        this.l = d();
        e(this.l);
        this.t = this.l.getMeasuredHeight();
        setPadding(0, this.t * (-1), 0, 0);
        this.l.invalidate();
        b(this.l, null, false);
        this.q = new RotateAnimation(CropImageView.DEFAULT_ASPECT_RATIO, -180.0f, 1, 0.5f, 1, 0.5f);
        this.q.setInterpolator(new LinearInterpolator());
        this.q.setDuration(250L);
        this.q.setFillAfter(true);
        this.r = new RotateAnimation(-180.0f, CropImageView.DEFAULT_ASPECT_RATIO, 1, 0.5f, 1, 0.5f);
        this.r.setInterpolator(new LinearInterpolator());
        this.r.setDuration(200L);
        this.r.setFillAfter(true);
        state = 3;
        setOverScrollMode(2);
    }

    @SuppressLint({"NewApi"})
    public void c(int i2) {
        if (state == 1) {
            e();
        }
        if (Build.VERSION.SDK_INT >= 11) {
            ValueAnimator ofInt = ValueAnimator.ofInt(this.t * (-1), 0);
            ofInt.setStartDelay(i2);
            ofInt.setTarget(this.l);
            ofInt.setDuration(400L).start();
            ofInt.addUpdateListener(new a());
            ofInt.addListener(new b());
            return;
        }
        App.d();
        App.f().postDelayed(new c(), i2);
    }

    public PullableGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    @Override // com.duoduo.ui.widgets.h
    public void a(boolean z) {
        if (z) {
            state = 3;
        } else {
            state = 5;
        }
        if (!b0.a(m3641("剝慺\uf4e4ﾍ削慬\uf4eaﾠ剃慶\uf4f1ﾋ").intern(), 800L).booleanValue()) {
            try {
                Thread.sleep(700L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
        }
        e();
    }

    private void e(View view) {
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

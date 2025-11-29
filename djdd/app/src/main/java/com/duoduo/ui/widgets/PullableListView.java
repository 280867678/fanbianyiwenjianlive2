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
import android.widget.ListView;
import android.widget.TextView;
import com.duoduo.dj.App;
import com.duoduo.ui.widgets.h;
import com.duoduo.util.b0;
import com.duoduo.util.k0;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import com.yalantis.ucrop.view.CropImageView;

/* loaded from: classes.dex */
public class PullableListView extends ListView implements h, AbsListView.OnScrollListener {
    private static final String o = "LatestListView";
    private static final int p = 0;
    private static final int q = 1;
    private static final int r = 2;
    private static final int s = 3;
    public static int state = 0;
    private static final int t = 4;
    private static final int u = 5;
    private static final int v = 3;

    /* renamed from: a  reason: collision with root package name */
    private LayoutInflater f4565a;

    /* renamed from: b  reason: collision with root package name */
    private LinearLayout f4566b;

    /* renamed from: c  reason: collision with root package name */
    private TextView f4567c;

    /* renamed from: d  reason: collision with root package name */
    private ImageView f4568d;

    /* renamed from: e  reason: collision with root package name */
    private RotateAnimation f4569e;

    /* renamed from: f  reason: collision with root package name */
    private RotateAnimation f4570f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f4571g;

    /* renamed from: h  reason: collision with root package name */
    private int f4572h;

    /* renamed from: i  reason: collision with root package name */
    private int f4573i;

    /* renamed from: j  reason: collision with root package name */
    private int f4574j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f4575k;
    private h.a l;
    private AbsListView.OnScrollListener m;
    private boolean n = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        /* renamed from: ٌٌٍٍٍَََُِِِّّْٟٕٜٖٜٜٚٚٛٞٔٝٞٗ٘ٙٚٙٙٓٗٙٛ٘ٝ  reason: not valid java name and contains not printable characters */
        private static int m3651(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1611457777;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٍََُُِِِّّْْٖٜٜٕٛٙٗٞٔ٘ٓ٘ٓٝٚٛٞٗٓٗٚ٘٘ٔ  reason: not valid java name and contains not printable characters */
        private static String m3652(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 56595));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 7525));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 36273));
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
            PullableListView.this.f4566b.setPadding(0, ((Integer) valueAnimator.getAnimatedValue()).intValue(), 0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends AnimatorListenerAdapter {
        b() {
        }

        /* renamed from: ًًٌٌٌٌٍٍَََُُُِِِّّّّْٟٛٔٔٞٔٓٛٛٔٞٔٙٗٝٚٗٓ  reason: not valid java name and contains not printable characters */
        private static String m3653(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 26509));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 47458));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 2175));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًًٌٌٌٌٌٍََُُِِِٕٜٖٟٕٕ٘ٚٛٞٚٔٓٚٚٛٛٞٚٗٔٚ  reason: not valid java name and contains not printable characters */
        private static int m3654(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-705742415);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PullableListView.this.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements Runnable {
        c() {
        }

        /* renamed from: ًًًًٌٌٌٍََِِْْْٖٜٟٕٕٜٕٝٙٚٔٔٚٛٝٔٞٚٙٛٙٝٛٗٓ  reason: not valid java name and contains not printable characters */
        private static String m3655(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 31231));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 40187));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 61246));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٌٍٍَُُُّّْٜٕٟٖٖٖٖٖٖٕٕٕٟٝٗٞٚٚٔٔٝٔ٘ٚٔٚ  reason: not valid java name and contains not printable characters */
        private static int m3656(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 95542863;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            PullableListView.this.e();
        }
    }

    public PullableListView(Context context) {
        super(context);
        a(context);
    }

    private void c() {
        int i2 = state;
        String intern = m3650("咅鴙쐔ﾚ咺鴌쐬ﾖ咺鴌쐶ﾖ咬鴏").intern();
        if (i2 == 0) {
            this.f4568d.setVisibility(0);
            this.f4567c.setVisibility(0);
            this.f4568d.clearAnimation();
            this.f4568d.startAnimation(this.f4569e);
            this.f4567c.setText(k0.b(m3649(460023379)));
            Log.v(intern, m3650("ச켵뛖\u9ffeꯅ暴魠귈ㅹ").intern());
        } else if (i2 == 1) {
            this.f4567c.setVisibility(0);
            this.f4568d.clearAnimation();
            this.f4568d.setVisibility(0);
            if (this.f4575k) {
                this.f4575k = false;
                this.f4568d.startAnimation(this.f4570f);
            }
            this.f4567c.setText(k0.b(m3649(460023372)));
            Log.v(intern, m3650("ச켵뛖\u9ffeꯅ퍳ꚩ귈ㅹ").intern());
            setOverScrollMode(2);
        } else if (i2 != 2) {
            int i3 = m3649(460088975);
            if (i2 == 3) {
                this.f4566b.setPadding(0, this.f4572h * (-1), 0, 0);
                this.f4568d.clearAnimation();
                this.f4568d.setImageResource(i3);
                com.duoduo.util.v0.a.d(intern, m3650("ச켵뛖\u9ffeꯅ鴜쐏ﾑ咬").intern());
                setOverScrollMode(0);
            } else if (i2 == 5) {
                this.f4566b.setPadding(0, this.f4572h * (-1), 0, 0);
                this.f4568d.clearAnimation();
                this.f4568d.setImageResource(i3);
                this.f4567c.setText(k0.b(m3649(460023377)));
                Log.v(intern, m3650("ச켵뛖\u9ffeꯅ鴝쐒ﾍ咦鴊").intern());
                state = 3;
                setOverScrollMode(0);
            }
        } else {
            this.f4566b.setPadding(0, 0, 0, 0);
            this.f4568d.clearAnimation();
            this.f4568d.setVisibility(8);
            this.f4567c.setText(k0.b(m3649(460023378)));
            com.duoduo.util.v0.a.d(intern, m3650("ச켵뛖\u9ffe哥\uf61b鍈귈ㅹ鵖쑎\uffd1").intern());
        }
    }

    private void d() {
        if (this.l != null) {
            b0.a(m3650("咻鴝쐆ﾍ咬鴋쐈ﾠ咮鴊쐉ﾛ").intern(), 1L);
            this.l.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        state = 2;
        c();
        d();
        com.duoduo.util.v0.a.d(m3650("咅鴙쐔ﾚ咺鴌쐬ﾖ咺鴌쐶ﾖ咬鴏").intern(), m3650("⇸暴魠귈ㅹ\uefceꑡó۹鴜쐏ﾑ咬\uefceꑡ").intern());
    }

    /* renamed from: ًٌٍٍَََََُُُُِِِِّّّْْْٜٕٟٜٖٕٟٓٔٝٝٓٛٓٚٙٛ  reason: not valid java name and contains not printable characters */
    private static int m3649(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1355514468;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٍٍٍٍِّّْْْْٟٟٜٖٕٕٕٙٔ٘ٓ٘ٛٔٞٛٛٗ٘ٛٝٞٛٞٙ  reason: not valid java name and contains not printable characters */
    private static String m3650(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 21705));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 40312));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 50272));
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
        return getAdapter();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i2, int i3, int i4) {
        this.f4574j = i2;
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

    @Override // android.widget.AbsListView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.n) {
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        String intern = m3650("咅鴙쐔ﾚ咺鴌쐬ﾖ咺鴌쐶ﾖ咬鴏").intern();
        if (action != 0) {
            if (action == 1) {
                int i2 = state;
                if (!(i2 == 2 || i2 == 4)) {
                    if (i2 == 1) {
                        state = 3;
                        c();
                        Log.v(intern, m3650("⇸퍳ꚩ귈ㅹ\uefceꑡó۹鴜쐏ﾑ咬\uefceꑡ").intern());
                    }
                    if (state == 0) {
                        e();
                    }
                }
                this.f4571g = false;
                this.f4575k = false;
            } else if (action == 2) {
                int y = (int) motionEvent.getY();
                if (!this.f4571g && this.f4574j == 0) {
                    Log.v(intern, m3650("ϡ鴕쐏ﾉ咬\uf88e鑹瑏ஜ퍳謭肑").intern());
                    this.f4571g = true;
                    this.f4573i = y;
                }
                int i3 = state;
                if (!(i3 == 2 || !this.f4571g || i3 == 4)) {
                    if (i3 == 0) {
                        setSelection(0);
                        int i4 = this.f4573i;
                        if ((y - i4) / 3 < this.f4572h && y - i4 > 0) {
                            state = 1;
                            c();
                            Log.v(intern, m3650("⇸暴魠귈ㅹ\uefceꑡ炓ܑ콈詫鴶۾\uf8c8뛖\u9ffe").intern());
                        } else if (y - this.f4573i <= 0) {
                            state = 3;
                            c();
                            com.duoduo.util.v0.a.d(intern, m3650("⇸暴魠귈ㅹ\uefceꑡ炓ܑ콈쐄ﾐ咧鴝뛖\u9ffe").intern());
                        }
                    }
                    if (state == 1) {
                        setSelection(0);
                        int i5 = this.f4573i;
                        if ((y - i5) / 3 >= this.f4572h) {
                            state = 0;
                            this.f4575k = true;
                            c();
                            Log.v(intern, m3650("⇸鴜쐏ﾑ咬ｮ䑥뇴㘀콏ꇐ赉㓈ሔ鞸귏㎷쉸陗驏").intern());
                        } else if (y - i5 <= 0) {
                            state = 3;
                            c();
                            com.duoduo.util.v0.a.d(intern, m3650("⇸鴼쐯ﾑ咬ｮ䑥뇴㘀콏ꇐ赉㓈ሔ鞸귏咭鴗쐎ﾚ♿ﵹ").intern());
                        }
                    }
                    if (state == 3 && y - this.f4573i > 0) {
                        state = 1;
                        c();
                    }
                    if (state == 1) {
                        this.f4566b.setPadding(0, (this.f4572h * (-1)) + ((y - this.f4573i) / 3), 0, 0);
                    }
                    if (state == 0) {
                        this.f4566b.setPadding(0, ((y - this.f4573i) / 3) - this.f4572h, 0, 0);
                    }
                }
            }
        } else if (this.f4574j == 0 && !this.f4571g) {
            this.f4571g = true;
            this.f4573i = (int) motionEvent.getY();
            com.duoduo.util.v0.a.d(intern, m3650("ϡ鴜쐏ﾈ咧\uf88e鑹瑏ஜ숫阭낲\u2ba7뵠").intern());
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.duoduo.ui.widgets.h
    public void setOnExtScrollListener(AbsListView.OnScrollListener onScrollListener) {
        this.m = onScrollListener;
    }

    @Override // com.duoduo.ui.widgets.h
    public void setOnRefreshListener(h.a aVar) {
        this.l = aVar;
    }

    public void setRefreshable(boolean z) {
        this.n = z;
    }

    private void a(Context context) {
        this.f4565a = LayoutInflater.from(context);
        this.f4566b = b();
        a(this.f4566b);
        this.f4572h = this.f4566b.getMeasuredHeight();
        this.f4566b.setPadding(0, this.f4572h * (-1), 0, 0);
        this.f4566b.invalidate();
        addHeaderView(this.f4566b, null, false);
        this.f4569e = new RotateAnimation(CropImageView.DEFAULT_ASPECT_RATIO, -180.0f, 1, 0.5f, 1, 0.5f);
        this.f4569e.setInterpolator(new LinearInterpolator());
        this.f4569e.setDuration(250L);
        this.f4569e.setFillAfter(true);
        this.f4570f = new RotateAnimation(-180.0f, CropImageView.DEFAULT_ASPECT_RATIO, 1, 0.5f, 1, 0.5f);
        this.f4570f.setInterpolator(new LinearInterpolator());
        this.f4570f.setDuration(200L);
        this.f4570f.setFillAfter(true);
        state = 3;
    }

    protected LinearLayout b() {
        this.f4566b = (LinearLayout) this.f4565a.inflate(m3649(459826528), (ViewGroup) this, false);
        this.f4568d = (ImageView) this.f4566b.findViewById(R.id.head_arrowImageView);
        this.f4568d.setMinimumWidth(70);
        this.f4568d.setMinimumHeight(50);
        this.f4567c = (TextView) this.f4566b.findViewById(R.id.head_tipsTextView);
        return this.f4566b;
    }

    public PullableListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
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
            ValueAnimator ofInt = ValueAnimator.ofInt(this.f4572h * (-1), 0);
            ofInt.setStartDelay(i2);
            ofInt.setTarget(this.f4566b);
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
        if (!b0.a(m3650("咻鴝쐆ﾍ咬鴋쐈ﾠ咮鴊쐉ﾛ").intern(), 800L).booleanValue()) {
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

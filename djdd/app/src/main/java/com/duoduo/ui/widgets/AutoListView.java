package com.duoduo.ui.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.AbsListView;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.duoduo.util.k0;
import com.duoduo.util.t;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import com.yalantis.ucrop.view.CropImageView;

/* loaded from: classes.dex */
public class AutoListView extends ListView implements AbsListView.OnScrollListener {
    private static final int A = 0;
    private static final int B = 1;
    private static final int C = 2;
    private static final int D = 3;
    private static final String E = k0.b(m3524(-142112096));
    private static final String F = k0.b(m3524(-142112065));
    public static final int LOAD = 1;
    public static final int REFRESH = 0;
    private static final int z = 20;

    /* renamed from: a  reason: collision with root package name */
    private int f4392a;

    /* renamed from: b  reason: collision with root package name */
    private LayoutInflater f4393b;

    /* renamed from: c  reason: collision with root package name */
    private View f4394c;

    /* renamed from: d  reason: collision with root package name */
    private TextView f4395d;

    /* renamed from: e  reason: collision with root package name */
    private TextView f4396e;

    /* renamed from: f  reason: collision with root package name */
    private ImageView f4397f;

    /* renamed from: g  reason: collision with root package name */
    private ProgressBar f4398g;

    /* renamed from: h  reason: collision with root package name */
    private TextView f4399h;

    /* renamed from: i  reason: collision with root package name */
    private TextView f4400i;

    /* renamed from: j  reason: collision with root package name */
    private TextView f4401j;

    /* renamed from: k  reason: collision with root package name */
    private ProgressBar f4402k;
    private RotateAnimation l;
    private RotateAnimation m;
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private boolean s;
    private boolean t;
    private boolean v;
    private b x;
    private a y;
    private boolean u = true;
    private int w = 10;

    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًٍَََِِِّْْٟٕٟٕٟٖٟٜٟٓٞٞ٘ٗ٘ٔ٘٘ٔٚٗٗ٘ٓٗٝٚٝ  reason: not valid java name and contains not printable characters */
        private static int m3525(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1852431508);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٌٍََُِِِّْْْْٜٖٕٖٕٟٟٖٔٚٞٓٗ٘ٗٓٔٗٓٔ٘٘  reason: not valid java name and contains not printable characters */
        private static String m3526(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 48175));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 16073));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 11454));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a();
    }

    /* loaded from: classes.dex */
    public interface b {
        /* renamed from: ًٍُُِِّّّّّْْٖٟٖٖٖٟٜٜٖٟٛ٘ٝٛٗٓٗ٘ٔٞٔٙٔٙٚٝٔ  reason: not valid java name and contains not printable characters */
        private static String m3527(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 52753));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 11675));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 60386));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٍٍَُُُِّّْٕٖٜٕٕٖٕٕٛٙٞٛٝٗٓٗٗٚ٘ٝٚٛٗٓٙ٘  reason: not valid java name and contains not printable characters */
        private static int m3528(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1755954784);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a();
    }

    public AutoListView(Context context) {
        super(context);
        a(context);
    }

    private void f() {
        int i2 = this.f4392a;
        if (i2 == 0) {
            a(-this.r);
            this.f4395d.setText(k0.b(m3524(-142112096)));
            this.f4398g.setVisibility(8);
            this.f4397f.clearAnimation();
            this.f4397f.setImageResource(m3524(-142570627));
        } else if (i2 == 1) {
            this.f4397f.setVisibility(0);
            this.f4395d.setVisibility(0);
            this.f4396e.setVisibility(0);
            this.f4398g.setVisibility(8);
            this.f4395d.setText(E);
            this.f4397f.clearAnimation();
            this.f4397f.setAnimation(this.m);
        } else if (i2 == 2) {
            this.f4397f.setVisibility(0);
            this.f4395d.setVisibility(0);
            this.f4396e.setVisibility(0);
            this.f4398g.setVisibility(8);
            this.f4395d.setText(E);
            this.f4395d.setText(F);
            this.f4397f.clearAnimation();
            this.f4397f.setAnimation(this.l);
        } else if (i2 == 3) {
            a(this.q);
            this.f4398g.setVisibility(0);
            this.f4397f.clearAnimation();
            this.f4397f.setVisibility(8);
            this.f4395d.setVisibility(8);
            this.f4396e.setVisibility(8);
        }
    }

    /* renamed from: ًًًٌٍٍَُُِِِّّْْْٜٖٖٖٕٕٟٟٜٖٗٞٗٗٚٙٝٔ٘ٚٛٝٓ  reason: not valid java name and contains not printable characters */
    private static String m3523(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 6149));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 31704));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 9801));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًًًٌٌٍُُُِِّْٟٟٖٟٕٖٟٛٞ٘٘ٞٗٚٛٙٚٙٗٔٙٚٚ٘  reason: not valid java name and contains not printable characters */
    private static int m3524(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-950719352);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public boolean a() {
        return this.u;
    }

    public void b() {
        a aVar = this.y;
        if (aVar != null) {
            aVar.a();
        }
    }

    public void c() {
        this.t = false;
    }

    public void d() {
        b bVar = this.x;
        if (bVar != null) {
            bVar.a();
        }
    }

    public void e() {
        a(t.f());
    }

    public int getPageSize() {
        return this.w;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i2, int i3, int i4) {
        this.o = i2;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i2) {
        this.p = i2;
        a(absListView, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0037, code lost:
        if (r0 != 3) goto L_0x0063;
     */
    @Override // android.widget.AbsListView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "ᡠ箮☬ﾑᡱ篸"
            java.lang.String r1 = m3523(r1)
            java.lang.String r1 = r1.intern()
            r0.append(r1)
            int r1 = r6.getAction()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "ᡑ箽☺ﾋ"
            java.lang.String r1 = m3523(r1)
            java.lang.String r1 = r1.intern()
            com.duoduo.util.v0.a.b(r1, r0)
            int r0 = r6.getAction()
            r1 = 1
            if (r0 == 0) goto L_0x0056
            r2 = 3
            r3 = 2
            if (r0 == r1) goto L_0x003e
            if (r0 == r3) goto L_0x003a
            if (r0 == r2) goto L_0x003e
            goto L_0x0063
        L_0x003a:
            r5.a(r6)
            goto L_0x0063
        L_0x003e:
            int r0 = r5.f4392a
            r4 = 0
            if (r0 != r1) goto L_0x0049
            r5.f4392a = r4
            r5.f()
            goto L_0x0053
        L_0x0049:
            if (r0 != r3) goto L_0x0053
            r5.f4392a = r2
            r5.f()
            r5.d()
        L_0x0053:
            r5.s = r4
            goto L_0x0063
        L_0x0056:
            int r0 = r5.o
            if (r0 != 0) goto L_0x0063
            r5.s = r1
            float r0 = r6.getY()
            int r0 = (int) r0
            r5.n = r0
        L_0x0063:
            boolean r6 = super.onTouchEvent(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.ui.widgets.AutoListView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setOnLoadListener(a aVar) {
        this.u = true;
        this.y = aVar;
    }

    public void setOnRefreshListener(b bVar) {
        this.x = bVar;
    }

    public void setPageSize(int i2) {
        this.w = i2;
    }

    public void setResultSize(int i2) {
        if (i2 == 0) {
            this.v = true;
            this.f4400i.setVisibility(8);
            this.f4402k.setVisibility(8);
            this.f4401j.setVisibility(8);
            this.f4399h.setVisibility(0);
        } else if (i2 > 0 && i2 < this.w) {
            this.v = true;
            this.f4400i.setVisibility(0);
            this.f4402k.setVisibility(8);
            this.f4401j.setVisibility(8);
            this.f4399h.setVisibility(8);
        } else if (i2 == this.w) {
            this.v = false;
            this.f4400i.setVisibility(8);
            this.f4402k.setVisibility(0);
            this.f4401j.setVisibility(0);
            this.f4399h.setVisibility(8);
        }
    }

    private void a(Context context) {
        this.l = new RotateAnimation(CropImageView.DEFAULT_ASPECT_RATIO, -180.0f, 1, 0.5f, 1, 0.5f);
        this.l.setInterpolator(new LinearInterpolator());
        this.l.setDuration(100L);
        this.l.setFillAfter(true);
        this.m = new RotateAnimation(-180.0f, CropImageView.DEFAULT_ASPECT_RATIO, 1, 0.5f, 1, 0.5f);
        this.m.setInterpolator(new LinearInterpolator());
        this.m.setDuration(100L);
        this.m.setFillAfter(true);
        this.f4393b = LayoutInflater.from(context);
        this.f4394c = this.f4393b.inflate(m3524(-142308980), (ViewGroup) null);
        this.f4397f = (ImageView) this.f4394c.findViewById(R.id.arrow);
        this.f4395d = (TextView) this.f4394c.findViewById(R.id.tip);
        this.f4396e = (TextView) this.f4394c.findViewById(R.id.lastUpdate);
        this.f4398g = (ProgressBar) this.f4394c.findViewById(R.id.refreshing);
        this.q = this.f4394c.getPaddingTop();
        a(this.f4394c);
        this.r = this.f4394c.getMeasuredHeight();
        a(-this.r);
        addHeaderView(this.f4394c);
    }

    public AutoListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public AutoListView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a(context);
    }

    public void a(String str) {
        TextView textView = this.f4396e;
        textView.setText(k0.b(m3524(-142112271)) + t.f());
        this.f4392a = 0;
        f();
    }

    private void a(AbsListView absListView, int i2) {
        if (!this.u) {
        }
    }

    private void a(MotionEvent motionEvent) {
        if (this.s) {
            int y = ((int) motionEvent.getY()) - this.n;
            int min = Math.min(y - this.r, 100);
            int i2 = this.f4392a;
            if (i2 != 0) {
                if (i2 == 1) {
                    a(min);
                    if (this.p == 1 && y > this.r + 20) {
                        this.f4392a = 2;
                        f();
                    }
                } else if (i2 == 2) {
                    a(min);
                    if (y > 0 && y < this.r + 20) {
                        this.f4392a = 1;
                        f();
                    } else if (y <= 0) {
                        this.f4392a = 0;
                        f();
                    }
                }
            } else if (y > 0) {
                this.f4392a = 1;
                f();
            }
        }
    }

    private void a(int i2) {
        com.duoduo.util.v0.a.b(m3523("ᡑ箽☺ﾋ").intern(), m3523("ᡱ箷☹ﾯᡤ箼☭ﾖᡫ箿♩").intern() + i2);
        View view = this.f4394c;
        view.setPadding(view.getPaddingLeft(), i2, this.f4394c.getPaddingRight(), this.f4394c.getPaddingBottom());
        this.f4394c.invalidate();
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
        com.duoduo.util.v0.a.b(m3523("ᡑ箽☺ﾋ").intern(), m3523("ᡨ箽☨ﾌᡰ箪☬ﾩᡬ箽☾\uffdf").intern() + i2);
        view.measure(childMeasureSpec, i2);
    }
}

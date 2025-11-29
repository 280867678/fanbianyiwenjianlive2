package com.duoduo.ui.widgets.nbrecycleView;

import a.b.a.l0;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class NBRecycleView extends RecyclerView {
    private static final int h1 = 4;
    private RecyclerView.s Z0;
    private int a1 = 0;
    private int b1 = 0;
    private boolean c1 = false;
    private ValueAnimator d1 = null;
    private boolean e1 = false;
    private int f1 = 0;
    private int g1 = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends RecyclerView.s {
        a() {
        }

        /* renamed from: ًٌٍٍُِِْٖٖٕٖٕٖٟٖٞٝٙٔٓٓٗ٘ٗٝٔٔٝ٘ٚٔ٘ٚٚٗ٘٘ٞٔ  reason: not valid java name and contains not printable characters */
        private static int m3821(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-863374033);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٌٌٌٌٌٍَََُُُِِِِّْٕٜٟٝٞٝٔٙٞٞٚ٘ٙٔٚٔٓٛ  reason: not valid java name and contains not printable characters */
        private static String m3822(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 61735));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 17653));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 45895));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public void a(RecyclerView recyclerView, int i2, int i3) {
            NBRecycleView.super.a(recyclerView, i2, i3);
            if (!NBRecycleView.this.c1) {
                NBRecycleView.this.a1 += i3;
                if (NBRecycleView.this.a1 <= (-NBRecycleView.this.b1)) {
                    NBRecycleView nBRecycleView = NBRecycleView.this;
                    nBRecycleView.a1 = -nBRecycleView.b1;
                }
                if (NBRecycleView.this.Z0 != null) {
                    NBRecycleView.this.Z0.a(recyclerView, i2, i3);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        /* renamed from: ًًًَََُُُُّْْٖٖٖٟٜٖٕٟٗٚٓٚٔٝٝٓٛٛٔٞٗٝٙٓٙ٘٘  reason: not valid java name and contains not printable characters */
        private static String m3823(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 50906));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 48560));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 44876));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍٍَُُُُُِِِّْْْْٜٖٖٖٜٖٕٕٝٞٚٚٚٓ٘ٙٛٙ٘ٚٙ٘  reason: not valid java name and contains not printable characters */
        private static int m3824(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1601648756);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.duoduo.ui.widgets.nbrecycleView.NBRecycleView, android.view.ViewGroup] */
        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            NBRecycleView.this.setPadding(0, intValue, 0, 0);
            if (NBRecycleView.this.Z0 != null) {
                NBRecycleView.this.a1 = -intValue;
                NBRecycleView.this.Z0.a(NBRecycleView.this, 0, 0);
            }
        }
    }

    /* loaded from: classes.dex */
    class c extends AnimatorListenerAdapter {
        c() {
        }

        /* renamed from: ًٌٌٍََُُُِّّّّْٖٜٖٜٖٕٞٙٙٙٝٗٔٓٙٚٚٛٔٓٚٞٗٝ٘  reason: not valid java name and contains not printable characters */
        private static String m3825(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 42905));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 36588));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 20652));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌََِِّْْٜٕٕٖٟٕٖٛٔٓٗٓٝٗٚٙ٘ٝٙٚٛٓ٘ٞٝٚٗٓٙٙ٘  reason: not valid java name and contains not printable characters */
        private static int m3826(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 908775220;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [com.duoduo.ui.widgets.nbrecycleView.NBRecycleView, android.view.ViewGroup] */
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            NBRecycleView.this.c1 = false;
            NBRecycleView.this.setOverScrollMode(0);
            if (NBRecycleView.this.Z0 != null) {
                NBRecycleView.this.a1 = 0;
                NBRecycleView.this.Z0.a(NBRecycleView.this, 0, 0);
            }
            NBRecycleView.this.e1 = false;
            NBRecycleView.this.d1 = null;
        }
    }

    public NBRecycleView(Context context) {
        super(context);
        F();
    }

    private void F() {
        a(new a());
    }

    @l0(api = 11)
    private void G() {
        ValueAnimator valueAnimator = this.d1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.d1.end();
            this.d1 = null;
            this.c1 = false;
        }
    }

    /* renamed from: ًٌٌٌٍٍٍَُِِِِِِّْٕٟٕٜٜٕٕٛٔٛٚٚٞ٘ٛٛٔٔٚٗٙٙٓ  reason: not valid java name and contains not printable characters */
    private static String m3819(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 57099));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 52794));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 53360));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٍٍٍََََُُِِْٟٟٖٟٖٖٜٓٛٗٙٛٙٝٙٛ٘ٙٗٚٓٔٞٔٛٝٙ  reason: not valid java name and contains not printable characters */
    private static int m3820(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-55321213);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public int getViewScrollY() {
        return this.a1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"NewApi"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.c1) {
            return true;
        }
        if (this.b1 == 0) {
            return NBRecycleView.super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    int y = (int) motionEvent.getY();
                    if (getViewScrollY() <= 0 && !this.e1) {
                        this.e1 = true;
                        this.f1 = (int) motionEvent.getY();
                        setOverScrollMode(2);
                    }
                    if ((y < this.f1 || getViewScrollY() > 0) && this.e1) {
                        this.e1 = false;
                        setOverScrollMode(0);
                    }
                    if (this.e1 && !this.c1 && y > this.g1) {
                        setPadding(getPaddingLeft(), Math.min(this.b1, (y - this.f1) / 4), getPaddingRight(), getPaddingBottom());
                    }
                }
            } else if (this.e1) {
                if (Build.VERSION.SDK_INT >= 11) {
                    this.d1 = ValueAnimator.ofInt(-this.a1, 0);
                    this.d1.setTarget(this);
                    this.d1.setDuration(400L).start();
                    this.c1 = true;
                    this.d1.addUpdateListener(new b());
                    this.d1.addListener(new c());
                } else {
                    setPadding(getPaddingLeft(), this.b1 * (-1), getPaddingRight(), getPaddingBottom());
                    setOverScrollMode(0);
                    RecyclerView.s sVar = this.Z0;
                    if (sVar != null) {
                        this.a1 = 0;
                        sVar.a(this, 0, 0);
                    }
                    this.e1 = false;
                }
            }
        } else if (getViewScrollY() <= 0 && !this.e1) {
            this.e1 = true;
            this.f1 = (int) motionEvent.getY();
            setOverScrollMode(2);
        }
        return NBRecycleView.super.onTouchEvent(motionEvent);
    }

    public void setListener(RecyclerView.s sVar) {
        this.Z0 = sVar;
    }

    public void setScrollOverHeight(int i2) {
        this.b1 = i2;
    }

    public NBRecycleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        F();
    }

    public NBRecycleView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        F();
    }
}

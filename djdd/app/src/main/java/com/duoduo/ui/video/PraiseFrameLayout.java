package com.duoduo.ui.video;

import a.b.a.g0;
import a.b.a.h0;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Random;

/* loaded from: classes.dex */
public class PraiseFrameLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private Drawable f4136a;

    /* renamed from: b  reason: collision with root package name */
    private Context f4137b;

    /* renamed from: c  reason: collision with root package name */
    private long f4138c;

    /* renamed from: d  reason: collision with root package name */
    private d f4139d;

    /* renamed from: e  reason: collision with root package name */
    private final int f4140e;

    /* renamed from: f  reason: collision with root package name */
    private float f4141f;

    /* renamed from: g  reason: collision with root package name */
    private float f4142g;

    /* renamed from: h  reason: collision with root package name */
    private int f4143h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f4144i;

    /* renamed from: j  reason: collision with root package name */
    private Handler f4145j;

    /* loaded from: classes.dex */
    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        /* renamed from: ًًًٌٌٍٍَُِِِّّّّّْٖٟٕٜٟٙٓٛٞٓ٘٘ٛٗٓٔٞٛٓٗٞٞ  reason: not valid java name and contains not printable characters */
        private static String m3133(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 47322));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 35209));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 48994));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍٍٍََُِِِّْْْْٜٕٕٕٖٟٟٟٖٔٙٗٓٔٛٞٙٓٝٞٞٛٝٛ  reason: not valid java name and contains not printable characters */
        private static int m3134(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 16015305;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 1 && PraiseFrameLayout.this.f4139d != null) {
                PraiseFrameLayout.this.f4139d.onClick();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AnimatorSet f4147a;

        b(AnimatorSet animatorSet) {
            this.f4147a = animatorSet;
        }

        /* renamed from: ًًٌٌٌَََِِِِّّْٕٖٟٜٕٕٖٞٔٗٚٙٝٚٔٔٝٚٗ٘ٛٗٝٚٔ  reason: not valid java name and contains not printable characters */
        private static int m3135(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 996776647;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌَََُُُِِِْْْٖٖٟٟٖٖٖٟٜٖٚ٘ٗٚ٘ٔٙٙٞٞٓ٘ٞٗ  reason: not valid java name and contains not printable characters */
        private static String m3136(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 58951));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 49242));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 63858));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            this.f4147a.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ImageView f4149a;

        c(ImageView imageView) {
            this.f4149a = imageView;
        }

        /* renamed from: ًٌٍٍٍٍََُّْٖٜٜٕٖٕٖٔٗٝٗٛٗٙٗٙٓٔٚٚٞٔٛٙٝٞٙٝٚ  reason: not valid java name and contains not printable characters */
        private static int m3137(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1890592362;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٌٍٍََُُِّْْٖٖٕٟٟٖٟٙٞٝٚ٘ٝٙٔٓٝٚٔٓٙ٘ٞٝ٘  reason: not valid java name and contains not printable characters */
        private static String m3138(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 65068));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 33051));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 35565));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            PraiseFrameLayout.this.removeView(this.f4149a);
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        /* renamed from: ٌٍٍَََُُُِِِّّْْْٖٕٟٜٖٟٙٗٙٓٓٗٔٙ٘ٝٛٓٓٞٗ٘ٗ  reason: not valid java name and contains not printable characters */
        private static int m3139(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1024269068;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٍَََُِِِّّّّْْٕٜٚٛٚٚٝٝٔٔٚٛٚٙ٘ٗٛٝٓٔٛٞٝ  reason: not valid java name and contains not printable characters */
        private static String m3140(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 60354));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 38274));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 55582));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a();

        void onClick();
    }

    public PraiseFrameLayout(@g0 Context context) {
        this(context, null);
    }

    private AnimatorSet b(ImageView imageView) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, m3131("쏉ਡ굮ﾓ쏟ਚ").intern(), 1.2f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, m3131("쏉ਡ굮ﾓ쏟ਛ").intern(), 1.2f, 1.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(imageView, m3131("쏈ਭ굻ﾞ쏎ਫ굠ﾑ").intern(), a());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3);
        animatorSet.setDuration(100L);
        return animatorSet;
    }

    /* renamed from: ًٌٌٌٌٍََِِِِّْْٖٟٜٟٖٖٜٛٞٝٝ٘ٙٙٙٙٝٙٝٚٛٗٙٝٔ  reason: not valid java name and contains not printable characters */
    private static String m3131(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 50106));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 2626));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 44303));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍََََُُُِِّّّْٜٜٖٟٜٜٟٖٕٓٚ٘ٞ٘ٙ٘ٔٔٔٚٛٞٝ  reason: not valid java name and contains not printable characters */
    private static int m3132(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2079269382;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            long currentTimeMillis = System.currentTimeMillis();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.f4141f = x;
            this.f4142g = y;
            if (currentTimeMillis - this.f4138c < 300) {
                this.f4145j.removeCallbacksAndMessages(null);
                if (!this.f4144i) {
                    this.f4144i = true;
                }
                a(x, y);
                d dVar = this.f4139d;
                if (dVar != null) {
                    dVar.a();
                }
            }
            this.f4138c = currentTimeMillis;
        } else if (motionEvent.getAction() == 1) {
            if (System.currentTimeMillis() - this.f4138c < 300 && !this.f4144i) {
                this.f4145j.sendEmptyMessageDelayed(1, 300L);
            }
            if (this.f4144i) {
                this.f4144i = false;
            }
        } else if (motionEvent.getAction() == 2) {
            float x2 = motionEvent.getX();
            if (Math.abs(this.f4142g - motionEvent.getY()) > this.f4143h || Math.abs(this.f4141f - x2) > this.f4143h) {
                this.f4145j.removeCallbacksAndMessages(null);
            }
        }
        return true;
    }

    public void setQuicklyClickListener(d dVar) {
        this.f4139d = dVar;
    }

    public PraiseFrameLayout(@g0 Context context, @h0 AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a(float f2, float f3) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f4136a.getIntrinsicWidth(), this.f4136a.getIntrinsicHeight());
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = (int) (f2 - (this.f4136a.getIntrinsicWidth() / 2));
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) (f3 - this.f4136a.getIntrinsicHeight());
        ImageView imageView = new ImageView(this.f4137b);
        imageView.setScaleType(ImageView.ScaleType.MATRIX);
        imageView.setImageDrawable(this.f4136a);
        imageView.setLayoutParams(layoutParams);
        addView(imageView);
        AnimatorSet b2 = b(imageView);
        AnimatorSet a2 = a(imageView);
        b2.start();
        b2.addListener(new b(a2));
        a2.addListener(new c(imageView));
    }

    public PraiseFrameLayout(@g0 Context context, @h0 AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f4140e = 1;
        this.f4141f = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f4142g = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f4145j = new a(Looper.getMainLooper());
        this.f4136a = context.getResources().getDrawable(m3132(2030961938));
        this.f4137b = context;
    }

    private AnimatorSet a(ImageView imageView) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, m3131("쏛ਮ굿ﾗ쏛").intern(), 1.0f, 0.1f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, m3131("쏉ਡ굮ﾓ쏟ਚ").intern(), 1.0f, 2.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(imageView, m3131("쏉ਡ굮ﾓ쏟ਛ").intern(), 1.0f, 2.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(imageView, m3131("쏎ਰ굮ﾑ쏉ਮ굮ﾋ쏓ਭ굡ﾦ").intern(), CropImageView.DEFAULT_ASPECT_RATIO, -150.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
        animatorSet.setDuration(500L);
        return animatorSet;
    }

    private float a() {
        return new Random().nextInt(20) - 10;
    }
}

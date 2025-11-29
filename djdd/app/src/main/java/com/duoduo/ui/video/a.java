package com.duoduo.ui.video;

import a.b.a.h0;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.k;
import android.support.v4.app.o;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import com.duoduo.dj.App;
import com.duoduo.ui.video.StickyFrameLayout;
import com.duoduo.util.j;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import com.yalantis.ucrop.view.CropImageView;

/* compiled from: BasePushDialog.java */
/* loaded from: classes.dex */
public class a extends k implements DialogInterface.OnKeyListener {
    private StickyFrameLayout s0;
    private d.e.d.h1.c t0;

    /* compiled from: BasePushDialog.java */
    /* renamed from: com.duoduo.ui.video.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class View$OnClickListenerC0090a implements View.OnClickListener {
        View$OnClickListenerC0090a() {
        }

        /* renamed from: ًٌٌٌٍٍٍََُِِْْْٖٟٗٓٔ٘ٔ٘ٔٔٛٛٙٛٛٝٛٗ٘ٗٗٝٓٝٗ  reason: not valid java name and contains not printable characters */
        private static String m3149(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 34196));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 42957));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 2146));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍََََُُِِِِّّّْْٖٖٟٝٛٔٔٞٔٞ٘ٗٗٛٔٛ٘ٛٛٛ  reason: not valid java name and contains not printable characters */
        private static int m3150(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-408043950);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.x0();
        }
    }

    /* compiled from: BasePushDialog.java */
    /* loaded from: classes.dex */
    class b implements StickyFrameLayout.a {
        b() {
        }

        /* renamed from: ًًٌٍٍٍَُُِْْٜٖٜٟٜٟٟٜٟٜٛٝٙٞٓٙٔٙٔ٘ٞٞٝٔٔٗٝٛ  reason: not valid java name and contains not printable characters */
        private static int m3151(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1172413727);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ُُِِِّْْٟٟٖٕٕٖٕٟٟٜٟٕٕٙٛٚٚٝٗٙٛٔٔٓٝٔٙٗٝ٘ٙٔ  reason: not valid java name and contains not printable characters */
        private static String m3152(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 24192));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 9380));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 14880));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.duoduo.ui.video.StickyFrameLayout.a
        public void a() {
            a.this.x0();
        }
    }

    /* compiled from: BasePushDialog.java */
    /* loaded from: classes.dex */
    class c implements DialogInterface.OnShowListener {

        /* compiled from: BasePushDialog.java */
        /* renamed from: com.duoduo.ui.video.a$c$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class animation.Animation$AnimationListenerC0091a implements Animation.AnimationListener {
            animation.Animation$AnimationListenerC0091a() {
            }

            /* renamed from: ًًًًٌٌٌٌٍٍََّْٖٟٕٜٖٟٓٗٔٝٞٝٗٙٓٗٞٗٚٓٝٝٞٓٝٙ  reason: not valid java name and contains not printable characters */
            private static String m3155(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 36900));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 63915));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 32483));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًٌٍٍٍَََُِّّْْٕٜٟٖٟٟٕٖٟٙٙٓٚ٘ٝٔٚٝٔٔٛٚٚٚ  reason: not valid java name and contains not printable characters */
            private static int m3156(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-331367300);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                a.this.s0.setVisibility(0);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        }

        /* compiled from: BasePushDialog.java */
        /* loaded from: classes.dex */
        class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Animation f4166a;

            b(Animation animation) {
                this.f4166a = animation;
            }

            /* renamed from: ًًٌٍٍٍَُُُّٜٕٕٜٟٜٟٖٖٕٜٜٕٕٕٙٔٛٙٝٓٓٛٞٚ٘ٙٝٙ  reason: not valid java name and contains not printable characters */
            private static String m3157(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 32597));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 37150));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 23852));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًٌٍٍٍََََََُُِّٖٖٟٕٟٗٗٔٝٝٔ٘ٛٙٛٔٚٓ٘ٙٛٝٛ  reason: not valid java name and contains not printable characters */
            private static int m3158(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-2073840971);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.s0.clearAnimation();
                a.this.s0.startAnimation(this.f4166a);
            }
        }

        c() {
        }

        /* renamed from: ًًًًٌٌٍَُُِِِّّْٕٜٜٜٜ٘ٚٞٙٗ٘ٗٔٚ٘ٔ٘ٝٗ٘ٝٝٓ٘  reason: not valid java name and contains not printable characters */
        private static int m3153(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1382168369;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٌٍََُُُّْْٜٜٟٟٟٖٜٟٕٗ٘ٔ٘٘ٛٞٔٛٗٚٙٚٔ٘ٚٝ  reason: not valid java name and contains not printable characters */
        private static String m3154(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 31862));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 59465));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 2051));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            TranslateAnimation translateAnimation = new TranslateAnimation(1, CropImageView.DEFAULT_ASPECT_RATIO, 1, CropImageView.DEFAULT_ASPECT_RATIO, 1, 1.0f, 1, CropImageView.DEFAULT_ASPECT_RATIO);
            translateAnimation.setDuration(200L);
            translateAnimation.setInterpolator(new DecelerateInterpolator());
            translateAnimation.setAnimationListener(new animation.Animation$AnimationListenerC0091a());
            a.this.s0.postDelayed(new b(translateAnimation), 200L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BasePushDialog.java */
    /* loaded from: classes.dex */
    public class d implements Runnable {
        d() {
        }

        /* renamed from: ًًٌٌُُُُِِِّّّْْْْْْْٕٕٕٜٖٜٖٟٜٖٞ٘ٙٙٗٞ٘ٓٛ  reason: not valid java name and contains not printable characters */
        private static String m3159(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 18285));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 3729));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 60150));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًًًٌٌٌٍٍَََُُِِّّّْٟٟٕٓٓ٘ٝ٘ٝ٘ٔٔٔٓٔٛٔٔ  reason: not valid java name and contains not printable characters */
        private static int m3160(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1006364167);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            a.super.x0();
        }
    }

    /* compiled from: BasePushDialog.java */
    /* loaded from: classes.dex */
    class e implements Runnable {
        e() {
        }

        /* renamed from: ًًٌٍَََُِِِّْٕٜٟٕٖٗٚٙٚٙٚٛٓٚٔٝ٘٘٘ٞٛٛٔٓ٘ٙٚ  reason: not valid java name and contains not printable characters */
        private static int m3161(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1407901038;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٍَُُِّّّْٜٖٕٜٜٟٟٜٜٙٔٞٚ٘ٚٔٙٞٔٙٗٓٚٓٙٓٞٙ  reason: not valid java name and contains not printable characters */
        private static String m3162(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 52980));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 52318));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 26911));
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
            a.super.y0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BasePushDialog.java */
    /* loaded from: classes.dex */
    public class f implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f4170a;

        f(Runnable runnable) {
            this.f4170a = runnable;
        }

        /* renamed from: ًًٌٌٍَََُُُِّٕٜٕٟٟٟٝٛٙٛٗٚٙٚٓٔٛٝٔٛٓٛٓٓٝٞٞ  reason: not valid java name and contains not printable characters */
        private static int m3163(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 547774196;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍٍَُُِّّّْْْْٜٟٕٜٟٟٕٖٕٗٗٗٙٚٚٗٗٗ٘٘ٝٝٛٛٛ  reason: not valid java name and contains not printable characters */
        private static String m3164(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 11179));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 47487));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 6824));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            a.this.s0.setVisibility(4);
            this.f4170a.run();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: BasePushDialog.java */
    /* loaded from: classes.dex */
    public interface g {
        /* renamed from: ًًٌٌٌٌٍٍََََََُُِْْْٖٕٖٜٜٔ٘ٔٙٙٚٙٞ٘ٙٞٓٛٛٛ  reason: not valid java name and contains not printable characters */
        private static String m3165(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 9831));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 3298));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 48575));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٍٍٍَََِّّْْٕٟٖٟٖٖٕٕٜٕ٘ٚٝٞٔٓٛٝ٘ٞٛٛٗٗٞٚٚ  reason: not valid java name and contains not printable characters */
        private static int m3166(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-2031138274);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a(boolean z);
    }

    /* renamed from: ًًٍٍٍٍََُُِِْْٕٖٕٕٟٟٖٖٕٕٝٝٓٝٙٙٚٙٝ٘ٙٗٗٙٚٗ  reason: not valid java name and contains not printable characters */
    private static int m3147(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 448696272;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍََّّْٜٕٜٕٕٜٖٚ٘ٞٚٓٙٚٝٛٝٛ٘ٛٗٙٛٔٛٛٞٝٓٔ  reason: not valid java name and contains not printable characters */
    private static String m3148(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 18495));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 62336));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 42614));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [android.content.Context, com.duoduo.dj.App] */
    public void g0() {
        Dialog z0 = z0();
        z0.setOnKeyListener(this);
        z0.getWindow().setGravity(80);
        WindowManager.LayoutParams attributes = z0.getWindow().getAttributes();
        attributes.width = j.c((Context) App.d());
        z0.getWindow().setAttributes(attributes);
        this.s0.removeAllViews();
        this.s0.setVisibility(4);
        if (this.t0 != null) {
            o h2 = h();
            String intern = m3148("䡼\uf3efꘘﾋ䡚\uf3eeꘂ").intern();
            d.e.d.h1.c a2 = h2.a(intern);
            if (a2 == null) {
                h().a().a(this.s0.getId(), this.t0, intern).f();
            } else if (a2 == this.t0) {
                h().a().f(this.t0).f();
            } else {
                h().a().b(this.s0.getId(), this.t0, intern).f();
            }
            z0.setOnShowListener(new c());
            a.super.g0();
            return;
        }
        a.super.g0();
        x0();
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i2 != 4) {
            return false;
        }
        x0();
        return true;
    }

    public void p(boolean z) {
        StickyFrameLayout stickyFrameLayout = this.s0;
        if (stickyFrameLayout != null) {
            stickyFrameLayout.setIntercepted(z);
        }
    }

    public void x0() {
        a(new d());
    }

    public void y0() {
        a(new e());
    }

    public void a(int i2, int i3, Intent intent) {
        a.super.a(i2, i3, intent);
        d.e.d.h1.c cVar = this.t0;
        if (cVar != null) {
            cVar.a(i2, i3, intent);
        }
    }

    @h0
    public View a(LayoutInflater layoutInflater, @h0 ViewGroup viewGroup, @h0 Bundle bundle) {
        return layoutInflater.inflate(m3147(-1344483181), viewGroup, false);
    }

    public void a(View view, @h0 Bundle bundle) {
        a.super.a(view, bundle);
        view.setOnClickListener(new View$OnClickListenerC0090a());
        this.s0 = (StickyFrameLayout) view.findViewById(R.id.container);
        this.s0.setTouchUpListener(new b());
    }

    public void a(o oVar, String str, d.e.d.h1.c cVar) {
        b(1, m3147(-1346318309));
        this.t0 = cVar;
        try {
            a(oVar, str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(DialogInterface.OnDismissListener onDismissListener) {
        Dialog z0 = z0();
        if (z0 != null) {
            z0.setOnDismissListener(onDismissListener);
        }
    }

    private void a(Runnable runnable) {
        if (this.t0 == null) {
            runnable.run();
            return;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(1, CropImageView.DEFAULT_ASPECT_RATIO, 1, CropImageView.DEFAULT_ASPECT_RATIO, 1, CropImageView.DEFAULT_ASPECT_RATIO, 1, 1.0f);
        translateAnimation.setDuration(200L);
        translateAnimation.setInterpolator(new AccelerateInterpolator());
        translateAnimation.setAnimationListener(new f(runnable));
        this.s0.clearAnimation();
        this.s0.startAnimation(translateAnimation);
    }
}

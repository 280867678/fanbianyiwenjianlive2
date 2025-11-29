package com.duoduo.ui.widgets;

import a.b.a.h0;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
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
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.duoduo.dj.App;
import com.duoduo.util.j;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import com.yalantis.ucrop.view.CropImageView;

/* compiled from: AvatarScaleDialog.java */
/* loaded from: classes.dex */
public class b extends k implements DialogInterface.OnKeyListener {
    private FrameLayout s0;
    private ImageView t0;
    private String u0;

    /* compiled from: AvatarScaleDialog.java */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        /* renamed from: ًٌٌٌٌٍَُِِّْْْٟٟٟٟٕٕٜٟٖٜٜٕٗ٘ٛٞٚٗٙٓٓٛٓٔٛٗ  reason: not valid java name and contains not printable characters */
        private static int m3701(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1811132340);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٍٍَََُِّّّْٕٕٜٜٕٜٕٓٝٛ٘ٓٚ٘٘ٓ٘ٚٞٔٔٗٞٞٙ  reason: not valid java name and contains not printable characters */
        private static String m3702(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 19556));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 36332));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 12480));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b.this.x0();
        }
    }

    /* compiled from: AvatarScaleDialog.java */
    /* renamed from: com.duoduo.ui.widgets.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class DialogInterface$OnShowListenerC0102b implements DialogInterface.OnShowListener {

        /* compiled from: AvatarScaleDialog.java */
        /* renamed from: com.duoduo.ui.widgets.b$b$a */
        /* loaded from: classes.dex */
        class a implements Animation.AnimationListener {
            a() {
            }

            /* renamed from: ًًًًٌٌٍٍَََُُّْْٖٟٟٜٟٕٜٙٚٓ٘ٔٙٔٛٝٝ٘ٚٞٗٚٗٝ  reason: not valid java name and contains not printable characters */
            private static int m3705(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1227520836;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٌٍََُُِِّّّْْْٟٕٕٟٖٕٖٕٖٗ٘ٝ٘ٙ٘٘ٓٔٞٚٞٛٔ  reason: not valid java name and contains not printable characters */
            private static String m3706(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 1935));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 30944));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 34928));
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
                b.this.s0.setVisibility(0);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        }

        /* compiled from: AvatarScaleDialog.java */
        /* renamed from: com.duoduo.ui.widgets.b$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0103b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Animation f4640a;

            RunnableC0103b(Animation animation) {
                this.f4640a = animation;
            }

            /* renamed from: ًًًٌٌٌٍٍَُّْْْٕٕٖٜٟٜٖ٘ٞٛٙٗ٘ٔٙٛٚٙ٘ٚٔ٘ٓ٘ٓٗ  reason: not valid java name and contains not printable characters */
            private static int m3707(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1992801284);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًًٌٍََُِِّْٜٖٜٜٜٜٕٖٔٔٝٞٓٝٗ٘ٝٓٓٔٛٝٚٞٛ٘ٙ  reason: not valid java name and contains not printable characters */
            private static String m3708(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 13828));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 20548));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 46680));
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
                b.this.s0.clearAnimation();
                b.this.s0.startAnimation(this.f4640a);
            }
        }

        DialogInterface$OnShowListenerC0102b() {
        }

        /* renamed from: ًٌٌٌٍٍٍَّّْٜٜٕٟٕٞٚٓٙٓٝٓٚٝٓٔٚٔٓٚٝٞٗٙ٘ٗٚٙ٘  reason: not valid java name and contains not printable characters */
        private static String m3703(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 56426));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 5697));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 44058));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٌٍٍٍَََُُُِِّْْٜٜٕٖٟٜٟٙٛ٘ٓٛ٘ٓٙٚٔٙٗٚٝٓٙ  reason: not valid java name and contains not printable characters */
        private static int m3704(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1794997322);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            ScaleAnimation scaleAnimation = new ScaleAnimation(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, 1, 0.5f, 1, 0.5f);
            scaleAnimation.setDuration(200L);
            scaleAnimation.setInterpolator(new DecelerateInterpolator());
            scaleAnimation.setAnimationListener(new a());
            b.this.s0.postDelayed(new RunnableC0103b(scaleAnimation), 100L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AvatarScaleDialog.java */
    /* loaded from: classes.dex */
    public class c implements Runnable {
        c() {
        }

        /* renamed from: ًًٌٌٌٌٌٍٍَُِِّّْْٖٜٖٜٖٕٟٕٖٟ٘ٛٓٞٞٓٗ٘ٗٛ٘ٛٞ  reason: not valid java name and contains not printable characters */
        private static String m3709(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 27054));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 7037));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 64161));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٍٍَِّّّْْْٖٕٟٖٜٕٖٟٜٜٟٚٗٓٝٞٛٔٚٗٞٞ٘ٔٙٗٝٓٙٗ  reason: not valid java name and contains not printable characters */
        private static int m3710(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1760630237);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            b.super.x0();
        }
    }

    /* compiled from: AvatarScaleDialog.java */
    /* loaded from: classes.dex */
    class d implements Runnable {
        d() {
        }

        /* renamed from: ًًًٌٌٌٍََُُُِِِّْْٕٟٜٕٖٟٗٔٚٙٗٞٞٚٚٞٞٓٞٞٛٙ  reason: not valid java name and contains not printable characters */
        private static String m3711(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 7021));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 46888));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 18880));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٍٍُُِِِّْْْْٟٟٖٟٕٟٖٖٖٖٖٝٞٗٞٙٓٝٓٗٔٛٓٞٚٚٝ٘  reason: not valid java name and contains not printable characters */
        private static int m3712(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 753899661;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            b.super.y0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AvatarScaleDialog.java */
    /* loaded from: classes.dex */
    public class e implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f4644a;

        e(Runnable runnable) {
            this.f4644a = runnable;
        }

        /* renamed from: ًٌٌٌٌٍََُُِِّٖٟٟٟٖٕٕٕٗٛٞٔ٘ٚٚٝٞٗٞٓٛٞٞٔ٘ٝٓ  reason: not valid java name and contains not printable characters */
        private static String m3713(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 47925));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 13345));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 10590));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٍََََََُُُِّّّٕٟٟٜٖٜٕٚٗٙٓٚٞٝٓٗٙٛٚٙٛ  reason: not valid java name and contains not printable characters */
        private static int m3714(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 570531010;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            b.this.s0.setVisibility(4);
            this.f4644a.run();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: AvatarScaleDialog.java */
    /* loaded from: classes.dex */
    public interface f {
        /* renamed from: ًًًًٌٌٍََُُُّْٟٜٜٖٓٙٙٞٙٙٔٔٙٚٛٞٝٗٓٔٗٙٝٛٗٝ  reason: not valid java name and contains not printable characters */
        private static String m3715(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 51199));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 6081));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 16024));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٍٍٍُُِِِّْٟٖٜٕٕٜٜٟٓٚٞٔٞٝٓٚٛٚٞٙٛٝٝ٘ٗٔ  reason: not valid java name and contains not printable characters */
        private static int m3716(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-670611927);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a(boolean z);
    }

    /* renamed from: ًٍَََُُِّّّْٕٟٟٖٖٚٚٞ٘ٗٙٞٓٚٙٗٛٙٓٚٚٙٗٛٓٓٚٚ  reason: not valid java name and contains not printable characters */
    private static int m3699(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1498099506);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٍٍََُِِِِّْْْٕٟٕٖٜٖٞٚ٘ٙٚٛٛٓٙٓٙٛٛٔٛ٘ٚٝٔ  reason: not valid java name and contains not printable characters */
    private static String m3700(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 5038));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 25996));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 53031));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [android.content.Context, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.content.Context, com.duoduo.dj.App] */
    public void g0() {
        Dialog z0 = z0();
        z0.setOnKeyListener(this);
        z0.getWindow().setGravity(17);
        WindowManager.LayoutParams attributes = z0.getWindow().getAttributes();
        attributes.width = j.c((Context) App.d());
        attributes.height = j.b((Context) App.d());
        z0.getWindow().setAttributes(attributes);
        this.s0.setVisibility(4);
        z0.setOnShowListener(new DialogInterface$OnShowListenerC0102b());
        b.super.g0();
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i2 != 4) {
            return false;
        }
        x0();
        return true;
    }

    public void x0() {
        a(new c());
    }

    public void y0() {
        a(new d());
    }

    @h0
    public View a(LayoutInflater layoutInflater, @h0 ViewGroup viewGroup, @h0 Bundle bundle) {
        return layoutInflater.inflate(m3699(-1312633201), viewGroup, false);
    }

    public void c(String str) {
        this.u0 = str;
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [android.content.Context, com.duoduo.dj.App] */
    public void a(View view, @h0 Bundle bundle) {
        b.super.a(view, bundle);
        view.setOnClickListener(new a());
        this.s0 = (FrameLayout) view.findViewById(R.id.container);
        this.t0 = (ImageView) view.findViewById(R.id.iv_avatar);
        ViewGroup.LayoutParams layoutParams = this.t0.getLayoutParams();
        layoutParams.height = j.c((Context) App.d());
        this.t0.setLayoutParams(layoutParams);
        com.duoduo.util.u0.b.a(this.u0, this.t0);
    }

    public void c(@h0 Bundle bundle) {
        b.super.c(bundle);
        b(1, m3699(-1310798144));
    }

    public void a(o oVar, String str) {
        try {
            b.super.a(oVar, str);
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
        TranslateAnimation translateAnimation = new TranslateAnimation(1, CropImageView.DEFAULT_ASPECT_RATIO, 1, CropImageView.DEFAULT_ASPECT_RATIO, 1, CropImageView.DEFAULT_ASPECT_RATIO, 1, 1.0f);
        translateAnimation.setDuration(200L);
        translateAnimation.setInterpolator(new AccelerateInterpolator());
        translateAnimation.setAnimationListener(new e(runnable));
        this.s0.clearAnimation();
        this.s0.startAnimation(translateAnimation);
    }
}

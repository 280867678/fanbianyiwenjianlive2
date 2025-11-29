package com.duoduo.ui.widgets;

import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.PopupWindow;
import com.duoduo.dj.App;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import com.yalantis.ucrop.view.CropImageView;

/* compiled from: AnimationPopupWindow.java */
/* loaded from: classes.dex */
public class a extends PopupWindow {

    /* renamed from: i  reason: collision with root package name */
    private static final int f4623i = 500;

    /* renamed from: j  reason: collision with root package name */
    private static final int f4624j = 300;

    /* renamed from: a  reason: collision with root package name */
    private View f4625a;

    /* renamed from: b  reason: collision with root package name */
    private View f4626b;

    /* renamed from: c  reason: collision with root package name */
    private AlphaAnimation f4627c;

    /* renamed from: d  reason: collision with root package name */
    private AlphaAnimation f4628d;

    /* renamed from: e  reason: collision with root package name */
    private Animation f4629e;

    /* renamed from: f  reason: collision with root package name */
    private Animation f4630f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f4631g = false;

    /* renamed from: h  reason: collision with root package name */
    private View.OnClickListener f4632h = new d(this, null);

    /* compiled from: AnimationPopupWindow.java */
    /* renamed from: com.duoduo.ui.widgets.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class View$OnKeyListenerC0101a implements View.OnKeyListener {
        View$OnKeyListenerC0101a() {
        }

        /* renamed from: ًًًًٌٌٌٍَُِِّْٖٜٕٟٜٜٖٔٛٔ٘ٛ٘ٛٙٔٚٙٓٗٝٛٙ٘ٚ٘  reason: not valid java name and contains not printable characters */
        private static String m3691(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 34007));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 54622));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 40158));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٍَََُُُِّّْْْٖٕٖٟٟٕٜ٘ٔٗٛٗٞٞٞٚٛٛٗٗٗٞٚٚٛ  reason: not valid java name and contains not printable characters */
        private static int m3692(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 176902856;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i2, KeyEvent keyEvent) {
            if (keyEvent.getAction() != 0 || i2 != 4) {
                return false;
            }
            a.this.a();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnimationPopupWindow.java */
    /* loaded from: classes.dex */
    public class b implements Animation.AnimationListener {
        b() {
        }

        /* renamed from: ٌََُُُُُّّْْٕٖٜٜٕٕٜٜٜٖٚٗٔٙٝٞٝٛٗ٘٘ٙٙٝٝٞٔٙ  reason: not valid java name and contains not printable characters */
        private static int m3693(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1166358099;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٍٍٍٍَُُِِّّّّّْٟٕٖٖٜٜٟٕٛ٘ٞٓٝٗٔٙٝٙٓٛٞٔٝٝ  reason: not valid java name and contains not printable characters */
        private static String m3694(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 15829));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 14595));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 8628));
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
            a.this.f4626b.setVisibility(4);
            a.this.d();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnimationPopupWindow.java */
    /* loaded from: classes.dex */
    public class c implements Animation.AnimationListener {
        c() {
        }

        /* renamed from: ًًًٌٌٍٍٍٍٍََُُُِِّْْْٟٕٖٜٕٕٕٛٚٗٙٞٔٛٛ٘ٛٙٞ  reason: not valid java name and contains not printable characters */
        private static int m3695(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-104204121);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٍٍٍٍََََُُُُِّّْٟٟٜٖٖٟٟٖٚٓٛٔٓ٘ٚٔٔٔٗ٘ٞٔ  reason: not valid java name and contains not printable characters */
        private static String m3696(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 46895));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 13210));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 2863));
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
            a.this.f4625a.setVisibility(4);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: AnimationPopupWindow.java */
    /* loaded from: classes.dex */
    private class d implements View.OnClickListener {
        private d() {
        }

        /* renamed from: ًًٌٌٍُُِِِّّّّّّْْْٕٜٟٟٟٗٛٙٓٔٚٛٛٚٗٛٛٝٛٗٙ  reason: not valid java name and contains not printable characters */
        private static String m3697(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 37812));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 65243));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 23368));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍٍَِِِّّّّّْْٟٜٟٖٕٜٖٕٝٔٝٔٔٛٝٗ٘ٔٚٔٝٓ٘ٛ٘  reason: not valid java name and contains not printable characters */
        private static int m3698(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-693548080);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.getId() == R.id.click_disappear_layout) {
                a.this.a();
            }
        }

        /* synthetic */ d(a aVar, View$OnKeyListenerC0101a aVar2) {
            this();
        }
    }

    public a(View view, int i2, int i3) {
        super(view, i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        super.dismiss();
    }

    private void e() {
        this.f4625a.startAnimation(this.f4630f);
        this.f4626b.startAnimation(this.f4628d);
    }

    /* renamed from: ًٌٍٍٍٍََُِِِّْْٖٖٜٟٜٟٜٕٜٟٜٚٔٝٙٗٛٔٓ٘ٝٛٛٞٛ  reason: not valid java name and contains not printable characters */
    private static int m3689(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1675930259;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٍٍٍَََُِِّْٜٕٕٕٖٜٟٟٛٔٓ٘ٛٙٝٙٛٔ٘ٛٙٙٓٚٝٓٙٔ  reason: not valid java name and contains not printable characters */
    private static String m3690(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 43833));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 33889));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 3090));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(View view) {
        b();
        this.f4625a = view.findViewById(R.id.pop_content_layout);
        this.f4625a.setOnClickListener(this.f4632h);
        this.f4625a.setOnKeyListener(new View$OnKeyListenerC0101a());
        this.f4626b = view.findViewById(R.id.click_disappear_layout);
        this.f4626b.setOnClickListener(this.f4632h);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.content.Context, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r0v9, types: [android.content.Context, com.duoduo.dj.App] */
    public void b() {
        if (!this.f4631g) {
            this.f4627c = new AlphaAnimation((float) CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
            this.f4627c.setDuration(500L);
            this.f4629e = AnimationUtils.loadAnimation(App.d(), m3689(-325938299));
            this.f4629e.setDuration(500L);
            this.f4628d = new AlphaAnimation(1.0f, (float) CropImageView.DEFAULT_ASPECT_RATIO);
            this.f4628d.setDuration(300L);
            this.f4628d.setAnimationListener(new b());
            this.f4630f = AnimationUtils.loadAnimation(App.d(), m3689(-325938300));
            this.f4630f.setDuration(300L);
            this.f4630f.setAnimationListener(new c());
            this.f4631g = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c() {
        this.f4625a.startAnimation(this.f4629e);
        this.f4626b.startAnimation(this.f4627c);
        this.f4626b.setVisibility(0);
        this.f4625a.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a() {
        e();
    }
}

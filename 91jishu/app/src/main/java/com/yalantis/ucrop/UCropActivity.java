package com.yalantis.ucrop;

import android.annotation.TargetApi;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AbstractC0061a;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.C0464b;
import com.yalantis.ucrop.p387k.AbstractC6846a;
import com.yalantis.ucrop.p388l.C6850a;
import com.yalantis.ucrop.p390n.C6871i;
import com.yalantis.ucrop.view.GestureCropImageView;
import com.yalantis.ucrop.view.OverlayView;
import com.yalantis.ucrop.view.TransformImageView;
import com.yalantis.ucrop.view.UCropView;
import com.yalantis.ucrop.view.widget.AspectRatioTextView;
import com.yalantis.ucrop.view.widget.HorizontalProgressWheelView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public class UCropActivity extends AppCompatActivity {

    /* renamed from: t */
    public static final Bitmap.CompressFormat f28287t = Bitmap.CompressFormat.JPEG;

    /* renamed from: A */
    private int f28288A;

    /* renamed from: B */
    private int f28289B;

    /* renamed from: C */
    private int f28290C;

    /* renamed from: D */
    private boolean f28291D;

    /* renamed from: H */
    private UCropView f28293H;

    /* renamed from: I */
    private GestureCropImageView f28294I;

    /* renamed from: J */
    private OverlayView f28295J;

    /* renamed from: K */
    private ViewGroup f28296K;

    /* renamed from: L */
    private ViewGroup f28297L;

    /* renamed from: M */
    private ViewGroup f28298M;

    /* renamed from: N */
    private ViewGroup f28299N;

    /* renamed from: O */
    private ViewGroup f28300O;

    /* renamed from: P */
    private ViewGroup f28301P;

    /* renamed from: R */
    private TextView f28303R;

    /* renamed from: S */
    private TextView f28304S;

    /* renamed from: T */
    private View f28305T;

    /* renamed from: u */
    private String f28311u;

    /* renamed from: v */
    private int f28312v;

    /* renamed from: w */
    private int f28313w;

    /* renamed from: x */
    private int f28314x;

    /* renamed from: y */
    private int f28315y;

    /* renamed from: z */
    private int f28316z;

    /* renamed from: G */
    private boolean f28292G = true;

    /* renamed from: Q */
    private List<ViewGroup> f28302Q = new ArrayList();

    /* renamed from: U */
    private Bitmap.CompressFormat f28306U = f28287t;

    /* renamed from: V */
    private int f28307V = 90;

    /* renamed from: W */
    private int[] f28308W = {1, 2, 3};

    /* renamed from: X */
    private TransformImageView.AbstractC6879b f28309X = new C6820a();

    /* renamed from: Y */
    private final View.OnClickListener f28310Y = new View$OnClickListenerC6826g();

    /* renamed from: com.yalantis.ucrop.UCropActivity$a */
    /* loaded from: classes.dex */
    class C6820a implements TransformImageView.AbstractC6879b {
        C6820a() {
            UCropActivity.this = r1;
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC6879b
        /* renamed from: a */
        public void mo2592a(float f) {
            UCropActivity.this.m2765O0(f);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC6879b
        /* renamed from: b */
        public void mo2591b() {
            UCropActivity.this.f28293H.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            UCropActivity.this.f28305T.setClickable(false);
            UCropActivity.this.f28292G = false;
            UCropActivity.this.mo24326l0();
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC6879b
        /* renamed from: c */
        public void mo2590c(Exception exc) {
            UCropActivity.this.m2762R0(exc);
            UCropActivity.this.finish();
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC6879b
        /* renamed from: d */
        public void mo2589d(float f) {
            UCropActivity.this.m2760T0(f);
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropActivity$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC6821b implements View.OnClickListener {
        View$OnClickListenerC6821b() {
            UCropActivity.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropActivity.this.f28294I.setTargetAspectRatio(((AspectRatioTextView) ((ViewGroup) view).getChildAt(0)).m2582b(view.isSelected()));
            UCropActivity.this.f28294I.m2624x();
            if (!view.isSelected()) {
                for (ViewGroup viewGroup : UCropActivity.this.f28302Q) {
                    viewGroup.setSelected(viewGroup == view);
                }
            }
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropActivity$c */
    /* loaded from: classes.dex */
    public class C6822c implements HorizontalProgressWheelView.AbstractC6882a {
        C6822c() {
            UCropActivity.this = r1;
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6882a
        /* renamed from: a */
        public void mo2576a() {
            UCropActivity.this.f28294I.m2624x();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6882a
        /* renamed from: b */
        public void mo2575b() {
            UCropActivity.this.f28294I.m2631r();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6882a
        /* renamed from: c */
        public void mo2574c(float f, float f2) {
            UCropActivity.this.f28294I.m2626v(f / 42.0f);
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropActivity$d */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC6823d implements View.OnClickListener {
        View$OnClickListenerC6823d() {
            UCropActivity.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropActivity.this.m2768L0();
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropActivity$e */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC6824e implements View.OnClickListener {
        View$OnClickListenerC6824e() {
            UCropActivity.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropActivity.this.m2767M0(90);
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropActivity$f */
    /* loaded from: classes.dex */
    public class C6825f implements HorizontalProgressWheelView.AbstractC6882a {
        C6825f() {
            UCropActivity.this = r1;
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6882a
        /* renamed from: a */
        public void mo2576a() {
            UCropActivity.this.f28294I.m2624x();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6882a
        /* renamed from: b */
        public void mo2575b() {
            UCropActivity.this.f28294I.m2631r();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6882a
        /* renamed from: c */
        public void mo2574c(float f, float f2) {
            if (f > 0.0f) {
                UCropActivity.this.f28294I.m2639A(UCropActivity.this.f28294I.getCurrentScale() + (f * ((UCropActivity.this.f28294I.getMaxScale() - UCropActivity.this.f28294I.getMinScale()) / 15000.0f)));
            } else {
                UCropActivity.this.f28294I.m2637C(UCropActivity.this.f28294I.getCurrentScale() + (f * ((UCropActivity.this.f28294I.getMaxScale() - UCropActivity.this.f28294I.getMinScale()) / 15000.0f)));
            }
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropActivity$g */
    /* loaded from: classes.dex */
    class View$OnClickListenerC6826g implements View.OnClickListener {
        View$OnClickListenerC6826g() {
            UCropActivity.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!view.isSelected()) {
                UCropActivity.this.m2758V0(view.getId());
            }
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropActivity$h */
    /* loaded from: classes.dex */
    public class C6827h implements AbstractC6846a {
        C6827h() {
            UCropActivity.this = r1;
        }

        @Override // com.yalantis.ucrop.p387k.AbstractC6846a
        /* renamed from: a */
        public void mo2712a(Uri uri, int i, int i2, int i3, int i4) {
            UCropActivity uCropActivity = UCropActivity.this;
            uCropActivity.m2761S0(uri, uCropActivity.f28294I.getTargetAspectRatio(), i, i2, i3, i4);
            UCropActivity.this.finish();
        }

        @Override // com.yalantis.ucrop.p387k.AbstractC6846a
        /* renamed from: b */
        public void mo2711b(Throwable th) {
            UCropActivity.this.m2762R0(th);
            UCropActivity.this.finish();
        }
    }

    /* renamed from: H0 */
    private void m2772H0() {
        if (this.f28305T == null) {
            this.f28305T = new View(this);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(3, C6839d.f28398r);
            this.f28305T.setLayoutParams(layoutParams);
            this.f28305T.setClickable(true);
        }
        ((RelativeLayout) findViewById(C6839d.f28402v)).addView(this.f28305T);
    }

    /* renamed from: J0 */
    private void m2770J0() {
        UCropView uCropView = (UCropView) findViewById(C6839d.f28400t);
        this.f28293H = uCropView;
        this.f28294I = uCropView.getCropImageView();
        this.f28295J = this.f28293H.getOverlayView();
        this.f28294I.setTransformImageListener(this.f28309X);
        ((ImageView) findViewById(C6839d.f28382b)).setColorFilter(this.f28290C, PorterDuff.Mode.SRC_ATOP);
        findViewById(C6839d.f28401u).setBackgroundColor(this.f28316z);
    }

    /* renamed from: K0 */
    private void m2769K0(Intent intent) {
        GestureCropImageView gestureCropImageView;
        String stringExtra = intent.getStringExtra("com.yalantis.ucrop.CompressionFormatName");
        Bitmap.CompressFormat valueOf = !TextUtils.isEmpty(stringExtra) ? Bitmap.CompressFormat.valueOf(stringExtra) : null;
        if (valueOf == null) {
            valueOf = f28287t;
        }
        this.f28306U = valueOf;
        this.f28307V = intent.getIntExtra("com.yalantis.ucrop.CompressionQuality", 90);
        int[] intArrayExtra = intent.getIntArrayExtra("com.yalantis.ucrop.AllowedGestures");
        if (intArrayExtra != null && intArrayExtra.length == 3) {
            this.f28308W = intArrayExtra;
        }
        this.f28294I.setMaxBitmapSize(intent.getIntExtra("com.yalantis.ucrop.MaxBitmapSize", 0));
        this.f28294I.setMaxScaleMultiplier(intent.getFloatExtra("com.yalantis.ucrop.MaxScaleMultiplier", 10.0f));
        this.f28294I.m2629xef3e7748(intent.getIntExtra("com.yalantis.ucrop.ImageToCropBoundsAnimDuration", 500));
        this.f28295J.setFreestyleCropEnabled(intent.getBooleanExtra("com.yalantis.ucrop.FreeStyleCrop", false));
        this.f28295J.setDimmedColor(intent.getIntExtra("com.yalantis.ucrop.DimmedLayerColor", getResources().getColor(C6836a.f28362d)));
        this.f28295J.setCircleDimmedLayer(intent.getBooleanExtra("com.yalantis.ucrop.CircleDimmedLayer", false));
        this.f28295J.setShowCropFrame(intent.getBooleanExtra("com.yalantis.ucrop.ShowCropFrame", true));
        this.f28295J.setCropFrameColor(intent.getIntExtra("com.yalantis.ucrop.CropFrameColor", getResources().getColor(C6836a.f28360b)));
        this.f28295J.setCropFrameStrokeWidth(intent.getIntExtra("com.yalantis.ucrop.CropFrameStrokeWidth", getResources().getDimensionPixelSize(C6837b.f28370a)));
        this.f28295J.setShowCropGrid(intent.getBooleanExtra("com.yalantis.ucrop.ShowCropGrid", true));
        this.f28295J.setCropGridRowCount(intent.getIntExtra("com.yalantis.ucrop.CropGridRowCount", 2));
        this.f28295J.setCropGridColumnCount(intent.getIntExtra("com.yalantis.ucrop.CropGridColumnCount", 2));
        this.f28295J.setCropGridColor(intent.getIntExtra("com.yalantis.ucrop.CropGridColor", getResources().getColor(C6836a.f28361c)));
        this.f28295J.setCropGridStrokeWidth(intent.getIntExtra("com.yalantis.ucrop.CropGridStrokeWidth", getResources().getDimensionPixelSize(C6837b.f28371b)));
        float f = 0.0f;
        float floatExtra = intent.getFloatExtra("com.yalantis.ucrop.AspectRatioX", 0.0f);
        float floatExtra2 = intent.getFloatExtra("com.yalantis.ucrop.AspectRatioY", 0.0f);
        int intExtra = intent.getIntExtra("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("com.yalantis.ucrop.AspectRatioOptions");
        if (floatExtra <= 0.0f || floatExtra2 <= 0.0f) {
            if (parcelableArrayListExtra == null || intExtra >= parcelableArrayListExtra.size()) {
                gestureCropImageView = this.f28294I;
            } else {
                gestureCropImageView = this.f28294I;
                f = ((C6850a) parcelableArrayListExtra.get(intExtra)).m2710C() / ((C6850a) parcelableArrayListExtra.get(intExtra)).m2709D();
            }
            gestureCropImageView.setTargetAspectRatio(f);
        } else {
            ViewGroup viewGroup = this.f28296K;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            this.f28294I.setTargetAspectRatio(floatExtra / floatExtra2);
        }
        int intExtra2 = intent.getIntExtra("com.yalantis.ucrop.MaxSizeX", 0);
        int intExtra3 = intent.getIntExtra("com.yalantis.ucrop.MaxSizeY", 0);
        if (intExtra2 <= 0 || intExtra3 <= 0) {
            return;
        }
        this.f28294I.setMaxResultImageSizeX(intExtra2);
        this.f28294I.setMaxResultImageSizeY(intExtra3);
    }

    /* renamed from: L0 */
    public void m2768L0() {
        GestureCropImageView gestureCropImageView = this.f28294I;
        gestureCropImageView.m2626v(-gestureCropImageView.getCurrentAngle());
        this.f28294I.m2624x();
    }

    /* renamed from: M0 */
    public void m2767M0(int i) {
        this.f28294I.m2626v(i);
        this.f28294I.m2624x();
    }

    /* renamed from: N0 */
    private void m2766N0(int i) {
        GestureCropImageView gestureCropImageView = this.f28294I;
        int[] iArr = this.f28308W;
        boolean z = false;
        gestureCropImageView.setScaleEnabled(iArr[i] == 3 || iArr[i] == 1);
        GestureCropImageView gestureCropImageView2 = this.f28294I;
        int[] iArr2 = this.f28308W;
        if (iArr2[i] == 3 || iArr2[i] == 2) {
            z = true;
        }
        gestureCropImageView2.setRotateEnabled(z);
    }

    /* renamed from: O0 */
    public void m2765O0(float f) {
        TextView textView = this.f28303R;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%.1f°", Float.valueOf(f)));
        }
    }

    /* renamed from: P0 */
    private void m2764P0(Intent intent) {
        Throwable e;
        Uri uri = (Uri) intent.getParcelableExtra("com.yalantis.ucrop.InputUri");
        Uri uri2 = (Uri) intent.getParcelableExtra("com.yalantis.ucrop.OutputUri");
        m2769K0(intent);
        if (uri == null || uri2 == null) {
            e = new NullPointerException(getString(C6842g.f28412a));
        } else {
            try {
                this.f28294I.m2596l(uri, uri2);
                return;
            } catch (Exception e2) {
                e = e2;
            }
        }
        m2762R0(e);
        finish();
    }

    /* renamed from: Q0 */
    private void m2763Q0() {
        if (this.f28291D) {
            m2758V0(this.f28296K.getVisibility() == 0 ? C6839d.f28393m : C6839d.f28395o);
        } else {
            m2766N0(0);
        }
    }

    /* renamed from: T0 */
    public void m2760T0(float f) {
        TextView textView = this.f28304S;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%d%%", Integer.valueOf((int) (f * 100.0f))));
        }
    }

    @TargetApi(21)
    /* renamed from: U0 */
    private void m2759U0(int i) {
        Window window;
        if (Build.VERSION.SDK_INT < 21 || (window = getWindow()) == null) {
            return;
        }
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(i);
    }

    /* renamed from: V0 */
    public void m2758V0(int i) {
        if (!this.f28291D) {
            return;
        }
        ViewGroup viewGroup = this.f28296K;
        int i2 = C6839d.f28393m;
        viewGroup.setSelected(i == i2);
        ViewGroup viewGroup2 = this.f28297L;
        int i3 = C6839d.f28394n;
        viewGroup2.setSelected(i == i3);
        ViewGroup viewGroup3 = this.f28298M;
        int i4 = C6839d.f28395o;
        viewGroup3.setSelected(i == i4);
        int i5 = 8;
        this.f28299N.setVisibility(i == i2 ? 0 : 8);
        this.f28300O.setVisibility(i == i3 ? 0 : 8);
        ViewGroup viewGroup4 = this.f28301P;
        if (i == i4) {
            i5 = 0;
        }
        viewGroup4.setVisibility(i5);
        if (i == i4) {
            m2766N0(0);
        } else if (i == i3) {
            m2766N0(1);
        } else {
            m2766N0(2);
        }
    }

    /* renamed from: W0 */
    private void m2757W0() {
        m2759U0(this.f28313w);
        Toolbar toolbar = (Toolbar) findViewById(C6839d.f28398r);
        toolbar.setBackgroundColor(this.f28312v);
        toolbar.setTitleTextColor(this.f28315y);
        TextView textView = (TextView) toolbar.findViewById(C6839d.f28399s);
        textView.setTextColor(this.f28315y);
        textView.setText(this.f28311u);
        Drawable mutate = C0464b.m24645d(this, this.f28288A).mutate();
        mutate.setColorFilter(this.f28315y, PorterDuff.Mode.SRC_ATOP);
        toolbar.setNavigationIcon(mutate);
        m26441u0(toolbar);
        AbstractC0061a m26448n0 = m26448n0();
        if (m26448n0 != null) {
            m26448n0.mo26241t(false);
        }
    }

    /* renamed from: X0 */
    private void m2756X0(Intent intent) {
        int intExtra = intent.getIntExtra("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("com.yalantis.ucrop.AspectRatioOptions");
        if (parcelableArrayListExtra == null || parcelableArrayListExtra.isEmpty()) {
            intExtra = 2;
            parcelableArrayListExtra = new ArrayList();
            parcelableArrayListExtra.add(new C6850a(null, 1.0f, 1.0f));
            parcelableArrayListExtra.add(new C6850a(null, 3.0f, 4.0f));
            parcelableArrayListExtra.add(new C6850a(getString(C6842g.f28414c).toUpperCase(), 0.0f, 0.0f));
            parcelableArrayListExtra.add(new C6850a(null, 3.0f, 2.0f));
            parcelableArrayListExtra.add(new C6850a(null, 16.0f, 9.0f));
        }
        LinearLayout linearLayout = (LinearLayout) findViewById(C6839d.f28386f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        Iterator it = parcelableArrayListExtra.iterator();
        while (it.hasNext()) {
            FrameLayout frameLayout = (FrameLayout) getLayoutInflater().inflate(C6840e.f28407b, (ViewGroup) null);
            frameLayout.setLayoutParams(layoutParams);
            AspectRatioTextView aspectRatioTextView = (AspectRatioTextView) frameLayout.getChildAt(0);
            aspectRatioTextView.setActiveColor(this.f28314x);
            aspectRatioTextView.setAspectRatio((C6850a) it.next());
            linearLayout.addView(frameLayout);
            this.f28302Q.add(frameLayout);
        }
        this.f28302Q.get(intExtra).setSelected(true);
        for (ViewGroup viewGroup : this.f28302Q) {
            viewGroup.setOnClickListener(new View$OnClickListenerC6821b());
        }
    }

    /* renamed from: Y0 */
    private void m2755Y0() {
        this.f28303R = (TextView) findViewById(C6839d.f28396p);
        int i = C6839d.f28391k;
        ((HorizontalProgressWheelView) findViewById(i)).setScrollingListener(new C6822c());
        ((HorizontalProgressWheelView) findViewById(i)).setMiddleLineColor(this.f28314x);
        findViewById(C6839d.f28404x).setOnClickListener(new View$OnClickListenerC6823d());
        findViewById(C6839d.f28405y).setOnClickListener(new View$OnClickListenerC6824e());
    }

    /* renamed from: Z0 */
    private void m2754Z0() {
        this.f28304S = (TextView) findViewById(C6839d.f28397q);
        int i = C6839d.f28392l;
        ((HorizontalProgressWheelView) findViewById(i)).setScrollingListener(new C6825f());
        ((HorizontalProgressWheelView) findViewById(i)).setMiddleLineColor(this.f28314x);
    }

    /* renamed from: a1 */
    private void m2753a1() {
        ImageView imageView = (ImageView) findViewById(C6839d.f28385e);
        ImageView imageView2 = (ImageView) findViewById(C6839d.f28384d);
        ImageView imageView3 = (ImageView) findViewById(C6839d.f28383c);
        imageView.setImageDrawable(new C6871i(imageView.getDrawable(), this.f28314x));
        imageView2.setImageDrawable(new C6871i(imageView2.getDrawable(), this.f28314x));
        imageView3.setImageDrawable(new C6871i(imageView3.getDrawable(), this.f28314x));
    }

    /* renamed from: b1 */
    private void m2752b1(Intent intent) {
        this.f28313w = intent.getIntExtra("com.yalantis.ucrop.StatusBarColor", C0464b.m24647b(this, C6836a.f28365g));
        this.f28312v = intent.getIntExtra("com.yalantis.ucrop.ToolbarColor", C0464b.m24647b(this, C6836a.f28366h));
        this.f28314x = intent.getIntExtra("com.yalantis.ucrop.UcropColorWidgetActive", C0464b.m24647b(this, C6836a.f28369k));
        this.f28315y = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarWidgetColor", C0464b.m24647b(this, C6836a.f28367i));
        this.f28288A = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarCancelDrawable", C6838c.f28379a);
        this.f28289B = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarCropDrawable", C6838c.f28380b);
        String stringExtra = intent.getStringExtra("com.yalantis.ucrop.UcropToolbarTitleText");
        this.f28311u = stringExtra;
        if (stringExtra == null) {
            stringExtra = getResources().getString(C6842g.f28413b);
        }
        this.f28311u = stringExtra;
        this.f28290C = intent.getIntExtra("com.yalantis.ucrop.UcropLogoColor", C0464b.m24647b(this, C6836a.f28363e));
        this.f28291D = !intent.getBooleanExtra("com.yalantis.ucrop.HideBottomControls", false);
        this.f28316z = intent.getIntExtra("com.yalantis.ucrop.UcropRootViewBackgroundColor", C0464b.m24647b(this, C6836a.f28359a));
        m2757W0();
        m2770J0();
        if (this.f28291D) {
            View.inflate(this, C6840e.f28408c, (ViewGroup) findViewById(C6839d.f28402v));
            ViewGroup viewGroup = (ViewGroup) findViewById(C6839d.f28393m);
            this.f28296K = viewGroup;
            viewGroup.setOnClickListener(this.f28310Y);
            ViewGroup viewGroup2 = (ViewGroup) findViewById(C6839d.f28394n);
            this.f28297L = viewGroup2;
            viewGroup2.setOnClickListener(this.f28310Y);
            ViewGroup viewGroup3 = (ViewGroup) findViewById(C6839d.f28395o);
            this.f28298M = viewGroup3;
            viewGroup3.setOnClickListener(this.f28310Y);
            this.f28299N = (ViewGroup) findViewById(C6839d.f28386f);
            this.f28300O = (ViewGroup) findViewById(C6839d.f28387g);
            this.f28301P = (ViewGroup) findViewById(C6839d.f28388h);
            m2756X0(intent);
            m2755Y0();
            m2754Z0();
            m2753a1();
        }
    }

    /* renamed from: I0 */
    protected void m2771I0() {
        this.f28305T.setClickable(true);
        this.f28292G = true;
        mo24326l0();
        this.f28294I.m2630s(this.f28306U, this.f28307V, new C6827h());
    }

    /* renamed from: R0 */
    protected void m2762R0(Throwable th) {
        setResult(96, new Intent().putExtra("com.yalantis.ucrop.Error", th));
    }

    /* renamed from: S0 */
    protected void m2761S0(Uri uri, float f, int i, int i2, int i3, int i4) {
        setResult(-1, new Intent().putExtra("com.yalantis.ucrop.OutputUri", uri).putExtra("com.yalantis.ucrop.CropAspectRatio", f).putExtra("com.yalantis.ucrop.ImageWidth", i3).putExtra("com.yalantis.ucrop.ImageHeight", i4).putExtra("com.yalantis.ucrop.OffsetX", i).putExtra("com.yalantis.ucrop.OffsetY", i2));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C6840e.f28406a);
        Intent intent = getIntent();
        m2752b1(intent);
        m2764P0(intent);
        m2763Q0();
        m2772H0();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C6841f.f28411a, menu);
        MenuItem findItem = menu.findItem(C6839d.f28390j);
        Drawable icon = findItem.getIcon();
        if (icon != null) {
            try {
                icon.mutate();
                icon.setColorFilter(this.f28315y, PorterDuff.Mode.SRC_ATOP);
                findItem.setIcon(icon);
            } catch (IllegalStateException e) {
                Log.i("UCropActivity", String.format("%s - %s", e.getMessage(), getString(C6842g.f28415d)));
            }
            ((Animatable) findItem.getIcon()).start();
        }
        MenuItem findItem2 = menu.findItem(C6839d.f28389i);
        Drawable m24645d = C0464b.m24645d(this, this.f28289B);
        if (m24645d != null) {
            m24645d.mutate();
            m24645d.setColorFilter(this.f28315y, PorterDuff.Mode.SRC_ATOP);
            findItem2.setIcon(m24645d);
        }
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == C6839d.f28389i) {
            m2771I0();
        } else if (menuItem.getItemId() == 16908332) {
            onBackPressed();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        menu.findItem(C6839d.f28389i).setVisible(!this.f28292G);
        menu.findItem(C6839d.f28390j).setVisible(this.f28292G);
        return super.onPrepareOptionsMenu(menu);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        GestureCropImageView gestureCropImageView = this.f28294I;
        if (gestureCropImageView != null) {
            gestureCropImageView.m2631r();
        }
    }
}

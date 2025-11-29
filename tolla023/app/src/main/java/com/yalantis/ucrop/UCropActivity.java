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
import com.yalantis.ucrop.p392k.AbstractC7188a;
import com.yalantis.ucrop.p393l.C7192a;
import com.yalantis.ucrop.p395n.C7213i;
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

/* loaded from: classes2.dex */
public class UCropActivity extends AppCompatActivity {

    /* renamed from: t */
    public static final Bitmap.CompressFormat f29045t = Bitmap.CompressFormat.JPEG;

    /* renamed from: A */
    private int f29046A;

    /* renamed from: B */
    private int f29047B;

    /* renamed from: C */
    private int f29048C;

    /* renamed from: D */
    private boolean f29049D;

    /* renamed from: H */
    private UCropView f29051H;

    /* renamed from: I */
    private GestureCropImageView f29052I;

    /* renamed from: J */
    private OverlayView f29053J;

    /* renamed from: K */
    private ViewGroup f29054K;

    /* renamed from: L */
    private ViewGroup f29055L;

    /* renamed from: M */
    private ViewGroup f29056M;

    /* renamed from: N */
    private ViewGroup f29057N;

    /* renamed from: O */
    private ViewGroup f29058O;

    /* renamed from: P */
    private ViewGroup f29059P;

    /* renamed from: R */
    private TextView f29061R;

    /* renamed from: S */
    private TextView f29062S;

    /* renamed from: T */
    private View f29063T;

    /* renamed from: u */
    private String f29069u;

    /* renamed from: v */
    private int f29070v;

    /* renamed from: w */
    private int f29071w;

    /* renamed from: x */
    private int f29072x;

    /* renamed from: y */
    private int f29073y;

    /* renamed from: z */
    private int f29074z;

    /* renamed from: G */
    private boolean f29050G = true;

    /* renamed from: Q */
    private List<ViewGroup> f29060Q = new ArrayList();

    /* renamed from: U */
    private Bitmap.CompressFormat f29064U = f29045t;

    /* renamed from: V */
    private int f29065V = 90;

    /* renamed from: W */
    private int[] f29066W = {1, 2, 3};

    /* renamed from: X */
    private TransformImageView.AbstractC7221b f29067X = new C7162a();

    /* renamed from: Y */
    private final View.OnClickListener f29068Y = new View$OnClickListenerC7168g();

    /* renamed from: com.yalantis.ucrop.UCropActivity$a */
    /* loaded from: classes2.dex */
    class C7162a implements TransformImageView.AbstractC7221b {
        C7162a() {
            UCropActivity.this = r1;
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC7221b
        /* renamed from: a */
        public void mo2721a(float f) {
            UCropActivity.this.m2891Y0(f);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC7221b
        /* renamed from: b */
        public void mo2720b() {
            UCropActivity.this.f29051H.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            UCropActivity.this.f29063T.setClickable(false);
            UCropActivity.this.f29050G = false;
            UCropActivity.this.mo25361v0();
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC7221b
        /* renamed from: c */
        public void mo2719c(Exception exc) {
            UCropActivity.this.m2888b1(exc);
            UCropActivity.this.finish();
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC7221b
        /* renamed from: d */
        public void mo2718d(float f) {
            UCropActivity.this.m2886d1(f);
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropActivity$b */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC7163b implements View.OnClickListener {
        View$OnClickListenerC7163b() {
            UCropActivity.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropActivity.this.f29052I.setTargetAspectRatio(((AspectRatioTextView) ((ViewGroup) view).getChildAt(0)).m2711b(view.isSelected()));
            UCropActivity.this.f29052I.m2753x();
            if (!view.isSelected()) {
                for (ViewGroup viewGroup : UCropActivity.this.f29060Q) {
                    viewGroup.setSelected(viewGroup == view);
                }
            }
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropActivity$c */
    /* loaded from: classes2.dex */
    public class C7164c implements HorizontalProgressWheelView.AbstractC7224a {
        C7164c() {
            UCropActivity.this = r1;
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC7224a
        /* renamed from: a */
        public void mo2705a() {
            UCropActivity.this.f29052I.m2753x();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC7224a
        /* renamed from: b */
        public void mo2704b() {
            UCropActivity.this.f29052I.m2760r();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC7224a
        /* renamed from: c */
        public void mo2703c(float f, float f2) {
            UCropActivity.this.f29052I.m2755v(f / 42.0f);
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropActivity$d */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC7165d implements View.OnClickListener {
        View$OnClickListenerC7165d() {
            UCropActivity.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropActivity.this.m2894V0();
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropActivity$e */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC7166e implements View.OnClickListener {
        View$OnClickListenerC7166e() {
            UCropActivity.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropActivity.this.m2893W0(90);
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropActivity$f */
    /* loaded from: classes2.dex */
    public class C7167f implements HorizontalProgressWheelView.AbstractC7224a {
        C7167f() {
            UCropActivity.this = r1;
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC7224a
        /* renamed from: a */
        public void mo2705a() {
            UCropActivity.this.f29052I.m2753x();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC7224a
        /* renamed from: b */
        public void mo2704b() {
            UCropActivity.this.f29052I.m2760r();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC7224a
        /* renamed from: c */
        public void mo2703c(float f, float f2) {
            if (f > 0.0f) {
                UCropActivity.this.f29052I.m2768A(UCropActivity.this.f29052I.getCurrentScale() + (f * ((UCropActivity.this.f29052I.getMaxScale() - UCropActivity.this.f29052I.getMinScale()) / 15000.0f)));
            } else {
                UCropActivity.this.f29052I.m2766C(UCropActivity.this.f29052I.getCurrentScale() + (f * ((UCropActivity.this.f29052I.getMaxScale() - UCropActivity.this.f29052I.getMinScale()) / 15000.0f)));
            }
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropActivity$g */
    /* loaded from: classes2.dex */
    class View$OnClickListenerC7168g implements View.OnClickListener {
        View$OnClickListenerC7168g() {
            UCropActivity.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!view.isSelected()) {
                UCropActivity.this.m2884f1(view.getId());
            }
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropActivity$h */
    /* loaded from: classes2.dex */
    public class C7169h implements AbstractC7188a {
        C7169h() {
            UCropActivity.this = r1;
        }

        @Override // com.yalantis.ucrop.p392k.AbstractC7188a
        /* renamed from: a */
        public void mo2841a(Uri uri, int i, int i2, int i3, int i4) {
            UCropActivity uCropActivity = UCropActivity.this;
            uCropActivity.m2887c1(uri, uCropActivity.f29052I.getTargetAspectRatio(), i, i2, i3, i4);
            UCropActivity.this.finish();
        }

        @Override // com.yalantis.ucrop.p392k.AbstractC7188a
        /* renamed from: b */
        public void mo2840b(Throwable th) {
            UCropActivity.this.m2888b1(th);
            UCropActivity.this.finish();
        }
    }

    /* renamed from: R0 */
    private void m2898R0() {
        if (this.f29063T == null) {
            this.f29063T = new View(this);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(3, C7181d.f29156r);
            this.f29063T.setLayoutParams(layoutParams);
            this.f29063T.setClickable(true);
        }
        ((RelativeLayout) findViewById(C7181d.f29160v)).addView(this.f29063T);
    }

    /* renamed from: T0 */
    private void m2896T0() {
        UCropView uCropView = (UCropView) findViewById(C7181d.f29158t);
        this.f29051H = uCropView;
        this.f29052I = uCropView.getCropImageView();
        this.f29053J = this.f29051H.getOverlayView();
        this.f29052I.setTransformImageListener(this.f29067X);
        ((ImageView) findViewById(C7181d.f29140b)).setColorFilter(this.f29048C, PorterDuff.Mode.SRC_ATOP);
        findViewById(C7181d.f29159u).setBackgroundColor(this.f29074z);
    }

    /* renamed from: U0 */
    private void m2895U0(Intent intent) {
        GestureCropImageView gestureCropImageView;
        String stringExtra = intent.getStringExtra("com.yalantis.ucrop.CompressionFormatName");
        Bitmap.CompressFormat valueOf = !TextUtils.isEmpty(stringExtra) ? Bitmap.CompressFormat.valueOf(stringExtra) : null;
        if (valueOf == null) {
            valueOf = f29045t;
        }
        this.f29064U = valueOf;
        this.f29065V = intent.getIntExtra("com.yalantis.ucrop.CompressionQuality", 90);
        int[] intArrayExtra = intent.getIntArrayExtra("com.yalantis.ucrop.AllowedGestures");
        if (intArrayExtra != null && intArrayExtra.length == 3) {
            this.f29066W = intArrayExtra;
        }
        this.f29052I.setMaxBitmapSize(intent.getIntExtra("com.yalantis.ucrop.MaxBitmapSize", 0));
        this.f29052I.setMaxScaleMultiplier(intent.getFloatExtra("com.yalantis.ucrop.MaxScaleMultiplier", 10.0f));
        this.f29052I.m2758xef3e7748(intent.getIntExtra("com.yalantis.ucrop.ImageToCropBoundsAnimDuration", 500));
        this.f29053J.setFreestyleCropEnabled(intent.getBooleanExtra("com.yalantis.ucrop.FreeStyleCrop", false));
        this.f29053J.setDimmedColor(intent.getIntExtra("com.yalantis.ucrop.DimmedLayerColor", getResources().getColor(C7178a.f29120d)));
        this.f29053J.setCircleDimmedLayer(intent.getBooleanExtra("com.yalantis.ucrop.CircleDimmedLayer", false));
        this.f29053J.setShowCropFrame(intent.getBooleanExtra("com.yalantis.ucrop.ShowCropFrame", true));
        this.f29053J.setCropFrameColor(intent.getIntExtra("com.yalantis.ucrop.CropFrameColor", getResources().getColor(C7178a.f29118b)));
        this.f29053J.setCropFrameStrokeWidth(intent.getIntExtra("com.yalantis.ucrop.CropFrameStrokeWidth", getResources().getDimensionPixelSize(C7179b.f29128a)));
        this.f29053J.setShowCropGrid(intent.getBooleanExtra("com.yalantis.ucrop.ShowCropGrid", true));
        this.f29053J.setCropGridRowCount(intent.getIntExtra("com.yalantis.ucrop.CropGridRowCount", 2));
        this.f29053J.setCropGridColumnCount(intent.getIntExtra("com.yalantis.ucrop.CropGridColumnCount", 2));
        this.f29053J.setCropGridColor(intent.getIntExtra("com.yalantis.ucrop.CropGridColor", getResources().getColor(C7178a.f29119c)));
        this.f29053J.setCropGridStrokeWidth(intent.getIntExtra("com.yalantis.ucrop.CropGridStrokeWidth", getResources().getDimensionPixelSize(C7179b.f29129b)));
        float f = 0.0f;
        float floatExtra = intent.getFloatExtra("com.yalantis.ucrop.AspectRatioX", 0.0f);
        float floatExtra2 = intent.getFloatExtra("com.yalantis.ucrop.AspectRatioY", 0.0f);
        int intExtra = intent.getIntExtra("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("com.yalantis.ucrop.AspectRatioOptions");
        if (floatExtra <= 0.0f || floatExtra2 <= 0.0f) {
            if (parcelableArrayListExtra == null || intExtra >= parcelableArrayListExtra.size()) {
                gestureCropImageView = this.f29052I;
            } else {
                gestureCropImageView = this.f29052I;
                f = ((C7192a) parcelableArrayListExtra.get(intExtra)).m2839C() / ((C7192a) parcelableArrayListExtra.get(intExtra)).m2838D();
            }
            gestureCropImageView.setTargetAspectRatio(f);
        } else {
            ViewGroup viewGroup = this.f29054K;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            this.f29052I.setTargetAspectRatio(floatExtra / floatExtra2);
        }
        int intExtra2 = intent.getIntExtra("com.yalantis.ucrop.MaxSizeX", 0);
        int intExtra3 = intent.getIntExtra("com.yalantis.ucrop.MaxSizeY", 0);
        if (intExtra2 <= 0 || intExtra3 <= 0) {
            return;
        }
        this.f29052I.setMaxResultImageSizeX(intExtra2);
        this.f29052I.setMaxResultImageSizeY(intExtra3);
    }

    /* renamed from: V0 */
    public void m2894V0() {
        GestureCropImageView gestureCropImageView = this.f29052I;
        gestureCropImageView.m2755v(-gestureCropImageView.getCurrentAngle());
        this.f29052I.m2753x();
    }

    /* renamed from: W0 */
    public void m2893W0(int i) {
        this.f29052I.m2755v(i);
        this.f29052I.m2753x();
    }

    /* renamed from: X0 */
    private void m2892X0(int i) {
        GestureCropImageView gestureCropImageView = this.f29052I;
        int[] iArr = this.f29066W;
        boolean z = false;
        gestureCropImageView.setScaleEnabled(iArr[i] == 3 || iArr[i] == 1);
        GestureCropImageView gestureCropImageView2 = this.f29052I;
        int[] iArr2 = this.f29066W;
        if (iArr2[i] == 3 || iArr2[i] == 2) {
            z = true;
        }
        gestureCropImageView2.setRotateEnabled(z);
    }

    /* renamed from: Y0 */
    public void m2891Y0(float f) {
        TextView textView = this.f29061R;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%.1f°", Float.valueOf(f)));
        }
    }

    /* renamed from: Z0 */
    private void m2890Z0(Intent intent) {
        Throwable e;
        Uri uri = (Uri) intent.getParcelableExtra("com.yalantis.ucrop.InputUri");
        Uri uri2 = (Uri) intent.getParcelableExtra("com.yalantis.ucrop.OutputUri");
        m2895U0(intent);
        if (uri == null || uri2 == null) {
            e = new NullPointerException(getString(C7184g.f29170a));
        } else {
            try {
                this.f29052I.m2725l(uri, uri2);
                return;
            } catch (Exception e2) {
                e = e2;
            }
        }
        m2888b1(e);
        finish();
    }

    /* renamed from: a1 */
    private void m2889a1() {
        if (this.f29049D) {
            m2884f1(this.f29054K.getVisibility() == 0 ? C7181d.f29151m : C7181d.f29153o);
        } else {
            m2892X0(0);
        }
    }

    /* renamed from: d1 */
    public void m2886d1(float f) {
        TextView textView = this.f29062S;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%d%%", Integer.valueOf((int) (f * 100.0f))));
        }
    }

    @TargetApi(21)
    /* renamed from: e1 */
    private void m2885e1(int i) {
        Window window;
        if (Build.VERSION.SDK_INT < 21 || (window = getWindow()) == null) {
            return;
        }
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(i);
    }

    /* renamed from: f1 */
    public void m2884f1(int i) {
        if (!this.f29049D) {
            return;
        }
        ViewGroup viewGroup = this.f29054K;
        int i2 = C7181d.f29151m;
        viewGroup.setSelected(i == i2);
        ViewGroup viewGroup2 = this.f29055L;
        int i3 = C7181d.f29152n;
        viewGroup2.setSelected(i == i3);
        ViewGroup viewGroup3 = this.f29056M;
        int i4 = C7181d.f29153o;
        viewGroup3.setSelected(i == i4);
        int i5 = 8;
        this.f29057N.setVisibility(i == i2 ? 0 : 8);
        this.f29058O.setVisibility(i == i3 ? 0 : 8);
        ViewGroup viewGroup4 = this.f29059P;
        if (i == i4) {
            i5 = 0;
        }
        viewGroup4.setVisibility(i5);
        if (i == i4) {
            m2892X0(0);
        } else if (i == i3) {
            m2892X0(1);
        } else {
            m2892X0(2);
        }
    }

    /* renamed from: g1 */
    private void m2883g1() {
        m2885e1(this.f29071w);
        Toolbar toolbar = (Toolbar) findViewById(C7181d.f29156r);
        toolbar.setBackgroundColor(this.f29070v);
        toolbar.setTitleTextColor(this.f29073y);
        TextView textView = (TextView) toolbar.findViewById(C7181d.f29157s);
        textView.setTextColor(this.f29073y);
        textView.setText(this.f29069u);
        Drawable mutate = C0464b.m25680d(this, this.f29046A).mutate();
        mutate.setColorFilter(this.f29073y, PorterDuff.Mode.SRC_ATOP);
        toolbar.setNavigationIcon(mutate);
        m27480E0(toolbar);
        AbstractC0061a m27476x0 = m27476x0();
        if (m27476x0 != null) {
            m27476x0.mo27276t(false);
        }
    }

    /* renamed from: h1 */
    private void m2882h1(Intent intent) {
        int intExtra = intent.getIntExtra("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("com.yalantis.ucrop.AspectRatioOptions");
        if (parcelableArrayListExtra == null || parcelableArrayListExtra.isEmpty()) {
            intExtra = 2;
            parcelableArrayListExtra = new ArrayList();
            parcelableArrayListExtra.add(new C7192a(null, 1.0f, 1.0f));
            parcelableArrayListExtra.add(new C7192a(null, 3.0f, 4.0f));
            parcelableArrayListExtra.add(new C7192a(getString(C7184g.f29172c).toUpperCase(), 0.0f, 0.0f));
            parcelableArrayListExtra.add(new C7192a(null, 3.0f, 2.0f));
            parcelableArrayListExtra.add(new C7192a(null, 16.0f, 9.0f));
        }
        LinearLayout linearLayout = (LinearLayout) findViewById(C7181d.f29144f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        Iterator it = parcelableArrayListExtra.iterator();
        while (it.hasNext()) {
            FrameLayout frameLayout = (FrameLayout) getLayoutInflater().inflate(C7182e.f29165b, (ViewGroup) null);
            frameLayout.setLayoutParams(layoutParams);
            AspectRatioTextView aspectRatioTextView = (AspectRatioTextView) frameLayout.getChildAt(0);
            aspectRatioTextView.setActiveColor(this.f29072x);
            aspectRatioTextView.setAspectRatio((C7192a) it.next());
            linearLayout.addView(frameLayout);
            this.f29060Q.add(frameLayout);
        }
        this.f29060Q.get(intExtra).setSelected(true);
        for (ViewGroup viewGroup : this.f29060Q) {
            viewGroup.setOnClickListener(new View$OnClickListenerC7163b());
        }
    }

    /* renamed from: i1 */
    private void m2881i1() {
        this.f29061R = (TextView) findViewById(C7181d.f29154p);
        int i = C7181d.f29149k;
        ((HorizontalProgressWheelView) findViewById(i)).setScrollingListener(new C7164c());
        ((HorizontalProgressWheelView) findViewById(i)).setMiddleLineColor(this.f29072x);
        findViewById(C7181d.f29162x).setOnClickListener(new View$OnClickListenerC7165d());
        findViewById(C7181d.f29163y).setOnClickListener(new View$OnClickListenerC7166e());
    }

    /* renamed from: j1 */
    private void m2880j1() {
        this.f29062S = (TextView) findViewById(C7181d.f29155q);
        int i = C7181d.f29150l;
        ((HorizontalProgressWheelView) findViewById(i)).setScrollingListener(new C7167f());
        ((HorizontalProgressWheelView) findViewById(i)).setMiddleLineColor(this.f29072x);
    }

    /* renamed from: k1 */
    private void m2879k1() {
        ImageView imageView = (ImageView) findViewById(C7181d.f29143e);
        ImageView imageView2 = (ImageView) findViewById(C7181d.f29142d);
        ImageView imageView3 = (ImageView) findViewById(C7181d.f29141c);
        imageView.setImageDrawable(new C7213i(imageView.getDrawable(), this.f29072x));
        imageView2.setImageDrawable(new C7213i(imageView2.getDrawable(), this.f29072x));
        imageView3.setImageDrawable(new C7213i(imageView3.getDrawable(), this.f29072x));
    }

    /* renamed from: l1 */
    private void m2878l1(Intent intent) {
        this.f29071w = intent.getIntExtra("com.yalantis.ucrop.StatusBarColor", C0464b.m25682b(this, C7178a.f29123g));
        this.f29070v = intent.getIntExtra("com.yalantis.ucrop.ToolbarColor", C0464b.m25682b(this, C7178a.f29124h));
        this.f29072x = intent.getIntExtra("com.yalantis.ucrop.UcropColorWidgetActive", C0464b.m25682b(this, C7178a.f29127k));
        this.f29073y = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarWidgetColor", C0464b.m25682b(this, C7178a.f29125i));
        this.f29046A = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarCancelDrawable", C7180c.f29137a);
        this.f29047B = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarCropDrawable", C7180c.f29138b);
        String stringExtra = intent.getStringExtra("com.yalantis.ucrop.UcropToolbarTitleText");
        this.f29069u = stringExtra;
        if (stringExtra == null) {
            stringExtra = getResources().getString(C7184g.f29171b);
        }
        this.f29069u = stringExtra;
        this.f29048C = intent.getIntExtra("com.yalantis.ucrop.UcropLogoColor", C0464b.m25682b(this, C7178a.f29121e));
        this.f29049D = !intent.getBooleanExtra("com.yalantis.ucrop.HideBottomControls", false);
        this.f29074z = intent.getIntExtra("com.yalantis.ucrop.UcropRootViewBackgroundColor", C0464b.m25682b(this, C7178a.f29117a));
        m2883g1();
        m2896T0();
        if (this.f29049D) {
            View.inflate(this, C7182e.f29166c, (ViewGroup) findViewById(C7181d.f29160v));
            ViewGroup viewGroup = (ViewGroup) findViewById(C7181d.f29151m);
            this.f29054K = viewGroup;
            viewGroup.setOnClickListener(this.f29068Y);
            ViewGroup viewGroup2 = (ViewGroup) findViewById(C7181d.f29152n);
            this.f29055L = viewGroup2;
            viewGroup2.setOnClickListener(this.f29068Y);
            ViewGroup viewGroup3 = (ViewGroup) findViewById(C7181d.f29153o);
            this.f29056M = viewGroup3;
            viewGroup3.setOnClickListener(this.f29068Y);
            this.f29057N = (ViewGroup) findViewById(C7181d.f29144f);
            this.f29058O = (ViewGroup) findViewById(C7181d.f29145g);
            this.f29059P = (ViewGroup) findViewById(C7181d.f29146h);
            m2882h1(intent);
            m2881i1();
            m2880j1();
            m2879k1();
        }
    }

    /* renamed from: S0 */
    protected void m2897S0() {
        this.f29063T.setClickable(true);
        this.f29050G = true;
        mo25361v0();
        this.f29052I.m2759s(this.f29064U, this.f29065V, new C7169h());
    }

    /* renamed from: b1 */
    protected void m2888b1(Throwable th) {
        setResult(96, new Intent().putExtra("com.yalantis.ucrop.Error", th));
    }

    /* renamed from: c1 */
    protected void m2887c1(Uri uri, float f, int i, int i2, int i3, int i4) {
        setResult(-1, new Intent().putExtra("com.yalantis.ucrop.OutputUri", uri).putExtra("com.yalantis.ucrop.CropAspectRatio", f).putExtra("com.yalantis.ucrop.ImageWidth", i3).putExtra("com.yalantis.ucrop.ImageHeight", i4).putExtra("com.yalantis.ucrop.OffsetX", i).putExtra("com.yalantis.ucrop.OffsetY", i2));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C7182e.f29164a);
        Intent intent = getIntent();
        m2878l1(intent);
        m2890Z0(intent);
        m2889a1();
        m2898R0();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C7183f.f29169a, menu);
        MenuItem findItem = menu.findItem(C7181d.f29148j);
        Drawable icon = findItem.getIcon();
        if (icon != null) {
            try {
                icon.mutate();
                icon.setColorFilter(this.f29073y, PorterDuff.Mode.SRC_ATOP);
                findItem.setIcon(icon);
            } catch (IllegalStateException e) {
                Log.i("UCropActivity", String.format("%s - %s", e.getMessage(), getString(C7184g.f29173d)));
            }
            ((Animatable) findItem.getIcon()).start();
        }
        MenuItem findItem2 = menu.findItem(C7181d.f29147i);
        Drawable m25680d = C0464b.m25680d(this, this.f29047B);
        if (m25680d != null) {
            m25680d.mutate();
            m25680d.setColorFilter(this.f29073y, PorterDuff.Mode.SRC_ATOP);
            findItem2.setIcon(m25680d);
        }
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == C7181d.f29147i) {
            m2897S0();
        } else if (menuItem.getItemId() == 16908332) {
            onBackPressed();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        menu.findItem(C7181d.f29147i).setVisible(!this.f29050G);
        menu.findItem(C7181d.f29148j).setVisible(this.f29050G);
        return super.onPrepareOptionsMenu(menu);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        GestureCropImageView gestureCropImageView = this.f29052I;
        if (gestureCropImageView != null) {
            gestureCropImageView.m2760r();
        }
    }
}

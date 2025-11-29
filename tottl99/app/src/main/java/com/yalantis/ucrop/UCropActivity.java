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
import androidx.appcompat.app.AbstractC0051a;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.C0453b;
import com.yalantis.ucrop.p388k.AbstractC6819a;
import com.yalantis.ucrop.p389l.C6823a;
import com.yalantis.ucrop.p391n.C6844i;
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
    public static final Bitmap.CompressFormat f25438t = Bitmap.CompressFormat.JPEG;

    /* renamed from: A */
    private int f25439A;

    /* renamed from: B */
    private int f25440B;

    /* renamed from: C */
    private int f25441C;

    /* renamed from: D */
    private boolean f25442D;

    /* renamed from: H */
    private UCropView f25444H;

    /* renamed from: I */
    private GestureCropImageView f25445I;

    /* renamed from: J */
    private OverlayView f25446J;

    /* renamed from: K */
    private ViewGroup f25447K;

    /* renamed from: L */
    private ViewGroup f25448L;

    /* renamed from: M */
    private ViewGroup f25449M;

    /* renamed from: N */
    private ViewGroup f25450N;

    /* renamed from: O */
    private ViewGroup f25451O;

    /* renamed from: P */
    private ViewGroup f25452P;

    /* renamed from: R */
    private TextView f25454R;

    /* renamed from: S */
    private TextView f25455S;

    /* renamed from: T */
    private View f25456T;

    /* renamed from: u */
    private String f25462u;

    /* renamed from: v */
    private int f25463v;

    /* renamed from: w */
    private int f25464w;

    /* renamed from: x */
    private int f25465x;

    /* renamed from: y */
    private int f25466y;

    /* renamed from: z */
    private int f25467z;

    /* renamed from: G */
    private boolean f25443G = true;

    /* renamed from: Q */
    private List<ViewGroup> f25453Q = new ArrayList();

    /* renamed from: U */
    private Bitmap.CompressFormat f25457U = f25438t;

    /* renamed from: V */
    private int f25458V = 90;

    /* renamed from: W */
    private int[] f25459W = {1, 2, 3};

    /* renamed from: X */
    private TransformImageView.AbstractC6852b f25460X = new C6793a();

    /* renamed from: Y */
    private final View.OnClickListener f25461Y = new View$OnClickListenerC6799g();

    /* renamed from: com.yalantis.ucrop.UCropActivity$a */
    /* loaded from: classes.dex */
    class C6793a implements TransformImageView.AbstractC6852b {
        C6793a() {
            UCropActivity.this = r1;
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC6852b
        /* renamed from: a */
        public void mo24327a(float f) {
            UCropActivity.this.m29551O0(f);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC6852b
        /* renamed from: b */
        public void mo24328b() {
            UCropActivity.this.f25444H.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            UCropActivity.this.f25456T.setClickable(false);
            UCropActivity.this.f25443G = false;
            UCropActivity.this.mo193l0();
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC6852b
        /* renamed from: c */
        public void mo24329c(Exception exc) {
            UCropActivity.this.mo24322R0(exc);
            UCropActivity.this.finish();
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC6852b
        /* renamed from: d */
        public void mo24330d(float f) {
            UCropActivity.this.m29554T0(f);
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropActivity$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC6794b implements View.OnClickListener {
        View$OnClickListenerC6794b() {
            UCropActivity.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropActivity.this.f25445I.setTargetAspectRatio(((AspectRatioTextView) ((ViewGroup) view).getChildAt(0)).mo24498b(view.isSelected()));
            UCropActivity.this.f25445I.mo24437x();
            if (!view.isSelected()) {
                for (ViewGroup viewGroup : UCropActivity.this.f25453Q) {
                    viewGroup.setSelected(viewGroup == view);
                }
            }
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropActivity$c */
    /* loaded from: classes.dex */
    public class C6795c implements HorizontalProgressWheelView.AbstractC6855a {
        C6795c() {
            UCropActivity.this = r1;
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6855a
        /* renamed from: a */
        public void mo24332a() {
            UCropActivity.this.f25445I.mo24437x();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6855a
        /* renamed from: b */
        public void mo24333b() {
            UCropActivity.this.f25445I.mo24423r();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6855a
        /* renamed from: c */
        public void mo24334c(float f, float f2) {
            UCropActivity.this.f25445I.mo24435v(f / 42.0f);
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropActivity$d */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC6796d implements View.OnClickListener {
        View$OnClickListenerC6796d() {
            UCropActivity.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropActivity.this.m29548L0();
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropActivity$e */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC6797e implements View.OnClickListener {
        View$OnClickListenerC6797e() {
            UCropActivity.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropActivity.this.m29549M0(90);
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropActivity$f */
    /* loaded from: classes.dex */
    public class C6798f implements HorizontalProgressWheelView.AbstractC6855a {
        C6798f() {
            UCropActivity.this = r1;
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6855a
        /* renamed from: a */
        public void mo24332a() {
            UCropActivity.this.f25445I.mo24437x();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6855a
        /* renamed from: b */
        public void mo24333b() {
            UCropActivity.this.f25445I.mo24423r();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6855a
        /* renamed from: c */
        public void mo24334c(float f, float f2) {
            if (f > 0.0f) {
                UCropActivity.this.f25445I.mo24413A(UCropActivity.this.f25445I.getCurrentScale() + (f * ((UCropActivity.this.f25445I.getMaxScale() - UCropActivity.this.f25445I.getMinScale()) / 15000.0f)));
            } else {
                UCropActivity.this.f25445I.mo24415C(UCropActivity.this.f25445I.getCurrentScale() + (f * ((UCropActivity.this.f25445I.getMaxScale() - UCropActivity.this.f25445I.getMinScale()) / 15000.0f)));
            }
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropActivity$g */
    /* loaded from: classes.dex */
    class View$OnClickListenerC6799g implements View.OnClickListener {
        View$OnClickListenerC6799g() {
            UCropActivity.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!view.isSelected()) {
                UCropActivity.this.m29556V0(view.getId());
            }
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropActivity$h */
    /* loaded from: classes.dex */
    public class C6800h implements AbstractC6819a {
        C6800h() {
            UCropActivity.this = r1;
        }

        @Override // com.yalantis.ucrop.p388k.AbstractC6819a
        /* renamed from: a */
        public void mo24338a(Uri uri, int i, int i2, int i3, int i4) {
            UCropActivity uCropActivity = UCropActivity.this;
            uCropActivity.mo24323S0(uri, uCropActivity.f25445I.getTargetAspectRatio(), i, i2, i3, i4);
            UCropActivity.this.finish();
        }

        @Override // com.yalantis.ucrop.p388k.AbstractC6819a
        /* renamed from: b */
        public void mo24339b(Throwable th) {
            UCropActivity.this.mo24322R0(th);
            UCropActivity.this.finish();
        }
    }

    /* renamed from: H0 */
    private void m29545H0() {
        if (this.f25456T == null) {
            this.f25456T = new View(this);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(3, C6812d.f25549r);
            this.f25456T.setLayoutParams(layoutParams);
            this.f25456T.setClickable(true);
        }
        ((RelativeLayout) findViewById(C6812d.f25553v)).addView(this.f25456T);
    }

    /* renamed from: J0 */
    private void m29546J0() {
        UCropView uCropView = (UCropView) findViewById(C6812d.f25551t);
        this.f25444H = uCropView;
        this.f25445I = uCropView.getCropImageView();
        this.f25446J = this.f25444H.getOverlayView();
        this.f25445I.setTransformImageListener(this.f25460X);
        ((ImageView) findViewById(C6812d.f25533b)).setColorFilter(this.f25441C, PorterDuff.Mode.SRC_ATOP);
        findViewById(C6812d.f25552u).setBackgroundColor(this.f25467z);
    }

    /* renamed from: K0 */
    private void m29547K0(Intent intent) {
        GestureCropImageView gestureCropImageView;
        String stringExtra = intent.getStringExtra("com.yalantis.ucrop.CompressionFormatName");
        Bitmap.CompressFormat valueOf = !TextUtils.isEmpty(stringExtra) ? Bitmap.CompressFormat.valueOf(stringExtra) : null;
        if (valueOf == null) {
            valueOf = f25438t;
        }
        this.f25457U = valueOf;
        this.f25458V = intent.getIntExtra("com.yalantis.ucrop.CompressionQuality", 90);
        int[] intArrayExtra = intent.getIntArrayExtra("com.yalantis.ucrop.AllowedGestures");
        if (intArrayExtra != null && intArrayExtra.length == 3) {
            this.f25459W = intArrayExtra;
        }
        this.f25445I.setMaxBitmapSize(intent.getIntExtra("com.yalantis.ucrop.MaxBitmapSize", 0));
        this.f25445I.setMaxScaleMultiplier(intent.getFloatExtra("com.yalantis.ucrop.MaxScaleMultiplier", 10.0f));
        this.f25445I.m32905xef3e7748(intent.getIntExtra("com.yalantis.ucrop.ImageToCropBoundsAnimDuration", 500));
        this.f25446J.setFreestyleCropEnabled(intent.getBooleanExtra("com.yalantis.ucrop.FreeStyleCrop", false));
        this.f25446J.setDimmedColor(intent.getIntExtra("com.yalantis.ucrop.DimmedLayerColor", getResources().getColor(C6809a.f25513d)));
        this.f25446J.setCircleDimmedLayer(intent.getBooleanExtra("com.yalantis.ucrop.CircleDimmedLayer", false));
        this.f25446J.setShowCropFrame(intent.getBooleanExtra("com.yalantis.ucrop.ShowCropFrame", true));
        this.f25446J.setCropFrameColor(intent.getIntExtra("com.yalantis.ucrop.CropFrameColor", getResources().getColor(C6809a.f25511b)));
        this.f25446J.setCropFrameStrokeWidth(intent.getIntExtra("com.yalantis.ucrop.CropFrameStrokeWidth", getResources().getDimensionPixelSize(C6810b.f25521a)));
        this.f25446J.setShowCropGrid(intent.getBooleanExtra("com.yalantis.ucrop.ShowCropGrid", true));
        this.f25446J.setCropGridRowCount(intent.getIntExtra("com.yalantis.ucrop.CropGridRowCount", 2));
        this.f25446J.setCropGridColumnCount(intent.getIntExtra("com.yalantis.ucrop.CropGridColumnCount", 2));
        this.f25446J.setCropGridColor(intent.getIntExtra("com.yalantis.ucrop.CropGridColor", getResources().getColor(C6809a.f25512c)));
        this.f25446J.setCropGridStrokeWidth(intent.getIntExtra("com.yalantis.ucrop.CropGridStrokeWidth", getResources().getDimensionPixelSize(C6810b.f25522b)));
        float f = 0.0f;
        float floatExtra = intent.getFloatExtra("com.yalantis.ucrop.AspectRatioX", 0.0f);
        float floatExtra2 = intent.getFloatExtra("com.yalantis.ucrop.AspectRatioY", 0.0f);
        int intExtra = intent.getIntExtra("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("com.yalantis.ucrop.AspectRatioOptions");
        if (floatExtra <= 0.0f || floatExtra2 <= 0.0f) {
            if (parcelableArrayListExtra == null || intExtra >= parcelableArrayListExtra.size()) {
                gestureCropImageView = this.f25445I;
            } else {
                gestureCropImageView = this.f25445I;
                f = ((C6823a) parcelableArrayListExtra.get(intExtra)).mo24357C() / ((C6823a) parcelableArrayListExtra.get(intExtra)).mo24358D();
            }
            gestureCropImageView.setTargetAspectRatio(f);
        } else {
            ViewGroup viewGroup = this.f25447K;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            this.f25445I.setTargetAspectRatio(floatExtra / floatExtra2);
        }
        int intExtra2 = intent.getIntExtra("com.yalantis.ucrop.MaxSizeX", 0);
        int intExtra3 = intent.getIntExtra("com.yalantis.ucrop.MaxSizeY", 0);
        if (intExtra2 <= 0 || intExtra3 <= 0) {
            return;
        }
        this.f25445I.setMaxResultImageSizeX(intExtra2);
        this.f25445I.setMaxResultImageSizeY(intExtra3);
    }

    /* renamed from: L0 */
    public void m29548L0() {
        GestureCropImageView gestureCropImageView = this.f25445I;
        gestureCropImageView.mo24435v(-gestureCropImageView.getCurrentAngle());
        this.f25445I.mo24437x();
    }

    /* renamed from: M0 */
    public void m29549M0(int i) {
        this.f25445I.mo24435v(i);
        this.f25445I.mo24437x();
    }

    /* renamed from: N0 */
    private void m29550N0(int i) {
        GestureCropImageView gestureCropImageView = this.f25445I;
        int[] iArr = this.f25459W;
        boolean z = false;
        gestureCropImageView.setScaleEnabled(iArr[i] == 3 || iArr[i] == 1);
        GestureCropImageView gestureCropImageView2 = this.f25445I;
        int[] iArr2 = this.f25459W;
        if (iArr2[i] == 3 || iArr2[i] == 2) {
            z = true;
        }
        gestureCropImageView2.setRotateEnabled(z);
    }

    /* renamed from: O0 */
    public void m29551O0(float f) {
        TextView textView = this.f25454R;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%.1f°", Float.valueOf(f)));
        }
    }

    /* renamed from: P0 */
    private void m29552P0(Intent intent) {
        Throwable e;
        Uri uri = (Uri) intent.getParcelableExtra("com.yalantis.ucrop.InputUri");
        Uri uri2 = (Uri) intent.getParcelableExtra("com.yalantis.ucrop.OutputUri");
        m29547K0(intent);
        if (uri == null || uri2 == null) {
            e = new NullPointerException(getString(C6815g.f25563a));
        } else {
            try {
                this.f25445I.mo24488l(uri, uri2);
                return;
            } catch (Exception e2) {
                e = e2;
            }
        }
        mo24322R0(e);
        finish();
    }

    /* renamed from: Q0 */
    private void m29553Q0() {
        if (this.f25442D) {
            m29556V0(this.f25447K.getVisibility() == 0 ? C6812d.f25544m : C6812d.f25546o);
        } else {
            m29550N0(0);
        }
    }

    /* renamed from: T0 */
    public void m29554T0(float f) {
        TextView textView = this.f25455S;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%d%%", Integer.valueOf((int) (f * 100.0f))));
        }
    }

    @TargetApi(21)
    /* renamed from: U0 */
    private void m29555U0(int i) {
        Window window;
        if (Build.VERSION.SDK_INT < 21 || (window = getWindow()) == null) {
            return;
        }
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(i);
    }

    /* renamed from: V0 */
    public void m29556V0(int i) {
        if (!this.f25442D) {
            return;
        }
        ViewGroup viewGroup = this.f25447K;
        int i2 = C6812d.f25544m;
        viewGroup.setSelected(i == i2);
        ViewGroup viewGroup2 = this.f25448L;
        int i3 = C6812d.f25545n;
        viewGroup2.setSelected(i == i3);
        ViewGroup viewGroup3 = this.f25449M;
        int i4 = C6812d.f25546o;
        viewGroup3.setSelected(i == i4);
        int i5 = 8;
        this.f25450N.setVisibility(i == i2 ? 0 : 8);
        this.f25451O.setVisibility(i == i3 ? 0 : 8);
        ViewGroup viewGroup4 = this.f25452P;
        if (i == i4) {
            i5 = 0;
        }
        viewGroup4.setVisibility(i5);
        if (i == i4) {
            m29550N0(0);
        } else if (i == i3) {
            m29550N0(1);
        } else {
            m29550N0(2);
        }
    }

    /* renamed from: W0 */
    private void m29557W0() {
        m29555U0(this.f25464w);
        Toolbar toolbar = (Toolbar) findViewById(C6812d.f25549r);
        toolbar.setBackgroundColor(this.f25463v);
        toolbar.setTitleTextColor(this.f25466y);
        TextView textView = (TextView) toolbar.findViewById(C6812d.f25550s);
        textView.setTextColor(this.f25466y);
        textView.setText(this.f25462u);
        Drawable mutate = C0453b.m2468d(this, this.f25439A).mutate();
        mutate.setColorFilter(this.f25466y, PorterDuff.Mode.SRC_ATOP);
        toolbar.setNavigationIcon(mutate);
        mo219u0(toolbar);
        AbstractC0051a mo195n0 = mo195n0();
        if (mo195n0 != null) {
            mo195n0.mo238t(false);
        }
    }

    /* renamed from: X0 */
    private void m29558X0(Intent intent) {
        int intExtra = intent.getIntExtra("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("com.yalantis.ucrop.AspectRatioOptions");
        if (parcelableArrayListExtra == null || parcelableArrayListExtra.isEmpty()) {
            intExtra = 2;
            parcelableArrayListExtra = new ArrayList();
            parcelableArrayListExtra.add(new C6823a(null, 1.0f, 1.0f));
            parcelableArrayListExtra.add(new C6823a(null, 3.0f, 4.0f));
            parcelableArrayListExtra.add(new C6823a(getString(C6815g.f25565c).toUpperCase(), 0.0f, 0.0f));
            parcelableArrayListExtra.add(new C6823a(null, 3.0f, 2.0f));
            parcelableArrayListExtra.add(new C6823a(null, 16.0f, 9.0f));
        }
        LinearLayout linearLayout = (LinearLayout) findViewById(C6812d.f25537f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        Iterator it = parcelableArrayListExtra.iterator();
        while (it.hasNext()) {
            FrameLayout frameLayout = (FrameLayout) getLayoutInflater().inflate(C6813e.f25558b, (ViewGroup) null);
            frameLayout.setLayoutParams(layoutParams);
            AspectRatioTextView aspectRatioTextView = (AspectRatioTextView) frameLayout.getChildAt(0);
            aspectRatioTextView.setActiveColor(this.f25465x);
            aspectRatioTextView.setAspectRatio((C6823a) it.next());
            linearLayout.addView(frameLayout);
            this.f25453Q.add(frameLayout);
        }
        this.f25453Q.get(intExtra).setSelected(true);
        for (ViewGroup viewGroup : this.f25453Q) {
            viewGroup.setOnClickListener(new View$OnClickListenerC6794b());
        }
    }

    /* renamed from: Y0 */
    private void m29559Y0() {
        this.f25454R = (TextView) findViewById(C6812d.f25547p);
        int i = C6812d.f25542k;
        ((HorizontalProgressWheelView) findViewById(i)).setScrollingListener(new C6795c());
        ((HorizontalProgressWheelView) findViewById(i)).setMiddleLineColor(this.f25465x);
        findViewById(C6812d.f25555x).setOnClickListener(new View$OnClickListenerC6796d());
        findViewById(C6812d.f25556y).setOnClickListener(new View$OnClickListenerC6797e());
    }

    /* renamed from: Z0 */
    private void m29560Z0() {
        this.f25455S = (TextView) findViewById(C6812d.f25548q);
        int i = C6812d.f25543l;
        ((HorizontalProgressWheelView) findViewById(i)).setScrollingListener(new C6798f());
        ((HorizontalProgressWheelView) findViewById(i)).setMiddleLineColor(this.f25465x);
    }

    /* renamed from: a1 */
    private void m29561a1() {
        ImageView imageView = (ImageView) findViewById(C6812d.f25536e);
        ImageView imageView2 = (ImageView) findViewById(C6812d.f25535d);
        ImageView imageView3 = (ImageView) findViewById(C6812d.f25534c);
        imageView.setImageDrawable(new C6844i(imageView.getDrawable(), this.f25465x));
        imageView2.setImageDrawable(new C6844i(imageView2.getDrawable(), this.f25465x));
        imageView3.setImageDrawable(new C6844i(imageView3.getDrawable(), this.f25465x));
    }

    /* renamed from: b1 */
    private void m29562b1(Intent intent) {
        this.f25464w = intent.getIntExtra("com.yalantis.ucrop.StatusBarColor", C0453b.m2466b(this, C6809a.f25516g));
        this.f25463v = intent.getIntExtra("com.yalantis.ucrop.ToolbarColor", C0453b.m2466b(this, C6809a.f25517h));
        this.f25465x = intent.getIntExtra("com.yalantis.ucrop.UcropColorWidgetActive", C0453b.m2466b(this, C6809a.f25520k));
        this.f25466y = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarWidgetColor", C0453b.m2466b(this, C6809a.f25518i));
        this.f25439A = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarCancelDrawable", C6811c.f25530a);
        this.f25440B = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarCropDrawable", C6811c.f25531b);
        String stringExtra = intent.getStringExtra("com.yalantis.ucrop.UcropToolbarTitleText");
        this.f25462u = stringExtra;
        if (stringExtra == null) {
            stringExtra = getResources().getString(C6815g.f25564b);
        }
        this.f25462u = stringExtra;
        this.f25441C = intent.getIntExtra("com.yalantis.ucrop.UcropLogoColor", C0453b.m2466b(this, C6809a.f25514e));
        this.f25442D = !intent.getBooleanExtra("com.yalantis.ucrop.HideBottomControls", false);
        this.f25467z = intent.getIntExtra("com.yalantis.ucrop.UcropRootViewBackgroundColor", C0453b.m2466b(this, C6809a.f25510a));
        m29557W0();
        m29546J0();
        if (this.f25442D) {
            View.inflate(this, C6813e.f25559c, (ViewGroup) findViewById(C6812d.f25553v));
            ViewGroup viewGroup = (ViewGroup) findViewById(C6812d.f25544m);
            this.f25447K = viewGroup;
            viewGroup.setOnClickListener(this.f25461Y);
            ViewGroup viewGroup2 = (ViewGroup) findViewById(C6812d.f25545n);
            this.f25448L = viewGroup2;
            viewGroup2.setOnClickListener(this.f25461Y);
            ViewGroup viewGroup3 = (ViewGroup) findViewById(C6812d.f25546o);
            this.f25449M = viewGroup3;
            viewGroup3.setOnClickListener(this.f25461Y);
            this.f25450N = (ViewGroup) findViewById(C6812d.f25537f);
            this.f25451O = (ViewGroup) findViewById(C6812d.f25538g);
            this.f25452P = (ViewGroup) findViewById(C6812d.f25539h);
            m29558X0(intent);
            m29559Y0();
            m29560Z0();
            m29561a1();
        }
    }

    /* renamed from: I0 */
    protected void mo24321I0() {
        this.f25456T.setClickable(true);
        this.f25443G = true;
        mo193l0();
        this.f25445I.mo24424s(this.f25457U, this.f25458V, new C6800h());
    }

    /* renamed from: R0 */
    protected void mo24322R0(Throwable th) {
        setResult(96, new Intent().putExtra("com.yalantis.ucrop.Error", th));
    }

    /* renamed from: S0 */
    protected void mo24323S0(Uri uri, float f, int i, int i2, int i3, int i4) {
        setResult(-1, new Intent().putExtra("com.yalantis.ucrop.OutputUri", uri).putExtra("com.yalantis.ucrop.CropAspectRatio", f).putExtra("com.yalantis.ucrop.ImageWidth", i3).putExtra("com.yalantis.ucrop.ImageHeight", i4).putExtra("com.yalantis.ucrop.OffsetX", i).putExtra("com.yalantis.ucrop.OffsetY", i2));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C6813e.f25557a);
        Intent intent = getIntent();
        m29562b1(intent);
        m29552P0(intent);
        m29553Q0();
        m29545H0();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C6814f.f25562a, menu);
        MenuItem findItem = menu.findItem(C6812d.f25541j);
        Drawable icon = findItem.getIcon();
        if (icon != null) {
            try {
                icon.mutate();
                icon.setColorFilter(this.f25466y, PorterDuff.Mode.SRC_ATOP);
                findItem.setIcon(icon);
            } catch (IllegalStateException e) {
                Log.i("UCropActivity", String.format("%s - %s", e.getMessage(), getString(C6815g.f25566d)));
            }
            ((Animatable) findItem.getIcon()).start();
        }
        MenuItem findItem2 = menu.findItem(C6812d.f25540i);
        Drawable m2468d = C0453b.m2468d(this, this.f25440B);
        if (m2468d != null) {
            m2468d.mutate();
            m2468d.setColorFilter(this.f25466y, PorterDuff.Mode.SRC_ATOP);
            findItem2.setIcon(m2468d);
        }
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == C6812d.f25540i) {
            mo24321I0();
        } else if (menuItem.getItemId() == 16908332) {
            onBackPressed();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        menu.findItem(C6812d.f25540i).setVisible(!this.f25443G);
        menu.findItem(C6812d.f25541j).setVisible(this.f25443G);
        return super.onPrepareOptionsMenu(menu);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        GestureCropImageView gestureCropImageView = this.f25445I;
        if (gestureCropImageView != null) {
            gestureCropImageView.mo24423r();
        }
    }
}

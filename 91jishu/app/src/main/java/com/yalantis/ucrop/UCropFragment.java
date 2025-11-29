package com.yalantis.ucrop;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.C0464b;
import androidx.fragment.app.Fragment;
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
public class UCropFragment extends Fragment {

    /* renamed from: a */
    public static final Bitmap.CompressFormat f28325a = Bitmap.CompressFormat.JPEG;

    /* renamed from: b */
    private AbstractC6845j f28326b;

    /* renamed from: c */
    private int f28327c;

    /* renamed from: d */
    private int f28328d;

    /* renamed from: e */
    private int f28329e;

    /* renamed from: f */
    private boolean f28330f;

    /* renamed from: g */
    private UCropView f28331g;

    /* renamed from: h */
    private GestureCropImageView f28332h;

    /* renamed from: i */
    private OverlayView f28333i;

    /* renamed from: j */
    private ViewGroup f28334j;

    /* renamed from: k */
    private ViewGroup f28335k;

    /* renamed from: l */
    private ViewGroup f28336l;

    /* renamed from: m */
    private ViewGroup f28337m;

    /* renamed from: n */
    private ViewGroup f28338n;

    /* renamed from: o */
    private ViewGroup f28339o;

    /* renamed from: q */
    private TextView f28341q;

    /* renamed from: r */
    private TextView f28342r;

    /* renamed from: s */
    private View f28343s;

    /* renamed from: p */
    private List<ViewGroup> f28340p = new ArrayList();

    /* renamed from: t */
    private Bitmap.CompressFormat f28344t = f28325a;

    /* renamed from: u */
    private int f28345u = 90;

    /* renamed from: v */
    private int[] f28346v = {1, 2, 3};

    /* renamed from: w */
    private TransformImageView.AbstractC6879b f28347w = new C6828a();

    /* renamed from: x */
    private final View.OnClickListener f28348x = new View$OnClickListenerC6834g();

    /* renamed from: com.yalantis.ucrop.UCropFragment$a */
    /* loaded from: classes.dex */
    class C6828a implements TransformImageView.AbstractC6879b {
        C6828a() {
            UCropFragment.this = r1;
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC6879b
        /* renamed from: a */
        public void mo2592a(float f) {
            UCropFragment.this.m2731Z(f);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC6879b
        /* renamed from: b */
        public void mo2591b() {
            UCropFragment.this.f28331g.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            UCropFragment.this.f28343s.setClickable(false);
            UCropFragment.this.f28326b.m2713b(false);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC6879b
        /* renamed from: c */
        public void mo2590c(Exception exc) {
            UCropFragment.this.f28326b.m2714a(UCropFragment.this.m2737T(exc));
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC6879b
        /* renamed from: d */
        public void mo2589d(float f) {
            UCropFragment.this.m2728c0(f);
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropFragment$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC6829b implements View.OnClickListener {
        View$OnClickListenerC6829b() {
            UCropFragment.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropFragment.this.f28332h.setTargetAspectRatio(((AspectRatioTextView) ((ViewGroup) view).getChildAt(0)).m2582b(view.isSelected()));
            UCropFragment.this.f28332h.m2624x();
            if (!view.isSelected()) {
                for (ViewGroup viewGroup : UCropFragment.this.f28340p) {
                    viewGroup.setSelected(viewGroup == view);
                }
            }
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropFragment$c */
    /* loaded from: classes.dex */
    public class C6830c implements HorizontalProgressWheelView.AbstractC6882a {
        C6830c() {
            UCropFragment.this = r1;
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6882a
        /* renamed from: a */
        public void mo2576a() {
            UCropFragment.this.f28332h.m2624x();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6882a
        /* renamed from: b */
        public void mo2575b() {
            UCropFragment.this.f28332h.m2631r();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6882a
        /* renamed from: c */
        public void mo2574c(float f, float f2) {
            UCropFragment.this.f28332h.m2626v(f / 42.0f);
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropFragment$d */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC6831d implements View.OnClickListener {
        View$OnClickListenerC6831d() {
            UCropFragment.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropFragment.this.m2734W();
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropFragment$e */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC6832e implements View.OnClickListener {
        View$OnClickListenerC6832e() {
            UCropFragment.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropFragment.this.m2733X(90);
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropFragment$f */
    /* loaded from: classes.dex */
    public class C6833f implements HorizontalProgressWheelView.AbstractC6882a {
        C6833f() {
            UCropFragment.this = r1;
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6882a
        /* renamed from: a */
        public void mo2576a() {
            UCropFragment.this.f28332h.m2624x();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6882a
        /* renamed from: b */
        public void mo2575b() {
            UCropFragment.this.f28332h.m2631r();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6882a
        /* renamed from: c */
        public void mo2574c(float f, float f2) {
            if (f > 0.0f) {
                UCropFragment.this.f28332h.m2639A(UCropFragment.this.f28332h.getCurrentScale() + (f * ((UCropFragment.this.f28332h.getMaxScale() - UCropFragment.this.f28332h.getMinScale()) / 15000.0f)));
            } else {
                UCropFragment.this.f28332h.m2637C(UCropFragment.this.f28332h.getCurrentScale() + (f * ((UCropFragment.this.f28332h.getMaxScale() - UCropFragment.this.f28332h.getMinScale()) / 15000.0f)));
            }
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropFragment$g */
    /* loaded from: classes.dex */
    class View$OnClickListenerC6834g implements View.OnClickListener {
        View$OnClickListenerC6834g() {
            UCropFragment.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!view.isSelected()) {
                UCropFragment.this.m2727d0(view.getId());
            }
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropFragment$h */
    /* loaded from: classes.dex */
    public class C6835h {

        /* renamed from: a */
        public int f28356a;

        /* renamed from: b */
        public Intent f28357b;

        public C6835h(int i, Intent intent) {
            UCropFragment.this = r1;
            this.f28356a = i;
            this.f28357b = intent;
        }
    }

    /* renamed from: S */
    private void m2738S(View view) {
        if (this.f28343s == null) {
            this.f28343s = new View(getContext());
            this.f28343s.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            this.f28343s.setClickable(true);
        }
        ((RelativeLayout) view.findViewById(C6839d.f28402v)).addView(this.f28343s);
    }

    /* renamed from: U */
    private void m2736U(View view) {
        UCropView uCropView = (UCropView) view.findViewById(C6839d.f28400t);
        this.f28331g = uCropView;
        this.f28332h = uCropView.getCropImageView();
        this.f28333i = this.f28331g.getOverlayView();
        this.f28332h.setTransformImageListener(this.f28347w);
        ((ImageView) view.findViewById(C6839d.f28382b)).setColorFilter(this.f28329e, PorterDuff.Mode.SRC_ATOP);
        view.findViewById(C6839d.f28401u).setBackgroundColor(this.f28328d);
    }

    /* renamed from: V */
    private void m2735V(Bundle bundle) {
        GestureCropImageView gestureCropImageView;
        String string = bundle.getString("com.yalantis.ucrop.CompressionFormatName");
        Bitmap.CompressFormat valueOf = !TextUtils.isEmpty(string) ? Bitmap.CompressFormat.valueOf(string) : null;
        if (valueOf == null) {
            valueOf = f28325a;
        }
        this.f28344t = valueOf;
        this.f28345u = bundle.getInt("com.yalantis.ucrop.CompressionQuality", 90);
        int[] intArray = bundle.getIntArray("com.yalantis.ucrop.AllowedGestures");
        if (intArray != null && intArray.length == 3) {
            this.f28346v = intArray;
        }
        this.f28332h.setMaxBitmapSize(bundle.getInt("com.yalantis.ucrop.MaxBitmapSize", 0));
        this.f28332h.setMaxScaleMultiplier(bundle.getFloat("com.yalantis.ucrop.MaxScaleMultiplier", 10.0f));
        this.f28332h.m2629xef3e7748(bundle.getInt("com.yalantis.ucrop.ImageToCropBoundsAnimDuration", 500));
        this.f28333i.setFreestyleCropEnabled(bundle.getBoolean("com.yalantis.ucrop.FreeStyleCrop", false));
        this.f28333i.setDimmedColor(bundle.getInt("com.yalantis.ucrop.DimmedLayerColor", getResources().getColor(C6836a.f28362d)));
        this.f28333i.setCircleDimmedLayer(bundle.getBoolean("com.yalantis.ucrop.CircleDimmedLayer", false));
        this.f28333i.setShowCropFrame(bundle.getBoolean("com.yalantis.ucrop.ShowCropFrame", true));
        this.f28333i.setCropFrameColor(bundle.getInt("com.yalantis.ucrop.CropFrameColor", getResources().getColor(C6836a.f28360b)));
        this.f28333i.setCropFrameStrokeWidth(bundle.getInt("com.yalantis.ucrop.CropFrameStrokeWidth", getResources().getDimensionPixelSize(C6837b.f28370a)));
        this.f28333i.setShowCropGrid(bundle.getBoolean("com.yalantis.ucrop.ShowCropGrid", true));
        this.f28333i.setCropGridRowCount(bundle.getInt("com.yalantis.ucrop.CropGridRowCount", 2));
        this.f28333i.setCropGridColumnCount(bundle.getInt("com.yalantis.ucrop.CropGridColumnCount", 2));
        this.f28333i.setCropGridColor(bundle.getInt("com.yalantis.ucrop.CropGridColor", getResources().getColor(C6836a.f28361c)));
        this.f28333i.setCropGridStrokeWidth(bundle.getInt("com.yalantis.ucrop.CropGridStrokeWidth", getResources().getDimensionPixelSize(C6837b.f28371b)));
        float f = 0.0f;
        float f2 = bundle.getFloat("com.yalantis.ucrop.AspectRatioX", 0.0f);
        float f3 = bundle.getFloat("com.yalantis.ucrop.AspectRatioY", 0.0f);
        int i = bundle.getInt("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("com.yalantis.ucrop.AspectRatioOptions");
        if (f2 <= 0.0f || f3 <= 0.0f) {
            if (parcelableArrayList == null || i >= parcelableArrayList.size()) {
                gestureCropImageView = this.f28332h;
            } else {
                gestureCropImageView = this.f28332h;
                f = ((C6850a) parcelableArrayList.get(i)).m2710C() / ((C6850a) parcelableArrayList.get(i)).m2709D();
            }
            gestureCropImageView.setTargetAspectRatio(f);
        } else {
            ViewGroup viewGroup = this.f28334j;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            this.f28332h.setTargetAspectRatio(f2 / f3);
        }
        int i2 = bundle.getInt("com.yalantis.ucrop.MaxSizeX", 0);
        int i3 = bundle.getInt("com.yalantis.ucrop.MaxSizeY", 0);
        if (i2 <= 0 || i3 <= 0) {
            return;
        }
        this.f28332h.setMaxResultImageSizeX(i2);
        this.f28332h.setMaxResultImageSizeY(i3);
    }

    /* renamed from: W */
    public void m2734W() {
        GestureCropImageView gestureCropImageView = this.f28332h;
        gestureCropImageView.m2626v(-gestureCropImageView.getCurrentAngle());
        this.f28332h.m2624x();
    }

    /* renamed from: X */
    public void m2733X(int i) {
        this.f28332h.m2626v(i);
        this.f28332h.m2624x();
    }

    /* renamed from: Y */
    private void m2732Y(int i) {
        GestureCropImageView gestureCropImageView = this.f28332h;
        int[] iArr = this.f28346v;
        boolean z = false;
        gestureCropImageView.setScaleEnabled(iArr[i] == 3 || iArr[i] == 1);
        GestureCropImageView gestureCropImageView2 = this.f28332h;
        int[] iArr2 = this.f28346v;
        if (iArr2[i] == 3 || iArr2[i] == 2) {
            z = true;
        }
        gestureCropImageView2.setRotateEnabled(z);
    }

    /* renamed from: Z */
    public void m2731Z(float f) {
        TextView textView = this.f28341q;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%.1f°", Float.valueOf(f)));
        }
    }

    /* renamed from: a0 */
    private void m2730a0(Bundle bundle) {
        Uri uri = (Uri) bundle.getParcelable("com.yalantis.ucrop.InputUri");
        Uri uri2 = (Uri) bundle.getParcelable("com.yalantis.ucrop.OutputUri");
        m2735V(bundle);
        if (uri == null || uri2 == null) {
            this.f28326b.m2714a(m2737T(new NullPointerException(getString(C6842g.f28412a))));
            return;
        }
        try {
            this.f28332h.m2596l(uri, uri2);
        } catch (Exception e) {
            this.f28326b.m2714a(m2737T(e));
        }
    }

    /* renamed from: b0 */
    private void m2729b0() {
        if (this.f28330f) {
            m2727d0(this.f28334j.getVisibility() == 0 ? C6839d.f28393m : C6839d.f28395o);
        } else {
            m2732Y(0);
        }
    }

    /* renamed from: c0 */
    public void m2728c0(float f) {
        TextView textView = this.f28342r;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%d%%", Integer.valueOf((int) (f * 100.0f))));
        }
    }

    /* renamed from: d0 */
    public void m2727d0(int i) {
        if (!this.f28330f) {
            return;
        }
        ViewGroup viewGroup = this.f28334j;
        int i2 = C6839d.f28393m;
        viewGroup.setSelected(i == i2);
        ViewGroup viewGroup2 = this.f28335k;
        int i3 = C6839d.f28394n;
        viewGroup2.setSelected(i == i3);
        ViewGroup viewGroup3 = this.f28336l;
        int i4 = C6839d.f28395o;
        viewGroup3.setSelected(i == i4);
        int i5 = 8;
        this.f28337m.setVisibility(i == i2 ? 0 : 8);
        this.f28338n.setVisibility(i == i3 ? 0 : 8);
        ViewGroup viewGroup4 = this.f28339o;
        if (i == i4) {
            i5 = 0;
        }
        viewGroup4.setVisibility(i5);
        if (i == i4) {
            m2732Y(0);
        } else if (i == i3) {
            m2732Y(1);
        } else {
            m2732Y(2);
        }
    }

    /* renamed from: e0 */
    private void m2726e0(Bundle bundle, View view) {
        int i = bundle.getInt("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("com.yalantis.ucrop.AspectRatioOptions");
        if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
            i = 2;
            parcelableArrayList = new ArrayList();
            parcelableArrayList.add(new C6850a(null, 1.0f, 1.0f));
            parcelableArrayList.add(new C6850a(null, 3.0f, 4.0f));
            parcelableArrayList.add(new C6850a(getString(C6842g.f28414c).toUpperCase(), 0.0f, 0.0f));
            parcelableArrayList.add(new C6850a(null, 3.0f, 2.0f));
            parcelableArrayList.add(new C6850a(null, 16.0f, 9.0f));
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(C6839d.f28386f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        Iterator it = parcelableArrayList.iterator();
        while (it.hasNext()) {
            FrameLayout frameLayout = (FrameLayout) getLayoutInflater().inflate(C6840e.f28407b, (ViewGroup) null);
            frameLayout.setLayoutParams(layoutParams);
            AspectRatioTextView aspectRatioTextView = (AspectRatioTextView) frameLayout.getChildAt(0);
            aspectRatioTextView.setActiveColor(this.f28327c);
            aspectRatioTextView.setAspectRatio((C6850a) it.next());
            linearLayout.addView(frameLayout);
            this.f28340p.add(frameLayout);
        }
        this.f28340p.get(i).setSelected(true);
        for (ViewGroup viewGroup : this.f28340p) {
            viewGroup.setOnClickListener(new View$OnClickListenerC6829b());
        }
    }

    /* renamed from: f0 */
    private void m2725f0(View view) {
        this.f28341q = (TextView) view.findViewById(C6839d.f28396p);
        int i = C6839d.f28391k;
        ((HorizontalProgressWheelView) view.findViewById(i)).setScrollingListener(new C6830c());
        ((HorizontalProgressWheelView) view.findViewById(i)).setMiddleLineColor(this.f28327c);
        view.findViewById(C6839d.f28404x).setOnClickListener(new View$OnClickListenerC6831d());
        view.findViewById(C6839d.f28405y).setOnClickListener(new View$OnClickListenerC6832e());
    }

    /* renamed from: g0 */
    private void m2724g0(View view) {
        this.f28342r = (TextView) view.findViewById(C6839d.f28397q);
        int i = C6839d.f28392l;
        ((HorizontalProgressWheelView) view.findViewById(i)).setScrollingListener(new C6833f());
        ((HorizontalProgressWheelView) view.findViewById(i)).setMiddleLineColor(this.f28327c);
    }

    /* renamed from: h0 */
    private void m2723h0(View view) {
        ImageView imageView = (ImageView) view.findViewById(C6839d.f28385e);
        ImageView imageView2 = (ImageView) view.findViewById(C6839d.f28384d);
        ImageView imageView3 = (ImageView) view.findViewById(C6839d.f28383c);
        imageView.setImageDrawable(new C6871i(imageView.getDrawable(), this.f28327c));
        imageView2.setImageDrawable(new C6871i(imageView2.getDrawable(), this.f28327c));
        imageView3.setImageDrawable(new C6871i(imageView3.getDrawable(), this.f28327c));
    }

    /* renamed from: T */
    protected C6835h m2737T(Throwable th) {
        return new C6835h(96, new Intent().putExtra("com.yalantis.ucrop.Error", th));
    }

    /* renamed from: i0 */
    public void m2722i0(View view, Bundle bundle) {
        this.f28327c = bundle.getInt("com.yalantis.ucrop.UcropColorWidgetActive", C0464b.m24647b(getContext(), C6836a.f28369k));
        this.f28329e = bundle.getInt("com.yalantis.ucrop.UcropLogoColor", C0464b.m24647b(getContext(), C6836a.f28363e));
        this.f28330f = !bundle.getBoolean("com.yalantis.ucrop.HideBottomControls", false);
        this.f28328d = bundle.getInt("com.yalantis.ucrop.UcropRootViewBackgroundColor", C0464b.m24647b(getContext(), C6836a.f28359a));
        m2736U(view);
        this.f28326b.m2713b(true);
        if (this.f28330f) {
            View.inflate(getContext(), C6840e.f28408c, (ViewGroup) view.findViewById(C6839d.f28402v));
            ViewGroup viewGroup = (ViewGroup) view.findViewById(C6839d.f28393m);
            this.f28334j = viewGroup;
            viewGroup.setOnClickListener(this.f28348x);
            ViewGroup viewGroup2 = (ViewGroup) view.findViewById(C6839d.f28394n);
            this.f28335k = viewGroup2;
            viewGroup2.setOnClickListener(this.f28348x);
            ViewGroup viewGroup3 = (ViewGroup) view.findViewById(C6839d.f28395o);
            this.f28336l = viewGroup3;
            viewGroup3.setOnClickListener(this.f28348x);
            this.f28337m = (ViewGroup) view.findViewById(C6839d.f28386f);
            this.f28338n = (ViewGroup) view.findViewById(C6839d.f28387g);
            this.f28339o = (ViewGroup) view.findViewById(C6839d.f28388h);
            m2726e0(bundle, view);
            m2725f0(view);
            m2724g0(view);
            m2723h0(view);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            this.f28326b = (AbstractC6845j) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context.toString() + " must implement UCropFragmentCallback");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(C6840e.f28409d, viewGroup, false);
        Bundle arguments = getArguments();
        m2722i0(inflate, arguments);
        m2730a0(arguments);
        m2729b0();
        m2738S(inflate);
        return inflate;
    }
}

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
public class UCropFragment extends Fragment {

    /* renamed from: a */
    public static final Bitmap.CompressFormat f29083a = Bitmap.CompressFormat.JPEG;

    /* renamed from: b */
    private AbstractC7187j f29084b;

    /* renamed from: c */
    private int f29085c;

    /* renamed from: d */
    private int f29086d;

    /* renamed from: e */
    private int f29087e;

    /* renamed from: f */
    private boolean f29088f;

    /* renamed from: g */
    private UCropView f29089g;

    /* renamed from: h */
    private GestureCropImageView f29090h;

    /* renamed from: i */
    private OverlayView f29091i;

    /* renamed from: j */
    private ViewGroup f29092j;

    /* renamed from: k */
    private ViewGroup f29093k;

    /* renamed from: l */
    private ViewGroup f29094l;

    /* renamed from: m */
    private ViewGroup f29095m;

    /* renamed from: n */
    private ViewGroup f29096n;

    /* renamed from: o */
    private ViewGroup f29097o;

    /* renamed from: q */
    private TextView f29099q;

    /* renamed from: r */
    private TextView f29100r;

    /* renamed from: s */
    private View f29101s;

    /* renamed from: p */
    private List<ViewGroup> f29098p = new ArrayList();

    /* renamed from: t */
    private Bitmap.CompressFormat f29102t = f29083a;

    /* renamed from: u */
    private int f29103u = 90;

    /* renamed from: v */
    private int[] f29104v = {1, 2, 3};

    /* renamed from: w */
    private TransformImageView.AbstractC7221b f29105w = new C7170a();

    /* renamed from: x */
    private final View.OnClickListener f29106x = new View$OnClickListenerC7176g();

    /* renamed from: com.yalantis.ucrop.UCropFragment$a */
    /* loaded from: classes2.dex */
    class C7170a implements TransformImageView.AbstractC7221b {
        C7170a() {
            UCropFragment.this = r1;
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC7221b
        /* renamed from: a */
        public void mo2721a(float f) {
            UCropFragment.this.m2860e0(f);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC7221b
        /* renamed from: b */
        public void mo2720b() {
            UCropFragment.this.f29089g.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            UCropFragment.this.f29101s.setClickable(false);
            UCropFragment.this.f29084b.m2842b(false);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC7221b
        /* renamed from: c */
        public void mo2719c(Exception exc) {
            UCropFragment.this.f29084b.m2843a(UCropFragment.this.m2866Y(exc));
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC7221b
        /* renamed from: d */
        public void mo2718d(float f) {
            UCropFragment.this.m2857h0(f);
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropFragment$b */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC7171b implements View.OnClickListener {
        View$OnClickListenerC7171b() {
            UCropFragment.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropFragment.this.f29090h.setTargetAspectRatio(((AspectRatioTextView) ((ViewGroup) view).getChildAt(0)).m2711b(view.isSelected()));
            UCropFragment.this.f29090h.m2753x();
            if (!view.isSelected()) {
                for (ViewGroup viewGroup : UCropFragment.this.f29098p) {
                    viewGroup.setSelected(viewGroup == view);
                }
            }
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropFragment$c */
    /* loaded from: classes2.dex */
    public class C7172c implements HorizontalProgressWheelView.AbstractC7224a {
        C7172c() {
            UCropFragment.this = r1;
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC7224a
        /* renamed from: a */
        public void mo2705a() {
            UCropFragment.this.f29090h.m2753x();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC7224a
        /* renamed from: b */
        public void mo2704b() {
            UCropFragment.this.f29090h.m2760r();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC7224a
        /* renamed from: c */
        public void mo2703c(float f, float f2) {
            UCropFragment.this.f29090h.m2755v(f / 42.0f);
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropFragment$d */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC7173d implements View.OnClickListener {
        View$OnClickListenerC7173d() {
            UCropFragment.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropFragment.this.m2863b0();
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropFragment$e */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC7174e implements View.OnClickListener {
        View$OnClickListenerC7174e() {
            UCropFragment.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropFragment.this.m2862c0(90);
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropFragment$f */
    /* loaded from: classes2.dex */
    public class C7175f implements HorizontalProgressWheelView.AbstractC7224a {
        C7175f() {
            UCropFragment.this = r1;
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC7224a
        /* renamed from: a */
        public void mo2705a() {
            UCropFragment.this.f29090h.m2753x();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC7224a
        /* renamed from: b */
        public void mo2704b() {
            UCropFragment.this.f29090h.m2760r();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC7224a
        /* renamed from: c */
        public void mo2703c(float f, float f2) {
            if (f > 0.0f) {
                UCropFragment.this.f29090h.m2768A(UCropFragment.this.f29090h.getCurrentScale() + (f * ((UCropFragment.this.f29090h.getMaxScale() - UCropFragment.this.f29090h.getMinScale()) / 15000.0f)));
            } else {
                UCropFragment.this.f29090h.m2766C(UCropFragment.this.f29090h.getCurrentScale() + (f * ((UCropFragment.this.f29090h.getMaxScale() - UCropFragment.this.f29090h.getMinScale()) / 15000.0f)));
            }
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropFragment$g */
    /* loaded from: classes2.dex */
    class View$OnClickListenerC7176g implements View.OnClickListener {
        View$OnClickListenerC7176g() {
            UCropFragment.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!view.isSelected()) {
                UCropFragment.this.m2856i0(view.getId());
            }
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropFragment$h */
    /* loaded from: classes2.dex */
    public class C7177h {

        /* renamed from: a */
        public int f29114a;

        /* renamed from: b */
        public Intent f29115b;

        public C7177h(int i, Intent intent) {
            UCropFragment.this = r1;
            this.f29114a = i;
            this.f29115b = intent;
        }
    }

    /* renamed from: X */
    private void m2867X(View view) {
        if (this.f29101s == null) {
            this.f29101s = new View(getContext());
            this.f29101s.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            this.f29101s.setClickable(true);
        }
        ((RelativeLayout) view.findViewById(C7181d.f29160v)).addView(this.f29101s);
    }

    /* renamed from: Z */
    private void m2865Z(View view) {
        UCropView uCropView = (UCropView) view.findViewById(C7181d.f29158t);
        this.f29089g = uCropView;
        this.f29090h = uCropView.getCropImageView();
        this.f29091i = this.f29089g.getOverlayView();
        this.f29090h.setTransformImageListener(this.f29105w);
        ((ImageView) view.findViewById(C7181d.f29140b)).setColorFilter(this.f29087e, PorterDuff.Mode.SRC_ATOP);
        view.findViewById(C7181d.f29159u).setBackgroundColor(this.f29086d);
    }

    /* renamed from: a0 */
    private void m2864a0(Bundle bundle) {
        GestureCropImageView gestureCropImageView;
        String string = bundle.getString("com.yalantis.ucrop.CompressionFormatName");
        Bitmap.CompressFormat valueOf = !TextUtils.isEmpty(string) ? Bitmap.CompressFormat.valueOf(string) : null;
        if (valueOf == null) {
            valueOf = f29083a;
        }
        this.f29102t = valueOf;
        this.f29103u = bundle.getInt("com.yalantis.ucrop.CompressionQuality", 90);
        int[] intArray = bundle.getIntArray("com.yalantis.ucrop.AllowedGestures");
        if (intArray != null && intArray.length == 3) {
            this.f29104v = intArray;
        }
        this.f29090h.setMaxBitmapSize(bundle.getInt("com.yalantis.ucrop.MaxBitmapSize", 0));
        this.f29090h.setMaxScaleMultiplier(bundle.getFloat("com.yalantis.ucrop.MaxScaleMultiplier", 10.0f));
        this.f29090h.m2758xef3e7748(bundle.getInt("com.yalantis.ucrop.ImageToCropBoundsAnimDuration", 500));
        this.f29091i.setFreestyleCropEnabled(bundle.getBoolean("com.yalantis.ucrop.FreeStyleCrop", false));
        this.f29091i.setDimmedColor(bundle.getInt("com.yalantis.ucrop.DimmedLayerColor", getResources().getColor(C7178a.f29120d)));
        this.f29091i.setCircleDimmedLayer(bundle.getBoolean("com.yalantis.ucrop.CircleDimmedLayer", false));
        this.f29091i.setShowCropFrame(bundle.getBoolean("com.yalantis.ucrop.ShowCropFrame", true));
        this.f29091i.setCropFrameColor(bundle.getInt("com.yalantis.ucrop.CropFrameColor", getResources().getColor(C7178a.f29118b)));
        this.f29091i.setCropFrameStrokeWidth(bundle.getInt("com.yalantis.ucrop.CropFrameStrokeWidth", getResources().getDimensionPixelSize(C7179b.f29128a)));
        this.f29091i.setShowCropGrid(bundle.getBoolean("com.yalantis.ucrop.ShowCropGrid", true));
        this.f29091i.setCropGridRowCount(bundle.getInt("com.yalantis.ucrop.CropGridRowCount", 2));
        this.f29091i.setCropGridColumnCount(bundle.getInt("com.yalantis.ucrop.CropGridColumnCount", 2));
        this.f29091i.setCropGridColor(bundle.getInt("com.yalantis.ucrop.CropGridColor", getResources().getColor(C7178a.f29119c)));
        this.f29091i.setCropGridStrokeWidth(bundle.getInt("com.yalantis.ucrop.CropGridStrokeWidth", getResources().getDimensionPixelSize(C7179b.f29129b)));
        float f = 0.0f;
        float f2 = bundle.getFloat("com.yalantis.ucrop.AspectRatioX", 0.0f);
        float f3 = bundle.getFloat("com.yalantis.ucrop.AspectRatioY", 0.0f);
        int i = bundle.getInt("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("com.yalantis.ucrop.AspectRatioOptions");
        if (f2 <= 0.0f || f3 <= 0.0f) {
            if (parcelableArrayList == null || i >= parcelableArrayList.size()) {
                gestureCropImageView = this.f29090h;
            } else {
                gestureCropImageView = this.f29090h;
                f = ((C7192a) parcelableArrayList.get(i)).m2839C() / ((C7192a) parcelableArrayList.get(i)).m2838D();
            }
            gestureCropImageView.setTargetAspectRatio(f);
        } else {
            ViewGroup viewGroup = this.f29092j;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            this.f29090h.setTargetAspectRatio(f2 / f3);
        }
        int i2 = bundle.getInt("com.yalantis.ucrop.MaxSizeX", 0);
        int i3 = bundle.getInt("com.yalantis.ucrop.MaxSizeY", 0);
        if (i2 <= 0 || i3 <= 0) {
            return;
        }
        this.f29090h.setMaxResultImageSizeX(i2);
        this.f29090h.setMaxResultImageSizeY(i3);
    }

    /* renamed from: b0 */
    public void m2863b0() {
        GestureCropImageView gestureCropImageView = this.f29090h;
        gestureCropImageView.m2755v(-gestureCropImageView.getCurrentAngle());
        this.f29090h.m2753x();
    }

    /* renamed from: c0 */
    public void m2862c0(int i) {
        this.f29090h.m2755v(i);
        this.f29090h.m2753x();
    }

    /* renamed from: d0 */
    private void m2861d0(int i) {
        GestureCropImageView gestureCropImageView = this.f29090h;
        int[] iArr = this.f29104v;
        boolean z = false;
        gestureCropImageView.setScaleEnabled(iArr[i] == 3 || iArr[i] == 1);
        GestureCropImageView gestureCropImageView2 = this.f29090h;
        int[] iArr2 = this.f29104v;
        if (iArr2[i] == 3 || iArr2[i] == 2) {
            z = true;
        }
        gestureCropImageView2.setRotateEnabled(z);
    }

    /* renamed from: e0 */
    public void m2860e0(float f) {
        TextView textView = this.f29099q;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%.1f°", Float.valueOf(f)));
        }
    }

    /* renamed from: f0 */
    private void m2859f0(Bundle bundle) {
        Uri uri = (Uri) bundle.getParcelable("com.yalantis.ucrop.InputUri");
        Uri uri2 = (Uri) bundle.getParcelable("com.yalantis.ucrop.OutputUri");
        m2864a0(bundle);
        if (uri == null || uri2 == null) {
            this.f29084b.m2843a(m2866Y(new NullPointerException(getString(C7184g.f29170a))));
            return;
        }
        try {
            this.f29090h.m2725l(uri, uri2);
        } catch (Exception e) {
            this.f29084b.m2843a(m2866Y(e));
        }
    }

    /* renamed from: g0 */
    private void m2858g0() {
        if (this.f29088f) {
            m2856i0(this.f29092j.getVisibility() == 0 ? C7181d.f29151m : C7181d.f29153o);
        } else {
            m2861d0(0);
        }
    }

    /* renamed from: h0 */
    public void m2857h0(float f) {
        TextView textView = this.f29100r;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%d%%", Integer.valueOf((int) (f * 100.0f))));
        }
    }

    /* renamed from: i0 */
    public void m2856i0(int i) {
        if (!this.f29088f) {
            return;
        }
        ViewGroup viewGroup = this.f29092j;
        int i2 = C7181d.f29151m;
        viewGroup.setSelected(i == i2);
        ViewGroup viewGroup2 = this.f29093k;
        int i3 = C7181d.f29152n;
        viewGroup2.setSelected(i == i3);
        ViewGroup viewGroup3 = this.f29094l;
        int i4 = C7181d.f29153o;
        viewGroup3.setSelected(i == i4);
        int i5 = 8;
        this.f29095m.setVisibility(i == i2 ? 0 : 8);
        this.f29096n.setVisibility(i == i3 ? 0 : 8);
        ViewGroup viewGroup4 = this.f29097o;
        if (i == i4) {
            i5 = 0;
        }
        viewGroup4.setVisibility(i5);
        if (i == i4) {
            m2861d0(0);
        } else if (i == i3) {
            m2861d0(1);
        } else {
            m2861d0(2);
        }
    }

    /* renamed from: j0 */
    private void m2855j0(Bundle bundle, View view) {
        int i = bundle.getInt("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("com.yalantis.ucrop.AspectRatioOptions");
        if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
            i = 2;
            parcelableArrayList = new ArrayList();
            parcelableArrayList.add(new C7192a(null, 1.0f, 1.0f));
            parcelableArrayList.add(new C7192a(null, 3.0f, 4.0f));
            parcelableArrayList.add(new C7192a(getString(C7184g.f29172c).toUpperCase(), 0.0f, 0.0f));
            parcelableArrayList.add(new C7192a(null, 3.0f, 2.0f));
            parcelableArrayList.add(new C7192a(null, 16.0f, 9.0f));
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(C7181d.f29144f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        Iterator it = parcelableArrayList.iterator();
        while (it.hasNext()) {
            FrameLayout frameLayout = (FrameLayout) getLayoutInflater().inflate(C7182e.f29165b, (ViewGroup) null);
            frameLayout.setLayoutParams(layoutParams);
            AspectRatioTextView aspectRatioTextView = (AspectRatioTextView) frameLayout.getChildAt(0);
            aspectRatioTextView.setActiveColor(this.f29085c);
            aspectRatioTextView.setAspectRatio((C7192a) it.next());
            linearLayout.addView(frameLayout);
            this.f29098p.add(frameLayout);
        }
        this.f29098p.get(i).setSelected(true);
        for (ViewGroup viewGroup : this.f29098p) {
            viewGroup.setOnClickListener(new View$OnClickListenerC7171b());
        }
    }

    /* renamed from: k0 */
    private void m2854k0(View view) {
        this.f29099q = (TextView) view.findViewById(C7181d.f29154p);
        int i = C7181d.f29149k;
        ((HorizontalProgressWheelView) view.findViewById(i)).setScrollingListener(new C7172c());
        ((HorizontalProgressWheelView) view.findViewById(i)).setMiddleLineColor(this.f29085c);
        view.findViewById(C7181d.f29162x).setOnClickListener(new View$OnClickListenerC7173d());
        view.findViewById(C7181d.f29163y).setOnClickListener(new View$OnClickListenerC7174e());
    }

    /* renamed from: l0 */
    private void m2853l0(View view) {
        this.f29100r = (TextView) view.findViewById(C7181d.f29155q);
        int i = C7181d.f29150l;
        ((HorizontalProgressWheelView) view.findViewById(i)).setScrollingListener(new C7175f());
        ((HorizontalProgressWheelView) view.findViewById(i)).setMiddleLineColor(this.f29085c);
    }

    /* renamed from: m0 */
    private void m2852m0(View view) {
        ImageView imageView = (ImageView) view.findViewById(C7181d.f29143e);
        ImageView imageView2 = (ImageView) view.findViewById(C7181d.f29142d);
        ImageView imageView3 = (ImageView) view.findViewById(C7181d.f29141c);
        imageView.setImageDrawable(new C7213i(imageView.getDrawable(), this.f29085c));
        imageView2.setImageDrawable(new C7213i(imageView2.getDrawable(), this.f29085c));
        imageView3.setImageDrawable(new C7213i(imageView3.getDrawable(), this.f29085c));
    }

    /* renamed from: Y */
    protected C7177h m2866Y(Throwable th) {
        return new C7177h(96, new Intent().putExtra("com.yalantis.ucrop.Error", th));
    }

    /* renamed from: n0 */
    public void m2851n0(View view, Bundle bundle) {
        this.f29085c = bundle.getInt("com.yalantis.ucrop.UcropColorWidgetActive", C0464b.m25682b(getContext(), C7178a.f29127k));
        this.f29087e = bundle.getInt("com.yalantis.ucrop.UcropLogoColor", C0464b.m25682b(getContext(), C7178a.f29121e));
        this.f29088f = !bundle.getBoolean("com.yalantis.ucrop.HideBottomControls", false);
        this.f29086d = bundle.getInt("com.yalantis.ucrop.UcropRootViewBackgroundColor", C0464b.m25682b(getContext(), C7178a.f29117a));
        m2865Z(view);
        this.f29084b.m2842b(true);
        if (this.f29088f) {
            View.inflate(getContext(), C7182e.f29166c, (ViewGroup) view.findViewById(C7181d.f29160v));
            ViewGroup viewGroup = (ViewGroup) view.findViewById(C7181d.f29151m);
            this.f29092j = viewGroup;
            viewGroup.setOnClickListener(this.f29106x);
            ViewGroup viewGroup2 = (ViewGroup) view.findViewById(C7181d.f29152n);
            this.f29093k = viewGroup2;
            viewGroup2.setOnClickListener(this.f29106x);
            ViewGroup viewGroup3 = (ViewGroup) view.findViewById(C7181d.f29153o);
            this.f29094l = viewGroup3;
            viewGroup3.setOnClickListener(this.f29106x);
            this.f29095m = (ViewGroup) view.findViewById(C7181d.f29144f);
            this.f29096n = (ViewGroup) view.findViewById(C7181d.f29145g);
            this.f29097o = (ViewGroup) view.findViewById(C7181d.f29146h);
            m2855j0(bundle, view);
            m2854k0(view);
            m2853l0(view);
            m2852m0(view);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            this.f29084b = (AbstractC7187j) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context.toString() + " must implement UCropFragmentCallback");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(C7182e.f29167d, viewGroup, false);
        Bundle arguments = getArguments();
        m2851n0(inflate, arguments);
        m2859f0(arguments);
        m2858g0();
        m2867X(inflate);
        return inflate;
    }
}

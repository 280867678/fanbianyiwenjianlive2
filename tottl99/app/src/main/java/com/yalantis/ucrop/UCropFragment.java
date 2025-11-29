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
import androidx.core.content.C0453b;
import androidx.fragment.app.Fragment;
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
public class UCropFragment extends Fragment {

    /* renamed from: a */
    public static final Bitmap.CompressFormat f25476a = Bitmap.CompressFormat.JPEG;

    /* renamed from: b */
    private AbstractC6818j f25477b;

    /* renamed from: c */
    private int f25478c;

    /* renamed from: d */
    private int f25479d;

    /* renamed from: e */
    private int f25480e;

    /* renamed from: f */
    private boolean f25481f;

    /* renamed from: g */
    private UCropView f25482g;

    /* renamed from: h */
    private GestureCropImageView f25483h;

    /* renamed from: i */
    private OverlayView f25484i;

    /* renamed from: j */
    private ViewGroup f25485j;

    /* renamed from: k */
    private ViewGroup f25486k;

    /* renamed from: l */
    private ViewGroup f25487l;

    /* renamed from: m */
    private ViewGroup f25488m;

    /* renamed from: n */
    private ViewGroup f25489n;

    /* renamed from: o */
    private ViewGroup f25490o;

    /* renamed from: q */
    private TextView f25492q;

    /* renamed from: r */
    private TextView f25493r;

    /* renamed from: s */
    private View f25494s;

    /* renamed from: p */
    private List<ViewGroup> f25491p = new ArrayList();

    /* renamed from: t */
    private Bitmap.CompressFormat f25495t = f25476a;

    /* renamed from: u */
    private int f25496u = 90;

    /* renamed from: v */
    private int[] f25497v = {1, 2, 3};

    /* renamed from: w */
    private TransformImageView.AbstractC6852b f25498w = new C6801a();

    /* renamed from: x */
    private final View.OnClickListener f25499x = new View$OnClickListenerC6807g();

    /* renamed from: com.yalantis.ucrop.UCropFragment$a */
    /* loaded from: classes.dex */
    class C6801a implements TransformImageView.AbstractC6852b {
        C6801a() {
            UCropFragment.this = r1;
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC6852b
        /* renamed from: a */
        public void mo24327a(float f) {
            UCropFragment.this.m29597Z(f);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC6852b
        /* renamed from: b */
        public void mo24328b() {
            UCropFragment.this.f25482g.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            UCropFragment.this.f25494s.setClickable(false);
            UCropFragment.this.f25477b.mo24352b(false);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC6852b
        /* renamed from: c */
        public void mo24329c(Exception exc) {
            UCropFragment.this.f25477b.mo24351a(UCropFragment.this.mo24340T(exc));
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC6852b
        /* renamed from: d */
        public void mo24330d(float f) {
            UCropFragment.this.m29600c0(f);
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropFragment$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC6802b implements View.OnClickListener {
        View$OnClickListenerC6802b() {
            UCropFragment.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropFragment.this.f25483h.setTargetAspectRatio(((AspectRatioTextView) ((ViewGroup) view).getChildAt(0)).mo24498b(view.isSelected()));
            UCropFragment.this.f25483h.mo24437x();
            if (!view.isSelected()) {
                for (ViewGroup viewGroup : UCropFragment.this.f25491p) {
                    viewGroup.setSelected(viewGroup == view);
                }
            }
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropFragment$c */
    /* loaded from: classes.dex */
    public class C6803c implements HorizontalProgressWheelView.AbstractC6855a {
        C6803c() {
            UCropFragment.this = r1;
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6855a
        /* renamed from: a */
        public void mo24332a() {
            UCropFragment.this.f25483h.mo24437x();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6855a
        /* renamed from: b */
        public void mo24333b() {
            UCropFragment.this.f25483h.mo24423r();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6855a
        /* renamed from: c */
        public void mo24334c(float f, float f2) {
            UCropFragment.this.f25483h.mo24435v(f / 42.0f);
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropFragment$d */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC6804d implements View.OnClickListener {
        View$OnClickListenerC6804d() {
            UCropFragment.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropFragment.this.m29594W();
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropFragment$e */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC6805e implements View.OnClickListener {
        View$OnClickListenerC6805e() {
            UCropFragment.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropFragment.this.m29595X(90);
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropFragment$f */
    /* loaded from: classes.dex */
    public class C6806f implements HorizontalProgressWheelView.AbstractC6855a {
        C6806f() {
            UCropFragment.this = r1;
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6855a
        /* renamed from: a */
        public void mo24332a() {
            UCropFragment.this.f25483h.mo24437x();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6855a
        /* renamed from: b */
        public void mo24333b() {
            UCropFragment.this.f25483h.mo24423r();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6855a
        /* renamed from: c */
        public void mo24334c(float f, float f2) {
            if (f > 0.0f) {
                UCropFragment.this.f25483h.mo24413A(UCropFragment.this.f25483h.getCurrentScale() + (f * ((UCropFragment.this.f25483h.getMaxScale() - UCropFragment.this.f25483h.getMinScale()) / 15000.0f)));
            } else {
                UCropFragment.this.f25483h.mo24415C(UCropFragment.this.f25483h.getCurrentScale() + (f * ((UCropFragment.this.f25483h.getMaxScale() - UCropFragment.this.f25483h.getMinScale()) / 15000.0f)));
            }
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropFragment$g */
    /* loaded from: classes.dex */
    class View$OnClickListenerC6807g implements View.OnClickListener {
        View$OnClickListenerC6807g() {
            UCropFragment.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!view.isSelected()) {
                UCropFragment.this.m29601d0(view.getId());
            }
        }
    }

    /* renamed from: com.yalantis.ucrop.UCropFragment$h */
    /* loaded from: classes.dex */
    public class C6808h {

        /* renamed from: a */
        public int f25507a;

        /* renamed from: b */
        public Intent f25508b;

        public C6808h(int i, Intent intent) {
            UCropFragment.this = r1;
            this.f25507a = i;
            this.f25508b = intent;
        }
    }

    /* renamed from: S */
    private void m29591S(View view) {
        if (this.f25494s == null) {
            this.f25494s = new View(getContext());
            this.f25494s.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            this.f25494s.setClickable(true);
        }
        ((RelativeLayout) view.findViewById(C6812d.f25553v)).addView(this.f25494s);
    }

    /* renamed from: U */
    private void m29592U(View view) {
        UCropView uCropView = (UCropView) view.findViewById(C6812d.f25551t);
        this.f25482g = uCropView;
        this.f25483h = uCropView.getCropImageView();
        this.f25484i = this.f25482g.getOverlayView();
        this.f25483h.setTransformImageListener(this.f25498w);
        ((ImageView) view.findViewById(C6812d.f25533b)).setColorFilter(this.f25480e, PorterDuff.Mode.SRC_ATOP);
        view.findViewById(C6812d.f25552u).setBackgroundColor(this.f25479d);
    }

    /* renamed from: V */
    private void m29593V(Bundle bundle) {
        GestureCropImageView gestureCropImageView;
        String string = bundle.getString("com.yalantis.ucrop.CompressionFormatName");
        Bitmap.CompressFormat valueOf = !TextUtils.isEmpty(string) ? Bitmap.CompressFormat.valueOf(string) : null;
        if (valueOf == null) {
            valueOf = f25476a;
        }
        this.f25495t = valueOf;
        this.f25496u = bundle.getInt("com.yalantis.ucrop.CompressionQuality", 90);
        int[] intArray = bundle.getIntArray("com.yalantis.ucrop.AllowedGestures");
        if (intArray != null && intArray.length == 3) {
            this.f25497v = intArray;
        }
        this.f25483h.setMaxBitmapSize(bundle.getInt("com.yalantis.ucrop.MaxBitmapSize", 0));
        this.f25483h.setMaxScaleMultiplier(bundle.getFloat("com.yalantis.ucrop.MaxScaleMultiplier", 10.0f));
        this.f25483h.m32905xef3e7748(bundle.getInt("com.yalantis.ucrop.ImageToCropBoundsAnimDuration", 500));
        this.f25484i.setFreestyleCropEnabled(bundle.getBoolean("com.yalantis.ucrop.FreeStyleCrop", false));
        this.f25484i.setDimmedColor(bundle.getInt("com.yalantis.ucrop.DimmedLayerColor", getResources().getColor(C6809a.f25513d)));
        this.f25484i.setCircleDimmedLayer(bundle.getBoolean("com.yalantis.ucrop.CircleDimmedLayer", false));
        this.f25484i.setShowCropFrame(bundle.getBoolean("com.yalantis.ucrop.ShowCropFrame", true));
        this.f25484i.setCropFrameColor(bundle.getInt("com.yalantis.ucrop.CropFrameColor", getResources().getColor(C6809a.f25511b)));
        this.f25484i.setCropFrameStrokeWidth(bundle.getInt("com.yalantis.ucrop.CropFrameStrokeWidth", getResources().getDimensionPixelSize(C6810b.f25521a)));
        this.f25484i.setShowCropGrid(bundle.getBoolean("com.yalantis.ucrop.ShowCropGrid", true));
        this.f25484i.setCropGridRowCount(bundle.getInt("com.yalantis.ucrop.CropGridRowCount", 2));
        this.f25484i.setCropGridColumnCount(bundle.getInt("com.yalantis.ucrop.CropGridColumnCount", 2));
        this.f25484i.setCropGridColor(bundle.getInt("com.yalantis.ucrop.CropGridColor", getResources().getColor(C6809a.f25512c)));
        this.f25484i.setCropGridStrokeWidth(bundle.getInt("com.yalantis.ucrop.CropGridStrokeWidth", getResources().getDimensionPixelSize(C6810b.f25522b)));
        float f = 0.0f;
        float f2 = bundle.getFloat("com.yalantis.ucrop.AspectRatioX", 0.0f);
        float f3 = bundle.getFloat("com.yalantis.ucrop.AspectRatioY", 0.0f);
        int i = bundle.getInt("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("com.yalantis.ucrop.AspectRatioOptions");
        if (f2 <= 0.0f || f3 <= 0.0f) {
            if (parcelableArrayList == null || i >= parcelableArrayList.size()) {
                gestureCropImageView = this.f25483h;
            } else {
                gestureCropImageView = this.f25483h;
                f = ((C6823a) parcelableArrayList.get(i)).mo24357C() / ((C6823a) parcelableArrayList.get(i)).mo24358D();
            }
            gestureCropImageView.setTargetAspectRatio(f);
        } else {
            ViewGroup viewGroup = this.f25485j;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            this.f25483h.setTargetAspectRatio(f2 / f3);
        }
        int i2 = bundle.getInt("com.yalantis.ucrop.MaxSizeX", 0);
        int i3 = bundle.getInt("com.yalantis.ucrop.MaxSizeY", 0);
        if (i2 <= 0 || i3 <= 0) {
            return;
        }
        this.f25483h.setMaxResultImageSizeX(i2);
        this.f25483h.setMaxResultImageSizeY(i3);
    }

    /* renamed from: W */
    public void m29594W() {
        GestureCropImageView gestureCropImageView = this.f25483h;
        gestureCropImageView.mo24435v(-gestureCropImageView.getCurrentAngle());
        this.f25483h.mo24437x();
    }

    /* renamed from: X */
    public void m29595X(int i) {
        this.f25483h.mo24435v(i);
        this.f25483h.mo24437x();
    }

    /* renamed from: Y */
    private void m29596Y(int i) {
        GestureCropImageView gestureCropImageView = this.f25483h;
        int[] iArr = this.f25497v;
        boolean z = false;
        gestureCropImageView.setScaleEnabled(iArr[i] == 3 || iArr[i] == 1);
        GestureCropImageView gestureCropImageView2 = this.f25483h;
        int[] iArr2 = this.f25497v;
        if (iArr2[i] == 3 || iArr2[i] == 2) {
            z = true;
        }
        gestureCropImageView2.setRotateEnabled(z);
    }

    /* renamed from: Z */
    public void m29597Z(float f) {
        TextView textView = this.f25492q;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%.1f°", Float.valueOf(f)));
        }
    }

    /* renamed from: a0 */
    private void m29598a0(Bundle bundle) {
        Uri uri = (Uri) bundle.getParcelable("com.yalantis.ucrop.InputUri");
        Uri uri2 = (Uri) bundle.getParcelable("com.yalantis.ucrop.OutputUri");
        m29593V(bundle);
        if (uri == null || uri2 == null) {
            this.f25477b.mo24351a(mo24340T(new NullPointerException(getString(C6815g.f25563a))));
            return;
        }
        try {
            this.f25483h.mo24488l(uri, uri2);
        } catch (Exception e) {
            this.f25477b.mo24351a(mo24340T(e));
        }
    }

    /* renamed from: b0 */
    private void m29599b0() {
        if (this.f25481f) {
            m29601d0(this.f25485j.getVisibility() == 0 ? C6812d.f25544m : C6812d.f25546o);
        } else {
            m29596Y(0);
        }
    }

    /* renamed from: c0 */
    public void m29600c0(float f) {
        TextView textView = this.f25493r;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%d%%", Integer.valueOf((int) (f * 100.0f))));
        }
    }

    /* renamed from: d0 */
    public void m29601d0(int i) {
        if (!this.f25481f) {
            return;
        }
        ViewGroup viewGroup = this.f25485j;
        int i2 = C6812d.f25544m;
        viewGroup.setSelected(i == i2);
        ViewGroup viewGroup2 = this.f25486k;
        int i3 = C6812d.f25545n;
        viewGroup2.setSelected(i == i3);
        ViewGroup viewGroup3 = this.f25487l;
        int i4 = C6812d.f25546o;
        viewGroup3.setSelected(i == i4);
        int i5 = 8;
        this.f25488m.setVisibility(i == i2 ? 0 : 8);
        this.f25489n.setVisibility(i == i3 ? 0 : 8);
        ViewGroup viewGroup4 = this.f25490o;
        if (i == i4) {
            i5 = 0;
        }
        viewGroup4.setVisibility(i5);
        if (i == i4) {
            m29596Y(0);
        } else if (i == i3) {
            m29596Y(1);
        } else {
            m29596Y(2);
        }
    }

    /* renamed from: e0 */
    private void m29602e0(Bundle bundle, View view) {
        int i = bundle.getInt("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("com.yalantis.ucrop.AspectRatioOptions");
        if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
            i = 2;
            parcelableArrayList = new ArrayList();
            parcelableArrayList.add(new C6823a(null, 1.0f, 1.0f));
            parcelableArrayList.add(new C6823a(null, 3.0f, 4.0f));
            parcelableArrayList.add(new C6823a(getString(C6815g.f25565c).toUpperCase(), 0.0f, 0.0f));
            parcelableArrayList.add(new C6823a(null, 3.0f, 2.0f));
            parcelableArrayList.add(new C6823a(null, 16.0f, 9.0f));
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(C6812d.f25537f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        Iterator it = parcelableArrayList.iterator();
        while (it.hasNext()) {
            FrameLayout frameLayout = (FrameLayout) getLayoutInflater().inflate(C6813e.f25558b, (ViewGroup) null);
            frameLayout.setLayoutParams(layoutParams);
            AspectRatioTextView aspectRatioTextView = (AspectRatioTextView) frameLayout.getChildAt(0);
            aspectRatioTextView.setActiveColor(this.f25478c);
            aspectRatioTextView.setAspectRatio((C6823a) it.next());
            linearLayout.addView(frameLayout);
            this.f25491p.add(frameLayout);
        }
        this.f25491p.get(i).setSelected(true);
        for (ViewGroup viewGroup : this.f25491p) {
            viewGroup.setOnClickListener(new View$OnClickListenerC6802b());
        }
    }

    /* renamed from: f0 */
    private void m29603f0(View view) {
        this.f25492q = (TextView) view.findViewById(C6812d.f25547p);
        int i = C6812d.f25542k;
        ((HorizontalProgressWheelView) view.findViewById(i)).setScrollingListener(new C6803c());
        ((HorizontalProgressWheelView) view.findViewById(i)).setMiddleLineColor(this.f25478c);
        view.findViewById(C6812d.f25555x).setOnClickListener(new View$OnClickListenerC6804d());
        view.findViewById(C6812d.f25556y).setOnClickListener(new View$OnClickListenerC6805e());
    }

    /* renamed from: g0 */
    private void m29604g0(View view) {
        this.f25493r = (TextView) view.findViewById(C6812d.f25548q);
        int i = C6812d.f25543l;
        ((HorizontalProgressWheelView) view.findViewById(i)).setScrollingListener(new C6806f());
        ((HorizontalProgressWheelView) view.findViewById(i)).setMiddleLineColor(this.f25478c);
    }

    /* renamed from: h0 */
    private void m29605h0(View view) {
        ImageView imageView = (ImageView) view.findViewById(C6812d.f25536e);
        ImageView imageView2 = (ImageView) view.findViewById(C6812d.f25535d);
        ImageView imageView3 = (ImageView) view.findViewById(C6812d.f25534c);
        imageView.setImageDrawable(new C6844i(imageView.getDrawable(), this.f25478c));
        imageView2.setImageDrawable(new C6844i(imageView2.getDrawable(), this.f25478c));
        imageView3.setImageDrawable(new C6844i(imageView3.getDrawable(), this.f25478c));
    }

    /* renamed from: T */
    protected C6808h mo24340T(Throwable th) {
        return new C6808h(96, new Intent().putExtra("com.yalantis.ucrop.Error", th));
    }

    /* renamed from: i0 */
    public void mo24341i0(View view, Bundle bundle) {
        this.f25478c = bundle.getInt("com.yalantis.ucrop.UcropColorWidgetActive", C0453b.m2466b(getContext(), C6809a.f25520k));
        this.f25480e = bundle.getInt("com.yalantis.ucrop.UcropLogoColor", C0453b.m2466b(getContext(), C6809a.f25514e));
        this.f25481f = !bundle.getBoolean("com.yalantis.ucrop.HideBottomControls", false);
        this.f25479d = bundle.getInt("com.yalantis.ucrop.UcropRootViewBackgroundColor", C0453b.m2466b(getContext(), C6809a.f25510a));
        m29592U(view);
        this.f25477b.mo24352b(true);
        if (this.f25481f) {
            View.inflate(getContext(), C6813e.f25559c, (ViewGroup) view.findViewById(C6812d.f25553v));
            ViewGroup viewGroup = (ViewGroup) view.findViewById(C6812d.f25544m);
            this.f25485j = viewGroup;
            viewGroup.setOnClickListener(this.f25499x);
            ViewGroup viewGroup2 = (ViewGroup) view.findViewById(C6812d.f25545n);
            this.f25486k = viewGroup2;
            viewGroup2.setOnClickListener(this.f25499x);
            ViewGroup viewGroup3 = (ViewGroup) view.findViewById(C6812d.f25546o);
            this.f25487l = viewGroup3;
            viewGroup3.setOnClickListener(this.f25499x);
            this.f25488m = (ViewGroup) view.findViewById(C6812d.f25537f);
            this.f25489n = (ViewGroup) view.findViewById(C6812d.f25538g);
            this.f25490o = (ViewGroup) view.findViewById(C6812d.f25539h);
            m29602e0(bundle, view);
            m29603f0(view);
            m29604g0(view);
            m29605h0(view);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            this.f25477b = (AbstractC6818j) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context.toString() + " must implement UCropFragmentCallback");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(C6813e.f25560d, viewGroup, false);
        Bundle arguments = getArguments();
        mo24341i0(inflate, arguments);
        m29598a0(arguments);
        m29599b0();
        m29591S(inflate);
        return inflate;
    }
}

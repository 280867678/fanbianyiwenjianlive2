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
import androidx.annotation.ColorInt;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.yalantis.ucrop.b;
import com.yalantis.ucrop.model.AspectRatio;
import com.yalantis.ucrop.view.CropImageView;
import com.yalantis.ucrop.view.GestureCropImageView;
import com.yalantis.ucrop.view.OverlayView;
import com.yalantis.ucrop.view.TransformImageView;
import com.yalantis.ucrop.view.UCropView;
import com.yalantis.ucrop.view.widget.AspectRatioTextView;
import com.yalantis.ucrop.view.widget.HorizontalProgressWheelView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes2.dex */
public class UCropFragment extends Fragment {
    public static final int L0 = 90;
    public static final Bitmap.CompressFormat M0 = Bitmap.CompressFormat.JPEG;
    public static final int N0 = 0;
    public static final int O0 = 1;
    public static final int P0 = 2;
    public static final int Q0 = 3;
    public static final String R0 = "UCropFragment";
    private static final int S0 = 3;
    private static final int T0 = 15000;
    private static final int U0 = 42;
    private ViewGroup A0;
    private ViewGroup B0;
    private TextView D0;
    private TextView E0;
    private View F0;
    private com.yalantis.ucrop.c o0;
    private int p0;
    @ColorInt
    private int q0;
    private int r0;
    private boolean s0;
    private UCropView t0;
    private GestureCropImageView u0;
    private OverlayView v0;
    private ViewGroup w0;
    private ViewGroup x0;
    private ViewGroup y0;
    private ViewGroup z0;
    private List<ViewGroup> C0 = new ArrayList();
    private Bitmap.CompressFormat G0 = M0;
    private int H0 = 90;
    private int[] I0 = {1, 2, 3};
    private TransformImageView.b J0 = new a();
    private final View.OnClickListener K0 = new g();

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface GestureTypes {
    }

    /* loaded from: classes2.dex */
    class a implements TransformImageView.b {
        a() {
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.b
        public void a(float f) {
            UCropFragment.this.a(f);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.b
        public void b(float f) {
            UCropFragment.this.b(f);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.b
        public void a() {
            UCropFragment.this.t0.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            UCropFragment.this.F0.setClickable(false);
            UCropFragment.this.o0.a(false);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.b
        public void a(@NonNull Exception exc) {
            UCropFragment.this.o0.a(UCropFragment.this.a(exc));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropFragment.this.u0.setTargetAspectRatio(((AspectRatioTextView) ((ViewGroup) view).getChildAt(0)).a(view.isSelected()));
            UCropFragment.this.u0.e();
            if (!view.isSelected()) {
                for (ViewGroup viewGroup : UCropFragment.this.C0) {
                    viewGroup.setSelected(viewGroup == view);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c implements HorizontalProgressWheelView.a {
        c() {
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.a
        public void a(float f, float f2) {
            UCropFragment.this.u0.a(f / 42.0f);
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.a
        public void b() {
            UCropFragment.this.u0.c();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.a
        public void a() {
            UCropFragment.this.u0.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropFragment.this.i();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropFragment.this.a(90);
        }
    }

    /* loaded from: classes2.dex */
    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!view.isSelected()) {
                UCropFragment.this.c(view.getId());
            }
        }
    }

    /* loaded from: classes2.dex */
    public class i {

        /* renamed from: a  reason: collision with root package name */
        public int f9730a;

        /* renamed from: b  reason: collision with root package name */
        public Intent f9731b;

        public i(int i, Intent intent) {
            this.f9730a = i;
            this.f9731b = intent;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        GestureCropImageView gestureCropImageView = this.u0;
        gestureCropImageView.a(-gestureCropImageView.getCurrentAngle());
        this.u0.e();
    }

    private void j() {
        if (!this.s0) {
            b(0);
        } else if (this.w0.getVisibility() == 0) {
            c(R.id.state_aspect_ratio);
        } else {
            c(R.id.state_scale);
        }
    }

    public void h() {
        this.F0.setClickable(true);
        this.o0.a(true);
        this.u0.a(this.G0, this.H0, new h());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            this.o0 = (com.yalantis.ucrop.c) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context.toString() + " must implement UCropFragmentCallback");
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.ucrop_fragment_photobox, viewGroup, false);
        Bundle arguments = getArguments();
        a(inflate, arguments);
        c(arguments);
        j();
        b(inflate);
        return inflate;
    }

    /* loaded from: classes2.dex */
    class h implements com.yalantis.ucrop.d.a {
        h() {
        }

        @Override // com.yalantis.ucrop.d.a
        public void a(@NonNull Uri uri, int i, int i2, int i3, int i4) {
            com.yalantis.ucrop.c cVar = UCropFragment.this.o0;
            UCropFragment uCropFragment = UCropFragment.this;
            cVar.a(uCropFragment.a(uri, uCropFragment.u0.getTargetAspectRatio(), i, i2, i3, i4));
            UCropFragment.this.o0.a(false);
        }

        @Override // com.yalantis.ucrop.d.a
        public void a(@NonNull Throwable th) {
            UCropFragment.this.o0.a(UCropFragment.this.a(th));
        }
    }

    private void c(@NonNull Bundle bundle) {
        Uri uri = (Uri) bundle.getParcelable(com.yalantis.ucrop.b.g);
        Uri uri2 = (Uri) bundle.getParcelable(com.yalantis.ucrop.b.h);
        b(bundle);
        if (uri == null || uri2 == null) {
            this.o0.a(a(new NullPointerException(getString(R.string.ucrop_error_input_data_is_absent))));
            return;
        }
        try {
            this.u0.a(uri, uri2);
        } catch (Exception e2) {
            this.o0.a(a(e2));
        }
    }

    private void d(View view) {
        this.D0 = (TextView) view.findViewById(R.id.text_view_rotate);
        ((HorizontalProgressWheelView) view.findViewById(R.id.rotate_scroll_wheel)).setScrollingListener(new c());
        ((HorizontalProgressWheelView) view.findViewById(R.id.rotate_scroll_wheel)).setMiddleLineColor(this.p0);
        view.findViewById(R.id.wrapper_reset_rotate).setOnClickListener(new d());
        view.findViewById(R.id.wrapper_rotate_by_angle).setOnClickListener(new e());
    }

    private void e(View view) {
        this.E0 = (TextView) view.findViewById(R.id.text_view_scale);
        ((HorizontalProgressWheelView) view.findViewById(R.id.scale_scroll_wheel)).setScrollingListener(new f());
        ((HorizontalProgressWheelView) view.findViewById(R.id.scale_scroll_wheel)).setMiddleLineColor(this.p0);
    }

    private void f(View view) {
        ImageView imageView = (ImageView) view.findViewById(R.id.image_view_state_scale);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.image_view_state_rotate);
        ImageView imageView3 = (ImageView) view.findViewById(R.id.image_view_state_aspect_ratio);
        imageView.setImageDrawable(new com.yalantis.ucrop.f.i(imageView.getDrawable(), this.p0));
        imageView2.setImageDrawable(new com.yalantis.ucrop.f.i(imageView2.getDrawable(), this.p0));
        imageView3.setImageDrawable(new com.yalantis.ucrop.f.i(imageView3.getDrawable(), this.p0));
    }

    public static UCropFragment a(Bundle bundle) {
        UCropFragment uCropFragment = new UCropFragment();
        uCropFragment.setArguments(bundle);
        return uCropFragment;
    }

    private void b(@NonNull Bundle bundle) {
        String string = bundle.getString(b.a.f9741b);
        Bitmap.CompressFormat valueOf = !TextUtils.isEmpty(string) ? Bitmap.CompressFormat.valueOf(string) : null;
        if (valueOf == null) {
            valueOf = M0;
        }
        this.G0 = valueOf;
        this.H0 = bundle.getInt(b.a.f9742c, 90);
        int[] intArray = bundle.getIntArray(b.a.f9743d);
        if (intArray != null && intArray.length == 3) {
            this.I0 = intArray;
        }
        this.u0.setMaxBitmapSize(bundle.getInt(b.a.e, 0));
        this.u0.setMaxScaleMultiplier(bundle.getFloat(b.a.f, 10.0f));
        this.u0.setImageToWrapCropBoundsAnimDuration(bundle.getInt(b.a.g, CropImageView.U0));
        this.v0.setFreestyleCropEnabled(bundle.getBoolean(b.a.A, false));
        this.v0.setDimmedColor(bundle.getInt(b.a.h, getResources().getColor(R.color.ucrop_color_default_dimmed)));
        this.v0.setCircleDimmedLayer(bundle.getBoolean(b.a.i, false));
        this.v0.setShowCropFrame(bundle.getBoolean(b.a.j, true));
        this.v0.setCropFrameColor(bundle.getInt(b.a.k, getResources().getColor(R.color.ucrop_color_default_crop_frame)));
        this.v0.setCropFrameStrokeWidth(bundle.getInt(b.a.l, getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_frame_stoke_width)));
        this.v0.setShowCropGrid(bundle.getBoolean(b.a.m, true));
        this.v0.setCropGridRowCount(bundle.getInt(b.a.n, 2));
        this.v0.setCropGridColumnCount(bundle.getInt(b.a.o, 2));
        this.v0.setCropGridColor(bundle.getInt(b.a.p, getResources().getColor(R.color.ucrop_color_default_crop_grid)));
        this.v0.setCropGridStrokeWidth(bundle.getInt(b.a.q, getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_grid_stoke_width)));
        float f2 = bundle.getFloat(com.yalantis.ucrop.b.o, 0.0f);
        float f3 = bundle.getFloat(com.yalantis.ucrop.b.p, 0.0f);
        int i2 = bundle.getInt(b.a.B, 0);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(b.a.C);
        if (f2 > 0.0f && f3 > 0.0f) {
            ViewGroup viewGroup = this.w0;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            this.u0.setTargetAspectRatio(f2 / f3);
        } else if (parcelableArrayList == null || i2 >= parcelableArrayList.size()) {
            this.u0.setTargetAspectRatio(0.0f);
        } else {
            this.u0.setTargetAspectRatio(((AspectRatio) parcelableArrayList.get(i2)).b() / ((AspectRatio) parcelableArrayList.get(i2)).c());
        }
        int i3 = bundle.getInt(com.yalantis.ucrop.b.q, 0);
        int i4 = bundle.getInt(com.yalantis.ucrop.b.r, 0);
        if (i3 > 0 && i4 > 0) {
            this.u0.setMaxResultImageSizeX(i3);
            this.u0.setMaxResultImageSizeY(i4);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class f implements HorizontalProgressWheelView.a {
        f() {
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.a
        public void a(float f, float f2) {
            if (f > 0.0f) {
                UCropFragment.this.u0.b(UCropFragment.this.u0.getCurrentScale() + (f * ((UCropFragment.this.u0.getMaxScale() - UCropFragment.this.u0.getMinScale()) / 15000.0f)));
            } else {
                UCropFragment.this.u0.c(UCropFragment.this.u0.getCurrentScale() + (f * ((UCropFragment.this.u0.getMaxScale() - UCropFragment.this.u0.getMinScale()) / 15000.0f)));
            }
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.a
        public void b() {
            UCropFragment.this.u0.c();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.a
        public void a() {
            UCropFragment.this.u0.e();
        }
    }

    public void a(com.yalantis.ucrop.c cVar) {
        this.o0 = cVar;
    }

    public void a(View view, Bundle bundle) {
        this.p0 = bundle.getInt(b.a.t, androidx.core.content.c.a(getContext(), R.color.ucrop_color_widget_active));
        this.r0 = bundle.getInt(b.a.y, androidx.core.content.c.a(getContext(), R.color.ucrop_color_default_logo));
        this.s0 = !bundle.getBoolean(b.a.z, false);
        this.q0 = bundle.getInt(b.a.D, androidx.core.content.c.a(getContext(), R.color.ucrop_color_crop_background));
        c(view);
        this.o0.a(true);
        if (this.s0) {
            View.inflate(getContext(), R.layout.ucrop_controls, (ViewGroup) view.findViewById(R.id.ucrop_photobox));
            this.w0 = (ViewGroup) view.findViewById(R.id.state_aspect_ratio);
            this.w0.setOnClickListener(this.K0);
            this.x0 = (ViewGroup) view.findViewById(R.id.state_rotate);
            this.x0.setOnClickListener(this.K0);
            this.y0 = (ViewGroup) view.findViewById(R.id.state_scale);
            this.y0.setOnClickListener(this.K0);
            this.z0 = (ViewGroup) view.findViewById(R.id.layout_aspect_ratio);
            this.A0 = (ViewGroup) view.findViewById(R.id.layout_rotate_wheel);
            this.B0 = (ViewGroup) view.findViewById(R.id.layout_scale_wheel);
            a(bundle, view);
            d(view);
            e(view);
            f(view);
        }
    }

    private void c(View view) {
        this.t0 = (UCropView) view.findViewById(R.id.ucrop);
        this.u0 = this.t0.getCropImageView();
        this.v0 = this.t0.getOverlayView();
        this.u0.setTransformImageListener(this.J0);
        ((ImageView) view.findViewById(R.id.image_view_logo)).setColorFilter(this.r0, PorterDuff.Mode.SRC_ATOP);
        view.findViewById(R.id.ucrop_frame).setBackgroundColor(this.q0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(@IdRes int i2) {
        if (this.s0) {
            this.w0.setSelected(i2 == R.id.state_aspect_ratio);
            this.x0.setSelected(i2 == R.id.state_rotate);
            this.y0.setSelected(i2 == R.id.state_scale);
            int i3 = 8;
            this.z0.setVisibility(i2 == R.id.state_aspect_ratio ? 0 : 8);
            this.A0.setVisibility(i2 == R.id.state_rotate ? 0 : 8);
            ViewGroup viewGroup = this.B0;
            if (i2 == R.id.state_scale) {
                i3 = 0;
            }
            viewGroup.setVisibility(i3);
            if (i2 == R.id.state_scale) {
                b(0);
            } else if (i2 == R.id.state_rotate) {
                b(1);
            } else {
                b(2);
            }
        }
    }

    private void a(@NonNull Bundle bundle, View view) {
        int i2 = bundle.getInt(b.a.B, 0);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(b.a.C);
        if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
            i2 = 2;
            parcelableArrayList = new ArrayList();
            parcelableArrayList.add(new AspectRatio(null, 1.0f, 1.0f));
            parcelableArrayList.add(new AspectRatio(null, 3.0f, 4.0f));
            parcelableArrayList.add(new AspectRatio(getString(R.string.ucrop_label_original).toUpperCase(), 0.0f, 0.0f));
            parcelableArrayList.add(new AspectRatio(null, 3.0f, 2.0f));
            parcelableArrayList.add(new AspectRatio(null, 16.0f, 9.0f));
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.layout_aspect_ratio);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        Iterator it = parcelableArrayList.iterator();
        while (it.hasNext()) {
            FrameLayout frameLayout = (FrameLayout) getLayoutInflater().inflate(R.layout.ucrop_aspect_ratio, (ViewGroup) null);
            frameLayout.setLayoutParams(layoutParams);
            AspectRatioTextView aspectRatioTextView = (AspectRatioTextView) frameLayout.getChildAt(0);
            aspectRatioTextView.setActiveColor(this.p0);
            aspectRatioTextView.setAspectRatio((AspectRatio) it.next());
            linearLayout.addView(frameLayout);
            this.C0.add(frameLayout);
        }
        this.C0.get(i2).setSelected(true);
        for (ViewGroup viewGroup : this.C0) {
            viewGroup.setOnClickListener(new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(float f2) {
        TextView textView = this.E0;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%d%%", Integer.valueOf((int) (f2 * 100.0f))));
        }
    }

    private void b(int i2) {
        GestureCropImageView gestureCropImageView = this.u0;
        int[] iArr = this.I0;
        boolean z = false;
        gestureCropImageView.setScaleEnabled(iArr[i2] == 3 || iArr[i2] == 1);
        GestureCropImageView gestureCropImageView2 = this.u0;
        int[] iArr2 = this.I0;
        if (iArr2[i2] == 3 || iArr2[i2] == 2) {
            z = true;
        }
        gestureCropImageView2.setRotateEnabled(z);
    }

    private void b(View view) {
        if (this.F0 == null) {
            this.F0 = new View(getContext());
            this.F0.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            this.F0.setClickable(true);
        }
        ((RelativeLayout) view.findViewById(R.id.ucrop_photobox)).addView(this.F0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(float f2) {
        TextView textView = this.D0;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%.1f°", Float.valueOf(f2)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2) {
        this.u0.a(i2);
        this.u0.e();
    }

    protected i a(Uri uri, float f2, int i2, int i3, int i4, int i5) {
        return new i(-1, new Intent().putExtra(com.yalantis.ucrop.b.h, uri).putExtra(com.yalantis.ucrop.b.i, f2).putExtra(com.yalantis.ucrop.b.j, i4).putExtra(com.yalantis.ucrop.b.k, i5).putExtra(com.yalantis.ucrop.b.l, i2).putExtra(com.yalantis.ucrop.b.m, i3));
    }

    protected i a(Throwable th) {
        return new i(96, new Intent().putExtra(com.yalantis.ucrop.b.n, th));
    }
}

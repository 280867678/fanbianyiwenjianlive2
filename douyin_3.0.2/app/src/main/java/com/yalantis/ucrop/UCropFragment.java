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
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.yalantis.ucrop.UCrop;
import com.yalantis.ucrop.model.AspectRatio;
import com.yalantis.ucrop.p308a.BitmapCropCallback;
import com.yalantis.ucrop.p310c.SelectedStateListDrawable;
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

    /* renamed from: a */
    public static final int f31260a = 90;

    /* renamed from: b */
    public static final Bitmap.CompressFormat f31261b = Bitmap.CompressFormat.JPEG;

    /* renamed from: c */
    public static final int f31262c = 0;

    /* renamed from: d */
    public static final int f31263d = 1;

    /* renamed from: e */
    public static final int f31264e = 2;

    /* renamed from: f */
    public static final int f31265f = 3;

    /* renamed from: g */
    public static final String f31266g = "UCropFragment";

    /* renamed from: h */
    private static final int f31267h = 3;

    /* renamed from: i */
    private static final int f31268i = 15000;

    /* renamed from: j */
    private static final int f31269j = 42;

    /* renamed from: A */
    private TextView f31270A;

    /* renamed from: B */
    private View f31271B;

    /* renamed from: k */
    private UCropFragmentCallback f31277k;

    /* renamed from: l */
    private int f31278l;
    @ColorInt

    /* renamed from: m */
    private int f31279m;

    /* renamed from: n */
    private int f31280n;

    /* renamed from: o */
    private boolean f31281o;

    /* renamed from: p */
    private UCropView f31282p;

    /* renamed from: q */
    private GestureCropImageView f31283q;

    /* renamed from: r */
    private OverlayView f31284r;

    /* renamed from: s */
    private ViewGroup f31285s;

    /* renamed from: t */
    private ViewGroup f31286t;

    /* renamed from: u */
    private ViewGroup f31287u;

    /* renamed from: v */
    private ViewGroup f31288v;

    /* renamed from: w */
    private ViewGroup f31289w;

    /* renamed from: x */
    private ViewGroup f31290x;

    /* renamed from: z */
    private TextView f31292z;

    /* renamed from: y */
    private List<ViewGroup> f31291y = new ArrayList();

    /* renamed from: C */
    private Bitmap.CompressFormat f31272C = f31261b;

    /* renamed from: D */
    private int f31273D = 90;

    /* renamed from: E */
    private int[] f31274E = {1, 2, 3};

    /* renamed from: F */
    private TransformImageView.AbstractC5897a f31275F = new TransformImageView.AbstractC5897a() { // from class: com.yalantis.ucrop.UCropFragment.1
        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC5897a
        /* renamed from: a */
        public void mo4116a(float f) {
            UCropFragment.this.m4332a(f);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC5897a
        /* renamed from: b */
        public void mo4114b(float f) {
            UCropFragment.this.m4319b(f);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC5897a
        /* renamed from: a */
        public void mo4117a() {
            UCropFragment.this.f31282p.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            UCropFragment.this.f31271B.setClickable(false);
            UCropFragment.this.f31277k.m4237a(false);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC5897a
        /* renamed from: a */
        public void mo4115a(@NonNull Exception exc) {
            UCropFragment.this.f31277k.m4238a(UCropFragment.this.m4321a(exc));
        }
    };

    /* renamed from: G */
    private final View.OnClickListener f31276G = new View.OnClickListener() { // from class: com.yalantis.ucrop.UCropFragment.7
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!view.isSelected()) {
                UCropFragment.this.m4318b(view.getId());
            }
        }
    };

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface GestureTypes {
    }

    /* renamed from: a */
    public static UCropFragment m4329a(Bundle bundle) {
        UCropFragment uCropFragment = new UCropFragment();
        uCropFragment.setArguments(bundle);
        return uCropFragment;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            this.f31277k = (UCropFragmentCallback) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context.toString() + " must implement UCropFragmentCallback");
        }
    }

    /* renamed from: a */
    public void m4322a(UCropFragmentCallback cVar) {
        this.f31277k = cVar;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View inflate = layoutInflater.inflate(C5857R.C5860layout.ucrop_fragment_photobox, viewGroup, false);
        Bundle arguments = getArguments();
        m4326a(inflate, arguments);
        m4317b(arguments);
        m4312c();
        m4305e(inflate);
        return inflate;
    }

    /* renamed from: a */
    public void m4326a(View view, Bundle bundle) {
        this.f31278l = bundle.getInt(UCrop.C5880a.f31349s, ContextCompat.m35928c(getContext(), C5857R.color.ucrop_color_widget_active));
        this.f31280n = bundle.getInt(UCrop.C5880a.f31354x, ContextCompat.m35928c(getContext(), C5857R.color.ucrop_color_default_logo));
        this.f31281o = !bundle.getBoolean(UCrop.C5880a.f31355y, false);
        this.f31279m = bundle.getInt(UCrop.C5880a.f31330C, ContextCompat.m35928c(getContext(), C5857R.color.ucrop_color_crop_background));
        m4327a(view);
        this.f31277k.m4237a(true);
        if (this.f31281o) {
            View.inflate(getContext(), C5857R.C5860layout.ucrop_controls, (ViewGroup) view.findViewById(C5857R.C5859id.ucrop_photobox));
            this.f31285s = (ViewGroup) view.findViewById(C5857R.C5859id.state_aspect_ratio);
            this.f31285s.setOnClickListener(this.f31276G);
            this.f31286t = (ViewGroup) view.findViewById(C5857R.C5859id.state_rotate);
            this.f31286t.setOnClickListener(this.f31276G);
            this.f31287u = (ViewGroup) view.findViewById(C5857R.C5859id.state_scale);
            this.f31287u.setOnClickListener(this.f31276G);
            this.f31288v = (ViewGroup) view.findViewById(C5857R.C5859id.layout_aspect_ratio);
            this.f31289w = (ViewGroup) view.findViewById(C5857R.C5859id.layout_rotate_wheel);
            this.f31290x = (ViewGroup) view.findViewById(C5857R.C5859id.layout_scale_wheel);
            m4328a(bundle, view);
            m4309c(view);
            m4307d(view);
            m4316b(view);
        }
    }

    /* renamed from: b */
    private void m4317b(@NonNull Bundle bundle) {
        Uri uri = (Uri) bundle.getParcelable(UCrop.f31313d);
        Uri uri2 = (Uri) bundle.getParcelable(UCrop.f31314e);
        m4310c(bundle);
        if (uri == null || uri2 == null) {
            this.f31277k.m4238a(m4321a(new NullPointerException(getString(C5857R.string.ucrop_error_input_data_is_absent))));
            return;
        }
        try {
            this.f31283q.m4129a(uri, uri2);
        } catch (Exception e) {
            this.f31277k.m4238a(m4321a(e));
        }
    }

    /* renamed from: c */
    private void m4310c(@NonNull Bundle bundle) {
        String string = bundle.getString(UCrop.C5880a.f31331a);
        Bitmap.CompressFormat valueOf = !TextUtils.isEmpty(string) ? Bitmap.CompressFormat.valueOf(string) : null;
        if (valueOf == null) {
            valueOf = f31261b;
        }
        this.f31272C = valueOf;
        this.f31273D = bundle.getInt(UCrop.C5880a.f31332b, 90);
        int[] intArray = bundle.getIntArray(UCrop.C5880a.f31333c);
        if (intArray != null && intArray.length == 3) {
            this.f31274E = intArray;
        }
        this.f31283q.setMaxBitmapSize(bundle.getInt(UCrop.C5880a.f31334d, 0));
        this.f31283q.setMaxScaleMultiplier(bundle.getFloat(UCrop.C5880a.f31335e, 10.0f));
        this.f31283q.setImageToWrapCropBoundsAnimDuration(bundle.getInt(UCrop.C5880a.f31336f, CropImageView.f31440b));
        this.f31284r.setFreestyleCropEnabled(bundle.getBoolean(UCrop.C5880a.f31356z, false));
        this.f31284r.setDimmedColor(bundle.getInt(UCrop.C5880a.f31337g, getResources().getColor(C5857R.color.ucrop_color_default_dimmed)));
        this.f31284r.setCircleDimmedLayer(bundle.getBoolean(UCrop.C5880a.f31338h, false));
        this.f31284r.setShowCropFrame(bundle.getBoolean(UCrop.C5880a.f31339i, true));
        this.f31284r.setCropFrameColor(bundle.getInt(UCrop.C5880a.f31340j, getResources().getColor(C5857R.color.ucrop_color_default_crop_frame)));
        this.f31284r.setCropFrameStrokeWidth(bundle.getInt(UCrop.C5880a.f31341k, getResources().getDimensionPixelSize(C5857R.dimen.ucrop_default_crop_frame_stoke_width)));
        this.f31284r.setShowCropGrid(bundle.getBoolean(UCrop.C5880a.f31342l, true));
        this.f31284r.setCropGridRowCount(bundle.getInt(UCrop.C5880a.f31343m, 2));
        this.f31284r.setCropGridColumnCount(bundle.getInt(UCrop.C5880a.f31344n, 2));
        this.f31284r.setCropGridColor(bundle.getInt(UCrop.C5880a.f31345o, getResources().getColor(C5857R.color.ucrop_color_default_crop_grid)));
        this.f31284r.setCropGridStrokeWidth(bundle.getInt(UCrop.C5880a.f31346p, getResources().getDimensionPixelSize(C5857R.dimen.ucrop_default_crop_grid_stoke_width)));
        float f = bundle.getFloat(UCrop.f31321l, 0.0f);
        float f2 = bundle.getFloat(UCrop.f31322m, 0.0f);
        int i = bundle.getInt(UCrop.C5880a.f31328A, 0);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(UCrop.C5880a.f31329B);
        if (f > 0.0f && f2 > 0.0f) {
            ViewGroup viewGroup = this.f31285s;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            this.f31283q.setTargetAspectRatio(f / f2);
        } else if (parcelableArrayList == null || i >= parcelableArrayList.size()) {
            this.f31283q.setTargetAspectRatio(0.0f);
        } else {
            this.f31283q.setTargetAspectRatio(((AspectRatio) parcelableArrayList.get(i)).m4188b() / ((AspectRatio) parcelableArrayList.get(i)).m4187c());
        }
        int i2 = bundle.getInt(UCrop.f31323n, 0);
        int i3 = bundle.getInt(UCrop.f31324o, 0);
        if (i2 > 0 && i3 > 0) {
            this.f31283q.setMaxResultImageSizeX(i2);
            this.f31283q.setMaxResultImageSizeY(i3);
        }
    }

    /* renamed from: a */
    private void m4327a(View view) {
        this.f31282p = (UCropView) view.findViewById(C5857R.C5859id.ucrop);
        this.f31283q = this.f31282p.getCropImageView();
        this.f31284r = this.f31282p.getOverlayView();
        this.f31283q.setTransformImageListener(this.f31275F);
        ((ImageView) view.findViewById(C5857R.C5859id.image_view_logo)).setColorFilter(this.f31280n, PorterDuff.Mode.SRC_ATOP);
        view.findViewById(C5857R.C5859id.ucrop_frame).setBackgroundColor(this.f31279m);
    }

    /* renamed from: b */
    private void m4316b(View view) {
        ImageView imageView = (ImageView) view.findViewById(C5857R.C5859id.image_view_state_scale);
        ImageView imageView2 = (ImageView) view.findViewById(C5857R.C5859id.image_view_state_rotate);
        ImageView imageView3 = (ImageView) view.findViewById(C5857R.C5859id.image_view_state_aspect_ratio);
        imageView.setImageDrawable(new SelectedStateListDrawable(imageView.getDrawable(), this.f31278l));
        imageView2.setImageDrawable(new SelectedStateListDrawable(imageView2.getDrawable(), this.f31278l));
        imageView3.setImageDrawable(new SelectedStateListDrawable(imageView3.getDrawable(), this.f31278l));
    }

    /* renamed from: a */
    private void m4328a(@NonNull Bundle bundle, View view) {
        int i = bundle.getInt(UCrop.C5880a.f31328A, 0);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(UCrop.C5880a.f31329B);
        if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
            i = 2;
            parcelableArrayList = new ArrayList();
            parcelableArrayList.add(new AspectRatio(null, 1.0f, 1.0f));
            parcelableArrayList.add(new AspectRatio(null, 3.0f, 4.0f));
            parcelableArrayList.add(new AspectRatio(getString(C5857R.string.ucrop_label_original).toUpperCase(), 0.0f, 0.0f));
            parcelableArrayList.add(new AspectRatio(null, 3.0f, 2.0f));
            parcelableArrayList.add(new AspectRatio(null, 16.0f, 9.0f));
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(C5857R.C5859id.layout_aspect_ratio);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        Iterator it = parcelableArrayList.iterator();
        while (it.hasNext()) {
            FrameLayout frameLayout = (FrameLayout) getLayoutInflater().inflate(C5857R.C5860layout.ucrop_aspect_ratio, (ViewGroup) null);
            frameLayout.setLayoutParams(layoutParams);
            AspectRatioTextView aspectRatioTextView = (AspectRatioTextView) frameLayout.getChildAt(0);
            aspectRatioTextView.setActiveColor(this.f31278l);
            aspectRatioTextView.setAspectRatio((AspectRatio) it.next());
            linearLayout.addView(frameLayout);
            this.f31291y.add(frameLayout);
        }
        this.f31291y.get(i).setSelected(true);
        for (ViewGroup viewGroup : this.f31291y) {
            viewGroup.setOnClickListener(new View.OnClickListener() { // from class: com.yalantis.ucrop.UCropFragment.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    UCropFragment.this.f31283q.setTargetAspectRatio(((AspectRatioTextView) ((ViewGroup) view2).getChildAt(0)).m4104a(view2.isSelected()));
                    UCropFragment.this.f31283q.m4159b();
                    if (!view2.isSelected()) {
                        for (ViewGroup viewGroup2 : UCropFragment.this.f31291y) {
                            viewGroup2.setSelected(viewGroup2 == view2);
                        }
                    }
                }
            });
        }
    }

    /* renamed from: c */
    private void m4309c(View view) {
        this.f31292z = (TextView) view.findViewById(C5857R.C5859id.text_view_rotate);
        ((HorizontalProgressWheelView) view.findViewById(C5857R.C5859id.rotate_scroll_wheel)).setScrollingListener(new HorizontalProgressWheelView.AbstractC5900a() { // from class: com.yalantis.ucrop.UCropFragment.3
            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC5900a
            /* renamed from: a */
            public void mo4099a(float f, float f2) {
                UCropFragment.this.f31283q.m4155c(f / 42.0f);
            }

            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC5900a
            /* renamed from: a */
            public void mo4100a() {
                UCropFragment.this.f31283q.m4159b();
            }

            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC5900a
            /* renamed from: b */
            public void mo4098b() {
                UCropFragment.this.f31283q.m4167a();
            }
        });
        ((HorizontalProgressWheelView) view.findViewById(C5857R.C5859id.rotate_scroll_wheel)).setMiddleLineColor(this.f31278l);
        view.findViewById(C5857R.C5859id.wrapper_reset_rotate).setOnClickListener(new View.OnClickListener() { // from class: com.yalantis.ucrop.UCropFragment.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                UCropFragment.this.m4320b();
            }
        });
        view.findViewById(C5857R.C5859id.wrapper_rotate_by_angle).setOnClickListener(new View.OnClickListener() { // from class: com.yalantis.ucrop.UCropFragment.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                UCropFragment.this.m4331a(90);
            }
        });
    }

    /* renamed from: d */
    private void m4307d(View view) {
        this.f31270A = (TextView) view.findViewById(C5857R.C5859id.text_view_scale);
        ((HorizontalProgressWheelView) view.findViewById(C5857R.C5859id.scale_scroll_wheel)).setScrollingListener(new HorizontalProgressWheelView.AbstractC5900a() { // from class: com.yalantis.ucrop.UCropFragment.6
            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC5900a
            /* renamed from: a */
            public void mo4099a(float f, float f2) {
                if (f > 0.0f) {
                    UCropFragment.this.f31283q.m4158b(UCropFragment.this.f31283q.getCurrentScale() + (f * ((UCropFragment.this.f31283q.getMaxScale() - UCropFragment.this.f31283q.getMinScale()) / 15000.0f)));
                } else {
                    UCropFragment.this.f31283q.m4166a(UCropFragment.this.f31283q.getCurrentScale() + (f * ((UCropFragment.this.f31283q.getMaxScale() - UCropFragment.this.f31283q.getMinScale()) / 15000.0f)));
                }
            }

            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC5900a
            /* renamed from: a */
            public void mo4100a() {
                UCropFragment.this.f31283q.m4159b();
            }

            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC5900a
            /* renamed from: b */
            public void mo4098b() {
                UCropFragment.this.f31283q.m4167a();
            }
        });
        ((HorizontalProgressWheelView) view.findViewById(C5857R.C5859id.scale_scroll_wheel)).setMiddleLineColor(this.f31278l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4332a(float f) {
        TextView textView = this.f31292z;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%.1f°", Float.valueOf(f)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m4319b(float f) {
        TextView textView = this.f31270A;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%d%%", Integer.valueOf((int) (f * 100.0f))));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m4320b() {
        GestureCropImageView gestureCropImageView = this.f31283q;
        gestureCropImageView.m4155c(-gestureCropImageView.getCurrentAngle());
        this.f31283q.m4159b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4331a(int i) {
        this.f31283q.m4155c(i);
        this.f31283q.m4159b();
    }

    /* renamed from: c */
    private void m4312c() {
        if (!this.f31281o) {
            m4311c(0);
        } else if (this.f31285s.getVisibility() == 0) {
            m4318b(C5857R.C5859id.state_aspect_ratio);
        } else {
            m4318b(C5857R.C5859id.state_scale);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m4318b(@IdRes int i) {
        if (this.f31281o) {
            this.f31285s.setSelected(i == C5857R.C5859id.state_aspect_ratio);
            this.f31286t.setSelected(i == C5857R.C5859id.state_rotate);
            this.f31287u.setSelected(i == C5857R.C5859id.state_scale);
            int i2 = 8;
            this.f31288v.setVisibility(i == C5857R.C5859id.state_aspect_ratio ? 0 : 8);
            this.f31289w.setVisibility(i == C5857R.C5859id.state_rotate ? 0 : 8);
            ViewGroup viewGroup = this.f31290x;
            if (i == C5857R.C5859id.state_scale) {
                i2 = 0;
            }
            viewGroup.setVisibility(i2);
            if (i == C5857R.C5859id.state_scale) {
                m4311c(0);
            } else if (i == C5857R.C5859id.state_rotate) {
                m4311c(1);
            } else {
                m4311c(2);
            }
        }
    }

    /* renamed from: c */
    private void m4311c(int i) {
        GestureCropImageView gestureCropImageView = this.f31283q;
        int[] iArr = this.f31274E;
        boolean z = false;
        gestureCropImageView.setScaleEnabled(iArr[i] == 3 || iArr[i] == 1);
        GestureCropImageView gestureCropImageView2 = this.f31283q;
        int[] iArr2 = this.f31274E;
        if (iArr2[i] == 3 || iArr2[i] == 2) {
            z = true;
        }
        gestureCropImageView2.setRotateEnabled(z);
    }

    /* renamed from: e */
    private void m4305e(View view) {
        if (this.f31271B == null) {
            this.f31271B = new View(getContext());
            this.f31271B.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            this.f31271B.setClickable(true);
        }
        ((RelativeLayout) view.findViewById(C5857R.C5859id.ucrop_photobox)).addView(this.f31271B);
    }

    /* renamed from: a */
    public void m4333a() {
        this.f31271B.setClickable(true);
        this.f31277k.m4237a(true);
        this.f31283q.m4162a(this.f31272C, this.f31273D, new BitmapCropCallback() { // from class: com.yalantis.ucrop.UCropFragment.8
            @Override // com.yalantis.ucrop.p308a.BitmapCropCallback
            /* renamed from: a */
            public void mo4302a(@NonNull Uri uri, int i, int i2, int i3, int i4) {
                UCropFragmentCallback cVar = UCropFragment.this.f31277k;
                UCropFragment uCropFragment = UCropFragment.this;
                cVar.m4238a(uCropFragment.m4330a(uri, uCropFragment.f31283q.getTargetAspectRatio(), i, i2, i3, i4));
                UCropFragment.this.f31277k.m4237a(false);
            }

            @Override // com.yalantis.ucrop.p308a.BitmapCropCallback
            /* renamed from: a */
            public void mo4301a(@NonNull Throwable th) {
                UCropFragment.this.f31277k.m4238a(UCropFragment.this.m4321a(th));
            }
        });
    }

    /* renamed from: a */
    protected C5878a m4330a(Uri uri, float f, int i, int i2, int i3, int i4) {
        return new C5878a(-1, new Intent().putExtra(UCrop.f31314e, uri).putExtra(UCrop.f31315f, f).putExtra(UCrop.f31316g, i3).putExtra(UCrop.f31317h, i4).putExtra(UCrop.f31318i, i).putExtra(UCrop.f31319j, i2));
    }

    /* renamed from: a */
    protected C5878a m4321a(Throwable th) {
        return new C5878a(96, new Intent().putExtra(UCrop.f31320k, th));
    }

    /* renamed from: com.yalantis.ucrop.UCropFragment$a */
    /* loaded from: classes2.dex */
    public class C5878a {

        /* renamed from: a */
        public int f31301a;

        /* renamed from: b */
        public Intent f31302b;

        public C5878a(int i, Intent intent) {
            this.f31301a = i;
            this.f31302b = intent;
        }
    }
}

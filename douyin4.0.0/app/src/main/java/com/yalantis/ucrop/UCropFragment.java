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
import com.yalantis.ucrop.p337a.BitmapCropCallback;
import com.yalantis.ucrop.p339c.SelectedStateListDrawable;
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
    public static final int f34886a = 90;

    /* renamed from: b */
    public static final Bitmap.CompressFormat f34887b = Bitmap.CompressFormat.JPEG;

    /* renamed from: c */
    public static final int f34888c = 0;

    /* renamed from: d */
    public static final int f34889d = 1;

    /* renamed from: e */
    public static final int f34890e = 2;

    /* renamed from: f */
    public static final int f34891f = 3;

    /* renamed from: g */
    public static final String f34892g = "UCropFragment";

    /* renamed from: h */
    private static final int f34893h = 3;

    /* renamed from: i */
    private static final int f34894i = 15000;

    /* renamed from: j */
    private static final int f34895j = 42;

    /* renamed from: A */
    private TextView f34896A;

    /* renamed from: B */
    private View f34897B;

    /* renamed from: k */
    private UCropFragmentCallback f34903k;

    /* renamed from: l */
    private int f34904l;
    @ColorInt

    /* renamed from: m */
    private int f34905m;

    /* renamed from: n */
    private int f34906n;

    /* renamed from: o */
    private boolean f34907o;

    /* renamed from: p */
    private UCropView f34908p;

    /* renamed from: q */
    private GestureCropImageView f34909q;

    /* renamed from: r */
    private OverlayView f34910r;

    /* renamed from: s */
    private ViewGroup f34911s;

    /* renamed from: t */
    private ViewGroup f34912t;

    /* renamed from: u */
    private ViewGroup f34913u;

    /* renamed from: v */
    private ViewGroup f34914v;

    /* renamed from: w */
    private ViewGroup f34915w;

    /* renamed from: x */
    private ViewGroup f34916x;

    /* renamed from: z */
    private TextView f34918z;

    /* renamed from: y */
    private List<ViewGroup> f34917y = new ArrayList();

    /* renamed from: C */
    private Bitmap.CompressFormat f34898C = f34887b;

    /* renamed from: D */
    private int f34899D = 90;

    /* renamed from: E */
    private int[] f34900E = {1, 2, 3};

    /* renamed from: F */
    private TransformImageView.AbstractC6967a f34901F = new TransformImageView.AbstractC6967a() { // from class: com.yalantis.ucrop.UCropFragment.1
        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC6967a
        /* renamed from: a */
        public void mo4043a(float f) {
            UCropFragment.this.m4259a(f);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC6967a
        /* renamed from: b */
        public void mo4041b(float f) {
            UCropFragment.this.m4246b(f);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC6967a
        /* renamed from: a */
        public void mo4044a() {
            UCropFragment.this.f34908p.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            UCropFragment.this.f34897B.setClickable(false);
            UCropFragment.this.f34903k.m4164a(false);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC6967a
        /* renamed from: a */
        public void mo4042a(@NonNull Exception exc) {
            UCropFragment.this.f34903k.m4165a(UCropFragment.this.m4248a(exc));
        }
    };

    /* renamed from: G */
    private final View.OnClickListener f34902G = new View.OnClickListener() { // from class: com.yalantis.ucrop.UCropFragment.7
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!view.isSelected()) {
                UCropFragment.this.m4245b(view.getId());
            }
        }
    };

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface GestureTypes {
    }

    /* renamed from: a */
    public static UCropFragment m4256a(Bundle bundle) {
        UCropFragment uCropFragment = new UCropFragment();
        uCropFragment.setArguments(bundle);
        return uCropFragment;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            this.f34903k = (UCropFragmentCallback) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context.toString() + " must implement UCropFragmentCallback");
        }
    }

    /* renamed from: a */
    public void m4249a(UCropFragmentCallback cVar) {
        this.f34903k = cVar;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View inflate = layoutInflater.inflate(C6927R.C6930layout.ucrop_fragment_photobox, viewGroup, false);
        Bundle arguments = getArguments();
        m4253a(inflate, arguments);
        m4244b(arguments);
        m4239c();
        m4232e(inflate);
        return inflate;
    }

    /* renamed from: a */
    public void m4253a(View view, Bundle bundle) {
        this.f34904l = bundle.getInt(UCrop.C6950a.f34975s, ContextCompat.m39724c(getContext(), C6927R.color.ucrop_color_widget_active));
        this.f34906n = bundle.getInt(UCrop.C6950a.f34980x, ContextCompat.m39724c(getContext(), C6927R.color.ucrop_color_default_logo));
        this.f34907o = !bundle.getBoolean(UCrop.C6950a.f34981y, false);
        this.f34905m = bundle.getInt(UCrop.C6950a.f34956C, ContextCompat.m39724c(getContext(), C6927R.color.ucrop_color_crop_background));
        m4254a(view);
        this.f34903k.m4164a(true);
        if (this.f34907o) {
            View.inflate(getContext(), C6927R.C6930layout.ucrop_controls, (ViewGroup) view.findViewById(C6927R.C6929id.ucrop_photobox));
            this.f34911s = (ViewGroup) view.findViewById(C6927R.C6929id.state_aspect_ratio);
            this.f34911s.setOnClickListener(this.f34902G);
            this.f34912t = (ViewGroup) view.findViewById(C6927R.C6929id.state_rotate);
            this.f34912t.setOnClickListener(this.f34902G);
            this.f34913u = (ViewGroup) view.findViewById(C6927R.C6929id.state_scale);
            this.f34913u.setOnClickListener(this.f34902G);
            this.f34914v = (ViewGroup) view.findViewById(C6927R.C6929id.layout_aspect_ratio);
            this.f34915w = (ViewGroup) view.findViewById(C6927R.C6929id.layout_rotate_wheel);
            this.f34916x = (ViewGroup) view.findViewById(C6927R.C6929id.layout_scale_wheel);
            m4255a(bundle, view);
            m4236c(view);
            m4234d(view);
            m4243b(view);
        }
    }

    /* renamed from: b */
    private void m4244b(@NonNull Bundle bundle) {
        Uri uri = (Uri) bundle.getParcelable(UCrop.f34939d);
        Uri uri2 = (Uri) bundle.getParcelable(UCrop.f34940e);
        m4237c(bundle);
        if (uri == null || uri2 == null) {
            this.f34903k.m4165a(m4248a(new NullPointerException(getString(C6927R.string.ucrop_error_input_data_is_absent))));
            return;
        }
        try {
            this.f34909q.m4056a(uri, uri2);
        } catch (Exception e) {
            this.f34903k.m4165a(m4248a(e));
        }
    }

    /* renamed from: c */
    private void m4237c(@NonNull Bundle bundle) {
        String string = bundle.getString(UCrop.C6950a.f34957a);
        Bitmap.CompressFormat valueOf = !TextUtils.isEmpty(string) ? Bitmap.CompressFormat.valueOf(string) : null;
        if (valueOf == null) {
            valueOf = f34887b;
        }
        this.f34898C = valueOf;
        this.f34899D = bundle.getInt(UCrop.C6950a.f34958b, 90);
        int[] intArray = bundle.getIntArray(UCrop.C6950a.f34959c);
        if (intArray != null && intArray.length == 3) {
            this.f34900E = intArray;
        }
        this.f34909q.setMaxBitmapSize(bundle.getInt(UCrop.C6950a.f34960d, 0));
        this.f34909q.setMaxScaleMultiplier(bundle.getFloat(UCrop.C6950a.f34961e, 10.0f));
        this.f34909q.setImageToWrapCropBoundsAnimDuration(bundle.getInt(UCrop.C6950a.f34962f, CropImageView.f35066b));
        this.f34910r.setFreestyleCropEnabled(bundle.getBoolean(UCrop.C6950a.f34982z, false));
        this.f34910r.setDimmedColor(bundle.getInt(UCrop.C6950a.f34963g, getResources().getColor(C6927R.color.ucrop_color_default_dimmed)));
        this.f34910r.setCircleDimmedLayer(bundle.getBoolean(UCrop.C6950a.f34964h, false));
        this.f34910r.setShowCropFrame(bundle.getBoolean(UCrop.C6950a.f34965i, true));
        this.f34910r.setCropFrameColor(bundle.getInt(UCrop.C6950a.f34966j, getResources().getColor(C6927R.color.ucrop_color_default_crop_frame)));
        this.f34910r.setCropFrameStrokeWidth(bundle.getInt(UCrop.C6950a.f34967k, getResources().getDimensionPixelSize(C6927R.dimen.ucrop_default_crop_frame_stoke_width)));
        this.f34910r.setShowCropGrid(bundle.getBoolean(UCrop.C6950a.f34968l, true));
        this.f34910r.setCropGridRowCount(bundle.getInt(UCrop.C6950a.f34969m, 2));
        this.f34910r.setCropGridColumnCount(bundle.getInt(UCrop.C6950a.f34970n, 2));
        this.f34910r.setCropGridColor(bundle.getInt(UCrop.C6950a.f34971o, getResources().getColor(C6927R.color.ucrop_color_default_crop_grid)));
        this.f34910r.setCropGridStrokeWidth(bundle.getInt(UCrop.C6950a.f34972p, getResources().getDimensionPixelSize(C6927R.dimen.ucrop_default_crop_grid_stoke_width)));
        float f = bundle.getFloat(UCrop.f34947l, 0.0f);
        float f2 = bundle.getFloat(UCrop.f34948m, 0.0f);
        int i = bundle.getInt(UCrop.C6950a.f34954A, 0);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(UCrop.C6950a.f34955B);
        if (f > 0.0f && f2 > 0.0f) {
            ViewGroup viewGroup = this.f34911s;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            this.f34909q.setTargetAspectRatio(f / f2);
        } else if (parcelableArrayList == null || i >= parcelableArrayList.size()) {
            this.f34909q.setTargetAspectRatio(0.0f);
        } else {
            this.f34909q.setTargetAspectRatio(((AspectRatio) parcelableArrayList.get(i)).m4115b() / ((AspectRatio) parcelableArrayList.get(i)).m4114c());
        }
        int i2 = bundle.getInt(UCrop.f34949n, 0);
        int i3 = bundle.getInt(UCrop.f34950o, 0);
        if (i2 > 0 && i3 > 0) {
            this.f34909q.setMaxResultImageSizeX(i2);
            this.f34909q.setMaxResultImageSizeY(i3);
        }
    }

    /* renamed from: a */
    private void m4254a(View view) {
        this.f34908p = (UCropView) view.findViewById(C6927R.C6929id.ucrop);
        this.f34909q = this.f34908p.getCropImageView();
        this.f34910r = this.f34908p.getOverlayView();
        this.f34909q.setTransformImageListener(this.f34901F);
        ((ImageView) view.findViewById(C6927R.C6929id.image_view_logo)).setColorFilter(this.f34906n, PorterDuff.Mode.SRC_ATOP);
        view.findViewById(C6927R.C6929id.ucrop_frame).setBackgroundColor(this.f34905m);
    }

    /* renamed from: b */
    private void m4243b(View view) {
        ImageView imageView = (ImageView) view.findViewById(C6927R.C6929id.image_view_state_scale);
        ImageView imageView2 = (ImageView) view.findViewById(C6927R.C6929id.image_view_state_rotate);
        ImageView imageView3 = (ImageView) view.findViewById(C6927R.C6929id.image_view_state_aspect_ratio);
        imageView.setImageDrawable(new SelectedStateListDrawable(imageView.getDrawable(), this.f34904l));
        imageView2.setImageDrawable(new SelectedStateListDrawable(imageView2.getDrawable(), this.f34904l));
        imageView3.setImageDrawable(new SelectedStateListDrawable(imageView3.getDrawable(), this.f34904l));
    }

    /* renamed from: a */
    private void m4255a(@NonNull Bundle bundle, View view) {
        int i = bundle.getInt(UCrop.C6950a.f34954A, 0);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(UCrop.C6950a.f34955B);
        if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
            i = 2;
            parcelableArrayList = new ArrayList();
            parcelableArrayList.add(new AspectRatio(null, 1.0f, 1.0f));
            parcelableArrayList.add(new AspectRatio(null, 3.0f, 4.0f));
            parcelableArrayList.add(new AspectRatio(getString(C6927R.string.ucrop_label_original).toUpperCase(), 0.0f, 0.0f));
            parcelableArrayList.add(new AspectRatio(null, 3.0f, 2.0f));
            parcelableArrayList.add(new AspectRatio(null, 16.0f, 9.0f));
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(C6927R.C6929id.layout_aspect_ratio);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        Iterator it = parcelableArrayList.iterator();
        while (it.hasNext()) {
            FrameLayout frameLayout = (FrameLayout) getLayoutInflater().inflate(C6927R.C6930layout.ucrop_aspect_ratio, (ViewGroup) null);
            frameLayout.setLayoutParams(layoutParams);
            AspectRatioTextView aspectRatioTextView = (AspectRatioTextView) frameLayout.getChildAt(0);
            aspectRatioTextView.setActiveColor(this.f34904l);
            aspectRatioTextView.setAspectRatio((AspectRatio) it.next());
            linearLayout.addView(frameLayout);
            this.f34917y.add(frameLayout);
        }
        this.f34917y.get(i).setSelected(true);
        for (ViewGroup viewGroup : this.f34917y) {
            viewGroup.setOnClickListener(new View.OnClickListener() { // from class: com.yalantis.ucrop.UCropFragment.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    UCropFragment.this.f34909q.setTargetAspectRatio(((AspectRatioTextView) ((ViewGroup) view2).getChildAt(0)).m4031a(view2.isSelected()));
                    UCropFragment.this.f34909q.m4086b();
                    if (!view2.isSelected()) {
                        for (ViewGroup viewGroup2 : UCropFragment.this.f34917y) {
                            viewGroup2.setSelected(viewGroup2 == view2);
                        }
                    }
                }
            });
        }
    }

    /* renamed from: c */
    private void m4236c(View view) {
        this.f34918z = (TextView) view.findViewById(C6927R.C6929id.text_view_rotate);
        ((HorizontalProgressWheelView) view.findViewById(C6927R.C6929id.rotate_scroll_wheel)).setScrollingListener(new HorizontalProgressWheelView.AbstractC6970a() { // from class: com.yalantis.ucrop.UCropFragment.3
            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6970a
            /* renamed from: a */
            public void mo4026a(float f, float f2) {
                UCropFragment.this.f34909q.m4082c(f / 42.0f);
            }

            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6970a
            /* renamed from: a */
            public void mo4027a() {
                UCropFragment.this.f34909q.m4086b();
            }

            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6970a
            /* renamed from: b */
            public void mo4025b() {
                UCropFragment.this.f34909q.m4094a();
            }
        });
        ((HorizontalProgressWheelView) view.findViewById(C6927R.C6929id.rotate_scroll_wheel)).setMiddleLineColor(this.f34904l);
        view.findViewById(C6927R.C6929id.wrapper_reset_rotate).setOnClickListener(new View.OnClickListener() { // from class: com.yalantis.ucrop.UCropFragment.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                UCropFragment.this.m4247b();
            }
        });
        view.findViewById(C6927R.C6929id.wrapper_rotate_by_angle).setOnClickListener(new View.OnClickListener() { // from class: com.yalantis.ucrop.UCropFragment.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                UCropFragment.this.m4258a(90);
            }
        });
    }

    /* renamed from: d */
    private void m4234d(View view) {
        this.f34896A = (TextView) view.findViewById(C6927R.C6929id.text_view_scale);
        ((HorizontalProgressWheelView) view.findViewById(C6927R.C6929id.scale_scroll_wheel)).setScrollingListener(new HorizontalProgressWheelView.AbstractC6970a() { // from class: com.yalantis.ucrop.UCropFragment.6
            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6970a
            /* renamed from: a */
            public void mo4026a(float f, float f2) {
                if (f > 0.0f) {
                    UCropFragment.this.f34909q.m4085b(UCropFragment.this.f34909q.getCurrentScale() + (f * ((UCropFragment.this.f34909q.getMaxScale() - UCropFragment.this.f34909q.getMinScale()) / 15000.0f)));
                } else {
                    UCropFragment.this.f34909q.m4093a(UCropFragment.this.f34909q.getCurrentScale() + (f * ((UCropFragment.this.f34909q.getMaxScale() - UCropFragment.this.f34909q.getMinScale()) / 15000.0f)));
                }
            }

            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6970a
            /* renamed from: a */
            public void mo4027a() {
                UCropFragment.this.f34909q.m4086b();
            }

            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6970a
            /* renamed from: b */
            public void mo4025b() {
                UCropFragment.this.f34909q.m4094a();
            }
        });
        ((HorizontalProgressWheelView) view.findViewById(C6927R.C6929id.scale_scroll_wheel)).setMiddleLineColor(this.f34904l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4259a(float f) {
        TextView textView = this.f34918z;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%.1f°", Float.valueOf(f)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m4246b(float f) {
        TextView textView = this.f34896A;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%d%%", Integer.valueOf((int) (f * 100.0f))));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m4247b() {
        GestureCropImageView gestureCropImageView = this.f34909q;
        gestureCropImageView.m4082c(-gestureCropImageView.getCurrentAngle());
        this.f34909q.m4086b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4258a(int i) {
        this.f34909q.m4082c(i);
        this.f34909q.m4086b();
    }

    /* renamed from: c */
    private void m4239c() {
        if (!this.f34907o) {
            m4238c(0);
        } else if (this.f34911s.getVisibility() == 0) {
            m4245b(C6927R.C6929id.state_aspect_ratio);
        } else {
            m4245b(C6927R.C6929id.state_scale);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m4245b(@IdRes int i) {
        if (this.f34907o) {
            this.f34911s.setSelected(i == C6927R.C6929id.state_aspect_ratio);
            this.f34912t.setSelected(i == C6927R.C6929id.state_rotate);
            this.f34913u.setSelected(i == C6927R.C6929id.state_scale);
            int i2 = 8;
            this.f34914v.setVisibility(i == C6927R.C6929id.state_aspect_ratio ? 0 : 8);
            this.f34915w.setVisibility(i == C6927R.C6929id.state_rotate ? 0 : 8);
            ViewGroup viewGroup = this.f34916x;
            if (i == C6927R.C6929id.state_scale) {
                i2 = 0;
            }
            viewGroup.setVisibility(i2);
            if (i == C6927R.C6929id.state_scale) {
                m4238c(0);
            } else if (i == C6927R.C6929id.state_rotate) {
                m4238c(1);
            } else {
                m4238c(2);
            }
        }
    }

    /* renamed from: c */
    private void m4238c(int i) {
        GestureCropImageView gestureCropImageView = this.f34909q;
        int[] iArr = this.f34900E;
        boolean z = false;
        gestureCropImageView.setScaleEnabled(iArr[i] == 3 || iArr[i] == 1);
        GestureCropImageView gestureCropImageView2 = this.f34909q;
        int[] iArr2 = this.f34900E;
        if (iArr2[i] == 3 || iArr2[i] == 2) {
            z = true;
        }
        gestureCropImageView2.setRotateEnabled(z);
    }

    /* renamed from: e */
    private void m4232e(View view) {
        if (this.f34897B == null) {
            this.f34897B = new View(getContext());
            this.f34897B.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            this.f34897B.setClickable(true);
        }
        ((RelativeLayout) view.findViewById(C6927R.C6929id.ucrop_photobox)).addView(this.f34897B);
    }

    /* renamed from: a */
    public void m4260a() {
        this.f34897B.setClickable(true);
        this.f34903k.m4164a(true);
        this.f34909q.m4089a(this.f34898C, this.f34899D, new BitmapCropCallback() { // from class: com.yalantis.ucrop.UCropFragment.8
            @Override // com.yalantis.ucrop.p337a.BitmapCropCallback
            /* renamed from: a */
            public void mo4229a(@NonNull Uri uri, int i, int i2, int i3, int i4) {
                UCropFragmentCallback cVar = UCropFragment.this.f34903k;
                UCropFragment uCropFragment = UCropFragment.this;
                cVar.m4165a(uCropFragment.m4257a(uri, uCropFragment.f34909q.getTargetAspectRatio(), i, i2, i3, i4));
                UCropFragment.this.f34903k.m4164a(false);
            }

            @Override // com.yalantis.ucrop.p337a.BitmapCropCallback
            /* renamed from: a */
            public void mo4228a(@NonNull Throwable th) {
                UCropFragment.this.f34903k.m4165a(UCropFragment.this.m4248a(th));
            }
        });
    }

    /* renamed from: a */
    protected C6948a m4257a(Uri uri, float f, int i, int i2, int i3, int i4) {
        return new C6948a(-1, new Intent().putExtra(UCrop.f34940e, uri).putExtra(UCrop.f34941f, f).putExtra(UCrop.f34942g, i3).putExtra(UCrop.f34943h, i4).putExtra(UCrop.f34944i, i).putExtra(UCrop.f34945j, i2));
    }

    /* renamed from: a */
    protected C6948a m4248a(Throwable th) {
        return new C6948a(96, new Intent().putExtra(UCrop.f34946k, th));
    }

    /* renamed from: com.yalantis.ucrop.UCropFragment$a */
    /* loaded from: classes2.dex */
    public class C6948a {

        /* renamed from: a */
        public int f34927a;

        /* renamed from: b */
        public Intent f34928b;

        public C6948a(int i, Intent intent) {
            this.f34927a = i;
            this.f34928b = intent;
        }
    }
}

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
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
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
public class UCropActivity extends AppCompatActivity {

    /* renamed from: a */
    public static final int f34839a = 90;

    /* renamed from: b */
    public static final Bitmap.CompressFormat f34840b = Bitmap.CompressFormat.JPEG;

    /* renamed from: c */
    public static final int f34841c = 0;

    /* renamed from: d */
    public static final int f34842d = 1;

    /* renamed from: e */
    public static final int f34843e = 2;

    /* renamed from: f */
    public static final int f34844f = 3;

    /* renamed from: g */
    private static final String f34845g = "UCropActivity";

    /* renamed from: h */
    private static final int f34846h = 3;

    /* renamed from: i */
    private static final int f34847i = 15000;

    /* renamed from: j */
    private static final int f34848j = 42;

    /* renamed from: A */
    private ViewGroup f34849A;

    /* renamed from: B */
    private ViewGroup f34850B;

    /* renamed from: C */
    private ViewGroup f34851C;

    /* renamed from: D */
    private ViewGroup f34852D;

    /* renamed from: F */
    private TextView f34854F;

    /* renamed from: G */
    private TextView f34855G;

    /* renamed from: H */
    private View f34856H;

    /* renamed from: k */
    private String f34862k;

    /* renamed from: l */
    private int f34863l;

    /* renamed from: m */
    private int f34864m;

    /* renamed from: n */
    private int f34865n;

    /* renamed from: o */
    private int f34866o;
    @ColorInt

    /* renamed from: p */
    private int f34867p;
    @DrawableRes

    /* renamed from: q */
    private int f34868q;
    @DrawableRes

    /* renamed from: r */
    private int f34869r;

    /* renamed from: s */
    private int f34870s;

    /* renamed from: t */
    private boolean f34871t;

    /* renamed from: v */
    private UCropView f34873v;

    /* renamed from: w */
    private GestureCropImageView f34874w;

    /* renamed from: x */
    private OverlayView f34875x;

    /* renamed from: y */
    private ViewGroup f34876y;

    /* renamed from: z */
    private ViewGroup f34877z;

    /* renamed from: u */
    private boolean f34872u = true;

    /* renamed from: E */
    private List<ViewGroup> f34853E = new ArrayList();

    /* renamed from: I */
    private Bitmap.CompressFormat f34857I = f34840b;

    /* renamed from: J */
    private int f34858J = 90;

    /* renamed from: K */
    private int[] f34859K = {1, 2, 3};

    /* renamed from: L */
    private TransformImageView.AbstractC6967a f34860L = new TransformImageView.AbstractC6967a() { // from class: com.yalantis.ucrop.UCropActivity.1
        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC6967a
        /* renamed from: a */
        public void mo4043a(float f) {
            UCropActivity.this.m4290a(f);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC6967a
        /* renamed from: b */
        public void mo4041b(float f) {
            UCropActivity.this.m4280b(f);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC6967a
        /* renamed from: a */
        public void mo4044a() {
            UCropActivity.this.f34873v.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            UCropActivity.this.f34856H.setClickable(false);
            UCropActivity.this.f34872u = false;
            UCropActivity.this.supportInvalidateOptionsMenu();
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC6967a
        /* renamed from: a */
        public void mo4042a(@NonNull Exception exc) {
            UCropActivity.this.m4282a(exc);
            UCropActivity.this.finish();
        }
    };

    /* renamed from: M */
    private final View.OnClickListener f34861M = new View.OnClickListener() { // from class: com.yalantis.ucrop.UCropActivity.7
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!view.isSelected()) {
                UCropActivity.this.m4273c(view.getId());
            }
        }
    };

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface GestureTypes {
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C6927R.C6930layout.ucrop_activity_photobox);
        Intent intent = getIntent();
        m4272c(intent);
        m4288a(intent);
        m4262h();
        m4261i();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C6927R.C6931menu.ucrop_menu_activity, menu);
        MenuItem findItem = menu.findItem(C6927R.C6929id.menu_loader);
        Drawable icon = findItem.getIcon();
        if (icon != null) {
            try {
                icon.mutate();
                icon.setColorFilter(this.f34866o, PorterDuff.Mode.SRC_ATOP);
                findItem.setIcon(icon);
            } catch (IllegalStateException e) {
                Log.i(f34845g, String.format("%s - %s", e.getMessage(), getString(C6927R.string.ucrop_mutate_exception_hint)));
            }
            ((Animatable) findItem.getIcon()).start();
        }
        MenuItem findItem2 = menu.findItem(C6927R.C6929id.menu_crop);
        Drawable a = ContextCompat.m39737a(this, this.f34869r);
        if (a != null) {
            a.mutate();
            a.setColorFilter(this.f34866o, PorterDuff.Mode.SRC_ATOP);
            findItem2.setIcon(a);
        }
        return true;
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        menu.findItem(C6927R.C6929id.menu_crop).setVisible(!this.f34872u);
        menu.findItem(C6927R.C6929id.menu_loader).setVisible(this.f34872u);
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == C6927R.C6929id.menu_crop) {
            m4291a();
        } else if (menuItem.getItemId() == 16908332) {
            onBackPressed();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        GestureCropImageView gestureCropImageView = this.f34874w;
        if (gestureCropImageView != null) {
            gestureCropImageView.m4094a();
        }
    }

    /* renamed from: a */
    private void m4288a(@NonNull Intent intent) {
        Uri uri = (Uri) intent.getParcelableExtra(UCrop.f34939d);
        Uri uri2 = (Uri) intent.getParcelableExtra(UCrop.f34940e);
        m4278b(intent);
        if (uri == null || uri2 == null) {
            m4282a(new NullPointerException(getString(C6927R.string.ucrop_error_input_data_is_absent)));
            finish();
            return;
        }
        try {
            this.f34874w.m4056a(uri, uri2);
        } catch (Exception e) {
            m4282a(e);
            finish();
        }
    }

    /* renamed from: b */
    private void m4278b(@NonNull Intent intent) {
        String stringExtra = intent.getStringExtra(UCrop.C6950a.f34957a);
        Bitmap.CompressFormat valueOf = !TextUtils.isEmpty(stringExtra) ? Bitmap.CompressFormat.valueOf(stringExtra) : null;
        if (valueOf == null) {
            valueOf = f34840b;
        }
        this.f34857I = valueOf;
        this.f34858J = intent.getIntExtra(UCrop.C6950a.f34958b, 90);
        int[] intArrayExtra = intent.getIntArrayExtra(UCrop.C6950a.f34959c);
        if (intArrayExtra != null && intArrayExtra.length == 3) {
            this.f34859K = intArrayExtra;
        }
        this.f34874w.setMaxBitmapSize(intent.getIntExtra(UCrop.C6950a.f34960d, 0));
        this.f34874w.setMaxScaleMultiplier(intent.getFloatExtra(UCrop.C6950a.f34961e, 10.0f));
        this.f34874w.setImageToWrapCropBoundsAnimDuration(intent.getIntExtra(UCrop.C6950a.f34962f, CropImageView.f35066b));
        this.f34875x.setFreestyleCropEnabled(intent.getBooleanExtra(UCrop.C6950a.f34982z, false));
        this.f34875x.setDimmedColor(intent.getIntExtra(UCrop.C6950a.f34963g, getResources().getColor(C6927R.color.ucrop_color_default_dimmed)));
        this.f34875x.setCircleDimmedLayer(intent.getBooleanExtra(UCrop.C6950a.f34964h, false));
        this.f34875x.setShowCropFrame(intent.getBooleanExtra(UCrop.C6950a.f34965i, true));
        this.f34875x.setCropFrameColor(intent.getIntExtra(UCrop.C6950a.f34966j, getResources().getColor(C6927R.color.ucrop_color_default_crop_frame)));
        this.f34875x.setCropFrameStrokeWidth(intent.getIntExtra(UCrop.C6950a.f34967k, getResources().getDimensionPixelSize(C6927R.dimen.ucrop_default_crop_frame_stoke_width)));
        this.f34875x.setShowCropGrid(intent.getBooleanExtra(UCrop.C6950a.f34968l, true));
        this.f34875x.setCropGridRowCount(intent.getIntExtra(UCrop.C6950a.f34969m, 2));
        this.f34875x.setCropGridColumnCount(intent.getIntExtra(UCrop.C6950a.f34970n, 2));
        this.f34875x.setCropGridColor(intent.getIntExtra(UCrop.C6950a.f34971o, getResources().getColor(C6927R.color.ucrop_color_default_crop_grid)));
        this.f34875x.setCropGridStrokeWidth(intent.getIntExtra(UCrop.C6950a.f34972p, getResources().getDimensionPixelSize(C6927R.dimen.ucrop_default_crop_grid_stoke_width)));
        float floatExtra = intent.getFloatExtra(UCrop.f34947l, 0.0f);
        float floatExtra2 = intent.getFloatExtra(UCrop.f34948m, 0.0f);
        int intExtra = intent.getIntExtra(UCrop.C6950a.f34954A, 0);
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(UCrop.C6950a.f34955B);
        if (floatExtra > 0.0f && floatExtra2 > 0.0f) {
            ViewGroup viewGroup = this.f34876y;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            this.f34874w.setTargetAspectRatio(floatExtra / floatExtra2);
        } else if (parcelableArrayListExtra == null || intExtra >= parcelableArrayListExtra.size()) {
            this.f34874w.setTargetAspectRatio(0.0f);
        } else {
            this.f34874w.setTargetAspectRatio(((AspectRatio) parcelableArrayListExtra.get(intExtra)).m4115b() / ((AspectRatio) parcelableArrayListExtra.get(intExtra)).m4114c());
        }
        int intExtra2 = intent.getIntExtra(UCrop.f34949n, 0);
        int intExtra3 = intent.getIntExtra(UCrop.f34950o, 0);
        if (intExtra2 > 0 && intExtra3 > 0) {
            this.f34874w.setMaxResultImageSizeX(intExtra2);
            this.f34874w.setMaxResultImageSizeY(intExtra3);
        }
    }

    /* renamed from: c */
    private void m4272c(@NonNull Intent intent) {
        this.f34864m = intent.getIntExtra(UCrop.C6950a.f34974r, ContextCompat.m39724c(this, C6927R.color.ucrop_color_statusbar));
        this.f34863l = intent.getIntExtra(UCrop.C6950a.f34973q, ContextCompat.m39724c(this, C6927R.color.ucrop_color_toolbar));
        this.f34865n = intent.getIntExtra(UCrop.C6950a.f34975s, ContextCompat.m39724c(this, C6927R.color.ucrop_color_widget_active));
        this.f34866o = intent.getIntExtra(UCrop.C6950a.f34976t, ContextCompat.m39724c(this, C6927R.color.ucrop_color_toolbar_widget));
        this.f34868q = intent.getIntExtra(UCrop.C6950a.f34978v, C6927R.C6928drawable.ucrop_ic_cross);
        this.f34869r = intent.getIntExtra(UCrop.C6950a.f34979w, C6927R.C6928drawable.ucrop_ic_done);
        this.f34862k = intent.getStringExtra(UCrop.C6950a.f34977u);
        String str = this.f34862k;
        if (str == null) {
            str = getResources().getString(C6927R.string.ucrop_label_edit_photo);
        }
        this.f34862k = str;
        this.f34870s = intent.getIntExtra(UCrop.C6950a.f34980x, ContextCompat.m39724c(this, C6927R.color.ucrop_color_default_logo));
        this.f34871t = !intent.getBooleanExtra(UCrop.C6950a.f34981y, false);
        this.f34867p = intent.getIntExtra(UCrop.C6950a.f34956C, ContextCompat.m39724c(this, C6927R.color.ucrop_color_crop_background));
        m4281b();
        m4274c();
        if (this.f34871t) {
            View.inflate(this, C6927R.C6930layout.ucrop_controls, (ViewGroup) findViewById(C6927R.C6929id.ucrop_photobox));
            this.f34876y = (ViewGroup) findViewById(C6927R.C6929id.state_aspect_ratio);
            this.f34876y.setOnClickListener(this.f34861M);
            this.f34877z = (ViewGroup) findViewById(C6927R.C6929id.state_rotate);
            this.f34877z.setOnClickListener(this.f34861M);
            this.f34849A = (ViewGroup) findViewById(C6927R.C6929id.state_scale);
            this.f34849A.setOnClickListener(this.f34861M);
            this.f34850B = (ViewGroup) findViewById(C6927R.C6929id.layout_aspect_ratio);
            this.f34851C = (ViewGroup) findViewById(C6927R.C6929id.layout_rotate_wheel);
            this.f34852D = (ViewGroup) findViewById(C6927R.C6929id.layout_scale_wheel);
            m4268d(intent);
            m4266e();
            m4264f();
            m4270d();
        }
    }

    /* renamed from: b */
    private void m4281b() {
        m4289a(this.f34864m);
        Toolbar toolbar = (Toolbar) findViewById(C6927R.C6929id.toolbar);
        toolbar.setBackgroundColor(this.f34863l);
        toolbar.setTitleTextColor(this.f34866o);
        TextView textView = (TextView) toolbar.findViewById(C6927R.C6929id.toolbar_title);
        textView.setTextColor(this.f34866o);
        textView.setText(this.f34862k);
        Drawable mutate = ContextCompat.m39737a(this, this.f34868q).mutate();
        mutate.setColorFilter(this.f34866o, PorterDuff.Mode.SRC_ATOP);
        toolbar.setNavigationIcon(mutate);
        setSupportActionBar(toolbar);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.mo43510d(false);
        }
    }

    /* renamed from: c */
    private void m4274c() {
        this.f34873v = (UCropView) findViewById(C6927R.C6929id.ucrop);
        this.f34874w = this.f34873v.getCropImageView();
        this.f34875x = this.f34873v.getOverlayView();
        this.f34874w.setTransformImageListener(this.f34860L);
        ((ImageView) findViewById(C6927R.C6929id.image_view_logo)).setColorFilter(this.f34870s, PorterDuff.Mode.SRC_ATOP);
        findViewById(C6927R.C6929id.ucrop_frame).setBackgroundColor(this.f34867p);
    }

    /* renamed from: d */
    private void m4270d() {
        ImageView imageView = (ImageView) findViewById(C6927R.C6929id.image_view_state_scale);
        ImageView imageView2 = (ImageView) findViewById(C6927R.C6929id.image_view_state_rotate);
        ImageView imageView3 = (ImageView) findViewById(C6927R.C6929id.image_view_state_aspect_ratio);
        imageView.setImageDrawable(new SelectedStateListDrawable(imageView.getDrawable(), this.f34865n));
        imageView2.setImageDrawable(new SelectedStateListDrawable(imageView2.getDrawable(), this.f34865n));
        imageView3.setImageDrawable(new SelectedStateListDrawable(imageView3.getDrawable(), this.f34865n));
    }

    @TargetApi(21)
    /* renamed from: a */
    private void m4289a(@ColorInt int i) {
        Window window;
        if (Build.VERSION.SDK_INT >= 21 && (window = getWindow()) != null) {
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(i);
        }
    }

    /* renamed from: d */
    private void m4268d(@NonNull Intent intent) {
        int intExtra = intent.getIntExtra(UCrop.C6950a.f34954A, 0);
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(UCrop.C6950a.f34955B);
        if (parcelableArrayListExtra == null || parcelableArrayListExtra.isEmpty()) {
            intExtra = 2;
            parcelableArrayListExtra = new ArrayList();
            parcelableArrayListExtra.add(new AspectRatio(null, 1.0f, 1.0f));
            parcelableArrayListExtra.add(new AspectRatio(null, 3.0f, 4.0f));
            parcelableArrayListExtra.add(new AspectRatio(getString(C6927R.string.ucrop_label_original).toUpperCase(), 0.0f, 0.0f));
            parcelableArrayListExtra.add(new AspectRatio(null, 3.0f, 2.0f));
            parcelableArrayListExtra.add(new AspectRatio(null, 16.0f, 9.0f));
        }
        LinearLayout linearLayout = (LinearLayout) findViewById(C6927R.C6929id.layout_aspect_ratio);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        Iterator it = parcelableArrayListExtra.iterator();
        while (it.hasNext()) {
            FrameLayout frameLayout = (FrameLayout) getLayoutInflater().inflate(C6927R.C6930layout.ucrop_aspect_ratio, (ViewGroup) null);
            frameLayout.setLayoutParams(layoutParams);
            AspectRatioTextView aspectRatioTextView = (AspectRatioTextView) frameLayout.getChildAt(0);
            aspectRatioTextView.setActiveColor(this.f34865n);
            aspectRatioTextView.setAspectRatio((AspectRatio) it.next());
            linearLayout.addView(frameLayout);
            this.f34853E.add(frameLayout);
        }
        this.f34853E.get(intExtra).setSelected(true);
        for (ViewGroup viewGroup : this.f34853E) {
            viewGroup.setOnClickListener(new View.OnClickListener() { // from class: com.yalantis.ucrop.UCropActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    UCropActivity.this.f34874w.setTargetAspectRatio(((AspectRatioTextView) ((ViewGroup) view).getChildAt(0)).m4031a(view.isSelected()));
                    UCropActivity.this.f34874w.m4086b();
                    if (!view.isSelected()) {
                        for (ViewGroup viewGroup2 : UCropActivity.this.f34853E) {
                            viewGroup2.setSelected(viewGroup2 == view);
                        }
                    }
                }
            });
        }
    }

    /* renamed from: e */
    private void m4266e() {
        this.f34854F = (TextView) findViewById(C6927R.C6929id.text_view_rotate);
        ((HorizontalProgressWheelView) findViewById(C6927R.C6929id.rotate_scroll_wheel)).setScrollingListener(new HorizontalProgressWheelView.AbstractC6970a() { // from class: com.yalantis.ucrop.UCropActivity.3
            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6970a
            /* renamed from: a */
            public void mo4026a(float f, float f2) {
                UCropActivity.this.f34874w.m4082c(f / 42.0f);
            }

            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6970a
            /* renamed from: a */
            public void mo4027a() {
                UCropActivity.this.f34874w.m4086b();
            }

            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6970a
            /* renamed from: b */
            public void mo4025b() {
                UCropActivity.this.f34874w.m4094a();
            }
        });
        ((HorizontalProgressWheelView) findViewById(C6927R.C6929id.rotate_scroll_wheel)).setMiddleLineColor(this.f34865n);
        findViewById(C6927R.C6929id.wrapper_reset_rotate).setOnClickListener(new View.OnClickListener() { // from class: com.yalantis.ucrop.UCropActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                UCropActivity.this.m4263g();
            }
        });
        findViewById(C6927R.C6929id.wrapper_rotate_by_angle).setOnClickListener(new View.OnClickListener() { // from class: com.yalantis.ucrop.UCropActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                UCropActivity.this.m4279b(90);
            }
        });
    }

    /* renamed from: f */
    private void m4264f() {
        this.f34855G = (TextView) findViewById(C6927R.C6929id.text_view_scale);
        ((HorizontalProgressWheelView) findViewById(C6927R.C6929id.scale_scroll_wheel)).setScrollingListener(new HorizontalProgressWheelView.AbstractC6970a() { // from class: com.yalantis.ucrop.UCropActivity.6
            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6970a
            /* renamed from: a */
            public void mo4026a(float f, float f2) {
                if (f > 0.0f) {
                    UCropActivity.this.f34874w.m4085b(UCropActivity.this.f34874w.getCurrentScale() + (f * ((UCropActivity.this.f34874w.getMaxScale() - UCropActivity.this.f34874w.getMinScale()) / 15000.0f)));
                } else {
                    UCropActivity.this.f34874w.m4093a(UCropActivity.this.f34874w.getCurrentScale() + (f * ((UCropActivity.this.f34874w.getMaxScale() - UCropActivity.this.f34874w.getMinScale()) / 15000.0f)));
                }
            }

            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6970a
            /* renamed from: a */
            public void mo4027a() {
                UCropActivity.this.f34874w.m4086b();
            }

            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC6970a
            /* renamed from: b */
            public void mo4025b() {
                UCropActivity.this.f34874w.m4094a();
            }
        });
        ((HorizontalProgressWheelView) findViewById(C6927R.C6929id.scale_scroll_wheel)).setMiddleLineColor(this.f34865n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4290a(float f) {
        TextView textView = this.f34854F;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%.1f°", Float.valueOf(f)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m4280b(float f) {
        TextView textView = this.f34855G;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%d%%", Integer.valueOf((int) (f * 100.0f))));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m4263g() {
        GestureCropImageView gestureCropImageView = this.f34874w;
        gestureCropImageView.m4082c(-gestureCropImageView.getCurrentAngle());
        this.f34874w.m4086b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m4279b(int i) {
        this.f34874w.m4082c(i);
        this.f34874w.m4086b();
    }

    /* renamed from: h */
    private void m4262h() {
        if (!this.f34871t) {
            m4269d(0);
        } else if (this.f34876y.getVisibility() == 0) {
            m4273c(C6927R.C6929id.state_aspect_ratio);
        } else {
            m4273c(C6927R.C6929id.state_scale);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m4273c(@IdRes int i) {
        if (this.f34871t) {
            this.f34876y.setSelected(i == C6927R.C6929id.state_aspect_ratio);
            this.f34877z.setSelected(i == C6927R.C6929id.state_rotate);
            this.f34849A.setSelected(i == C6927R.C6929id.state_scale);
            int i2 = 8;
            this.f34850B.setVisibility(i == C6927R.C6929id.state_aspect_ratio ? 0 : 8);
            this.f34851C.setVisibility(i == C6927R.C6929id.state_rotate ? 0 : 8);
            ViewGroup viewGroup = this.f34852D;
            if (i == C6927R.C6929id.state_scale) {
                i2 = 0;
            }
            viewGroup.setVisibility(i2);
            if (i == C6927R.C6929id.state_scale) {
                m4269d(0);
            } else if (i == C6927R.C6929id.state_rotate) {
                m4269d(1);
            } else {
                m4269d(2);
            }
        }
    }

    /* renamed from: d */
    private void m4269d(int i) {
        GestureCropImageView gestureCropImageView = this.f34874w;
        int[] iArr = this.f34859K;
        boolean z = false;
        gestureCropImageView.setScaleEnabled(iArr[i] == 3 || iArr[i] == 1);
        GestureCropImageView gestureCropImageView2 = this.f34874w;
        int[] iArr2 = this.f34859K;
        if (iArr2[i] == 3 || iArr2[i] == 2) {
            z = true;
        }
        gestureCropImageView2.setRotateEnabled(z);
    }

    /* renamed from: i */
    private void m4261i() {
        if (this.f34856H == null) {
            this.f34856H = new View(this);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(3, C6927R.C6929id.toolbar);
            this.f34856H.setLayoutParams(layoutParams);
            this.f34856H.setClickable(true);
        }
        ((RelativeLayout) findViewById(C6927R.C6929id.ucrop_photobox)).addView(this.f34856H);
    }

    /* renamed from: a */
    protected void m4291a() {
        this.f34856H.setClickable(true);
        this.f34872u = true;
        supportInvalidateOptionsMenu();
        this.f34874w.m4089a(this.f34857I, this.f34858J, new BitmapCropCallback() { // from class: com.yalantis.ucrop.UCropActivity.8
            @Override // com.yalantis.ucrop.p337a.BitmapCropCallback
            /* renamed from: a */
            public void mo4229a(@NonNull Uri uri, int i, int i2, int i3, int i4) {
                UCropActivity uCropActivity = UCropActivity.this;
                uCropActivity.m4287a(uri, uCropActivity.f34874w.getTargetAspectRatio(), i, i2, i3, i4);
                UCropActivity.this.finish();
            }

            @Override // com.yalantis.ucrop.p337a.BitmapCropCallback
            /* renamed from: a */
            public void mo4228a(@NonNull Throwable th) {
                UCropActivity.this.m4282a(th);
                UCropActivity.this.finish();
            }
        });
    }

    /* renamed from: a */
    protected void m4287a(Uri uri, float f, int i, int i2, int i3, int i4) {
        setResult(-1, new Intent().putExtra(UCrop.f34940e, uri).putExtra(UCrop.f34941f, f).putExtra(UCrop.f34942g, i3).putExtra(UCrop.f34943h, i4).putExtra(UCrop.f34944i, i).putExtra(UCrop.f34945j, i2));
    }

    /* renamed from: a */
    protected void m4282a(Throwable th) {
        setResult(96, new Intent().putExtra(UCrop.f34946k, th));
    }
}

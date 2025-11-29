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
public class UCropActivity extends AppCompatActivity {

    /* renamed from: a */
    public static final int f31213a = 90;

    /* renamed from: b */
    public static final Bitmap.CompressFormat f31214b = Bitmap.CompressFormat.JPEG;

    /* renamed from: c */
    public static final int f31215c = 0;

    /* renamed from: d */
    public static final int f31216d = 1;

    /* renamed from: e */
    public static final int f31217e = 2;

    /* renamed from: f */
    public static final int f31218f = 3;

    /* renamed from: g */
    private static final String f31219g = "UCropActivity";

    /* renamed from: h */
    private static final int f31220h = 3;

    /* renamed from: i */
    private static final int f31221i = 15000;

    /* renamed from: j */
    private static final int f31222j = 42;

    /* renamed from: A */
    private ViewGroup f31223A;

    /* renamed from: B */
    private ViewGroup f31224B;

    /* renamed from: C */
    private ViewGroup f31225C;

    /* renamed from: D */
    private ViewGroup f31226D;

    /* renamed from: F */
    private TextView f31228F;

    /* renamed from: G */
    private TextView f31229G;

    /* renamed from: H */
    private View f31230H;

    /* renamed from: k */
    private String f31236k;

    /* renamed from: l */
    private int f31237l;

    /* renamed from: m */
    private int f31238m;

    /* renamed from: n */
    private int f31239n;

    /* renamed from: o */
    private int f31240o;
    @ColorInt

    /* renamed from: p */
    private int f31241p;
    @DrawableRes

    /* renamed from: q */
    private int f31242q;
    @DrawableRes

    /* renamed from: r */
    private int f31243r;

    /* renamed from: s */
    private int f31244s;

    /* renamed from: t */
    private boolean f31245t;

    /* renamed from: v */
    private UCropView f31247v;

    /* renamed from: w */
    private GestureCropImageView f31248w;

    /* renamed from: x */
    private OverlayView f31249x;

    /* renamed from: y */
    private ViewGroup f31250y;

    /* renamed from: z */
    private ViewGroup f31251z;

    /* renamed from: u */
    private boolean f31246u = true;

    /* renamed from: E */
    private List<ViewGroup> f31227E = new ArrayList();

    /* renamed from: I */
    private Bitmap.CompressFormat f31231I = f31214b;

    /* renamed from: J */
    private int f31232J = 90;

    /* renamed from: K */
    private int[] f31233K = {1, 2, 3};

    /* renamed from: L */
    private TransformImageView.AbstractC5897a f31234L = new TransformImageView.AbstractC5897a() { // from class: com.yalantis.ucrop.UCropActivity.1
        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC5897a
        /* renamed from: a */
        public void mo4116a(float f) {
            UCropActivity.this.m4363a(f);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC5897a
        /* renamed from: b */
        public void mo4114b(float f) {
            UCropActivity.this.m4353b(f);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC5897a
        /* renamed from: a */
        public void mo4117a() {
            UCropActivity.this.f31247v.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            UCropActivity.this.f31230H.setClickable(false);
            UCropActivity.this.f31246u = false;
            UCropActivity.this.supportInvalidateOptionsMenu();
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.AbstractC5897a
        /* renamed from: a */
        public void mo4115a(@NonNull Exception exc) {
            UCropActivity.this.m4355a(exc);
            UCropActivity.this.finish();
        }
    };

    /* renamed from: M */
    private final View.OnClickListener f31235M = new View.OnClickListener() { // from class: com.yalantis.ucrop.UCropActivity.7
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!view.isSelected()) {
                UCropActivity.this.m4346c(view.getId());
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
        setContentView(C5857R.C5860layout.ucrop_activity_photobox);
        Intent intent = getIntent();
        m4345c(intent);
        m4361a(intent);
        m4335h();
        m4334i();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C5857R.C5861menu.ucrop_menu_activity, menu);
        MenuItem findItem = menu.findItem(C5857R.C5859id.menu_loader);
        Drawable icon = findItem.getIcon();
        if (icon != null) {
            try {
                icon.mutate();
                icon.setColorFilter(this.f31240o, PorterDuff.Mode.SRC_ATOP);
                findItem.setIcon(icon);
            } catch (IllegalStateException e) {
                Log.i(f31219g, String.format("%s - %s", e.getMessage(), getString(C5857R.string.ucrop_mutate_exception_hint)));
            }
            ((Animatable) findItem.getIcon()).start();
        }
        MenuItem findItem2 = menu.findItem(C5857R.C5859id.menu_crop);
        Drawable a = ContextCompat.m35941a(this, this.f31243r);
        if (a != null) {
            a.mutate();
            a.setColorFilter(this.f31240o, PorterDuff.Mode.SRC_ATOP);
            findItem2.setIcon(a);
        }
        return true;
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        menu.findItem(C5857R.C5859id.menu_crop).setVisible(!this.f31246u);
        menu.findItem(C5857R.C5859id.menu_loader).setVisible(this.f31246u);
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == C5857R.C5859id.menu_crop) {
            m4364a();
        } else if (menuItem.getItemId() == 16908332) {
            onBackPressed();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        GestureCropImageView gestureCropImageView = this.f31248w;
        if (gestureCropImageView != null) {
            gestureCropImageView.m4167a();
        }
    }

    /* renamed from: a */
    private void m4361a(@NonNull Intent intent) {
        Uri uri = (Uri) intent.getParcelableExtra(UCrop.f31313d);
        Uri uri2 = (Uri) intent.getParcelableExtra(UCrop.f31314e);
        m4351b(intent);
        if (uri == null || uri2 == null) {
            m4355a(new NullPointerException(getString(C5857R.string.ucrop_error_input_data_is_absent)));
            finish();
            return;
        }
        try {
            this.f31248w.m4129a(uri, uri2);
        } catch (Exception e) {
            m4355a(e);
            finish();
        }
    }

    /* renamed from: b */
    private void m4351b(@NonNull Intent intent) {
        String stringExtra = intent.getStringExtra(UCrop.C5880a.f31331a);
        Bitmap.CompressFormat valueOf = !TextUtils.isEmpty(stringExtra) ? Bitmap.CompressFormat.valueOf(stringExtra) : null;
        if (valueOf == null) {
            valueOf = f31214b;
        }
        this.f31231I = valueOf;
        this.f31232J = intent.getIntExtra(UCrop.C5880a.f31332b, 90);
        int[] intArrayExtra = intent.getIntArrayExtra(UCrop.C5880a.f31333c);
        if (intArrayExtra != null && intArrayExtra.length == 3) {
            this.f31233K = intArrayExtra;
        }
        this.f31248w.setMaxBitmapSize(intent.getIntExtra(UCrop.C5880a.f31334d, 0));
        this.f31248w.setMaxScaleMultiplier(intent.getFloatExtra(UCrop.C5880a.f31335e, 10.0f));
        this.f31248w.setImageToWrapCropBoundsAnimDuration(intent.getIntExtra(UCrop.C5880a.f31336f, CropImageView.f31440b));
        this.f31249x.setFreestyleCropEnabled(intent.getBooleanExtra(UCrop.C5880a.f31356z, false));
        this.f31249x.setDimmedColor(intent.getIntExtra(UCrop.C5880a.f31337g, getResources().getColor(C5857R.color.ucrop_color_default_dimmed)));
        this.f31249x.setCircleDimmedLayer(intent.getBooleanExtra(UCrop.C5880a.f31338h, false));
        this.f31249x.setShowCropFrame(intent.getBooleanExtra(UCrop.C5880a.f31339i, true));
        this.f31249x.setCropFrameColor(intent.getIntExtra(UCrop.C5880a.f31340j, getResources().getColor(C5857R.color.ucrop_color_default_crop_frame)));
        this.f31249x.setCropFrameStrokeWidth(intent.getIntExtra(UCrop.C5880a.f31341k, getResources().getDimensionPixelSize(C5857R.dimen.ucrop_default_crop_frame_stoke_width)));
        this.f31249x.setShowCropGrid(intent.getBooleanExtra(UCrop.C5880a.f31342l, true));
        this.f31249x.setCropGridRowCount(intent.getIntExtra(UCrop.C5880a.f31343m, 2));
        this.f31249x.setCropGridColumnCount(intent.getIntExtra(UCrop.C5880a.f31344n, 2));
        this.f31249x.setCropGridColor(intent.getIntExtra(UCrop.C5880a.f31345o, getResources().getColor(C5857R.color.ucrop_color_default_crop_grid)));
        this.f31249x.setCropGridStrokeWidth(intent.getIntExtra(UCrop.C5880a.f31346p, getResources().getDimensionPixelSize(C5857R.dimen.ucrop_default_crop_grid_stoke_width)));
        float floatExtra = intent.getFloatExtra(UCrop.f31321l, 0.0f);
        float floatExtra2 = intent.getFloatExtra(UCrop.f31322m, 0.0f);
        int intExtra = intent.getIntExtra(UCrop.C5880a.f31328A, 0);
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(UCrop.C5880a.f31329B);
        if (floatExtra > 0.0f && floatExtra2 > 0.0f) {
            ViewGroup viewGroup = this.f31250y;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            this.f31248w.setTargetAspectRatio(floatExtra / floatExtra2);
        } else if (parcelableArrayListExtra == null || intExtra >= parcelableArrayListExtra.size()) {
            this.f31248w.setTargetAspectRatio(0.0f);
        } else {
            this.f31248w.setTargetAspectRatio(((AspectRatio) parcelableArrayListExtra.get(intExtra)).m4188b() / ((AspectRatio) parcelableArrayListExtra.get(intExtra)).m4187c());
        }
        int intExtra2 = intent.getIntExtra(UCrop.f31323n, 0);
        int intExtra3 = intent.getIntExtra(UCrop.f31324o, 0);
        if (intExtra2 > 0 && intExtra3 > 0) {
            this.f31248w.setMaxResultImageSizeX(intExtra2);
            this.f31248w.setMaxResultImageSizeY(intExtra3);
        }
    }

    /* renamed from: c */
    private void m4345c(@NonNull Intent intent) {
        this.f31238m = intent.getIntExtra(UCrop.C5880a.f31348r, ContextCompat.m35928c(this, C5857R.color.ucrop_color_statusbar));
        this.f31237l = intent.getIntExtra(UCrop.C5880a.f31347q, ContextCompat.m35928c(this, C5857R.color.ucrop_color_toolbar));
        this.f31239n = intent.getIntExtra(UCrop.C5880a.f31349s, ContextCompat.m35928c(this, C5857R.color.ucrop_color_widget_active));
        this.f31240o = intent.getIntExtra(UCrop.C5880a.f31350t, ContextCompat.m35928c(this, C5857R.color.ucrop_color_toolbar_widget));
        this.f31242q = intent.getIntExtra(UCrop.C5880a.f31352v, C5857R.C5858drawable.ucrop_ic_cross);
        this.f31243r = intent.getIntExtra(UCrop.C5880a.f31353w, C5857R.C5858drawable.ucrop_ic_done);
        this.f31236k = intent.getStringExtra(UCrop.C5880a.f31351u);
        String str = this.f31236k;
        if (str == null) {
            str = getResources().getString(C5857R.string.ucrop_label_edit_photo);
        }
        this.f31236k = str;
        this.f31244s = intent.getIntExtra(UCrop.C5880a.f31354x, ContextCompat.m35928c(this, C5857R.color.ucrop_color_default_logo));
        this.f31245t = !intent.getBooleanExtra(UCrop.C5880a.f31355y, false);
        this.f31241p = intent.getIntExtra(UCrop.C5880a.f31330C, ContextCompat.m35928c(this, C5857R.color.ucrop_color_crop_background));
        m4354b();
        m4347c();
        if (this.f31245t) {
            View.inflate(this, C5857R.C5860layout.ucrop_controls, (ViewGroup) findViewById(C5857R.C5859id.ucrop_photobox));
            this.f31250y = (ViewGroup) findViewById(C5857R.C5859id.state_aspect_ratio);
            this.f31250y.setOnClickListener(this.f31235M);
            this.f31251z = (ViewGroup) findViewById(C5857R.C5859id.state_rotate);
            this.f31251z.setOnClickListener(this.f31235M);
            this.f31223A = (ViewGroup) findViewById(C5857R.C5859id.state_scale);
            this.f31223A.setOnClickListener(this.f31235M);
            this.f31224B = (ViewGroup) findViewById(C5857R.C5859id.layout_aspect_ratio);
            this.f31225C = (ViewGroup) findViewById(C5857R.C5859id.layout_rotate_wheel);
            this.f31226D = (ViewGroup) findViewById(C5857R.C5859id.layout_scale_wheel);
            m4341d(intent);
            m4339e();
            m4337f();
            m4343d();
        }
    }

    /* renamed from: b */
    private void m4354b() {
        m4362a(this.f31238m);
        Toolbar toolbar = (Toolbar) findViewById(C5857R.C5859id.toolbar);
        toolbar.setBackgroundColor(this.f31237l);
        toolbar.setTitleTextColor(this.f31240o);
        TextView textView = (TextView) toolbar.findViewById(C5857R.C5859id.toolbar_title);
        textView.setTextColor(this.f31240o);
        textView.setText(this.f31236k);
        Drawable mutate = ContextCompat.m35941a(this, this.f31242q).mutate();
        mutate.setColorFilter(this.f31240o, PorterDuff.Mode.SRC_ATOP);
        toolbar.setNavigationIcon(mutate);
        setSupportActionBar(toolbar);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.mo38586d(false);
        }
    }

    /* renamed from: c */
    private void m4347c() {
        this.f31247v = (UCropView) findViewById(C5857R.C5859id.ucrop);
        this.f31248w = this.f31247v.getCropImageView();
        this.f31249x = this.f31247v.getOverlayView();
        this.f31248w.setTransformImageListener(this.f31234L);
        ((ImageView) findViewById(C5857R.C5859id.image_view_logo)).setColorFilter(this.f31244s, PorterDuff.Mode.SRC_ATOP);
        findViewById(C5857R.C5859id.ucrop_frame).setBackgroundColor(this.f31241p);
    }

    /* renamed from: d */
    private void m4343d() {
        ImageView imageView = (ImageView) findViewById(C5857R.C5859id.image_view_state_scale);
        ImageView imageView2 = (ImageView) findViewById(C5857R.C5859id.image_view_state_rotate);
        ImageView imageView3 = (ImageView) findViewById(C5857R.C5859id.image_view_state_aspect_ratio);
        imageView.setImageDrawable(new SelectedStateListDrawable(imageView.getDrawable(), this.f31239n));
        imageView2.setImageDrawable(new SelectedStateListDrawable(imageView2.getDrawable(), this.f31239n));
        imageView3.setImageDrawable(new SelectedStateListDrawable(imageView3.getDrawable(), this.f31239n));
    }

    @TargetApi(21)
    /* renamed from: a */
    private void m4362a(@ColorInt int i) {
        Window window;
        if (Build.VERSION.SDK_INT >= 21 && (window = getWindow()) != null) {
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(i);
        }
    }

    /* renamed from: d */
    private void m4341d(@NonNull Intent intent) {
        int intExtra = intent.getIntExtra(UCrop.C5880a.f31328A, 0);
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(UCrop.C5880a.f31329B);
        if (parcelableArrayListExtra == null || parcelableArrayListExtra.isEmpty()) {
            intExtra = 2;
            parcelableArrayListExtra = new ArrayList();
            parcelableArrayListExtra.add(new AspectRatio(null, 1.0f, 1.0f));
            parcelableArrayListExtra.add(new AspectRatio(null, 3.0f, 4.0f));
            parcelableArrayListExtra.add(new AspectRatio(getString(C5857R.string.ucrop_label_original).toUpperCase(), 0.0f, 0.0f));
            parcelableArrayListExtra.add(new AspectRatio(null, 3.0f, 2.0f));
            parcelableArrayListExtra.add(new AspectRatio(null, 16.0f, 9.0f));
        }
        LinearLayout linearLayout = (LinearLayout) findViewById(C5857R.C5859id.layout_aspect_ratio);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        Iterator it = parcelableArrayListExtra.iterator();
        while (it.hasNext()) {
            FrameLayout frameLayout = (FrameLayout) getLayoutInflater().inflate(C5857R.C5860layout.ucrop_aspect_ratio, (ViewGroup) null);
            frameLayout.setLayoutParams(layoutParams);
            AspectRatioTextView aspectRatioTextView = (AspectRatioTextView) frameLayout.getChildAt(0);
            aspectRatioTextView.setActiveColor(this.f31239n);
            aspectRatioTextView.setAspectRatio((AspectRatio) it.next());
            linearLayout.addView(frameLayout);
            this.f31227E.add(frameLayout);
        }
        this.f31227E.get(intExtra).setSelected(true);
        for (ViewGroup viewGroup : this.f31227E) {
            viewGroup.setOnClickListener(new View.OnClickListener() { // from class: com.yalantis.ucrop.UCropActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    UCropActivity.this.f31248w.setTargetAspectRatio(((AspectRatioTextView) ((ViewGroup) view).getChildAt(0)).m4104a(view.isSelected()));
                    UCropActivity.this.f31248w.m4159b();
                    if (!view.isSelected()) {
                        for (ViewGroup viewGroup2 : UCropActivity.this.f31227E) {
                            viewGroup2.setSelected(viewGroup2 == view);
                        }
                    }
                }
            });
        }
    }

    /* renamed from: e */
    private void m4339e() {
        this.f31228F = (TextView) findViewById(C5857R.C5859id.text_view_rotate);
        ((HorizontalProgressWheelView) findViewById(C5857R.C5859id.rotate_scroll_wheel)).setScrollingListener(new HorizontalProgressWheelView.AbstractC5900a() { // from class: com.yalantis.ucrop.UCropActivity.3
            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC5900a
            /* renamed from: a */
            public void mo4099a(float f, float f2) {
                UCropActivity.this.f31248w.m4155c(f / 42.0f);
            }

            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC5900a
            /* renamed from: a */
            public void mo4100a() {
                UCropActivity.this.f31248w.m4159b();
            }

            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC5900a
            /* renamed from: b */
            public void mo4098b() {
                UCropActivity.this.f31248w.m4167a();
            }
        });
        ((HorizontalProgressWheelView) findViewById(C5857R.C5859id.rotate_scroll_wheel)).setMiddleLineColor(this.f31239n);
        findViewById(C5857R.C5859id.wrapper_reset_rotate).setOnClickListener(new View.OnClickListener() { // from class: com.yalantis.ucrop.UCropActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                UCropActivity.this.m4336g();
            }
        });
        findViewById(C5857R.C5859id.wrapper_rotate_by_angle).setOnClickListener(new View.OnClickListener() { // from class: com.yalantis.ucrop.UCropActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                UCropActivity.this.m4352b(90);
            }
        });
    }

    /* renamed from: f */
    private void m4337f() {
        this.f31229G = (TextView) findViewById(C5857R.C5859id.text_view_scale);
        ((HorizontalProgressWheelView) findViewById(C5857R.C5859id.scale_scroll_wheel)).setScrollingListener(new HorizontalProgressWheelView.AbstractC5900a() { // from class: com.yalantis.ucrop.UCropActivity.6
            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC5900a
            /* renamed from: a */
            public void mo4099a(float f, float f2) {
                if (f > 0.0f) {
                    UCropActivity.this.f31248w.m4158b(UCropActivity.this.f31248w.getCurrentScale() + (f * ((UCropActivity.this.f31248w.getMaxScale() - UCropActivity.this.f31248w.getMinScale()) / 15000.0f)));
                } else {
                    UCropActivity.this.f31248w.m4166a(UCropActivity.this.f31248w.getCurrentScale() + (f * ((UCropActivity.this.f31248w.getMaxScale() - UCropActivity.this.f31248w.getMinScale()) / 15000.0f)));
                }
            }

            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC5900a
            /* renamed from: a */
            public void mo4100a() {
                UCropActivity.this.f31248w.m4159b();
            }

            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.AbstractC5900a
            /* renamed from: b */
            public void mo4098b() {
                UCropActivity.this.f31248w.m4167a();
            }
        });
        ((HorizontalProgressWheelView) findViewById(C5857R.C5859id.scale_scroll_wheel)).setMiddleLineColor(this.f31239n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4363a(float f) {
        TextView textView = this.f31228F;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%.1f°", Float.valueOf(f)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m4353b(float f) {
        TextView textView = this.f31229G;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%d%%", Integer.valueOf((int) (f * 100.0f))));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m4336g() {
        GestureCropImageView gestureCropImageView = this.f31248w;
        gestureCropImageView.m4155c(-gestureCropImageView.getCurrentAngle());
        this.f31248w.m4159b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m4352b(int i) {
        this.f31248w.m4155c(i);
        this.f31248w.m4159b();
    }

    /* renamed from: h */
    private void m4335h() {
        if (!this.f31245t) {
            m4342d(0);
        } else if (this.f31250y.getVisibility() == 0) {
            m4346c(C5857R.C5859id.state_aspect_ratio);
        } else {
            m4346c(C5857R.C5859id.state_scale);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m4346c(@IdRes int i) {
        if (this.f31245t) {
            this.f31250y.setSelected(i == C5857R.C5859id.state_aspect_ratio);
            this.f31251z.setSelected(i == C5857R.C5859id.state_rotate);
            this.f31223A.setSelected(i == C5857R.C5859id.state_scale);
            int i2 = 8;
            this.f31224B.setVisibility(i == C5857R.C5859id.state_aspect_ratio ? 0 : 8);
            this.f31225C.setVisibility(i == C5857R.C5859id.state_rotate ? 0 : 8);
            ViewGroup viewGroup = this.f31226D;
            if (i == C5857R.C5859id.state_scale) {
                i2 = 0;
            }
            viewGroup.setVisibility(i2);
            if (i == C5857R.C5859id.state_scale) {
                m4342d(0);
            } else if (i == C5857R.C5859id.state_rotate) {
                m4342d(1);
            } else {
                m4342d(2);
            }
        }
    }

    /* renamed from: d */
    private void m4342d(int i) {
        GestureCropImageView gestureCropImageView = this.f31248w;
        int[] iArr = this.f31233K;
        boolean z = false;
        gestureCropImageView.setScaleEnabled(iArr[i] == 3 || iArr[i] == 1);
        GestureCropImageView gestureCropImageView2 = this.f31248w;
        int[] iArr2 = this.f31233K;
        if (iArr2[i] == 3 || iArr2[i] == 2) {
            z = true;
        }
        gestureCropImageView2.setRotateEnabled(z);
    }

    /* renamed from: i */
    private void m4334i() {
        if (this.f31230H == null) {
            this.f31230H = new View(this);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(3, C5857R.C5859id.toolbar);
            this.f31230H.setLayoutParams(layoutParams);
            this.f31230H.setClickable(true);
        }
        ((RelativeLayout) findViewById(C5857R.C5859id.ucrop_photobox)).addView(this.f31230H);
    }

    /* renamed from: a */
    protected void m4364a() {
        this.f31230H.setClickable(true);
        this.f31246u = true;
        supportInvalidateOptionsMenu();
        this.f31248w.m4162a(this.f31231I, this.f31232J, new BitmapCropCallback() { // from class: com.yalantis.ucrop.UCropActivity.8
            @Override // com.yalantis.ucrop.p308a.BitmapCropCallback
            /* renamed from: a */
            public void mo4302a(@NonNull Uri uri, int i, int i2, int i3, int i4) {
                UCropActivity uCropActivity = UCropActivity.this;
                uCropActivity.m4360a(uri, uCropActivity.f31248w.getTargetAspectRatio(), i, i2, i3, i4);
                UCropActivity.this.finish();
            }

            @Override // com.yalantis.ucrop.p308a.BitmapCropCallback
            /* renamed from: a */
            public void mo4301a(@NonNull Throwable th) {
                UCropActivity.this.m4355a(th);
                UCropActivity.this.finish();
            }
        });
    }

    /* renamed from: a */
    protected void m4360a(Uri uri, float f, int i, int i2, int i3, int i4) {
        setResult(-1, new Intent().putExtra(UCrop.f31314e, uri).putExtra(UCrop.f31315f, f).putExtra(UCrop.f31316g, i3).putExtra(UCrop.f31317h, i4).putExtra(UCrop.f31318i, i).putExtra(UCrop.f31319j, i2));
    }

    /* renamed from: a */
    protected void m4355a(Throwable th) {
        setResult(96, new Intent().putExtra(UCrop.f31320k, th));
    }
}

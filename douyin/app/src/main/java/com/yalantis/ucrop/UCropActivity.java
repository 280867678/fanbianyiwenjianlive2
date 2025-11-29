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
import com.yalantis.ucrop.b;
import com.yalantis.ucrop.f.i;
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
public class UCropActivity extends AppCompatActivity {
    public static final int R0 = 90;
    public static final Bitmap.CompressFormat S0 = Bitmap.CompressFormat.JPEG;
    public static final int T0 = 0;
    public static final int U0 = 1;
    public static final int V0 = 2;
    public static final int W0 = 3;
    private static final String X0 = "UCropActivity";
    private static final int Y0 = 3;
    private static final int Z0 = 15000;
    private static final int a1 = 42;
    private GestureCropImageView A0;
    private OverlayView B0;
    private ViewGroup C0;
    private ViewGroup D0;
    private ViewGroup E0;
    private ViewGroup F0;
    private ViewGroup G0;
    private ViewGroup H0;
    private TextView J0;
    private TextView K0;
    private View L0;
    private String o0;
    private int p0;
    private int q0;
    private int r0;
    private int s0;
    @ColorInt
    private int t0;
    @DrawableRes
    private int u0;
    @DrawableRes
    private int v0;
    private int w0;
    private boolean x0;
    private UCropView z0;
    private boolean y0 = true;
    private List<ViewGroup> I0 = new ArrayList();
    private Bitmap.CompressFormat M0 = S0;
    private int N0 = 90;
    private int[] O0 = {1, 2, 3};
    private TransformImageView.b P0 = new a();
    private final View.OnClickListener Q0 = new g();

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
            UCropActivity.this.a(f);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.b
        public void b(float f) {
            UCropActivity.this.b(f);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.b
        public void a() {
            UCropActivity.this.z0.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            UCropActivity.this.L0.setClickable(false);
            UCropActivity.this.y0 = false;
            UCropActivity.this.supportInvalidateOptionsMenu();
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.b
        public void a(@NonNull Exception exc) {
            UCropActivity.this.a(exc);
            UCropActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropActivity.this.A0.setTargetAspectRatio(((AspectRatioTextView) ((ViewGroup) view).getChildAt(0)).a(view.isSelected()));
            UCropActivity.this.A0.e();
            if (!view.isSelected()) {
                for (ViewGroup viewGroup : UCropActivity.this.I0) {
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
            UCropActivity.this.A0.a(f / 42.0f);
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.a
        public void b() {
            UCropActivity.this.A0.c();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.a
        public void a() {
            UCropActivity.this.A0.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropActivity.this.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropActivity.this.a(90);
        }
    }

    /* loaded from: classes2.dex */
    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!view.isSelected()) {
                UCropActivity.this.d(view.getId());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        GestureCropImageView gestureCropImageView = this.A0;
        gestureCropImageView.a(-gestureCropImageView.getCurrentAngle());
        this.A0.e();
    }

    private void h() {
        if (!this.x0) {
            b(0);
        } else if (this.C0.getVisibility() == 0) {
            d(R.id.state_aspect_ratio);
        } else {
            d(R.id.state_scale);
        }
    }

    private void i() {
        c(this.q0);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        toolbar.setBackgroundColor(this.p0);
        toolbar.setTitleTextColor(this.s0);
        TextView textView = (TextView) toolbar.findViewById(R.id.toolbar_title);
        textView.setTextColor(this.s0);
        textView.setText(this.o0);
        Drawable mutate = androidx.core.content.c.c(this, this.u0).mutate();
        mutate.setColorFilter(this.s0, PorterDuff.Mode.SRC_ATOP);
        toolbar.setNavigationIcon(mutate);
        setSupportActionBar(toolbar);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.g(false);
        }
    }

    private void j() {
        this.J0 = (TextView) findViewById(R.id.text_view_rotate);
        ((HorizontalProgressWheelView) findViewById(R.id.rotate_scroll_wheel)).setScrollingListener(new c());
        ((HorizontalProgressWheelView) findViewById(R.id.rotate_scroll_wheel)).setMiddleLineColor(this.r0);
        findViewById(R.id.wrapper_reset_rotate).setOnClickListener(new d());
        findViewById(R.id.wrapper_rotate_by_angle).setOnClickListener(new e());
    }

    private void k() {
        this.K0 = (TextView) findViewById(R.id.text_view_scale);
        ((HorizontalProgressWheelView) findViewById(R.id.scale_scroll_wheel)).setScrollingListener(new f());
        ((HorizontalProgressWheelView) findViewById(R.id.scale_scroll_wheel)).setMiddleLineColor(this.r0);
    }

    private void l() {
        ImageView imageView = (ImageView) findViewById(R.id.image_view_state_scale);
        ImageView imageView2 = (ImageView) findViewById(R.id.image_view_state_rotate);
        ImageView imageView3 = (ImageView) findViewById(R.id.image_view_state_aspect_ratio);
        imageView.setImageDrawable(new i(imageView.getDrawable(), this.r0));
        imageView2.setImageDrawable(new i(imageView2.getDrawable(), this.r0));
        imageView3.setImageDrawable(new i(imageView3.getDrawable(), this.r0));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.ucrop_activity_photobox);
        Intent intent = getIntent();
        d(intent);
        b(intent);
        h();
        c();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.ucrop_menu_activity, menu);
        MenuItem findItem = menu.findItem(R.id.menu_loader);
        Drawable icon = findItem.getIcon();
        if (icon != null) {
            try {
                icon.mutate();
                icon.setColorFilter(this.s0, PorterDuff.Mode.SRC_ATOP);
                findItem.setIcon(icon);
            } catch (IllegalStateException e2) {
                Log.i(X0, String.format("%s - %s", e2.getMessage(), getString(R.string.ucrop_mutate_exception_hint)));
            }
            ((Animatable) findItem.getIcon()).start();
        }
        MenuItem findItem2 = menu.findItem(R.id.menu_crop);
        Drawable c2 = androidx.core.content.c.c(this, this.v0);
        if (c2 != null) {
            c2.mutate();
            c2.setColorFilter(this.s0, PorterDuff.Mode.SRC_ATOP);
            findItem2.setIcon(c2);
        }
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.menu_crop) {
            b();
        } else if (menuItem.getItemId() == 16908332) {
            onBackPressed();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        menu.findItem(R.id.menu_crop).setVisible(!this.y0);
        menu.findItem(R.id.menu_loader).setVisible(this.y0);
        return super.onPrepareOptionsMenu(menu);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        GestureCropImageView gestureCropImageView = this.A0;
        if (gestureCropImageView != null) {
            gestureCropImageView.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class h implements com.yalantis.ucrop.d.a {
        h() {
        }

        @Override // com.yalantis.ucrop.d.a
        public void a(@NonNull Uri uri, int i, int i2, int i3, int i4) {
            UCropActivity uCropActivity = UCropActivity.this;
            uCropActivity.a(uri, uCropActivity.A0.getTargetAspectRatio(), i, i2, i3, i4);
            UCropActivity.this.finish();
        }

        @Override // com.yalantis.ucrop.d.a
        public void a(@NonNull Throwable th) {
            UCropActivity.this.a(th);
            UCropActivity.this.finish();
        }
    }

    @TargetApi(21)
    private void c(@ColorInt int i) {
        Window window;
        if (Build.VERSION.SDK_INT >= 21 && (window = getWindow()) != null) {
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(i);
        }
    }

    private void d(@NonNull Intent intent) {
        this.q0 = intent.getIntExtra(b.a.s, androidx.core.content.c.a(this, R.color.ucrop_color_statusbar));
        this.p0 = intent.getIntExtra(b.a.r, androidx.core.content.c.a(this, R.color.ucrop_color_toolbar));
        this.r0 = intent.getIntExtra(b.a.t, androidx.core.content.c.a(this, R.color.ucrop_color_widget_active));
        this.s0 = intent.getIntExtra(b.a.u, androidx.core.content.c.a(this, R.color.ucrop_color_toolbar_widget));
        this.u0 = intent.getIntExtra(b.a.w, R.drawable.ucrop_ic_cross);
        this.v0 = intent.getIntExtra(b.a.x, R.drawable.ucrop_ic_done);
        this.o0 = intent.getStringExtra(b.a.v);
        String str = this.o0;
        if (str == null) {
            str = getResources().getString(R.string.ucrop_label_edit_photo);
        }
        this.o0 = str;
        this.w0 = intent.getIntExtra(b.a.y, androidx.core.content.c.a(this, R.color.ucrop_color_default_logo));
        this.x0 = !intent.getBooleanExtra(b.a.z, false);
        this.t0 = intent.getIntExtra(b.a.D, androidx.core.content.c.a(this, R.color.ucrop_color_crop_background));
        i();
        d();
        if (this.x0) {
            View.inflate(this, R.layout.ucrop_controls, (ViewGroup) findViewById(R.id.ucrop_photobox));
            this.C0 = (ViewGroup) findViewById(R.id.state_aspect_ratio);
            this.C0.setOnClickListener(this.Q0);
            this.D0 = (ViewGroup) findViewById(R.id.state_rotate);
            this.D0.setOnClickListener(this.Q0);
            this.E0 = (ViewGroup) findViewById(R.id.state_scale);
            this.E0.setOnClickListener(this.Q0);
            this.F0 = (ViewGroup) findViewById(R.id.layout_aspect_ratio);
            this.G0 = (ViewGroup) findViewById(R.id.layout_rotate_wheel);
            this.H0 = (ViewGroup) findViewById(R.id.layout_scale_wheel);
            c(intent);
            j();
            k();
            l();
        }
    }

    private void b(@NonNull Intent intent) {
        Uri uri = (Uri) intent.getParcelableExtra(com.yalantis.ucrop.b.g);
        Uri uri2 = (Uri) intent.getParcelableExtra(com.yalantis.ucrop.b.h);
        a(intent);
        if (uri == null || uri2 == null) {
            a(new NullPointerException(getString(R.string.ucrop_error_input_data_is_absent)));
            finish();
            return;
        }
        try {
            this.A0.a(uri, uri2);
        } catch (Exception e2) {
            a(e2);
            finish();
        }
    }

    private void a(@NonNull Intent intent) {
        String stringExtra = intent.getStringExtra(b.a.f9741b);
        Bitmap.CompressFormat valueOf = !TextUtils.isEmpty(stringExtra) ? Bitmap.CompressFormat.valueOf(stringExtra) : null;
        if (valueOf == null) {
            valueOf = S0;
        }
        this.M0 = valueOf;
        this.N0 = intent.getIntExtra(b.a.f9742c, 90);
        int[] intArrayExtra = intent.getIntArrayExtra(b.a.f9743d);
        if (intArrayExtra != null && intArrayExtra.length == 3) {
            this.O0 = intArrayExtra;
        }
        this.A0.setMaxBitmapSize(intent.getIntExtra(b.a.e, 0));
        this.A0.setMaxScaleMultiplier(intent.getFloatExtra(b.a.f, 10.0f));
        this.A0.setImageToWrapCropBoundsAnimDuration(intent.getIntExtra(b.a.g, CropImageView.U0));
        this.B0.setFreestyleCropEnabled(intent.getBooleanExtra(b.a.A, false));
        this.B0.setDimmedColor(intent.getIntExtra(b.a.h, getResources().getColor(R.color.ucrop_color_default_dimmed)));
        this.B0.setCircleDimmedLayer(intent.getBooleanExtra(b.a.i, false));
        this.B0.setShowCropFrame(intent.getBooleanExtra(b.a.j, true));
        this.B0.setCropFrameColor(intent.getIntExtra(b.a.k, getResources().getColor(R.color.ucrop_color_default_crop_frame)));
        this.B0.setCropFrameStrokeWidth(intent.getIntExtra(b.a.l, getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_frame_stoke_width)));
        this.B0.setShowCropGrid(intent.getBooleanExtra(b.a.m, true));
        this.B0.setCropGridRowCount(intent.getIntExtra(b.a.n, 2));
        this.B0.setCropGridColumnCount(intent.getIntExtra(b.a.o, 2));
        this.B0.setCropGridColor(intent.getIntExtra(b.a.p, getResources().getColor(R.color.ucrop_color_default_crop_grid)));
        this.B0.setCropGridStrokeWidth(intent.getIntExtra(b.a.q, getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_grid_stoke_width)));
        float floatExtra = intent.getFloatExtra(com.yalantis.ucrop.b.o, 0.0f);
        float floatExtra2 = intent.getFloatExtra(com.yalantis.ucrop.b.p, 0.0f);
        int intExtra = intent.getIntExtra(b.a.B, 0);
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(b.a.C);
        if (floatExtra > 0.0f && floatExtra2 > 0.0f) {
            ViewGroup viewGroup = this.C0;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            this.A0.setTargetAspectRatio(floatExtra / floatExtra2);
        } else if (parcelableArrayListExtra == null || intExtra >= parcelableArrayListExtra.size()) {
            this.A0.setTargetAspectRatio(0.0f);
        } else {
            this.A0.setTargetAspectRatio(((AspectRatio) parcelableArrayListExtra.get(intExtra)).b() / ((AspectRatio) parcelableArrayListExtra.get(intExtra)).c());
        }
        int intExtra2 = intent.getIntExtra(com.yalantis.ucrop.b.q, 0);
        int intExtra3 = intent.getIntExtra(com.yalantis.ucrop.b.r, 0);
        if (intExtra2 > 0 && intExtra3 > 0) {
            this.A0.setMaxResultImageSizeX(intExtra2);
            this.A0.setMaxResultImageSizeY(intExtra3);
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
                UCropActivity.this.A0.b(UCropActivity.this.A0.getCurrentScale() + (f * ((UCropActivity.this.A0.getMaxScale() - UCropActivity.this.A0.getMinScale()) / 15000.0f)));
            } else {
                UCropActivity.this.A0.c(UCropActivity.this.A0.getCurrentScale() + (f * ((UCropActivity.this.A0.getMaxScale() - UCropActivity.this.A0.getMinScale()) / 15000.0f)));
            }
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.a
        public void b() {
            UCropActivity.this.A0.c();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.a
        public void a() {
            UCropActivity.this.A0.e();
        }
    }

    private void c(@NonNull Intent intent) {
        int intExtra = intent.getIntExtra(b.a.B, 0);
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(b.a.C);
        if (parcelableArrayListExtra == null || parcelableArrayListExtra.isEmpty()) {
            intExtra = 2;
            parcelableArrayListExtra = new ArrayList();
            parcelableArrayListExtra.add(new AspectRatio(null, 1.0f, 1.0f));
            parcelableArrayListExtra.add(new AspectRatio(null, 3.0f, 4.0f));
            parcelableArrayListExtra.add(new AspectRatio(getString(R.string.ucrop_label_original).toUpperCase(), 0.0f, 0.0f));
            parcelableArrayListExtra.add(new AspectRatio(null, 3.0f, 2.0f));
            parcelableArrayListExtra.add(new AspectRatio(null, 16.0f, 9.0f));
        }
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.layout_aspect_ratio);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        Iterator it = parcelableArrayListExtra.iterator();
        while (it.hasNext()) {
            FrameLayout frameLayout = (FrameLayout) getLayoutInflater().inflate(R.layout.ucrop_aspect_ratio, (ViewGroup) null);
            frameLayout.setLayoutParams(layoutParams);
            AspectRatioTextView aspectRatioTextView = (AspectRatioTextView) frameLayout.getChildAt(0);
            aspectRatioTextView.setActiveColor(this.r0);
            aspectRatioTextView.setAspectRatio((AspectRatio) it.next());
            linearLayout.addView(frameLayout);
            this.I0.add(frameLayout);
        }
        this.I0.get(intExtra).setSelected(true);
        for (ViewGroup viewGroup : this.I0) {
            viewGroup.setOnClickListener(new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(float f2) {
        TextView textView = this.K0;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%d%%", Integer.valueOf((int) (f2 * 100.0f))));
        }
    }

    private void b(int i) {
        GestureCropImageView gestureCropImageView = this.A0;
        int[] iArr = this.O0;
        boolean z = false;
        gestureCropImageView.setScaleEnabled(iArr[i] == 3 || iArr[i] == 1);
        GestureCropImageView gestureCropImageView2 = this.A0;
        int[] iArr2 = this.O0;
        if (iArr2[i] == 3 || iArr2[i] == 2) {
            z = true;
        }
        gestureCropImageView2.setRotateEnabled(z);
    }

    protected void b() {
        this.L0.setClickable(true);
        this.y0 = true;
        supportInvalidateOptionsMenu();
        this.A0.a(this.M0, this.N0, new h());
    }

    private void c() {
        if (this.L0 == null) {
            this.L0 = new View(this);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(3, R.id.toolbar);
            this.L0.setLayoutParams(layoutParams);
            this.L0.setClickable(true);
        }
        ((RelativeLayout) findViewById(R.id.ucrop_photobox)).addView(this.L0);
    }

    private void d() {
        this.z0 = (UCropView) findViewById(R.id.ucrop);
        this.A0 = this.z0.getCropImageView();
        this.B0 = this.z0.getOverlayView();
        this.A0.setTransformImageListener(this.P0);
        ((ImageView) findViewById(R.id.image_view_logo)).setColorFilter(this.w0, PorterDuff.Mode.SRC_ATOP);
        findViewById(R.id.ucrop_frame).setBackgroundColor(this.t0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(@IdRes int i) {
        if (this.x0) {
            this.C0.setSelected(i == R.id.state_aspect_ratio);
            this.D0.setSelected(i == R.id.state_rotate);
            this.E0.setSelected(i == R.id.state_scale);
            int i2 = 8;
            this.F0.setVisibility(i == R.id.state_aspect_ratio ? 0 : 8);
            this.G0.setVisibility(i == R.id.state_rotate ? 0 : 8);
            ViewGroup viewGroup = this.H0;
            if (i == R.id.state_scale) {
                i2 = 0;
            }
            viewGroup.setVisibility(i2);
            if (i == R.id.state_scale) {
                b(0);
            } else if (i == R.id.state_rotate) {
                b(1);
            } else {
                b(2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(float f2) {
        TextView textView = this.J0;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%.1f°", Float.valueOf(f2)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        this.A0.a(i);
        this.A0.e();
    }

    protected void a(Uri uri, float f2, int i, int i2, int i3, int i4) {
        setResult(-1, new Intent().putExtra(com.yalantis.ucrop.b.h, uri).putExtra(com.yalantis.ucrop.b.i, f2).putExtra(com.yalantis.ucrop.b.j, i3).putExtra(com.yalantis.ucrop.b.k, i4).putExtra(com.yalantis.ucrop.b.l, i).putExtra(com.yalantis.ucrop.b.m, i2));
    }

    protected void a(Throwable th) {
        setResult(96, new Intent().putExtra(com.yalantis.ucrop.b.n, th));
    }
}

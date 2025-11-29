package cc.shinichi.library.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.viewpager.widget.ViewPager;
import cc.shinichi.library.ImagePreview;
import cc.shinichi.library.b.a.a.a;
import cc.shinichi.library.bean.ImageInfo;
import com.bumptech.glide.h;
import com.bumptech.glide.request.l.f;
import com.niming.framework.R;
import java.io.File;
import java.util.List;

/* loaded from: classes.dex */
public class ImagePreviewActivity extends AppCompatActivity implements Handler.Callback, View.OnClickListener {
    public static final String N0 = "ImagePreview";
    private Button A0;
    private ImageView B0;
    private ImageView C0;
    private View D0;
    private View E0;
    private a.HandlerC0105a L0;
    private Context o0;
    private List<ImageInfo> p0;
    private int q0;
    private boolean r0;
    private boolean s0;
    private boolean t0;
    private boolean u0;
    private cc.shinichi.library.view.a v0;
    private HackyViewPager w0;
    private TextView x0;
    private FrameLayout y0;
    private FrameLayout z0;
    private boolean F0 = false;
    private boolean G0 = false;
    private boolean H0 = false;
    private boolean I0 = false;
    private boolean J0 = false;
    private String K0 = "";
    private int M0 = 0;

    /* loaded from: classes.dex */
    class a extends ViewPager.k {
        a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.k, androidx.viewpager.widget.ViewPager.h
        public void onPageScrollStateChanged(int i) {
            super.onPageScrollStateChanged(i);
            if (ImagePreview.x().c() != null) {
                ImagePreview.x().c().onPageScrollStateChanged(i);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.k, androidx.viewpager.widget.ViewPager.h
        public void onPageScrolled(int i, float f, int i2) {
            super.onPageScrolled(i, f, i2);
            if (ImagePreview.x().c() != null) {
                ImagePreview.x().c().onPageScrolled(i, f, i2);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.k, androidx.viewpager.widget.ViewPager.h
        public void onPageSelected(int i) {
            super.onPageSelected(i);
            if (ImagePreview.x().c() != null) {
                ImagePreview.x().c().onPageSelected(i);
            }
            ImagePreviewActivity.this.q0 = i;
            ImagePreviewActivity imagePreviewActivity = ImagePreviewActivity.this;
            imagePreviewActivity.K0 = ((ImageInfo) imagePreviewActivity.p0.get(i)).getOriginUrl();
            ImagePreviewActivity.this.t0 = ImagePreview.x().a(ImagePreviewActivity.this.q0);
            if (ImagePreviewActivity.this.t0) {
                ImagePreviewActivity imagePreviewActivity2 = ImagePreviewActivity.this;
                imagePreviewActivity2.b(imagePreviewActivity2.K0);
            } else {
                ImagePreviewActivity.this.c();
            }
            TextView textView = ImagePreviewActivity.this.x0;
            String string = ImagePreviewActivity.this.getString(R.string.indicator);
            textView.setText(String.format(string, (ImagePreviewActivity.this.q0 + 1) + "", "" + ImagePreviewActivity.this.p0.size()));
            if (ImagePreviewActivity.this.F0) {
                ImagePreviewActivity.this.z0.setVisibility(8);
                ImagePreviewActivity.this.M0 = 0;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends cc.shinichi.library.a.a {
        b() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // cc.shinichi.library.a.a
        public void a(@NonNull File file, @Nullable f<? super File> fVar) {
            super.a(file, fVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements cc.shinichi.library.a.e.a.a {
        c() {
        }

        @Override // cc.shinichi.library.a.e.a.a
        public void a(String str, boolean z, int i, long j, long j2) {
            if (z) {
                Message obtainMessage = ImagePreviewActivity.this.L0.obtainMessage();
                Bundle bundle = new Bundle();
                bundle.putString("url", str);
                obtainMessage.what = 1;
                obtainMessage.obj = bundle;
                ImagePreviewActivity.this.L0.sendMessage(obtainMessage);
            } else if (i != ImagePreviewActivity.this.M0) {
                ImagePreviewActivity.this.M0 = i;
                Message obtainMessage2 = ImagePreviewActivity.this.L0.obtainMessage();
                Bundle bundle2 = new Bundle();
                bundle2.putString("url", str);
                bundle2.putInt(NotificationCompat.l0, i);
                obtainMessage2.what = 2;
                obtainMessage2.obj = bundle2;
                ImagePreviewActivity.this.L0.sendMessage(obtainMessage2);
            }
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            String originUrl = this.p0.get(this.q0).getOriginUrl();
            d();
            if (this.F0) {
                c();
            } else {
                this.A0.setText("0 %");
            }
            if (b(originUrl)) {
                Message obtainMessage = this.L0.obtainMessage();
                Bundle bundle = new Bundle();
                bundle.putString("url", originUrl);
                obtainMessage.what = 1;
                obtainMessage.obj = bundle;
                this.L0.sendMessage(obtainMessage);
                return true;
            }
            d(originUrl);
        } else if (i == 1) {
            String string = ((Bundle) message.obj).getString("url");
            c();
            if (this.q0 == c(string)) {
                if (this.F0) {
                    this.z0.setVisibility(8);
                    if (ImagePreview.x().n() != null) {
                        this.E0.setVisibility(8);
                        ImagePreview.x().n().a(this.E0);
                    }
                    this.v0.a(this.p0.get(this.q0));
                } else {
                    this.v0.a(this.p0.get(this.q0));
                }
            }
        } else if (i == 2) {
            Bundle bundle2 = (Bundle) message.obj;
            String string2 = bundle2.getString("url");
            int i2 = bundle2.getInt(NotificationCompat.l0);
            if (this.q0 == c(string2)) {
                if (this.F0) {
                    c();
                    this.z0.setVisibility(0);
                    if (ImagePreview.x().n() != null) {
                        this.E0.setVisibility(0);
                        ImagePreview.x().n().a(this.E0, i2);
                    }
                } else {
                    d();
                    this.A0.setText(String.format("%s %%", String.valueOf(i2)));
                }
            }
        } else if (i == 3) {
            this.A0.setText("查看原图");
            this.y0.setVisibility(8);
            this.H0 = false;
        } else if (i == 4) {
            this.y0.setVisibility(0);
            this.H0 = true;
        }
        return true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.img_download) {
            if (androidx.core.content.c.a(this.o0, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                b();
            } else if (androidx.core.app.a.a((Activity) this, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                cc.shinichi.library.b.a.f.b.a().b(this.o0, "您拒绝了存储权限，下载失败！");
            } else {
                androidx.core.app.a.a(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1);
            }
        } else if (id == R.id.btn_show_origin) {
            this.L0.sendEmptyMessage(0);
        } else if (id == R.id.imgCloseButton) {
            onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.sh_layout_preview);
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            Window window = getWindow();
            window.clearFlags(67108864);
            window.getDecorView().setSystemUiVisibility(1280);
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        } else if (i >= 19) {
            getWindow().addFlags(67108864);
        }
        this.o0 = this;
        this.L0 = new a.HandlerC0105a(this);
        this.p0 = ImagePreview.x().h();
        List<ImageInfo> list = this.p0;
        if (list == null || list.size() == 0) {
            onBackPressed();
            return;
        }
        this.q0 = ImagePreview.x().i();
        this.r0 = ImagePreview.x().t();
        this.s0 = ImagePreview.x().s();
        this.u0 = ImagePreview.x().u();
        this.K0 = this.p0.get(this.q0).getOriginUrl();
        this.t0 = ImagePreview.x().a(this.q0);
        if (this.t0) {
            b(this.K0);
        }
        this.D0 = findViewById(R.id.rootView);
        this.w0 = (HackyViewPager) findViewById(R.id.viewPager);
        this.x0 = (TextView) findViewById(R.id.tv_indicator);
        this.y0 = (FrameLayout) findViewById(R.id.fm_image_show_origin_container);
        this.z0 = (FrameLayout) findViewById(R.id.fm_center_progress_container);
        this.y0.setVisibility(8);
        this.z0.setVisibility(8);
        if (ImagePreview.x().o() != -1) {
            this.E0 = View.inflate(this.o0, ImagePreview.x().o(), null);
            if (this.E0 != null) {
                this.z0.removeAllViews();
                this.z0.addView(this.E0);
                this.F0 = true;
            } else {
                this.F0 = false;
            }
        } else {
            this.F0 = false;
        }
        this.A0 = (Button) findViewById(R.id.btn_show_origin);
        this.B0 = (ImageView) findViewById(R.id.img_download);
        this.C0 = (ImageView) findViewById(R.id.imgCloseButton);
        this.B0.setImageResource(ImagePreview.x().e());
        this.C0.setImageResource(ImagePreview.x().d());
        this.C0.setOnClickListener(this);
        this.A0.setOnClickListener(this);
        this.B0.setOnClickListener(this);
        if (!this.u0) {
            this.x0.setVisibility(8);
            this.G0 = false;
        } else if (this.p0.size() > 1) {
            this.x0.setVisibility(0);
            this.G0 = true;
        } else {
            this.x0.setVisibility(8);
            this.G0 = false;
        }
        if (this.r0) {
            this.B0.setVisibility(0);
            this.I0 = true;
        } else {
            this.B0.setVisibility(8);
            this.I0 = false;
        }
        if (this.s0) {
            this.C0.setVisibility(0);
            this.J0 = true;
        } else {
            this.C0.setVisibility(8);
            this.J0 = false;
        }
        TextView textView = this.x0;
        String string = getString(R.string.indicator);
        textView.setText(String.format(string, (this.q0 + 1) + "", "" + this.p0.size()));
        this.v0 = new cc.shinichi.library.view.a(this, this.p0);
        this.w0.setAdapter(this.v0);
        this.w0.setCurrentItem(this.q0);
        this.w0.a(new a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ImagePreview.x().v();
        cc.shinichi.library.view.a aVar = this.v0;
        if (aVar != null) {
            aVar.d();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.a.b
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr[i2] == 0) {
                    b();
                } else {
                    cc.shinichi.library.b.a.f.b.a().b(this.o0, "您拒绝了存储权限，下载失败！");
                }
            }
        }
    }

    private int c(String str) {
        for (int i = 0; i < this.p0.size(); i++) {
            if (str.equalsIgnoreCase(this.p0.get(i).getOriginUrl())) {
                return i;
            }
        }
        return 0;
    }

    private void d() {
        this.L0.sendEmptyMessage(4);
    }

    private void d(String str) {
        com.bumptech.glide.c.e(this.o0).g().a(str).b((h<File>) new b());
        cc.shinichi.library.a.e.a.b.a(str, new c());
    }

    private void b() {
        cc.shinichi.library.b.a.d.a.a(this.o0.getApplicationContext(), this.K0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.L0.sendEmptyMessage(3);
    }

    public static void a(Context context) {
        if (context != null) {
            Intent intent = new Intent();
            intent.setClass(context, ImagePreviewActivity.class);
            context.startActivity(intent);
            ((Activity) context).overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        }
    }

    public void b(float f) {
        this.D0.setBackgroundColor(a(f));
        if (f >= 1.0f) {
            if (this.G0) {
                this.x0.setVisibility(0);
            }
            if (this.H0) {
                this.y0.setVisibility(0);
            }
            if (this.I0) {
                this.B0.setVisibility(0);
            }
            if (this.J0) {
                this.C0.setVisibility(0);
                return;
            }
            return;
        }
        this.x0.setVisibility(8);
        this.y0.setVisibility(8);
        this.B0.setVisibility(8);
        this.C0.setVisibility(8);
    }

    public int a(float f) {
        String lowerCase = Integer.toHexString((int) (Math.min(1.0f, Math.max(0.0f, f)) * 255.0f)).toLowerCase();
        StringBuilder sb = new StringBuilder();
        sb.append("#");
        sb.append(lowerCase.length() < 2 ? "0" : "");
        sb.append(lowerCase);
        sb.append("000000");
        return Color.parseColor(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str) {
        File a2 = cc.shinichi.library.a.b.a(this.o0, str);
        if (a2 == null || !a2.exists()) {
            d();
            return false;
        }
        c();
        return true;
    }
}

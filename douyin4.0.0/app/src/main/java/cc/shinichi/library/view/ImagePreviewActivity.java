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
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;
import cc.shinichi.library.ImagePreview;
import cc.shinichi.library.bean.ImageInfo;
import cc.shinichi.library.p070a.FileTarget;
import cc.shinichi.library.p070a.ImageLoader;
import cc.shinichi.library.p070a.p072b.p073a.OnProgressListener;
import cc.shinichi.library.p070a.p072b.p073a.ProgressManager;
import cc.shinichi.library.p074b.p075a.p076a.HandlerUtils;
import cc.shinichi.library.p074b.p075a.p079d.DownloadPictureUtil;
import cc.shinichi.library.p074b.p075a.p081f.ToastUtil;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.p156b.Transition;
import com.niming.framework.C5124R;
import java.io.File;
import java.util.List;

/* loaded from: classes.dex */
public class ImagePreviewActivity extends AppCompatActivity implements Handler.Callback, View.OnClickListener {

    /* renamed from: a */
    public static final String f10151a = "ImagePreview";

    /* renamed from: b */
    private Context f10152b;

    /* renamed from: c */
    private List<ImageInfo> f10153c;

    /* renamed from: d */
    private int f10154d;

    /* renamed from: e */
    private boolean f10155e;

    /* renamed from: f */
    private boolean f10156f;

    /* renamed from: g */
    private boolean f10157g;

    /* renamed from: h */
    private boolean f10158h;

    /* renamed from: i */
    private ImagePreviewAdapter f10159i;

    /* renamed from: j */
    private HackyViewPager f10160j;

    /* renamed from: k */
    private TextView f10161k;

    /* renamed from: l */
    private FrameLayout f10162l;

    /* renamed from: m */
    private FrameLayout f10163m;

    /* renamed from: n */
    private Button f10164n;

    /* renamed from: o */
    private ImageView f10165o;

    /* renamed from: p */
    private ImageView f10166p;

    /* renamed from: q */
    private View f10167q;

    /* renamed from: r */
    private View f10168r;

    /* renamed from: y */
    private HandlerUtils.HandlerC1439a f10175y;

    /* renamed from: s */
    private boolean f10169s = false;

    /* renamed from: t */
    private boolean f10170t = false;

    /* renamed from: u */
    private boolean f10171u = false;

    /* renamed from: v */
    private boolean f10172v = false;

    /* renamed from: w */
    private boolean f10173w = false;

    /* renamed from: x */
    private String f10174x = "";

    /* renamed from: z */
    private int f10176z = 0;

    /* renamed from: a */
    public static void m34056a(Context context) {
        if (context != null) {
            Intent intent = new Intent();
            intent.setClass(context, ImagePreviewActivity.class);
            context.startActivity(intent);
            ((Activity) context).overridePendingTransition(C5124R.anim.fade_in, C5124R.anim.fade_out);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C5124R.C5127layout.sh_layout_preview);
        if (Build.VERSION.SDK_INT >= 21) {
            Window window = getWindow();
            window.clearFlags(67108864);
            window.getDecorView().setSystemUiVisibility(1280);
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        } else if (Build.VERSION.SDK_INT >= 19) {
            getWindow().addFlags(67108864);
        }
        this.f10152b = this;
        this.f10175y = new HandlerUtils.HandlerC1439a(this);
        this.f10153c = ImagePreview.m34297a().m34284b();
        List<ImageInfo> list = this.f10153c;
        if (list == null || list.size() == 0) {
            onBackPressed();
            return;
        }
        this.f10154d = ImagePreview.m34297a().m34279c();
        this.f10155e = ImagePreview.m34297a().m34276d();
        this.f10156f = ImagePreview.m34297a().m34273e();
        this.f10158h = ImagePreview.m34297a().m34257p();
        this.f10174x = this.f10153c.get(this.f10154d).getOriginUrl();
        this.f10157g = ImagePreview.m34297a().m34283b(this.f10154d);
        if (this.f10157g) {
            m34045b(this.f10174x);
        }
        this.f10167q = findViewById(C5124R.C5126id.rootView);
        this.f10160j = (HackyViewPager) findViewById(C5124R.C5126id.viewPager);
        this.f10161k = (TextView) findViewById(C5124R.C5126id.tv_indicator);
        this.f10162l = (FrameLayout) findViewById(C5124R.C5126id.fm_image_show_origin_container);
        this.f10163m = (FrameLayout) findViewById(C5124R.C5126id.fm_center_progress_container);
        this.f10162l.setVisibility(8);
        this.f10163m.setVisibility(8);
        if (ImagePreview.m34297a().m34251v() != -1) {
            this.f10168r = View.inflate(this.f10152b, ImagePreview.m34297a().m34251v(), null);
            if (this.f10168r != null) {
                this.f10163m.removeAllViews();
                this.f10163m.addView(this.f10168r);
                this.f10169s = true;
            } else {
                this.f10169s = false;
            }
        } else {
            this.f10169s = false;
        }
        this.f10164n = (Button) findViewById(C5124R.C5126id.btn_show_origin);
        this.f10165o = (ImageView) findViewById(C5124R.C5126id.img_download);
        this.f10166p = (ImageView) findViewById(C5124R.C5126id.imgCloseButton);
        this.f10165o.setImageResource(ImagePreview.m34297a().m34258o());
        this.f10166p.setImageResource(ImagePreview.m34297a().m34259n());
        this.f10166p.setOnClickListener(this);
        this.f10164n.setOnClickListener(this);
        this.f10165o.setOnClickListener(this);
        if (!this.f10158h) {
            this.f10161k.setVisibility(8);
            this.f10170t = false;
        } else if (this.f10153c.size() > 1) {
            this.f10161k.setVisibility(0);
            this.f10170t = true;
        } else {
            this.f10161k.setVisibility(8);
            this.f10170t = false;
        }
        if (this.f10155e) {
            this.f10165o.setVisibility(0);
            this.f10172v = true;
        } else {
            this.f10165o.setVisibility(8);
            this.f10172v = false;
        }
        if (this.f10156f) {
            this.f10166p.setVisibility(0);
            this.f10173w = true;
        } else {
            this.f10166p.setVisibility(8);
            this.f10173w = false;
        }
        TextView textView = this.f10161k;
        String string = getString(C5124R.string.indicator);
        textView.setText(String.format(string, (this.f10154d + 1) + "", "" + this.f10153c.size()));
        this.f10159i = new ImagePreviewAdapter(this, this.f10153c);
        this.f10160j.setAdapter(this.f10159i);
        this.f10160j.setCurrentItem(this.f10154d);
        this.f10160j.m35130a(new ViewPager.C1249g() { // from class: cc.shinichi.library.view.ImagePreviewActivity.1
            @Override // androidx.viewpager.widget.ViewPager.C1249g, androidx.viewpager.widget.ViewPager.AbstractC1246d
            /* renamed from: a */
            public void mo6019a(int i) {
                super.mo6019a(i);
                if (ImagePreview.m34297a().m34253t() != null) {
                    ImagePreview.m34297a().m34253t().m34017a(i);
                }
                ImagePreviewActivity.this.f10154d = i;
                ImagePreviewActivity imagePreviewActivity = ImagePreviewActivity.this;
                imagePreviewActivity.f10174x = ((ImageInfo) imagePreviewActivity.f10153c.get(i)).getOriginUrl();
                ImagePreviewActivity.this.f10157g = ImagePreview.m34297a().m34283b(ImagePreviewActivity.this.f10154d);
                if (ImagePreviewActivity.this.f10157g) {
                    ImagePreviewActivity imagePreviewActivity2 = ImagePreviewActivity.this;
                    imagePreviewActivity2.m34045b(imagePreviewActivity2.f10174x);
                } else {
                    ImagePreviewActivity.this.m34050b();
                }
                TextView textView2 = ImagePreviewActivity.this.f10161k;
                String string2 = ImagePreviewActivity.this.getString(C5124R.string.indicator);
                textView2.setText(String.format(string2, (ImagePreviewActivity.this.f10154d + 1) + "", "" + ImagePreviewActivity.this.f10153c.size()));
                if (ImagePreviewActivity.this.f10169s) {
                    ImagePreviewActivity.this.f10163m.setVisibility(8);
                    ImagePreviewActivity.this.f10176z = 0;
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.C1249g, androidx.viewpager.widget.ViewPager.AbstractC1246d
            /* renamed from: a */
            public void mo6018a(int i, float f, int i2) {
                super.mo6018a(i, f, i2);
                if (ImagePreview.m34297a().m34253t() != null) {
                    ImagePreview.m34297a().m34253t().m34016a(i, f, i2);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.C1249g, androidx.viewpager.widget.ViewPager.AbstractC1246d
            /* renamed from: b */
            public void mo6017b(int i) {
                super.mo6017b(i);
                if (ImagePreview.m34297a().m34253t() != null) {
                    ImagePreview.m34297a().m34253t().m34015b(i);
                }
            }
        });
    }

    /* renamed from: a */
    private void m34058a() {
        DownloadPictureUtil.m34095a(this.f10152b.getApplicationContext(), this.f10174x);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(C5124R.anim.fade_in, C5124R.anim.fade_out);
    }

    /* renamed from: a */
    public int m34057a(float f) {
        String lowerCase = Integer.toHexString((int) (Math.min(1.0f, Math.max(0.0f, f)) * 255.0f)).toLowerCase();
        StringBuilder sb = new StringBuilder();
        sb.append("#");
        sb.append(lowerCase.length() < 2 ? "0" : "");
        sb.append(lowerCase);
        sb.append("000000");
        return Color.parseColor(sb.toString());
    }

    /* renamed from: b */
    public void m34049b(float f) {
        this.f10167q.setBackgroundColor(m34057a(f));
        if (f >= 1.0f) {
            if (this.f10170t) {
                this.f10161k.setVisibility(0);
            }
            if (this.f10171u) {
                this.f10162l.setVisibility(0);
            }
            if (this.f10172v) {
                this.f10165o.setVisibility(0);
            }
            if (this.f10173w) {
                this.f10166p.setVisibility(0);
                return;
            }
            return;
        }
        this.f10161k.setVisibility(8);
        this.f10162l.setVisibility(8);
        this.f10165o.setVisibility(8);
        this.f10166p.setVisibility(8);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            String originUrl = this.f10153c.get(this.f10154d).getOriginUrl();
            m34044c();
            if (this.f10169s) {
                m34050b();
            } else {
                this.f10164n.setText("0 %");
            }
            if (m34045b(originUrl)) {
                Message obtainMessage = this.f10175y.obtainMessage();
                Bundle bundle = new Bundle();
                bundle.putString("url", originUrl);
                obtainMessage.what = 1;
                obtainMessage.obj = bundle;
                this.f10175y.sendMessage(obtainMessage);
                return true;
            }
            m34042c(originUrl);
        } else if (message.what == 1) {
            String string = ((Bundle) message.obj).getString("url");
            m34050b();
            if (this.f10154d == m34051a(string)) {
                if (this.f10169s) {
                    this.f10163m.setVisibility(8);
                    if (ImagePreview.m34297a().m34252u() != null) {
                        this.f10168r.setVisibility(8);
                        ImagePreview.m34297a().m34252u().m34014a(this.f10168r);
                    }
                    this.f10159i.m34033a(this.f10153c.get(this.f10154d));
                } else {
                    this.f10159i.m34033a(this.f10153c.get(this.f10154d));
                }
            }
        } else if (message.what == 2) {
            Bundle bundle2 = (Bundle) message.obj;
            String string2 = bundle2.getString("url");
            int i = bundle2.getInt(NotificationCompat.f4168al);
            if (this.f10154d == m34051a(string2)) {
                if (this.f10169s) {
                    m34050b();
                    this.f10163m.setVisibility(0);
                    if (ImagePreview.m34297a().m34252u() != null) {
                        this.f10168r.setVisibility(0);
                        ImagePreview.m34297a().m34252u().m34013a(this.f10168r, i);
                    }
                } else {
                    m34044c();
                    this.f10164n.setText(String.format("%s %%", String.valueOf(i)));
                }
            }
        } else if (message.what == 3) {
            this.f10164n.setText("查看原图");
            this.f10162l.setVisibility(8);
            this.f10171u = false;
        } else if (message.what == 4) {
            this.f10162l.setVisibility(0);
            this.f10171u = true;
        }
        return true;
    }

    /* renamed from: a */
    private int m34051a(String str) {
        for (int i = 0; i < this.f10153c.size(); i++) {
            if (str.equalsIgnoreCase(this.f10153c.get(i).getOriginUrl())) {
                return i;
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m34045b(String str) {
        File a = ImageLoader.m34243a(this.f10152b, str);
        if (a == null || !a.exists()) {
            m34044c();
            return false;
        }
        m34050b();
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == C5124R.C5126id.img_download) {
            if (ContextCompat.m39726b(this.f10152b, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                m34058a();
            } else if (ActivityCompat.m39990a((Activity) this, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                ToastUtil.m34062a().m34061a(this.f10152b, "您拒绝了存储权限，下载失败！");
            } else {
                ActivityCompat.m39989a(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1);
            }
        } else if (id == C5124R.C5126id.btn_show_origin) {
            this.f10175y.sendEmptyMessage(0);
        } else if (id == C5124R.C5126id.imgCloseButton) {
            onBackPressed();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.AbstractC0480a
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr[i2] == 0) {
                    m34058a();
                } else {
                    ToastUtil.m34062a().m34061a(this.f10152b, "您拒绝了存储权限，下载失败！");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ImagePreview.m34297a().m34250w();
        ImagePreviewAdapter aVar = this.f10159i;
        if (aVar != null) {
            aVar.m34024d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m34050b() {
        this.f10175y.sendEmptyMessage(3);
    }

    /* renamed from: c */
    private void m34044c() {
        this.f10175y.sendEmptyMessage(4);
    }

    /* renamed from: c */
    private void m34042c(String str) {
        Glide.m28636c(this.f10152b).mo11784n().mo11816a(str).m28498a((RequestBuilder<File>) new FileTarget() { // from class: cc.shinichi.library.view.ImagePreviewActivity.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // cc.shinichi.library.p070a.FileTarget
            /* renamed from: a */
            public void mo7038a(@NonNull File file, @Nullable Transition<? super File> fVar) {
                super.mo7038a(file, fVar);
            }
        });
        ProgressManager.m34240a(str, new OnProgressListener() { // from class: cc.shinichi.library.view.ImagePreviewActivity.3
            @Override // cc.shinichi.library.p070a.p072b.p073a.OnProgressListener
            /* renamed from: a */
            public void mo6384a(String str2, boolean z, int i, long j, long j2) {
                if (z) {
                    Message obtainMessage = ImagePreviewActivity.this.f10175y.obtainMessage();
                    Bundle bundle = new Bundle();
                    bundle.putString("url", str2);
                    obtainMessage.what = 1;
                    obtainMessage.obj = bundle;
                    ImagePreviewActivity.this.f10175y.sendMessage(obtainMessage);
                } else if (i != ImagePreviewActivity.this.f10176z) {
                    ImagePreviewActivity.this.f10176z = i;
                    Message obtainMessage2 = ImagePreviewActivity.this.f10175y.obtainMessage();
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("url", str2);
                    bundle2.putInt(NotificationCompat.f4168al, i);
                    obtainMessage2.what = 2;
                    obtainMessage2.obj = bundle2;
                    ImagePreviewActivity.this.f10175y.sendMessage(obtainMessage2);
                }
            }
        });
    }
}

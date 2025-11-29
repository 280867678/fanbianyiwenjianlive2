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
import cc.shinichi.library.p068a.FileTarget;
import cc.shinichi.library.p068a.ImageLoader;
import cc.shinichi.library.p068a.p070b.p071a.OnProgressListener;
import cc.shinichi.library.p068a.p070b.p071a.ProgressManager;
import cc.shinichi.library.p072b.p073a.p074a.HandlerUtils;
import cc.shinichi.library.p072b.p073a.p077d.DownloadPictureUtil;
import cc.shinichi.library.p072b.p073a.p079f.ToastUtil;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.p149b.Transition;
import com.niming.framework.C4728R;
import java.io.File;
import java.util.List;

/* loaded from: classes.dex */
public class ImagePreviewActivity extends AppCompatActivity implements Handler.Callback, View.OnClickListener {

    /* renamed from: a */
    public static final String f8627a = "ImagePreview";

    /* renamed from: b */
    private Context f8628b;

    /* renamed from: c */
    private List<ImageInfo> f8629c;

    /* renamed from: d */
    private int f8630d;

    /* renamed from: e */
    private boolean f8631e;

    /* renamed from: f */
    private boolean f8632f;

    /* renamed from: g */
    private boolean f8633g;

    /* renamed from: h */
    private boolean f8634h;

    /* renamed from: i */
    private ImagePreviewAdapter f8635i;

    /* renamed from: j */
    private HackyViewPager f8636j;

    /* renamed from: k */
    private TextView f8637k;

    /* renamed from: l */
    private FrameLayout f8638l;

    /* renamed from: m */
    private FrameLayout f8639m;

    /* renamed from: n */
    private Button f8640n;

    /* renamed from: o */
    private ImageView f8641o;

    /* renamed from: p */
    private ImageView f8642p;

    /* renamed from: q */
    private View f8643q;

    /* renamed from: r */
    private View f8644r;

    /* renamed from: y */
    private HandlerUtils.HandlerC1234a f8651y;

    /* renamed from: s */
    private boolean f8645s = false;

    /* renamed from: t */
    private boolean f8646t = false;

    /* renamed from: u */
    private boolean f8647u = false;

    /* renamed from: v */
    private boolean f8648v = false;

    /* renamed from: w */
    private boolean f8649w = false;

    /* renamed from: x */
    private String f8650x = "";

    /* renamed from: z */
    private int f8652z = 0;

    /* renamed from: a */
    public static void m30199a(Context context) {
        if (context != null) {
            Intent intent = new Intent();
            intent.setClass(context, ImagePreviewActivity.class);
            context.startActivity(intent);
            ((Activity) context).overridePendingTransition(C4728R.anim.fade_in, C4728R.anim.fade_out);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C4728R.C4731layout.sh_layout_preview);
        if (Build.VERSION.SDK_INT >= 21) {
            Window window = getWindow();
            window.clearFlags(67108864);
            window.getDecorView().setSystemUiVisibility(1280);
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        } else if (Build.VERSION.SDK_INT >= 19) {
            getWindow().addFlags(67108864);
        }
        this.f8628b = this;
        this.f8651y = new HandlerUtils.HandlerC1234a(this);
        this.f8629c = ImagePreview.m30440a().m30427b();
        List<ImageInfo> list = this.f8629c;
        if (list == null || list.size() == 0) {
            onBackPressed();
            return;
        }
        this.f8630d = ImagePreview.m30440a().m30422c();
        this.f8631e = ImagePreview.m30440a().m30419d();
        this.f8632f = ImagePreview.m30440a().m30416e();
        this.f8634h = ImagePreview.m30440a().m30400p();
        this.f8650x = this.f8629c.get(this.f8630d).getOriginUrl();
        this.f8633g = ImagePreview.m30440a().m30426b(this.f8630d);
        if (this.f8633g) {
            m30188b(this.f8650x);
        }
        this.f8643q = findViewById(C4728R.C4730id.rootView);
        this.f8636j = (HackyViewPager) findViewById(C4728R.C4730id.viewPager);
        this.f8637k = (TextView) findViewById(C4728R.C4730id.tv_indicator);
        this.f8638l = (FrameLayout) findViewById(C4728R.C4730id.fm_image_show_origin_container);
        this.f8639m = (FrameLayout) findViewById(C4728R.C4730id.fm_center_progress_container);
        this.f8638l.setVisibility(8);
        this.f8639m.setVisibility(8);
        if (ImagePreview.m30440a().m30394v() != -1) {
            this.f8644r = View.inflate(this.f8628b, ImagePreview.m30440a().m30394v(), null);
            if (this.f8644r != null) {
                this.f8639m.removeAllViews();
                this.f8639m.addView(this.f8644r);
                this.f8645s = true;
            } else {
                this.f8645s = false;
            }
        } else {
            this.f8645s = false;
        }
        this.f8640n = (Button) findViewById(C4728R.C4730id.btn_show_origin);
        this.f8641o = (ImageView) findViewById(C4728R.C4730id.img_download);
        this.f8642p = (ImageView) findViewById(C4728R.C4730id.imgCloseButton);
        this.f8641o.setImageResource(ImagePreview.m30440a().m30401o());
        this.f8642p.setImageResource(ImagePreview.m30440a().m30402n());
        this.f8642p.setOnClickListener(this);
        this.f8640n.setOnClickListener(this);
        this.f8641o.setOnClickListener(this);
        if (!this.f8634h) {
            this.f8637k.setVisibility(8);
            this.f8646t = false;
        } else if (this.f8629c.size() > 1) {
            this.f8637k.setVisibility(0);
            this.f8646t = true;
        } else {
            this.f8637k.setVisibility(8);
            this.f8646t = false;
        }
        if (this.f8631e) {
            this.f8641o.setVisibility(0);
            this.f8648v = true;
        } else {
            this.f8641o.setVisibility(8);
            this.f8648v = false;
        }
        if (this.f8632f) {
            this.f8642p.setVisibility(0);
            this.f8649w = true;
        } else {
            this.f8642p.setVisibility(8);
            this.f8649w = false;
        }
        TextView textView = this.f8637k;
        String string = getString(C4728R.string.indicator);
        textView.setText(String.format(string, (this.f8630d + 1) + "", "" + this.f8629c.size()));
        this.f8635i = new ImagePreviewAdapter(this, this.f8629c);
        this.f8636j.setAdapter(this.f8635i);
        this.f8636j.setCurrentItem(this.f8630d);
        this.f8636j.m31144a(new ViewPager.C1088g() { // from class: cc.shinichi.library.view.ImagePreviewActivity.1
            @Override // androidx.viewpager.widget.ViewPager.C1088g, androidx.viewpager.widget.ViewPager.AbstractC1085d
            /* renamed from: a */
            public void mo4096a(int i) {
                super.mo4096a(i);
                if (ImagePreview.m30440a().m30396t() != null) {
                    ImagePreview.m30440a().m30396t().m30160a(i);
                }
                ImagePreviewActivity.this.f8630d = i;
                ImagePreviewActivity imagePreviewActivity = ImagePreviewActivity.this;
                imagePreviewActivity.f8650x = ((ImageInfo) imagePreviewActivity.f8629c.get(i)).getOriginUrl();
                ImagePreviewActivity.this.f8633g = ImagePreview.m30440a().m30426b(ImagePreviewActivity.this.f8630d);
                if (ImagePreviewActivity.this.f8633g) {
                    ImagePreviewActivity imagePreviewActivity2 = ImagePreviewActivity.this;
                    imagePreviewActivity2.m30188b(imagePreviewActivity2.f8650x);
                } else {
                    ImagePreviewActivity.this.m30193b();
                }
                TextView textView2 = ImagePreviewActivity.this.f8637k;
                String string2 = ImagePreviewActivity.this.getString(C4728R.string.indicator);
                textView2.setText(String.format(string2, (ImagePreviewActivity.this.f8630d + 1) + "", "" + ImagePreviewActivity.this.f8629c.size()));
                if (ImagePreviewActivity.this.f8645s) {
                    ImagePreviewActivity.this.f8639m.setVisibility(8);
                    ImagePreviewActivity.this.f8652z = 0;
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.C1088g, androidx.viewpager.widget.ViewPager.AbstractC1085d
            /* renamed from: a */
            public void mo4095a(int i, float f, int i2) {
                super.mo4095a(i, f, i2);
                if (ImagePreview.m30440a().m30396t() != null) {
                    ImagePreview.m30440a().m30396t().m30159a(i, f, i2);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.C1088g, androidx.viewpager.widget.ViewPager.AbstractC1085d
            /* renamed from: b */
            public void mo4082b(int i) {
                super.mo4082b(i);
                if (ImagePreview.m30440a().m30396t() != null) {
                    ImagePreview.m30440a().m30396t().m30158b(i);
                }
            }
        });
    }

    /* renamed from: a */
    private void m30201a() {
        DownloadPictureUtil.m30238a(this.f8628b.getApplicationContext(), this.f8650x);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(C4728R.anim.fade_in, C4728R.anim.fade_out);
    }

    /* renamed from: a */
    public int m30200a(float f) {
        String lowerCase = Integer.toHexString((int) (Math.min(1.0f, Math.max(0.0f, f)) * 255.0f)).toLowerCase();
        StringBuilder sb = new StringBuilder();
        sb.append("#");
        sb.append(lowerCase.length() < 2 ? "0" : "");
        sb.append(lowerCase);
        sb.append("000000");
        return Color.parseColor(sb.toString());
    }

    /* renamed from: b */
    public void m30192b(float f) {
        this.f8643q.setBackgroundColor(m30200a(f));
        if (f >= 1.0f) {
            if (this.f8646t) {
                this.f8637k.setVisibility(0);
            }
            if (this.f8647u) {
                this.f8638l.setVisibility(0);
            }
            if (this.f8648v) {
                this.f8641o.setVisibility(0);
            }
            if (this.f8649w) {
                this.f8642p.setVisibility(0);
                return;
            }
            return;
        }
        this.f8637k.setVisibility(8);
        this.f8638l.setVisibility(8);
        this.f8641o.setVisibility(8);
        this.f8642p.setVisibility(8);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            String originUrl = this.f8629c.get(this.f8630d).getOriginUrl();
            m30187c();
            if (this.f8645s) {
                m30193b();
            } else {
                this.f8640n.setText("0 %");
            }
            if (m30188b(originUrl)) {
                Message obtainMessage = this.f8651y.obtainMessage();
                Bundle bundle = new Bundle();
                bundle.putString("url", originUrl);
                obtainMessage.what = 1;
                obtainMessage.obj = bundle;
                this.f8651y.sendMessage(obtainMessage);
                return true;
            }
            m30185c(originUrl);
        } else if (message.what == 1) {
            String string = ((Bundle) message.obj).getString("url");
            m30193b();
            if (this.f8630d == m30194a(string)) {
                if (this.f8645s) {
                    this.f8639m.setVisibility(8);
                    if (ImagePreview.m30440a().m30395u() != null) {
                        this.f8644r.setVisibility(8);
                        ImagePreview.m30440a().m30395u().m30157a(this.f8644r);
                    }
                    this.f8635i.m30176a(this.f8629c.get(this.f8630d));
                } else {
                    this.f8635i.m30176a(this.f8629c.get(this.f8630d));
                }
            }
        } else if (message.what == 2) {
            Bundle bundle2 = (Bundle) message.obj;
            String string2 = bundle2.getString("url");
            int i = bundle2.getInt(NotificationCompat.f2837aj);
            if (this.f8630d == m30194a(string2)) {
                if (this.f8645s) {
                    m30193b();
                    this.f8639m.setVisibility(0);
                    if (ImagePreview.m30440a().m30395u() != null) {
                        this.f8644r.setVisibility(0);
                        ImagePreview.m30440a().m30395u().m30156a(this.f8644r, i);
                    }
                } else {
                    m30187c();
                    this.f8640n.setText(String.format("%s %%", String.valueOf(i)));
                }
            }
        } else if (message.what == 3) {
            this.f8640n.setText("查看原图");
            this.f8638l.setVisibility(8);
            this.f8647u = false;
        } else if (message.what == 4) {
            this.f8638l.setVisibility(0);
            this.f8647u = true;
        }
        return true;
    }

    /* renamed from: a */
    private int m30194a(String str) {
        for (int i = 0; i < this.f8629c.size(); i++) {
            if (str.equalsIgnoreCase(this.f8629c.get(i).getOriginUrl())) {
                return i;
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m30188b(String str) {
        File a = ImageLoader.m30386a(this.f8628b, str);
        if (a == null || !a.exists()) {
            m30187c();
            return false;
        }
        m30193b();
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == C4728R.C4730id.img_download) {
            if (ContextCompat.m35930b(this.f8628b, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                m30201a();
            } else if (ActivityCompat.m36189a((Activity) this, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                ToastUtil.m30205a().m30204a(this.f8628b, "您拒绝了存储权限，下载失败！");
            } else {
                ActivityCompat.m36188a(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1);
            }
        } else if (id == C4728R.C4730id.btn_show_origin) {
            this.f8651y.sendEmptyMessage(0);
        } else if (id == C4728R.C4730id.imgCloseButton) {
            onBackPressed();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.AbstractC0364a
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr[i2] == 0) {
                    m30201a();
                } else {
                    ToastUtil.m30205a().m30204a(this.f8628b, "您拒绝了存储权限，下载失败！");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ImagePreview.m30440a().m30393w();
        ImagePreviewAdapter aVar = this.f8635i;
        if (aVar != null) {
            aVar.m30167d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m30193b() {
        this.f8651y.sendEmptyMessage(3);
    }

    /* renamed from: c */
    private void m30187c() {
        this.f8651y.sendEmptyMessage(4);
    }

    /* renamed from: c */
    private void m30185c(String str) {
        Glide.m25503c(this.f8628b).mo9404n().mo9436a(str).m25365a((RequestBuilder<File>) new FileTarget() { // from class: cc.shinichi.library.view.ImagePreviewActivity.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // cc.shinichi.library.p068a.FileTarget
            /* renamed from: a */
            public void mo7619a(@NonNull File file, @Nullable Transition<? super File> fVar) {
                super.mo7619a(file, fVar);
            }
        });
        ProgressManager.m30383a(str, new OnProgressListener() { // from class: cc.shinichi.library.view.ImagePreviewActivity.3
            @Override // cc.shinichi.library.p068a.p070b.p071a.OnProgressListener
            /* renamed from: a */
            public void mo6351a(String str2, boolean z, int i, long j, long j2) {
                if (z) {
                    Message obtainMessage = ImagePreviewActivity.this.f8651y.obtainMessage();
                    Bundle bundle = new Bundle();
                    bundle.putString("url", str2);
                    obtainMessage.what = 1;
                    obtainMessage.obj = bundle;
                    ImagePreviewActivity.this.f8651y.sendMessage(obtainMessage);
                } else if (i != ImagePreviewActivity.this.f8652z) {
                    ImagePreviewActivity.this.f8652z = i;
                    Message obtainMessage2 = ImagePreviewActivity.this.f8651y.obtainMessage();
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("url", str2);
                    bundle2.putInt(NotificationCompat.f2837aj, i);
                    obtainMessage2.what = 2;
                    obtainMessage2.obj = bundle2;
                    ImagePreviewActivity.this.f8651y.sendMessage(obtainMessage2);
                }
            }
        });
    }
}

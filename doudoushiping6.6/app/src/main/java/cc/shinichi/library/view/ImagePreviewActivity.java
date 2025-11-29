package cc.shinichi.library.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0239m;
import android.support.p019v4.app.ActivityCompat;
import android.support.p019v4.app.NotificationCompat;
import android.support.p019v4.content.ContextCompat;
import android.support.p019v4.view.ViewPager;
import android.support.p022v7.app.AppCompatActivity;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import cc.shinichi.library.C1007R;
import cc.shinichi.library.ImagePreview;
import cc.shinichi.library.bean.ImageInfo;
import cc.shinichi.library.p028a.C1014a;
import cc.shinichi.library.p028a.C1015b;
import cc.shinichi.library.p029b.p030a.C1017a;
import cc.shinichi.library.p029b.p033d.C1031a;
import cc.shinichi.library.p029b.p035f.C1037b;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.transition.Transition;
import com.one.cucumber.utils.C10678bc;
import java.io.File;
import java.util.List;

/* loaded from: classes2.dex */
public class ImagePreviewActivity extends AppCompatActivity implements Handler.Callback, View.OnClickListener {

    /* renamed from: a */
    public static final String f3059a = "ImagePreview";

    /* renamed from: b */
    private Context f3060b;

    /* renamed from: c */
    private List<ImageInfo> f3061c;

    /* renamed from: d */
    private int f3062d;

    /* renamed from: e */
    private boolean f3063e;

    /* renamed from: f */
    private boolean f3064f;

    /* renamed from: g */
    private boolean f3065g;

    /* renamed from: h */
    private boolean f3066h;

    /* renamed from: i */
    private ImagePreviewAdapter f3067i;

    /* renamed from: j */
    private HackyViewPager f3068j;

    /* renamed from: k */
    private TextView f3069k;

    /* renamed from: l */
    private FrameLayout f3070l;

    /* renamed from: m */
    private FrameLayout f3071m;

    /* renamed from: n */
    private Button f3072n;

    /* renamed from: o */
    private ImageView f3073o;

    /* renamed from: p */
    private ImageView f3074p;

    /* renamed from: q */
    private View f3075q;

    /* renamed from: r */
    private View f3076r;

    /* renamed from: y */
    private C1017a.HandlerC1018a f3083y;

    /* renamed from: s */
    private boolean f3077s = false;

    /* renamed from: t */
    private boolean f3078t = false;

    /* renamed from: u */
    private boolean f3079u = false;

    /* renamed from: v */
    private boolean f3080v = false;

    /* renamed from: w */
    private boolean f3081w = false;

    /* renamed from: x */
    private String f3082x = "";

    /* renamed from: z */
    private int f3084z = 0;

    /* renamed from: a */
    public static void m70105a(Context context) {
        if (context != null) {
            Intent intent = new Intent();
            intent.setClass(context, ImagePreviewActivity.class);
            context.startActivity(intent);
            ((Activity) context).overridePendingTransition(C1007R.C1008anim.fade_in, C1007R.C1008anim.fade_out);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1007R.C1011layout.sh_layout_preview);
        if (Build.VERSION.SDK_INT >= 21) {
            Window window = getWindow();
            window.clearFlags(67108864);
            window.getDecorView().setSystemUiVisibility(C10678bc.f36266a);
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        } else if (Build.VERSION.SDK_INT >= 19) {
            getWindow().addFlags(67108864);
        }
        m70108a();
        this.f3060b = this;
        this.f3083y = new C1017a.HandlerC1018a(this);
        this.f3061c = ImagePreview.m70337a().m70324b();
        List<ImageInfo> list = this.f3061c;
        if (list == null || list.size() == 0) {
            onBackPressed();
            return;
        }
        this.f3062d = ImagePreview.m70337a().m70319c();
        this.f3063e = ImagePreview.m70337a().m70316d();
        this.f3064f = ImagePreview.m70337a().m70313e();
        this.f3066h = ImagePreview.m70337a().m70291s();
        this.f3082x = this.f3061c.get(this.f3062d).getOriginUrl();
        this.f3065g = ImagePreview.m70337a().m70323b(this.f3062d);
        if (this.f3065g) {
            m70094b(this.f3082x);
        }
        this.f3075q = findViewById(C1007R.C1010id.rootView);
        this.f3068j = (HackyViewPager) findViewById(C1007R.C1010id.viewPager);
        this.f3069k = (TextView) findViewById(C1007R.C1010id.tv_indicator);
        this.f3070l = (FrameLayout) findViewById(C1007R.C1010id.fm_image_show_origin_container);
        this.f3071m = (FrameLayout) findViewById(C1007R.C1010id.fm_center_progress_container);
        this.f3070l.setVisibility(8);
        this.f3071m.setVisibility(8);
        if (ImagePreview.m70337a().m70285y() != -1) {
            this.f3076r = View.inflate(this.f3060b, ImagePreview.m70337a().m70285y(), null);
            if (this.f3076r != null) {
                this.f3071m.removeAllViews();
                this.f3071m.addView(this.f3076r);
                this.f3077s = true;
            } else {
                this.f3077s = false;
            }
        } else {
            this.f3077s = false;
        }
        this.f3072n = (Button) findViewById(C1007R.C1010id.btn_show_origin);
        this.f3073o = (ImageView) findViewById(C1007R.C1010id.img_download);
        this.f3074p = (ImageView) findViewById(C1007R.C1010id.imgCloseButton);
        this.f3073o.setImageResource(ImagePreview.m70337a().m70292r());
        this.f3074p.setImageResource(ImagePreview.m70337a().m70293q());
        this.f3074p.setOnClickListener(this);
        this.f3072n.setOnClickListener(this);
        this.f3073o.setOnClickListener(this);
        if (!this.f3066h) {
            this.f3069k.setVisibility(8);
            this.f3078t = false;
        } else if (this.f3061c.size() > 1) {
            this.f3069k.setVisibility(0);
            this.f3078t = true;
        } else {
            this.f3069k.setVisibility(8);
            this.f3078t = false;
        }
        if (ImagePreview.m70337a().m70294p() > 0) {
            this.f3069k.setBackgroundResource(ImagePreview.m70337a().m70294p());
        }
        if (this.f3063e) {
            this.f3073o.setVisibility(0);
            this.f3080v = true;
        } else {
            this.f3073o.setVisibility(8);
            this.f3080v = false;
        }
        if (this.f3064f) {
            this.f3074p.setVisibility(0);
            this.f3081w = true;
        } else {
            this.f3074p.setVisibility(8);
            this.f3081w = false;
        }
        TextView textView = this.f3069k;
        String string = getString(C1007R.string.indicator);
        textView.setText(String.format(string, (this.f3062d + 1) + "", "" + this.f3061c.size()));
        this.f3067i = new ImagePreviewAdapter(this, this.f3061c);
        this.f3068j.setAdapter(this.f3067i);
        this.f3068j.setCurrentItem(this.f3062d);
        this.f3068j.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: cc.shinichi.library.view.ImagePreviewActivity.1
            @Override // android.support.p019v4.view.ViewPager.SimpleOnPageChangeListener, android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                super.onPageSelected(i);
                if (ImagePreview.m70337a().m70287w() != null) {
                    ImagePreview.m70337a().m70287w().mo38014a(i);
                }
                ImagePreviewActivity.this.f3062d = i;
                ImagePreviewActivity imagePreviewActivity = ImagePreviewActivity.this;
                imagePreviewActivity.f3082x = ((ImageInfo) imagePreviewActivity.f3061c.get(i)).getOriginUrl();
                ImagePreviewActivity.this.f3065g = ImagePreview.m70337a().m70323b(ImagePreviewActivity.this.f3062d);
                if (ImagePreviewActivity.this.f3065g) {
                    ImagePreviewActivity imagePreviewActivity2 = ImagePreviewActivity.this;
                    imagePreviewActivity2.m70094b(imagePreviewActivity2.f3082x);
                } else {
                    ImagePreviewActivity.this.m70093c();
                }
                TextView textView2 = ImagePreviewActivity.this.f3069k;
                String string2 = ImagePreviewActivity.this.getString(C1007R.string.indicator);
                textView2.setText(String.format(string2, (ImagePreviewActivity.this.f3062d + 1) + "", "" + ImagePreviewActivity.this.f3061c.size()));
                if (ImagePreviewActivity.this.f3077s) {
                    ImagePreviewActivity.this.f3071m.setVisibility(8);
                    ImagePreviewActivity.this.f3084z = 0;
                }
            }

            @Override // android.support.p019v4.view.ViewPager.SimpleOnPageChangeListener, android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
                super.onPageScrolled(i, f, i2);
                if (ImagePreview.m70337a().m70287w() != null) {
                    ImagePreview.m70337a().m70287w().mo38013a(i, f, i2);
                }
            }

            @Override // android.support.p019v4.view.ViewPager.SimpleOnPageChangeListener, android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
                super.onPageScrollStateChanged(i);
                if (ImagePreview.m70337a().m70287w() != null) {
                    ImagePreview.m70337a().m70287w().mo38012b(i);
                }
            }
        });
    }

    /* renamed from: b */
    private void m70099b() {
        C1031a.m70144a(this.f3060b.getApplicationContext(), this.f3082x);
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(C1007R.C1008anim.fade_in, C1007R.C1008anim.fade_out);
    }

    /* renamed from: a */
    public int m70107a(float f) {
        String lowerCase = Integer.toHexString((int) (Math.min(1.0f, Math.max(0.0f, f)) * 255.0f)).toLowerCase();
        StringBuilder sb = new StringBuilder();
        sb.append("#");
        sb.append(lowerCase.length() < 2 ? "0" : "");
        sb.append(lowerCase);
        sb.append("000000");
        return Color.parseColor(sb.toString());
    }

    /* renamed from: b */
    public void m70098b(float f) {
        this.f3075q.setBackgroundColor(m70107a(f));
        if (f >= 1.0f) {
            if (this.f3078t) {
                this.f3069k.setVisibility(0);
            }
            if (this.f3079u) {
                this.f3070l.setVisibility(0);
            }
            if (this.f3080v) {
                this.f3073o.setVisibility(0);
            }
            if (this.f3081w) {
                this.f3074p.setVisibility(0);
                return;
            }
            return;
        }
        this.f3069k.setVisibility(8);
        this.f3070l.setVisibility(8);
        this.f3073o.setVisibility(8);
        this.f3074p.setVisibility(8);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            String originUrl = this.f3061c.get(this.f3062d).getOriginUrl();
            m70090d();
            if (this.f3077s) {
                m70093c();
            } else {
                this.f3072n.setText("0 %");
            }
            if (m70094b(originUrl)) {
                Message obtainMessage = this.f3083y.obtainMessage();
                Bundle bundle = new Bundle();
                bundle.putString("url", originUrl);
                obtainMessage.what = 1;
                obtainMessage.obj = bundle;
                this.f3083y.sendMessage(obtainMessage);
                return true;
            }
            m70091c(originUrl);
        } else if (message.what == 1) {
            String string = ((Bundle) message.obj).getString("url");
            m70093c();
            if (this.f3062d == m70100a(string)) {
                if (this.f3077s) {
                    this.f3071m.setVisibility(8);
                    if (ImagePreview.m70337a().m70286x() != null) {
                        this.f3076r.setVisibility(8);
                        ImagePreview.m70337a().m70286x().mo38016a(this.f3076r);
                    }
                    this.f3067i.m70081a(this.f3061c.get(this.f3062d));
                } else {
                    this.f3067i.m70081a(this.f3061c.get(this.f3062d));
                }
            }
        } else if (message.what == 2) {
            Bundle bundle2 = (Bundle) message.obj;
            String string2 = bundle2.getString("url");
            int i = bundle2.getInt(NotificationCompat.CATEGORY_PROGRESS);
            if (this.f3062d == m70100a(string2)) {
                if (this.f3077s) {
                    m70093c();
                    this.f3071m.setVisibility(0);
                    if (ImagePreview.m70337a().m70286x() != null) {
                        this.f3076r.setVisibility(0);
                        ImagePreview.m70337a().m70286x().mo38015a(this.f3076r, i);
                    }
                } else {
                    m70090d();
                    this.f3072n.setText(String.format("%s %%", String.valueOf(i)));
                }
            }
        } else if (message.what == 3) {
            this.f3072n.setText("查看原图");
            this.f3070l.setVisibility(8);
            this.f3079u = false;
        } else if (message.what == 4) {
            this.f3070l.setVisibility(0);
            this.f3079u = true;
        }
        return true;
    }

    /* renamed from: a */
    private int m70100a(String str) {
        for (int i = 0; i < this.f3061c.size(); i++) {
            if (str.equalsIgnoreCase(this.f3061c.get(i).getOriginUrl())) {
                return i;
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m70094b(String str) {
        File a = C1015b.m70280a(this.f3060b, str);
        if (a == null || !a.exists()) {
            m70090d();
            return false;
        }
        m70093c();
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == C1007R.C1010id.img_download) {
            if (ContextCompat.checkSelfPermission(this.f3060b, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                m70099b();
            } else if (ActivityCompat.shouldShowRequestPermissionRationale(this, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                C1037b.m70112a().m70111a(this.f3060b, "您拒绝了存储权限，下载失败！");
            } else {
                ActivityCompat.requestPermissions(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1);
            }
        } else if (id == C1007R.C1010id.btn_show_origin) {
            this.f3083y.sendEmptyMessage(0);
        } else if (id == C1007R.C1010id.imgCloseButton) {
            onBackPressed();
        }
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity, android.support.p019v4.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, @AbstractC0208af String[] strArr, @AbstractC0208af int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr[i2] == 0) {
                    m70099b();
                } else {
                    C1037b.m70112a().m70111a(this.f3060b, "您拒绝了存储权限，下载失败！");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ImagePreview.m70337a().m70284z();
        ImagePreviewAdapter imagePreviewAdapter = this.f3067i;
        if (imagePreviewAdapter != null) {
            imagePreviewAdapter.m70082a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m70093c() {
        this.f3083y.sendEmptyMessage(3);
    }

    /* renamed from: d */
    private void m70090d() {
        this.f3083y.sendEmptyMessage(4);
    }

    /* renamed from: c */
    private void m70091c(final String str) {
        Glide.with(this.f3060b).downloadOnly().load(str).into((RequestBuilder<File>) new C1014a() { // from class: cc.shinichi.library.view.ImagePreviewActivity.2
            @Override // cc.shinichi.library.p028a.C1014a
            /* renamed from: a */
            public void onResourceReady(@AbstractC0208af File file, @AbstractC0209ag Transition<? super File> transition) {
                Message obtainMessage = ImagePreviewActivity.this.f3083y.obtainMessage();
                Bundle bundle = new Bundle();
                bundle.putString("url", str);
                obtainMessage.what = 1;
                obtainMessage.obj = bundle;
                ImagePreviewActivity.this.f3083y.sendMessage(obtainMessage);
            }
        });
    }

    /* renamed from: a */
    protected void m70108a() {
        m70106a((Activity) this, 17170444);
    }

    /* renamed from: a */
    private void m70106a(Activity activity, @AbstractC0239m int i) {
        Window window = activity.getWindow();
        if (Build.VERSION.SDK_INT >= 21) {
            window.setNavigationBarColor(activity.getResources().getColor(i));
        }
    }
}

package com.one.cucumber.p292ui.function;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0220ap;
import android.support.p019v4.app.ActivityCompat;
import android.view.View;
import android.widget.TextView;
import com.alipay.p066b.p067a.p068a.p074e.p076b.C2712c;
import com.jaeger.library.C7741b;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseCommonActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.GIfBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p292ui.video.WonderfulAreaDetailActivity;
import com.one.cucumber.utils.C10700h;
import com.one.cucumber.utils.C10708m;
import com.one.cucumber.widget.CircleProgress;
import com.success.wtsecret.base.C11999d;
import com.umeng.socialize.net.dplus.C16398a;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import okhttp3.AbstractC19979ae;
import okhttp3.AbstractC19999e;
import okhttp3.AbstractC20001f;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.C20164z;
import org.xutils.common.util.MD5;
import org.xutils.p603ex.HttpException;

/* renamed from: com.one.cucumber.ui.function.DownloadImageActivity */
/* loaded from: classes4.dex */
public class DownloadImageActivity extends BaseCommonActivity implements Handler.Callback {

    /* renamed from: a */
    private static final String f31778a = "url";

    /* renamed from: b */
    private static final String f31779b = "id";

    /* renamed from: c */
    private static final int f31780c = 100;

    /* renamed from: d */
    private static final int f31781d = 101;

    /* renamed from: e */
    private static final int f31782e = 102;

    /* renamed from: f */
    private static final int f31783f = 103;

    /* renamed from: g */
    private CircleProgress f31784g;

    /* renamed from: h */
    private TextView f31785h;

    /* renamed from: i */
    private AbstractC19999e f31786i;

    /* renamed from: j */
    private File f31787j;

    /* renamed from: k */
    private volatile boolean f31788k = false;

    /* renamed from: l */
    private Handler f31789l = new Handler(Looper.getMainLooper(), this);

    /* renamed from: m */
    private int f31790m;

    /* renamed from: n */
    private String f31791n;

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: j */
    public void mo39879j() {
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: k */
    public String mo39878k() {
        return "DownloadImage";
    }

    /* renamed from: a */
    public static void m39891a(Context context, String str) {
        try {
            Intent intent = new Intent(context, DownloadImageActivity.class);
            intent.putExtra("url", str);
            intent.addFlags(C16398a.f51297ad);
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m39892a(Context context, int i) {
        try {
            Intent intent = new Intent(context, DownloadImageActivity.class);
            intent.putExtra("id", i);
            intent.addFlags(C16398a.f51297ad);
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: a */
    protected int mo38011a() {
        return C8607R.C8611layout.activity_download_image;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: a */
    public void mo38006a(@AbstractC0209ag Bundle bundle) {
        super.mo38006a(bundle);
        C7741b.m43974d(this, (View) null);
        C7741b.m43973e(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: a */
    public boolean mo38007a(@AbstractC0208af Intent intent) {
        this.f31790m = intent.getIntExtra("id", -1);
        this.f31791n = intent.getStringExtra("url");
        return super.mo38007a(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: b */
    public void mo38003b() {
        this.f31784g = (CircleProgress) findViewById(C8607R.C8610id.circle_progress);
        this.f31785h = (TextView) findViewById(C8607R.C8610id.tv_tips);
        if (ActivityCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            m39877n();
        } else {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: c */
    public void mo38320c() {
        m41529a(C8607R.C8610id.iv_close);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: a */
    public void mo38328a(View view) {
        finish();
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity, android.support.p019v4.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, @AbstractC0208af String[] strArr, @AbstractC0208af int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (iArr[0] == 0) {
            m39877n();
        } else {
            m39883d(C8607R.string.download_no_write_storage_permission);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f31788k = true;
        AbstractC19999e eVar = this.f31786i;
        if (eVar != null) {
            eVar.mo8428c();
            this.f31786i = null;
        }
    }

    /* renamed from: n */
    private void m39877n() {
        int i = this.f31790m;
        if (i != -1) {
            m39884c(i);
        } else if (!C11999d.m31839a(this.f31791n)) {
            m39881e(this.f31791n);
        } else {
            m39883d(C8607R.string.download_url_error);
        }
    }

    /* renamed from: c */
    private void m39884c(int i) {
        m41524b("[downloadById] id: " + i);
        C8940b.m41306a(C8915i.f29246cI, GIfBean.class).m41250a(WonderfulAreaDetailActivity.f35705a, Integer.valueOf(i)).m41253a(new RequestCallback<GIfBean>() { // from class: com.one.cucumber.ui.function.DownloadImageActivity.1
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<GIfBean> baseModel2, boolean z) {
                if (baseModel2.dataList == null || baseModel2.dataList.isEmpty()) {
                    onFail(baseModel2, null);
                    return;
                }
                String downAddr = baseModel2.dataList.get(0).getDownAddr();
                int b = C10700h.m36195a().m36186b(C10700h.m36195a().m36189a(downAddr));
                DownloadImageActivity downloadImageActivity = DownloadImageActivity.this;
                downloadImageActivity.m39881e(C8915i.m41417a(b) + downAddr);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<GIfBean> baseModel2, Throwable th) {
                DownloadImageActivity.this.m39883d(C8607R.string.download_url_error);
            }
        });
    }

    /* renamed from: d */
    private boolean m39882d(String str) {
        try {
            String md5 = MD5.md5(str);
            int lastIndexOf = str.lastIndexOf(".");
            if (lastIndexOf != -1) {
                md5 = md5 + str.substring(lastIndexOf);
            }
            File c = C10708m.m36143c(md5);
            this.f31787j = c;
            m41524b("[checkDestFile] file: " + c);
            if (!c.exists()) {
                return true;
            }
            this.f31789l.sendEmptyMessage(102);
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            m39883d(C8607R.string.download_create_file_err);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m39881e(String str) {
        if (m39882d(str)) {
            m41524b("[downloadByUrl] url: " + str);
            this.f31786i = new C20164z.C20166a().m7531b(30L, TimeUnit.SECONDS).m7524c(30L, TimeUnit.SECONDS).m7521d(30L, TimeUnit.SECONDS).m7525c().mo7596a(new C19971ab.C19972a().m8558a(str).m8544d());
            this.f31786i.mo8430a(new AbstractC20001f() { // from class: com.one.cucumber.ui.function.DownloadImageActivity.2
                @Override // okhttp3.AbstractC20001f
                public void onFailure(AbstractC19999e eVar, IOException iOException) {
                    DownloadImageActivity.this.f31786i = null;
                    DownloadImageActivity.this.m39883d(C8607R.string.download_failed_please_retry);
                }

                @Override // okhttp3.AbstractC20001f
                public void onResponse(AbstractC19999e eVar, C19977ad adVar) throws IOException {
                    AbstractC19979ae h;
                    DownloadImageActivity.this.f31786i = null;
                    if (DownloadImageActivity.this.f31788k || !adVar.m8535d() || (h = adVar.m8531h()) == null) {
                        onFailure(eVar, new HttpException(adVar.m8536c(), "download failed"));
                    } else {
                        DownloadImageActivity.this.m39885a(h);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39885a(AbstractC19979ae aeVar) {
        FileOutputStream fileOutputStream;
        Exception e;
        InputStream inputStream;
        long b = aeVar.mo343b();
        long j = 0;
        if (b <= 0) {
            b = 500000;
        }
        m41524b("[handleResponse] contentLength: " + b);
        File file = new File(getExternalCacheDir(), this.f31787j.getName() + ".temp");
        m41524b("[handleResponse] tempFile: " + file);
        InputStream inputStream2 = null;
        try {
            if (C10708m.m36147b(file)) {
                inputStream = aeVar.m8499d();
                try {
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[1024];
                        int i = 0;
                        while (true) {
                            int read = inputStream.read(bArr);
                            if (read == -1 || this.f31788k) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, read);
                            j += read;
                            int min = Math.min(100, (int) ((100 * j) / b));
                            if (min != i) {
                                this.f31789l.sendMessage(this.f31789l.obtainMessage(103, min, 0));
                                i = min;
                            }
                        }
                        if (!this.f31788k) {
                            fileOutputStream.flush();
                            if (!C10708m.m36156a(file, this.f31787j)) {
                                m39883d(C8607R.string.save_image_failed);
                            } else {
                                this.f31789l.sendEmptyMessage(102);
                            }
                        }
                        C10708m.m36157a(file);
                        C10708m.m36151a(inputStream, fileOutputStream);
                    } catch (Exception e2) {
                        e = e2;
                        inputStream2 = inputStream;
                        try {
                            e.printStackTrace();
                            m39883d(C8607R.string.download_failed_please_retry);
                            C10708m.m36157a(file);
                            C10708m.m36151a(inputStream2, fileOutputStream);
                        } catch (Throwable th) {
                            th = th;
                            inputStream = inputStream2;
                            C10708m.m36157a(file);
                            C10708m.m36151a(inputStream, fileOutputStream);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        C10708m.m36157a(file);
                        C10708m.m36151a(inputStream, fileOutputStream);
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    fileOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = null;
                }
            } else {
                throw new FileNotFoundException("create temp file: " + file + " failed");
            }
        } catch (Exception e4) {
            e = e4;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            inputStream = null;
            fileOutputStream = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m39883d(@AbstractC0220ap int i) {
        m39880f(getString(i));
    }

    /* renamed from: f */
    private void m39880f(String str) {
        this.f31789l.sendMessage(this.f31789l.obtainMessage(101, 0, 0, str));
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.f31788k) {
            return true;
        }
        switch (message.what) {
            case 100:
                m41524b(C2712c.f5312g);
                m41527b(C8607R.string.save_image_to_albums_success);
                C10708m.m36163a(this, this.f31787j);
                finish();
                return true;
            case 101:
                String str = (String) message.obj;
                m41524b("FAILED: " + str);
                m41532a(str);
                finish();
                return true;
            case 102:
                m41524b("DOWNLOADED");
                CircleProgress circleProgress = this.f31784g;
                circleProgress.setProgressSmoothly(circleProgress.getProgress(), 100, 0L);
                this.f31785h.setText(C8607R.string.txt_pic_downloading);
                this.f31789l.sendEmptyMessageDelayed(100, 500L);
                return true;
            case 103:
                int i = message.arg1;
                m41524b("PROGRESS: " + i);
                this.f31784g.setProgress(i);
                return true;
            default:
                return true;
        }
    }
}

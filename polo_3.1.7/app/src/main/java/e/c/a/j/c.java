package e.c.a.j;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.NonNull;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.bean.AppConfig;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.UploadVideoBean;
import com.blmvl.blvl.bean.UploadVideoTaskBean;
import com.blmvl.blvl.db.UploadVideoTaskBeanDao;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.HttpParams;
import com.lzy.okgo.model.Progress;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.PostRequest;
import e.c.a.k.e0;
import e.c.a.k.n;
import e.c.a.k.o;
import e.c.a.k.q;
import e.f.a.d.h;
import e.f.a.d.m0;
import e.f.a.d.t;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: Uploader.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: b  reason: collision with root package name */
    public AbstractC0077c f8547b;

    /* renamed from: c  reason: collision with root package name */
    public UploadVideoTaskBean f8548c;

    /* renamed from: d  reason: collision with root package name */
    public d f8549d;

    /* renamed from: f  reason: collision with root package name */
    public ThreadPoolExecutor f8551f;

    /* renamed from: g  reason: collision with root package name */
    public int f8552g;

    /* renamed from: i  reason: collision with root package name */
    public Context f8554i;

    /* renamed from: e  reason: collision with root package name */
    public boolean f8550e = false;

    /* renamed from: a  reason: collision with root package name */
    public HashMap<String, e.c.a.j.a> f8546a = new HashMap<>();

    /* renamed from: h  reason: collision with root package name */
    public b f8553h = new b();

    /* compiled from: Uploader.java */
    /* loaded from: classes.dex */
    public class b extends Handler {
        public b() {
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            int i2 = message.what;
            if (i2 == 0) {
                c.this.i();
            } else if (i2 == 1) {
                c.this.k();
            } else if (i2 == 2) {
                c.this.f();
            } else if (i2 == 3) {
                c.this.b();
            } else if (i2 == 4) {
                c.this.l();
            }
        }
    }

    /* compiled from: Uploader.java */
    /* renamed from: e.c.a.j.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0077c {
        void a(long j);
    }

    /* compiled from: Uploader.java */
    /* loaded from: classes.dex */
    public class d extends Thread {

        /* compiled from: Uploader.java */
        /* loaded from: classes.dex */
        public class a extends StringCallback {
            public a() {
            }

            @Override // com.lzy.okgo.callback.AbsCallback, com.lzy.okgo.callback.Callback
            public void onError(Response<String> response) {
                super.onError(response);
                d.this.d();
            }

            @Override // com.lzy.okgo.callback.Callback
            public void onSuccess(Response<String> response) {
                try {
                    JSONObject parseObject = JSON.parseObject(response.body());
                    if (parseObject == null || !parseObject.containsKey("code") || parseObject.getInteger("code").intValue() != 1) {
                        d.this.d();
                    } else {
                        String string = parseObject.getString(NotificationCompat.CATEGORY_MESSAGE);
                        if (!TextUtils.isEmpty(string)) {
                            c.this.f8548c.setCoverUrl(string);
                            o.a().i(c.this.f8548c);
                            d.this.f();
                        } else {
                            d.this.d();
                        }
                    }
                } catch (Exception unused) {
                    d.this.d();
                }
            }
        }

        /* compiled from: Uploader.java */
        /* loaded from: classes.dex */
        public class b extends StringCallback {
            public b() {
            }

            @Override // com.lzy.okgo.callback.AbsCallback, com.lzy.okgo.callback.Callback
            public void onError(Response<String> response) {
                super.onError(response);
                d.this.g();
            }

            @Override // com.lzy.okgo.callback.Callback
            public void onSuccess(Response<String> response) {
                try {
                    JSONObject parseObject = JSON.parseObject(response.body());
                    if (parseObject == null || !parseObject.containsKey("code") || parseObject.getInteger("code").intValue() != 1) {
                        d.this.g();
                    } else {
                        c.this.f8548c.setVideoUrl(parseObject.getString(NotificationCompat.CATEGORY_MESSAGE));
                        o.a().i(c.this.f8548c);
                        d.this.e();
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    d.this.g();
                }
            }

            @Override // com.lzy.okgo.callback.AbsCallback, com.lzy.okgo.callback.Callback
            public void uploadProgress(Progress progress) {
                super.uploadProgress(progress);
                try {
                    c.this.f8552g = (int) ((progress.currentSize * 100) / progress.totalSize);
                    t.a("Progress------>" + c.this.f8552g);
                    t.a("onUpload------>" + c.this.f8550e);
                    if (c.this.f8553h != null) {
                        c.this.f8553h.sendEmptyMessage(2);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }

        /* compiled from: Uploader.java */
        /* renamed from: e.c.a.j.c$d$c  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0078c extends e.c.a.i.a {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ UploadVideoBean f8559a;

            public C0078c(UploadVideoBean uploadVideoBean) {
                this.f8559a = uploadVideoBean;
            }

            @Override // e.c.a.i.a
            public void onError() {
                super.onError();
                d.this.c();
            }

            @Override // e.c.a.i.a
            public void onException(int i2, String str) {
                super.onException(i2, str);
                if (!TextUtils.isEmpty(str)) {
                    m0.c(c.this.f8554i, str);
                }
                d.this.c();
            }

            @Override // e.c.a.i.a
            public void onNetworkError() {
                super.onNetworkError();
                d.this.c();
            }

            @Override // e.c.a.i.a
            public void onSuccess(String str, String str2, boolean z, boolean z2) {
                super.onSuccess(str, str2, z, z2);
                try {
                    c.this.f8550e = false;
                    o.a().b((UploadVideoTaskBeanDao) c.this.f8548c);
                    if (c.this.f8553h != null) {
                        c.this.f8553h.sendEmptyMessage(4);
                    }
                    m0.c(c.this.f8554i, String.format("%s 上传成功", n.a(this.f8559a.title)));
                } catch (Exception unused) {
                    d.this.c();
                }
            }
        }

        public d() {
        }

        public final void f() {
            String videoUploadUrl = AppConfig.getInstance().getConfig().getVideoUploadUrl();
            if (TextUtils.isEmpty(videoUploadUrl)) {
                g();
                return;
            }
            String localVideoUrl = c.this.f8548c.getLocalVideoUrl();
            if (Build.VERSION.SDK_INT >= 29) {
                localVideoUrl = h.a(c.this.f8554i, Uri.parse(localVideoUrl));
            }
            t.a("----->" + localVideoUrl);
            ((PostRequest) ((PostRequest) OkGo.post(videoUploadUrl).params(a(localVideoUrl))).tag(String.format("%s%s", "upload_video", String.valueOf(c.this.f8548c.getTaskId())))).isMultipart(true).execute(new b());
        }

        public final void g() {
            c.this.f8550e = false;
            c.this.f8553h.sendEmptyMessage(3);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            c.this.f8550e = true;
            b();
        }

        public HttpParams a(String str) {
            long currentTimeMillis = System.currentTimeMillis();
            String uploadKey = AppConfig.getInstance().getConfig().getUploadKey();
            q a2 = q.a();
            String a3 = a2.a(currentTimeMillis + uploadKey);
            HttpParams httpParams = new HttpParams();
            httpParams.put("uuid", AppUser.getInstance().getUser().getUid(), new boolean[0]);
            httpParams.put("timestamp", currentTimeMillis, new boolean[0]);
            httpParams.put("video", new File(str));
            httpParams.put("sign", a3, new boolean[0]);
            return httpParams;
        }

        public final void b() {
            String b2 = e0.b();
            if (TextUtils.isEmpty(b2)) {
                d();
                return;
            }
            t.a("----->" + c.this.f8548c.getLocalCoverUrl());
            ((PostRequest) ((PostRequest) OkGo.post(b2).params(e0.b(new File(c.this.f8548c.getLocalCoverUrl())))).tag(String.format("%s%s", "upload_video_cover", String.valueOf(c.this.f8548c.getTaskId())))).execute(new a());
        }

        public final void c() {
            c.this.f8550e = false;
            c.this.f8553h.sendEmptyMessage(3);
        }

        public final void d() {
            c.this.f8550e = false;
            c.this.f8553h.sendEmptyMessage(3);
        }

        public final void e() {
            UploadVideoBean uploadVideoBean = new UploadVideoBean();
            uploadVideoBean.title = c.this.f8548c.getTitle();
            uploadVideoBean.thumbUrl = c.this.f8548c.getCoverUrl();
            uploadVideoBean.videoUrl = c.this.f8548c.getVideoUrl();
            uploadVideoBean.tags = c.this.f8548c.getTags();
            uploadVideoBean.thumbHeight = c.this.f8548c.getCoverHeight();
            uploadVideoBean.thumbWidth = c.this.f8548c.getCoverWidth();
            uploadVideoBean.coins = c.this.f8548c.getVideoPrice();
            e.c.a.i.d.a(uploadVideoBean, new C0078c(uploadVideoBean));
        }

        public void a() {
            c.this.f8550e = false;
            c.this.f8553h.sendEmptyMessage(1);
        }
    }

    public c(Context context, UploadVideoTaskBean uploadVideoTaskBean, ThreadPoolExecutor threadPoolExecutor, String str, boolean z) {
        this.f8551f = threadPoolExecutor;
        this.f8548c = uploadVideoTaskBean;
        this.f8554i = context;
        if (z) {
            g();
        }
    }

    public final void k() {
        if (!this.f8546a.isEmpty()) {
            for (e.c.a.j.a aVar : this.f8546a.values()) {
                aVar.b(d(), e());
            }
        }
    }

    public final void l() {
        if (!this.f8546a.isEmpty()) {
            for (e.c.a.j.a aVar : this.f8546a.values()) {
                aVar.d(d(), e());
            }
        }
        AbstractC0077c cVar = this.f8547b;
        if (cVar != null) {
            cVar.a(c());
        }
    }

    public final void b() {
        if (!this.f8546a.isEmpty()) {
            for (e.c.a.j.a aVar : this.f8546a.values()) {
                aVar.c(d(), e());
            }
        }
    }

    public long c() {
        return this.f8548c.getTaskId();
    }

    public UploadVideoTaskBean d() {
        this.f8548c.setProgress(this.f8552g);
        return this.f8548c;
    }

    public boolean e() {
        return this.f8550e;
    }

    public final void f() {
        if (!this.f8546a.isEmpty()) {
            for (e.c.a.j.a aVar : this.f8546a.values()) {
                aVar.a(d(), e());
            }
        }
    }

    public final void g() {
        o.a().h(this.f8548c);
    }

    public void h() {
        if (this.f8549d == null) {
            this.f8550e = true;
            this.f8553h.sendEmptyMessage(0);
            this.f8549d = new d();
            this.f8551f.execute(this.f8549d);
        }
    }

    public final void i() {
        if (!this.f8546a.isEmpty()) {
            for (e.c.a.j.a aVar : this.f8546a.values()) {
                aVar.e(d(), e());
            }
        }
    }

    public void j() {
        OkGo.getInstance().cancelTag(String.format("%s%s", "upload_video_cover", String.valueOf(this.f8548c.getTaskId())));
        OkGo.getInstance().cancelTag(String.format("%s%s", "upload_video", String.valueOf(this.f8548c.getTaskId())));
        d dVar = this.f8549d;
        if (dVar != null) {
            this.f8550e = false;
            dVar.a();
            this.f8551f.remove(this.f8549d);
            this.f8549d = null;
        }
    }

    public void a(String str, e.c.a.j.a aVar) {
        if (aVar == null) {
            a(str);
        } else {
            this.f8546a.put(str, aVar);
        }
    }

    public void a(String str) {
        if (this.f8546a.containsKey(str)) {
            this.f8546a.remove(str);
        }
    }

    public void a(AbstractC0077c cVar) {
        this.f8547b = cVar;
    }

    public void a() {
        o.a().b((UploadVideoTaskBeanDao) this.f8548c);
    }
}

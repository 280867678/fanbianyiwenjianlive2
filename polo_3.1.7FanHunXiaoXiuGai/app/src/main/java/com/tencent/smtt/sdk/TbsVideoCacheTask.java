package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Bundle;
import com.tencent.smtt.export.external.DexLoader;

/* loaded from: classes2.dex */
public class TbsVideoCacheTask {
    public static final String KEY_VIDEO_CACHE_PARAM_FILENAME = "filename";
    public static final String KEY_VIDEO_CACHE_PARAM_FOLDERPATH = "folderPath";
    public static final String KEY_VIDEO_CACHE_PARAM_HEADER = "header";
    public static final String KEY_VIDEO_CACHE_PARAM_URL = "url";

    /* renamed from: a */
    public Context f10980a;

    /* renamed from: b */
    public TbsVideoCacheListener f10981b;

    /* renamed from: e */
    public String f10984e;

    /* renamed from: f */
    public String f10985f;

    /* renamed from: c */
    public boolean f10982c = false;

    /* renamed from: d */
    public C3752q f10983d = null;

    /* renamed from: g */
    public Object f10986g = null;

    public TbsVideoCacheTask(Context context, Bundle bundle, TbsVideoCacheListener tbsVideoCacheListener) {
        this.f10980a = null;
        this.f10981b = null;
        this.f10980a = context;
        this.f10981b = tbsVideoCacheListener;
        if (bundle != null) {
            this.f10984e = bundle.getString("taskId");
            this.f10985f = bundle.getString("url");
        }
        m11865a(bundle);
    }

    /* renamed from: a */
    private void m11865a(Bundle bundle) {
        TbsVideoCacheListener tbsVideoCacheListener;
        String str;
        DexLoader dexLoader;
        if (this.f10983d == null) {
            C3723f.m11762a(true).m11764a(this.f10980a, false, false);
            C3762u a = C3723f.m11762a(true).m11766a();
            if (a != null) {
                dexLoader = a.m11534b();
            } else {
                this.f10981b.onVideoDownloadError(this, -1, "init engine error!", null);
                dexLoader = null;
            }
            if (dexLoader != null) {
                this.f10983d = new C3752q(dexLoader);
            } else {
                this.f10981b.onVideoDownloadError(this, -1, "Java dexloader invalid!", null);
            }
        }
        C3752q qVar = this.f10983d;
        if (qVar != null) {
            this.f10986g = qVar.m11584a(this.f10980a, this, bundle);
            if (this.f10986g == null) {
                tbsVideoCacheListener = this.f10981b;
                str = "init task error!";
            } else {
                return;
            }
        } else {
            tbsVideoCacheListener = this.f10981b;
            if (tbsVideoCacheListener != null) {
                str = "init error!";
            } else {
                return;
            }
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, str, null);
    }

    public long getContentLength() {
        C3752q qVar = this.f10983d;
        if (qVar != null && this.f10986g != null) {
            return qVar.m11580d();
        }
        TbsVideoCacheListener tbsVideoCacheListener = this.f10981b;
        if (tbsVideoCacheListener == null) {
            return 0L;
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, "getContentLength failed, init uncompleted!", null);
        return 0L;
    }

    public int getDownloadedSize() {
        C3752q qVar = this.f10983d;
        if (qVar != null && this.f10986g != null) {
            return qVar.m11579e();
        }
        TbsVideoCacheListener tbsVideoCacheListener = this.f10981b;
        if (tbsVideoCacheListener == null) {
            return 0;
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, "getDownloadedSize failed, init uncompleted!", null);
        return 0;
    }

    public int getProgress() {
        C3752q qVar = this.f10983d;
        if (qVar != null && this.f10986g != null) {
            return qVar.m11578f();
        }
        TbsVideoCacheListener tbsVideoCacheListener = this.f10981b;
        if (tbsVideoCacheListener == null) {
            return 0;
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, "getProgress failed, init uncompleted!", null);
        return 0;
    }

    public String getTaskID() {
        return this.f10984e;
    }

    public String getTaskUrl() {
        return this.f10985f;
    }

    public void pauseTask() {
        C3752q qVar = this.f10983d;
        if (qVar == null || this.f10986g == null) {
            TbsVideoCacheListener tbsVideoCacheListener = this.f10981b;
            if (tbsVideoCacheListener != null) {
                tbsVideoCacheListener.onVideoDownloadError(this, -1, "pauseTask failed, init uncompleted!", null);
                return;
            }
            return;
        }
        qVar.m11585a();
    }

    public void removeTask(boolean z) {
        C3752q qVar = this.f10983d;
        if (qVar == null || this.f10986g == null) {
            TbsVideoCacheListener tbsVideoCacheListener = this.f10981b;
            if (tbsVideoCacheListener != null) {
                tbsVideoCacheListener.onVideoDownloadError(this, -1, "removeTask failed, init uncompleted!", null);
                return;
            }
            return;
        }
        qVar.m11583a(z);
    }

    public void resumeTask() {
        C3752q qVar = this.f10983d;
        if (qVar == null || this.f10986g == null) {
            TbsVideoCacheListener tbsVideoCacheListener = this.f10981b;
            if (tbsVideoCacheListener != null) {
                tbsVideoCacheListener.onVideoDownloadError(this, -1, "resumeTask failed, init uncompleted!", null);
                return;
            }
            return;
        }
        qVar.m11582b();
    }

    public void stopTask() {
        C3752q qVar = this.f10983d;
        if (qVar == null || this.f10986g == null) {
            TbsVideoCacheListener tbsVideoCacheListener = this.f10981b;
            if (tbsVideoCacheListener != null) {
                tbsVideoCacheListener.onVideoDownloadError(this, -1, "stopTask failed, init uncompleted!", null);
                return;
            }
            return;
        }
        qVar.m11581c();
    }
}

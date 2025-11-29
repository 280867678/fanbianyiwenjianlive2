package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Bundle;
import com.tencent.smtt.export.external.DexLoader;

/* loaded from: classes9.dex */
public class TbsVideoCacheTask {
    public static final String KEY_VIDEO_CACHE_PARAM_FILENAME = "filename";
    public static final String KEY_VIDEO_CACHE_PARAM_FOLDERPATH = "folderPath";
    public static final String KEY_VIDEO_CACHE_PARAM_HEADER = "header";
    public static final String KEY_VIDEO_CACHE_PARAM_URL = "url";

    /* renamed from: a */
    Context f3575a;

    /* renamed from: b */
    TbsVideoCacheListener f3576b;

    /* renamed from: e */
    private String f3579e;

    /* renamed from: f */
    private String f3580f;

    /* renamed from: c */
    private boolean f3577c = false;

    /* renamed from: d */
    private C8590q f3578d = null;

    /* renamed from: g */
    private Object f3581g = null;

    public TbsVideoCacheTask(Context context, Bundle bundle, TbsVideoCacheListener tbsVideoCacheListener) {
        this.f3575a = null;
        this.f3576b = null;
        this.f3575a = context;
        this.f3576b = tbsVideoCacheListener;
        if (bundle != null) {
            this.f3579e = bundle.getString("taskId");
            this.f3580f = bundle.getString("url");
        }
        m925a(bundle);
    }

    /* renamed from: a */
    private void m925a(Bundle bundle) {
        TbsVideoCacheListener tbsVideoCacheListener;
        String str;
        DexLoader dexLoader;
        if (this.f3578d == null) {
            C8561f.m822a(true).m824a(this.f3575a, false, false);
            C8600u a = C8561f.m822a(true).m826a();
            if (a != null) {
                dexLoader = a.m594b();
            } else {
                this.f3576b.onVideoDownloadError(this, -1, "init engine error!", null);
                dexLoader = null;
            }
            if (dexLoader != null) {
                this.f3578d = new C8590q(dexLoader);
            } else {
                this.f3576b.onVideoDownloadError(this, -1, "Java dexloader invalid!", null);
            }
        }
        C8590q qVar = this.f3578d;
        if (qVar != null) {
            this.f3581g = qVar.m644a(this.f3575a, this, bundle);
            if (this.f3581g == null) {
                tbsVideoCacheListener = this.f3576b;
                str = "init task error!";
            } else {
                return;
            }
        } else {
            tbsVideoCacheListener = this.f3576b;
            if (tbsVideoCacheListener != null) {
                str = "init error!";
            } else {
                return;
            }
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, str, null);
    }

    public long getContentLength() {
        C8590q qVar = this.f3578d;
        if (qVar != null && this.f3581g != null) {
            return qVar.m640d();
        }
        TbsVideoCacheListener tbsVideoCacheListener = this.f3576b;
        if (tbsVideoCacheListener == null) {
            return 0L;
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, "getContentLength failed, init uncompleted!", null);
        return 0L;
    }

    public int getDownloadedSize() {
        C8590q qVar = this.f3578d;
        if (qVar != null && this.f3581g != null) {
            return qVar.m639e();
        }
        TbsVideoCacheListener tbsVideoCacheListener = this.f3576b;
        if (tbsVideoCacheListener == null) {
            return 0;
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, "getDownloadedSize failed, init uncompleted!", null);
        return 0;
    }

    public int getProgress() {
        C8590q qVar = this.f3578d;
        if (qVar != null && this.f3581g != null) {
            return qVar.m638f();
        }
        TbsVideoCacheListener tbsVideoCacheListener = this.f3576b;
        if (tbsVideoCacheListener == null) {
            return 0;
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, "getProgress failed, init uncompleted!", null);
        return 0;
    }

    public String getTaskID() {
        return this.f3579e;
    }

    public String getTaskUrl() {
        return this.f3580f;
    }

    public void pauseTask() {
        C8590q qVar = this.f3578d;
        if (qVar == null || this.f3581g == null) {
            TbsVideoCacheListener tbsVideoCacheListener = this.f3576b;
            if (tbsVideoCacheListener != null) {
                tbsVideoCacheListener.onVideoDownloadError(this, -1, "pauseTask failed, init uncompleted!", null);
                return;
            }
            return;
        }
        qVar.m645a();
    }

    public void removeTask(boolean z) {
        C8590q qVar = this.f3578d;
        if (qVar == null || this.f3581g == null) {
            TbsVideoCacheListener tbsVideoCacheListener = this.f3576b;
            if (tbsVideoCacheListener != null) {
                tbsVideoCacheListener.onVideoDownloadError(this, -1, "removeTask failed, init uncompleted!", null);
                return;
            }
            return;
        }
        qVar.m643a(z);
    }

    public void resumeTask() {
        C8590q qVar = this.f3578d;
        if (qVar == null || this.f3581g == null) {
            TbsVideoCacheListener tbsVideoCacheListener = this.f3576b;
            if (tbsVideoCacheListener != null) {
                tbsVideoCacheListener.onVideoDownloadError(this, -1, "resumeTask failed, init uncompleted!", null);
                return;
            }
            return;
        }
        qVar.m642b();
    }

    public void stopTask() {
        C8590q qVar = this.f3578d;
        if (qVar == null || this.f3581g == null) {
            TbsVideoCacheListener tbsVideoCacheListener = this.f3576b;
            if (tbsVideoCacheListener != null) {
                tbsVideoCacheListener.onVideoDownloadError(this, -1, "stopTask failed, init uncompleted!", null);
                return;
            }
            return;
        }
        qVar.m641c();
    }
}

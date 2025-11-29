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

    /* renamed from: a  reason: collision with root package name */
    public Context f6923a;

    /* renamed from: b  reason: collision with root package name */
    public TbsVideoCacheListener f6924b;

    /* renamed from: e  reason: collision with root package name */
    public String f6927e;

    /* renamed from: f  reason: collision with root package name */
    public String f6928f;

    /* renamed from: c  reason: collision with root package name */
    public boolean f6925c = false;

    /* renamed from: d  reason: collision with root package name */
    public q f6926d = null;

    /* renamed from: g  reason: collision with root package name */
    public Object f6929g = null;

    public TbsVideoCacheTask(Context context, Bundle bundle, TbsVideoCacheListener tbsVideoCacheListener) {
        this.f6923a = null;
        this.f6924b = null;
        this.f6923a = context;
        this.f6924b = tbsVideoCacheListener;
        if (bundle != null) {
            this.f6927e = bundle.getString("taskId");
            this.f6928f = bundle.getString("url");
        }
        a(bundle);
    }

    private void a(Bundle bundle) {
        TbsVideoCacheListener tbsVideoCacheListener;
        String str;
        DexLoader dexLoader;
        if (this.f6926d == null) {
            f.a(true).a(this.f6923a, false, false);
            u a2 = f.a(true).a();
            if (a2 != null) {
                dexLoader = a2.b();
            } else {
                this.f6924b.onVideoDownloadError(this, -1, "init engine error!", null);
                dexLoader = null;
            }
            if (dexLoader != null) {
                this.f6926d = new q(dexLoader);
            } else {
                this.f6924b.onVideoDownloadError(this, -1, "Java dexloader invalid!", null);
            }
        }
        q qVar = this.f6926d;
        if (qVar != null) {
            this.f6929g = qVar.a(this.f6923a, this, bundle);
            if (this.f6929g == null) {
                tbsVideoCacheListener = this.f6924b;
                str = "init task error!";
            } else {
                return;
            }
        } else {
            tbsVideoCacheListener = this.f6924b;
            if (tbsVideoCacheListener != null) {
                str = "init error!";
            } else {
                return;
            }
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, str, null);
    }

    public long getContentLength() {
        q qVar = this.f6926d;
        if (qVar != null && this.f6929g != null) {
            return qVar.d();
        }
        TbsVideoCacheListener tbsVideoCacheListener = this.f6924b;
        if (tbsVideoCacheListener == null) {
            return 0L;
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, "getContentLength failed, init uncompleted!", null);
        return 0L;
    }

    public int getDownloadedSize() {
        q qVar = this.f6926d;
        if (qVar != null && this.f6929g != null) {
            return qVar.e();
        }
        TbsVideoCacheListener tbsVideoCacheListener = this.f6924b;
        if (tbsVideoCacheListener == null) {
            return 0;
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, "getDownloadedSize failed, init uncompleted!", null);
        return 0;
    }

    public int getProgress() {
        q qVar = this.f6926d;
        if (qVar != null && this.f6929g != null) {
            return qVar.f();
        }
        TbsVideoCacheListener tbsVideoCacheListener = this.f6924b;
        if (tbsVideoCacheListener == null) {
            return 0;
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, "getProgress failed, init uncompleted!", null);
        return 0;
    }

    public String getTaskID() {
        return this.f6927e;
    }

    public String getTaskUrl() {
        return this.f6928f;
    }

    public void pauseTask() {
        q qVar = this.f6926d;
        if (qVar == null || this.f6929g == null) {
            TbsVideoCacheListener tbsVideoCacheListener = this.f6924b;
            if (tbsVideoCacheListener != null) {
                tbsVideoCacheListener.onVideoDownloadError(this, -1, "pauseTask failed, init uncompleted!", null);
                return;
            }
            return;
        }
        qVar.a();
    }

    public void removeTask(boolean z) {
        q qVar = this.f6926d;
        if (qVar == null || this.f6929g == null) {
            TbsVideoCacheListener tbsVideoCacheListener = this.f6924b;
            if (tbsVideoCacheListener != null) {
                tbsVideoCacheListener.onVideoDownloadError(this, -1, "removeTask failed, init uncompleted!", null);
                return;
            }
            return;
        }
        qVar.a(z);
    }

    public void resumeTask() {
        q qVar = this.f6926d;
        if (qVar == null || this.f6929g == null) {
            TbsVideoCacheListener tbsVideoCacheListener = this.f6924b;
            if (tbsVideoCacheListener != null) {
                tbsVideoCacheListener.onVideoDownloadError(this, -1, "resumeTask failed, init uncompleted!", null);
                return;
            }
            return;
        }
        qVar.b();
    }

    public void stopTask() {
        q qVar = this.f6926d;
        if (qVar == null || this.f6929g == null) {
            TbsVideoCacheListener tbsVideoCacheListener = this.f6924b;
            if (tbsVideoCacheListener != null) {
                tbsVideoCacheListener.onVideoDownloadError(this, -1, "stopTask failed, init uncompleted!", null);
                return;
            }
            return;
        }
        qVar.c();
    }
}

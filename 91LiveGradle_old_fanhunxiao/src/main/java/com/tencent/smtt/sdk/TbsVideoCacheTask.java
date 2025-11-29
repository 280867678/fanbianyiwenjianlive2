package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Bundle;
import com.tencent.smtt.export.external.DexLoader;

public class TbsVideoCacheTask {
    public static final String KEY_VIDEO_CACHE_PARAM_FILENAME = "filename";
    public static final String KEY_VIDEO_CACHE_PARAM_FOLDERPATH = "folderPath";
    public static final String KEY_VIDEO_CACHE_PARAM_HEADER = "header";
    public static final String KEY_VIDEO_CACHE_PARAM_URL = "url";

    /* renamed from: a */
    Context f2325a = null;

    /* renamed from: b */
    TbsVideoCacheListener f2326b = null;

    /* renamed from: c */
    private boolean f2327c = false;

    /* renamed from: d */
    private C4689q f2328d = null;

    /* renamed from: e */
    private String f2329e;

    /* renamed from: f */
    private String f2330f;

    /* renamed from: g */
    private Object f2331g = null;

    public TbsVideoCacheTask(Context context, Bundle bundle, TbsVideoCacheListener tbsVideoCacheListener) {
        this.f2325a = context;
        this.f2326b = tbsVideoCacheListener;
        if (bundle != null) {
            this.f2329e = bundle.getString("taskId");
            this.f2330f = bundle.getString("url");
        }
        m2439a(bundle);
    }

    /* renamed from: a */
    private void m2439a(Bundle bundle) {
        TbsVideoCacheListener tbsVideoCacheListener;
        String str;
        DexLoader dexLoader;
        if (this.f2328d == null) {
            C4660f.m2539a(true).mo52303a(this.f2325a, false, false);
            C4699u a = C4660f.m2539a(true).mo52302a();
            if (a != null) {
                dexLoader = a.mo52445b();
            } else {
                this.f2326b.onVideoDownloadError(this, -1, "init engine error!", null);
                dexLoader = null;
            }
            if (dexLoader != null) {
                this.f2328d = new C4689q(dexLoader);
            } else {
                this.f2326b.onVideoDownloadError(this, -1, "Java dexloader invalid!", null);
            }
        }
        C4689q qVar = this.f2328d;
        if (qVar != null) {
            this.f2331g = qVar.mo52418a(this.f2325a, this, bundle);
            if (this.f2331g == null) {
                tbsVideoCacheListener = this.f2326b;
                str = "init task error!";
            } else {
                return;
            }
        } else {
            tbsVideoCacheListener = this.f2326b;
            if (tbsVideoCacheListener != null) {
                str = "init error!";
            } else {
                return;
            }
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, str, null);
    }

    public long getContentLength() {
        C4689q qVar = this.f2328d;
        if (qVar != null && this.f2331g != null) {
            return qVar.mo52423d();
        }
        TbsVideoCacheListener tbsVideoCacheListener = this.f2326b;
        if (tbsVideoCacheListener == null) {
            return 0;
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, "getContentLength failed, init uncompleted!", null);
        return 0;
    }

    public int getDownloadedSize() {
        C4689q qVar = this.f2328d;
        if (qVar != null && this.f2331g != null) {
            return qVar.mo52424e();
        }
        TbsVideoCacheListener tbsVideoCacheListener = this.f2326b;
        if (tbsVideoCacheListener == null) {
            return 0;
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, "getDownloadedSize failed, init uncompleted!", null);
        return 0;
    }

    public int getProgress() {
        C4689q qVar = this.f2328d;
        if (qVar != null && this.f2331g != null) {
            return qVar.mo52425f();
        }
        TbsVideoCacheListener tbsVideoCacheListener = this.f2326b;
        if (tbsVideoCacheListener == null) {
            return 0;
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, "getProgress failed, init uncompleted!", null);
        return 0;
    }

    public String getTaskID() {
        return this.f2329e;
    }

    public String getTaskUrl() {
        return this.f2330f;
    }

    public void pauseTask() {
        C4689q qVar = this.f2328d;
        if (qVar == null || this.f2331g == null) {
            TbsVideoCacheListener tbsVideoCacheListener = this.f2326b;
            if (tbsVideoCacheListener != null) {
                tbsVideoCacheListener.onVideoDownloadError(this, -1, "pauseTask failed, init uncompleted!", null);
                return;
            }
            return;
        }
        qVar.mo52419a();
    }

    public void removeTask(boolean z) {
        C4689q qVar = this.f2328d;
        if (qVar == null || this.f2331g == null) {
            TbsVideoCacheListener tbsVideoCacheListener = this.f2326b;
            if (tbsVideoCacheListener != null) {
                tbsVideoCacheListener.onVideoDownloadError(this, -1, "removeTask failed, init uncompleted!", null);
                return;
            }
            return;
        }
        qVar.mo52420a(z);
    }

    public void resumeTask() {
        C4689q qVar = this.f2328d;
        if (qVar == null || this.f2331g == null) {
            TbsVideoCacheListener tbsVideoCacheListener = this.f2326b;
            if (tbsVideoCacheListener != null) {
                tbsVideoCacheListener.onVideoDownloadError(this, -1, "resumeTask failed, init uncompleted!", null);
                return;
            }
            return;
        }
        qVar.mo52421b();
    }

    public void stopTask() {
        C4689q qVar = this.f2328d;
        if (qVar == null || this.f2331g == null) {
            TbsVideoCacheListener tbsVideoCacheListener = this.f2326b;
            if (tbsVideoCacheListener != null) {
                tbsVideoCacheListener.onVideoDownloadError(this, -1, "stopTask failed, init uncompleted!", null);
                return;
            }
            return;
        }
        qVar.mo52422c();
    }
}

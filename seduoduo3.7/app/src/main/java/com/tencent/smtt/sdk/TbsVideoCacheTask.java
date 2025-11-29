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
    public Context f33395a;

    /* renamed from: b */
    public TbsVideoCacheListener f33396b;

    /* renamed from: e */
    public String f33399e;

    /* renamed from: f */
    public String f33400f;

    /* renamed from: c */
    public boolean f33397c = false;

    /* renamed from: d */
    public C4839o f33398d = null;

    /* renamed from: g */
    public Object f33401g = null;

    public TbsVideoCacheTask(Context context, Bundle bundle, TbsVideoCacheListener tbsVideoCacheListener) {
        this.f33395a = null;
        this.f33396b = null;
        this.f33395a = context;
        this.f33396b = tbsVideoCacheListener;
        if (bundle != null) {
            this.f33399e = bundle.getString("taskId");
            this.f33400f = bundle.getString("url");
        }
        m8086a(bundle);
    }

    /* renamed from: a */
    private void m8086a(Bundle bundle) {
        TbsVideoCacheListener tbsVideoCacheListener;
        String str;
        DexLoader dexLoader;
        if (this.f33398d == null) {
            C4810d.m8036a(true).m8038a(this.f33395a, false, false);
            C4844s a = C4810d.m8036a(true).m8040a();
            if (a != null) {
                dexLoader = a.m7836b();
            } else {
                this.f33396b.onVideoDownloadError(this, -1, "init engine error!", null);
                dexLoader = null;
            }
            if (dexLoader != null) {
                this.f33398d = new C4839o(dexLoader);
            } else {
                this.f33396b.onVideoDownloadError(this, -1, "Java dexloader invalid!", null);
            }
        }
        C4839o oVar = this.f33398d;
        if (oVar != null) {
            this.f33401g = oVar.m7861a(this.f33395a, this, bundle);
            if (this.f33401g == null) {
                tbsVideoCacheListener = this.f33396b;
                str = "init task error!";
            } else {
                return;
            }
        } else {
            tbsVideoCacheListener = this.f33396b;
            if (tbsVideoCacheListener != null) {
                str = "init error!";
            } else {
                return;
            }
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, str, null);
    }

    public long getContentLength() {
        C4839o oVar = this.f33398d;
        if (oVar != null && this.f33401g != null) {
            return oVar.m7857d();
        }
        TbsVideoCacheListener tbsVideoCacheListener = this.f33396b;
        if (tbsVideoCacheListener == null) {
            return 0L;
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, "getContentLength failed, init uncompleted!", null);
        return 0L;
    }

    public int getDownloadedSize() {
        C4839o oVar = this.f33398d;
        if (oVar != null && this.f33401g != null) {
            return oVar.m7856e();
        }
        TbsVideoCacheListener tbsVideoCacheListener = this.f33396b;
        if (tbsVideoCacheListener == null) {
            return 0;
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, "getDownloadedSize failed, init uncompleted!", null);
        return 0;
    }

    public int getProgress() {
        C4839o oVar = this.f33398d;
        if (oVar != null && this.f33401g != null) {
            return oVar.m7855f();
        }
        TbsVideoCacheListener tbsVideoCacheListener = this.f33396b;
        if (tbsVideoCacheListener == null) {
            return 0;
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, "getProgress failed, init uncompleted!", null);
        return 0;
    }

    public String getTaskID() {
        return this.f33399e;
    }

    public String getTaskUrl() {
        return this.f33400f;
    }

    public void pauseTask() {
        C4839o oVar = this.f33398d;
        if (oVar == null || this.f33401g == null) {
            TbsVideoCacheListener tbsVideoCacheListener = this.f33396b;
            if (tbsVideoCacheListener != null) {
                tbsVideoCacheListener.onVideoDownloadError(this, -1, "pauseTask failed, init uncompleted!", null);
                return;
            }
            return;
        }
        oVar.m7862a();
    }

    public void removeTask(boolean z) {
        C4839o oVar = this.f33398d;
        if (oVar == null || this.f33401g == null) {
            TbsVideoCacheListener tbsVideoCacheListener = this.f33396b;
            if (tbsVideoCacheListener != null) {
                tbsVideoCacheListener.onVideoDownloadError(this, -1, "removeTask failed, init uncompleted!", null);
                return;
            }
            return;
        }
        oVar.m7860a(z);
    }

    public void resumeTask() {
        C4839o oVar = this.f33398d;
        if (oVar == null || this.f33401g == null) {
            TbsVideoCacheListener tbsVideoCacheListener = this.f33396b;
            if (tbsVideoCacheListener != null) {
                tbsVideoCacheListener.onVideoDownloadError(this, -1, "resumeTask failed, init uncompleted!", null);
                return;
            }
            return;
        }
        oVar.m7859b();
    }

    public void stopTask() {
        C4839o oVar = this.f33398d;
        if (oVar == null || this.f33401g == null) {
            TbsVideoCacheListener tbsVideoCacheListener = this.f33396b;
            if (tbsVideoCacheListener != null) {
                tbsVideoCacheListener.onVideoDownloadError(this, -1, "stopTask failed, init uncompleted!", null);
                return;
            }
            return;
        }
        oVar.m7858c();
    }
}

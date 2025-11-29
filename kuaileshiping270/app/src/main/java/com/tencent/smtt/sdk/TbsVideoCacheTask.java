package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Bundle;
import com.tencent.smtt.export.external.DexLoader;

/* loaded from: classes4.dex */
public class TbsVideoCacheTask {
    public static final String KEY_VIDEO_CACHE_PARAM_FILENAME = "filename";
    public static final String KEY_VIDEO_CACHE_PARAM_FOLDERPATH = "folderPath";
    public static final String KEY_VIDEO_CACHE_PARAM_HEADER = "header";
    public static final String KEY_VIDEO_CACHE_PARAM_URL = "url";

    /* renamed from: a */
    public Context f1545a;

    /* renamed from: b */
    public TbsVideoCacheListener f1546b;

    /* renamed from: e */
    public String f1549e;

    /* renamed from: f */
    public String f1550f;

    /* renamed from: c */
    public boolean f1547c = false;

    /* renamed from: d */
    public C2636r f1548d = null;

    /* renamed from: g */
    public Object f1551g = null;

    public TbsVideoCacheTask(Context context, Bundle bundle, TbsVideoCacheListener tbsVideoCacheListener) {
        this.f1545a = null;
        this.f1546b = null;
        this.f1545a = context;
        this.f1546b = tbsVideoCacheListener;
        if (bundle != null) {
            this.f1549e = bundle.getString("taskId");
            this.f1550f = bundle.getString("url");
        }
        m776a(bundle);
    }

    /* renamed from: a */
    private void m776a(Bundle bundle) {
        TbsVideoCacheListener tbsVideoCacheListener;
        String str;
        DexLoader dexLoader;
        if (this.f1548d == null) {
            C2608g.m657a(true).m659a(this.f1545a, false, false);
            C2659v a = C2608g.m657a(true).m661a();
            if (a != null) {
                dexLoader = a.m362b();
            } else {
                this.f1546b.onVideoDownloadError(this, -1, "init engine error!", null);
                dexLoader = null;
            }
            if (dexLoader != null) {
                this.f1548d = new C2636r(dexLoader);
            } else {
                this.f1546b.onVideoDownloadError(this, -1, "Java dexloader invalid!", null);
            }
        }
        C2636r rVar = this.f1548d;
        if (rVar != null) {
            Object a2 = rVar.m474a(this.f1545a, this, bundle);
            this.f1551g = a2;
            if (a2 == null) {
                tbsVideoCacheListener = this.f1546b;
                str = "init task error!";
            } else {
                return;
            }
        } else {
            tbsVideoCacheListener = this.f1546b;
            if (tbsVideoCacheListener != null) {
                str = "init error!";
            } else {
                return;
            }
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, str, null);
    }

    public long getContentLength() {
        C2636r rVar = this.f1548d;
        if (rVar != null && this.f1551g != null) {
            return rVar.m470d();
        }
        TbsVideoCacheListener tbsVideoCacheListener = this.f1546b;
        if (tbsVideoCacheListener == null) {
            return 0L;
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, "getContentLength failed, init uncompleted!", null);
        return 0L;
    }

    public int getDownloadedSize() {
        C2636r rVar = this.f1548d;
        if (rVar != null && this.f1551g != null) {
            return rVar.m469e();
        }
        TbsVideoCacheListener tbsVideoCacheListener = this.f1546b;
        if (tbsVideoCacheListener == null) {
            return 0;
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, "getDownloadedSize failed, init uncompleted!", null);
        return 0;
    }

    public int getProgress() {
        C2636r rVar = this.f1548d;
        if (rVar != null && this.f1551g != null) {
            return rVar.m468f();
        }
        TbsVideoCacheListener tbsVideoCacheListener = this.f1546b;
        if (tbsVideoCacheListener == null) {
            return 0;
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, "getProgress failed, init uncompleted!", null);
        return 0;
    }

    public String getTaskID() {
        return this.f1549e;
    }

    public String getTaskUrl() {
        return this.f1550f;
    }

    public void pauseTask() {
        C2636r rVar = this.f1548d;
        if (rVar == null || this.f1551g == null) {
            TbsVideoCacheListener tbsVideoCacheListener = this.f1546b;
            if (tbsVideoCacheListener != null) {
                tbsVideoCacheListener.onVideoDownloadError(this, -1, "pauseTask failed, init uncompleted!", null);
                return;
            }
            return;
        }
        rVar.m475a();
    }

    public void removeTask(boolean z) {
        C2636r rVar = this.f1548d;
        if (rVar == null || this.f1551g == null) {
            TbsVideoCacheListener tbsVideoCacheListener = this.f1546b;
            if (tbsVideoCacheListener != null) {
                tbsVideoCacheListener.onVideoDownloadError(this, -1, "removeTask failed, init uncompleted!", null);
                return;
            }
            return;
        }
        rVar.m473a(z);
    }

    public void resumeTask() {
        C2636r rVar = this.f1548d;
        if (rVar == null || this.f1551g == null) {
            TbsVideoCacheListener tbsVideoCacheListener = this.f1546b;
            if (tbsVideoCacheListener != null) {
                tbsVideoCacheListener.onVideoDownloadError(this, -1, "resumeTask failed, init uncompleted!", null);
                return;
            }
            return;
        }
        rVar.m472b();
    }

    public void stopTask() {
        C2636r rVar = this.f1548d;
        if (rVar == null || this.f1551g == null) {
            TbsVideoCacheListener tbsVideoCacheListener = this.f1546b;
            if (tbsVideoCacheListener != null) {
                tbsVideoCacheListener.onVideoDownloadError(this, -1, "stopTask failed, init uncompleted!", null);
                return;
            }
            return;
        }
        rVar.m471c();
    }
}

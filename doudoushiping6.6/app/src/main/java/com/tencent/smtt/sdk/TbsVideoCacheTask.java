package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Bundle;
import com.tencent.smtt.export.external.DexLoader;

/* loaded from: classes5.dex */
public class TbsVideoCacheTask {
    public static final String KEY_VIDEO_CACHE_PARAM_FILENAME = "filename";
    public static final String KEY_VIDEO_CACHE_PARAM_FOLDERPATH = "folderPath";
    public static final String KEY_VIDEO_CACHE_PARAM_HEADER = "header";
    public static final String KEY_VIDEO_CACHE_PARAM_URL = "url";

    /* renamed from: a */
    Context f46032a;

    /* renamed from: b */
    TbsVideoCacheListener f46033b;

    /* renamed from: e */
    private String f46036e;

    /* renamed from: f */
    private String f46037f;

    /* renamed from: c */
    private boolean f46034c = false;

    /* renamed from: d */
    private C13228q f46035d = null;

    /* renamed from: g */
    private Object f46038g = null;

    public TbsVideoCacheTask(Context context, Bundle bundle, TbsVideoCacheListener tbsVideoCacheListener) {
        this.f46032a = null;
        this.f46033b = null;
        this.f46032a = context;
        this.f46033b = tbsVideoCacheListener;
        if (bundle != null) {
            this.f46036e = bundle.getString("taskId");
            this.f46037f = bundle.getString("url");
        }
        m27126a(bundle);
    }

    /* renamed from: a */
    private void m27126a(Bundle bundle) {
        TbsVideoCacheListener tbsVideoCacheListener;
        String str;
        DexLoader dexLoader;
        if (this.f46035d == null) {
            C13199f.m27023a(true).m27025a(this.f46032a, false, false);
            C13238u a = C13199f.m27023a(true).m27027a();
            if (a != null) {
                dexLoader = a.m26795b();
            } else {
                this.f46033b.onVideoDownloadError(this, -1, "init engine error!", null);
                dexLoader = null;
            }
            if (dexLoader != null) {
                this.f46035d = new C13228q(dexLoader);
            } else {
                this.f46033b.onVideoDownloadError(this, -1, "Java dexloader invalid!", null);
            }
        }
        C13228q qVar = this.f46035d;
        if (qVar != null) {
            this.f46038g = qVar.m26845a(this.f46032a, this, bundle);
            if (this.f46038g == null) {
                tbsVideoCacheListener = this.f46033b;
                str = "init task error!";
            } else {
                return;
            }
        } else {
            tbsVideoCacheListener = this.f46033b;
            if (tbsVideoCacheListener != null) {
                str = "init error!";
            } else {
                return;
            }
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, str, null);
    }

    public long getContentLength() {
        C13228q qVar = this.f46035d;
        if (qVar != null && this.f46038g != null) {
            return qVar.m26841d();
        }
        TbsVideoCacheListener tbsVideoCacheListener = this.f46033b;
        if (tbsVideoCacheListener == null) {
            return 0L;
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, "getContentLength failed, init uncompleted!", null);
        return 0L;
    }

    public int getDownloadedSize() {
        C13228q qVar = this.f46035d;
        if (qVar != null && this.f46038g != null) {
            return qVar.m26840e();
        }
        TbsVideoCacheListener tbsVideoCacheListener = this.f46033b;
        if (tbsVideoCacheListener == null) {
            return 0;
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, "getDownloadedSize failed, init uncompleted!", null);
        return 0;
    }

    public int getProgress() {
        C13228q qVar = this.f46035d;
        if (qVar != null && this.f46038g != null) {
            return qVar.m26839f();
        }
        TbsVideoCacheListener tbsVideoCacheListener = this.f46033b;
        if (tbsVideoCacheListener == null) {
            return 0;
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, "getProgress failed, init uncompleted!", null);
        return 0;
    }

    public String getTaskID() {
        return this.f46036e;
    }

    public String getTaskUrl() {
        return this.f46037f;
    }

    public void pauseTask() {
        C13228q qVar = this.f46035d;
        if (qVar == null || this.f46038g == null) {
            TbsVideoCacheListener tbsVideoCacheListener = this.f46033b;
            if (tbsVideoCacheListener != null) {
                tbsVideoCacheListener.onVideoDownloadError(this, -1, "pauseTask failed, init uncompleted!", null);
                return;
            }
            return;
        }
        qVar.m26846a();
    }

    public void removeTask(boolean z) {
        C13228q qVar = this.f46035d;
        if (qVar == null || this.f46038g == null) {
            TbsVideoCacheListener tbsVideoCacheListener = this.f46033b;
            if (tbsVideoCacheListener != null) {
                tbsVideoCacheListener.onVideoDownloadError(this, -1, "removeTask failed, init uncompleted!", null);
                return;
            }
            return;
        }
        qVar.m26844a(z);
    }

    public void resumeTask() {
        C13228q qVar = this.f46035d;
        if (qVar == null || this.f46038g == null) {
            TbsVideoCacheListener tbsVideoCacheListener = this.f46033b;
            if (tbsVideoCacheListener != null) {
                tbsVideoCacheListener.onVideoDownloadError(this, -1, "resumeTask failed, init uncompleted!", null);
                return;
            }
            return;
        }
        qVar.m26843b();
    }

    public void stopTask() {
        C13228q qVar = this.f46035d;
        if (qVar == null || this.f46038g == null) {
            TbsVideoCacheListener tbsVideoCacheListener = this.f46033b;
            if (tbsVideoCacheListener != null) {
                tbsVideoCacheListener.onVideoDownloadError(this, -1, "stopTask failed, init uncompleted!", null);
                return;
            }
            return;
        }
        qVar.m26842c();
    }
}

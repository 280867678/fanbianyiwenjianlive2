package com.amap.api.p213a.p214a;

import android.content.Context;
import android.os.Bundle;
import com.amap.api.maps.AMap;
import com.amap.api.p213a.p214a.IDownloadListener;
import com.amap.api.p213a.p214a.NetFileFetch;
import java.io.IOException;

/* renamed from: com.amap.api.a.a.am */
/* loaded from: classes.dex */
public class OfflineMapDownloadTask extends ThreadTask implements NetFileFetch.AbstractC1995a {

    /* renamed from: a */
    private NetFileFetch f8666a;

    /* renamed from: b */
    private UnZipFile f8667b;

    /* renamed from: c */
    private IDownloadItem f8668c;

    /* renamed from: e */
    private Context f8669e;

    /* renamed from: f */
    private Bundle f8670f;

    /* renamed from: g */
    private boolean f8671g;

    public OfflineMapDownloadTask(IDownloadItem bhVar, Context context) {
        this.f8670f = new Bundle();
        this.f8671g = false;
        this.f8668c = bhVar;
        this.f8669e = context;
    }

    public OfflineMapDownloadTask(IDownloadItem bhVar, Context context, AMap aMap) {
        this(bhVar, context);
    }

    @Override // com.amap.api.p213a.p214a.ThreadTask
    public void runTask() {
        if (this.f8668c.mo15953y()) {
            this.f8668c.mo15950a(IDownloadListener.EnumC2001a.file_io_exception);
            return;
        }
        try {
            m16080e();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m16083a() {
        this.f8671g = true;
        NetFileFetch bbVar = this.f8666a;
        if (bbVar != null) {
            bbVar.m16010b();
        } else {
            cancelTask();
        }
        UnZipFile beVar = this.f8667b;
        if (beVar != null) {
            beVar.m15995a();
        }
    }

    /* renamed from: d */
    private String m16081d() {
        return C2044en.m15379c(this.f8669e);
    }

    /* renamed from: e */
    private void m16080e() throws IOException {
        this.f8666a = new NetFileFetch(new SiteInfoBean(this.f8668c.getUrl(), m16081d(), this.f8668c.mo15952z(), 1, this.f8668c.mo15954A()), this.f8668c.getUrl(), this.f8669e, this.f8668c);
        this.f8666a.m16011a(this);
        IDownloadItem bhVar = this.f8668c;
        this.f8667b = new UnZipFile(bhVar, bhVar);
        if (!this.f8671g) {
            this.f8666a.m16013a();
        }
    }

    /* renamed from: b */
    public void m16082b() {
        Bundle bundle = this.f8670f;
        if (bundle != null) {
            bundle.clear();
            this.f8670f = null;
        }
    }

    @Override // com.amap.api.p213a.p214a.NetFileFetch.AbstractC1995a
    /* renamed from: c */
    public void mo16002c() {
        UnZipFile beVar = this.f8667b;
        if (beVar != null) {
            beVar.m15988b();
        }
    }
}

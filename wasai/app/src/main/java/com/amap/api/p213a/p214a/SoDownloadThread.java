package com.amap.api.p213a.p214a;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.p213a.p214a.DownloadManager;
import java.util.List;

/* renamed from: com.amap.api.a.a.ih */
/* loaded from: classes.dex */
public final class SoDownloadThread implements DownloadManager.AbstractC2152a {

    /* renamed from: a */
    private AbstractC2158ja f10165a;

    /* renamed from: b */
    private DownloadManager f10166b;

    /* renamed from: c */
    private SoDownloadItem f10167c;

    /* renamed from: d */
    private SoInfoEntity f10168d;

    /* renamed from: e */
    private SoInfoEntity f10169e;

    /* renamed from: f */
    private SoInfoEntity f10170f;

    /* renamed from: g */
    private FileProvider f10171g;

    /* renamed from: h */
    private SDKInfo f10172h;

    /* renamed from: i */
    private Context f10173i;

    @Override // com.amap.api.p213a.p214a.DownloadManager.AbstractC2152a
    public final void onStop() {
    }

    public SoDownloadThread(Context context, SoDownloadItem idVar, SDKInfo glVar, SoInfoEntity imVar, SoInfoEntity imVar2, SoInfoEntity imVar3, FileProvider hzVar) {
        this.f10168d = imVar;
        this.f10169e = imVar2;
        this.f10170f = imVar3;
        this.f10171g = hzVar;
        try {
            this.f10173i = context.getApplicationContext();
            this.f10172h = glVar;
            this.f10167c = idVar;
            this.f10165a = new SoDownloadRequest(this.f10167c);
            this.f10166b = new DownloadManager(this.f10165a);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x009c A[Catch: Throwable -> 0x00d7, TryCatch #0 {Throwable -> 0x00d7, blocks: (B:3:0x0001, B:6:0x0008, B:8:0x0018, B:11:0x0029, B:17:0x0036, B:19:0x003a, B:22:0x0043, B:23:0x004d, B:25:0x0053, B:28:0x0063, B:30:0x0067, B:32:0x006b, B:35:0x007f, B:38:0x008b, B:44:0x009c, B:46:0x00a4, B:55:0x00b5, B:58:0x00bb, B:60:0x00c1, B:63:0x00c8), top: B:72:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b5 A[Catch: Throwable -> 0x00d7, TryCatch #0 {Throwable -> 0x00d7, blocks: (B:3:0x0001, B:6:0x0008, B:8:0x0018, B:11:0x0029, B:17:0x0036, B:19:0x003a, B:22:0x0043, B:23:0x004d, B:25:0x0053, B:28:0x0063, B:30:0x0067, B:32:0x006b, B:35:0x007f, B:38:0x008b, B:44:0x009c, B:46:0x00a4, B:55:0x00b5, B:58:0x00bb, B:60:0x00c1, B:63:0x00c8), top: B:72:0x0001 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m14557b() {
        /*
            Method dump skipped, instructions count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.SoDownloadThread.m14557b():boolean");
    }

    /* renamed from: a */
    private static boolean m14558a(SoInfoEntity imVar, SoInfoEntity imVar2) {
        if (imVar2 == null || imVar2.m14520d() == null || TextUtils.isEmpty(imVar2.m14521c())) {
            return false;
        }
        if (imVar == null || imVar.m14520d() == null || TextUtils.isEmpty(imVar.m14521c())) {
            return true;
        }
        if (VersionUtil.m14560a(imVar.m14521c(), imVar2.m14521c()) > 0) {
            return false;
        }
        List<SoFileItem> d = imVar.m14520d();
        List<SoFileItem> d2 = imVar2.m14520d();
        for (int i = 0; i < d2.size(); i++) {
            SoFileItem ikVar = d2.get(i);
            for (int i2 = 0; i2 < d.size(); i2++) {
                SoFileItem ikVar2 = d.get(i2);
                if (ikVar.m14540f().equals(ikVar2.m14540f()) && VersionUtil.m14560a(ikVar.m14541e(), ikVar2.m14541e()) <= 0) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // com.amap.api.p213a.p214a.DownloadManager.AbstractC2152a
    public final void onDownload(byte[] bArr, long j) {
        this.f10167c.m14569a(bArr, j);
    }

    @Override // com.amap.api.p213a.p214a.DownloadManager.AbstractC2152a
    public final void onException(Throwable th) {
        this.f10167c.m14568b();
    }

    @Override // com.amap.api.p213a.p214a.DownloadManager.AbstractC2152a
    public final void onFinish() {
        this.f10167c.m14572a(this.f10173i);
    }

    /* renamed from: a */
    public final void m14559a() {
        try {
            if (m14557b()) {
                FileProvider.m14587e(this.f10171g.m14600a(this.f10172h.m14913a()));
                this.f10166b.m14416a(this);
            }
        } catch (Throwable unused) {
        }
    }
}

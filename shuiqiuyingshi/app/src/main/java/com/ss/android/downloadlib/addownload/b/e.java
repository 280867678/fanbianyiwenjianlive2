package com.ss.android.downloadlib.addownload.b;

import android.text.TextUtils;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ModelBox.java */
/* loaded from: classes6.dex */
public class e implements com.ss.android.downloadad.api.a.a {

    /* renamed from: a  reason: collision with root package name */
    public long f4201a;

    /* renamed from: b  reason: collision with root package name */
    public DownloadModel f4202b;
    public DownloadEventConfig c;
    public DownloadController d;

    @Override // com.ss.android.downloadad.api.a.a
    public int s() {
        return 0;
    }

    public e() {
    }

    public e(long j, DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController) {
        this.f4201a = j;
        this.f4202b = downloadModel;
        this.c = downloadEventConfig;
        this.d = downloadController;
    }

    public boolean x() {
        DownloadModel downloadModel;
        if (this.f4201a == 0 || (downloadModel = this.f4202b) == null || this.c == null || this.d == null) {
            return true;
        }
        return downloadModel.isAd() && this.f4201a <= 0;
    }

    public boolean y() {
        if (x()) {
            return false;
        }
        if (this.f4202b.isAd()) {
            DownloadModel downloadModel = this.f4202b;
            return (downloadModel instanceof AdDownloadModel) && !TextUtils.isEmpty(downloadModel.getLogExtra()) && (this.c instanceof AdDownloadEventConfig) && (this.d instanceof AdDownloadController);
        }
        return this.f4202b instanceof AdDownloadModel;
    }

    @Override // com.ss.android.downloadad.api.a.a
    public String a() {
        return this.f4202b.getDownloadUrl();
    }

    @Override // com.ss.android.downloadad.api.a.a
    public long b() {
        return this.f4202b.getId();
    }

    @Override // com.ss.android.downloadad.api.a.a
    public boolean c() {
        return this.f4202b.isAd();
    }

    @Override // com.ss.android.downloadad.api.a.a
    public String d() {
        return this.f4202b.getLogExtra();
    }

    @Override // com.ss.android.downloadad.api.a.a
    public String e() {
        return this.f4202b.getPackageName();
    }

    @Override // com.ss.android.downloadad.api.a.a
    public String f() {
        if (this.f4202b.getDeepLink() != null) {
            return this.f4202b.getDeepLink().getOpenUrl();
        }
        return null;
    }

    @Override // com.ss.android.downloadad.api.a.a
    public JSONObject g() {
        return this.f4202b.getExtra();
    }

    @Override // com.ss.android.downloadad.api.a.a
    public int h() {
        if (this.d.getDownloadMode() == 2) {
            return 2;
        }
        return this.f4202b.getFunnelType();
    }

    @Override // com.ss.android.downloadad.api.a.a
    public long l() {
        return this.f4202b.getExtraValue();
    }

    @Override // com.ss.android.downloadad.api.a.a
    public List<String> n() {
        return this.f4202b.getClickTrackUrl();
    }

    @Override // com.ss.android.downloadad.api.a.a
    public String i() {
        return this.c.getRefer();
    }

    @Override // com.ss.android.downloadad.api.a.a
    public String j() {
        return this.c.getClickButtonTag();
    }

    @Override // com.ss.android.downloadad.api.a.a
    public JSONObject k() {
        return this.c.getParamsJson();
    }

    @Override // com.ss.android.downloadad.api.a.a
    public boolean m() {
        return this.c.isEnableV3Event();
    }

    @Override // com.ss.android.downloadad.api.a.a
    public Object o() {
        return this.c.getExtraEventObject();
    }

    @Override // com.ss.android.downloadad.api.a.a
    public JSONObject p() {
        return this.c.getExtraJson();
    }

    @Override // com.ss.android.downloadad.api.a.a
    public boolean q() {
        return this.d.enableNewActivity();
    }

    @Override // com.ss.android.downloadad.api.a.a
    public JSONObject r() {
        return this.f4202b.getDownloadSettings();
    }

    @Override // com.ss.android.downloadad.api.a.a
    public DownloadModel u() {
        return this.f4202b;
    }

    @Override // com.ss.android.downloadad.api.a.a
    public DownloadEventConfig v() {
        return this.c;
    }

    @Override // com.ss.android.downloadad.api.a.a
    public DownloadController w() {
        return this.d;
    }

    @Override // com.ss.android.downloadad.api.a.a
    public int t() {
        return this.c.getDownloadScene();
    }
}

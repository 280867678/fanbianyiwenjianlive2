package com.kwad.sdk.core.network;

import android.text.TextUtils;
import com.kwad.components.offline.api.core.api.INet;
import com.kwad.sdk.core.network.BaseResultData;
import com.kwad.sdk.core.network.g;
import com.kwad.sdk.core.network.idc.DomainException;
import com.kwad.sdk.export.proxy.AdHttpProxy;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ac;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class l<R extends g, T extends BaseResultData> extends a<R> {
    private static final int NETWORK_OK = 200;
    private static final String TAG = "Networking";
    private h<R, T> mListener = null;
    private final com.kwad.sdk.core.network.a.b mMonitorRecorder = com.kwad.sdk.core.network.a.c.a();

    private void checkAndSetHasData(BaseResultData baseResultData) {
        if (baseResultData.hasData()) {
            this.mMonitorRecorder.b(1);
        }
    }

    private void checkIpDirect(c cVar) {
        com.kwad.sdk.service.kwai.d dVar;
        if (cVar == null || cVar.f3331a == 200 || (dVar = (com.kwad.sdk.service.kwai.d) ServiceProvider.a(com.kwad.sdk.service.kwai.d.class)) == null || !ac.b(dVar.a())) {
            return;
        }
        com.kwad.sdk.f.kwai.a.f();
    }

    private void notifyOnErrorListener(R r, int i, String str) {
        h<R, T> hVar = this.mListener;
        if (hVar == null) {
            return;
        }
        hVar.onError(r, i, str);
        this.mMonitorRecorder.g();
    }

    private void notifyOnErrorListener(R r, c cVar, String str) {
        String url = r.getUrl();
        com.kwad.sdk.core.network.idc.a.a().a(url, url.contains("/rest/zt/emoticon/package/list") ? INet.HostType.ZT : INet.HostType.API, new DomainException(cVar.f3332b, cVar.c));
        notifyOnErrorListener((l<R, T>) r, cVar.f3331a, str);
    }

    private void notifyOnStartRequest(R r) {
        h<R, T> hVar = this.mListener;
        if (hVar == null) {
            return;
        }
        hVar.onStartRequest(r);
    }

    private void notifyOnSuccess(R r, T t) {
        h<R, T> hVar = this.mListener;
        if (hVar == null) {
            return;
        }
        hVar.onSuccess(r, t);
        this.mMonitorRecorder.g();
    }

    private void onRequest(h<R, T> hVar) {
        this.mMonitorRecorder.a();
        this.mListener = hVar;
    }

    private void parseCommonData(String str, String str2) {
        try {
            o.a().a(str, new JSONObject(str2).optString("requestSessionData"));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void setMonitorRequestId(g gVar) {
        Map<String, String> header = gVar.getHeader();
        if (header != null) {
            String str = header.get(d.TRACK_ID_KEY);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.mMonitorRecorder.e(str);
        }
    }

    @Override // com.kwad.sdk.core.network.a
    public void cancel() {
        super.cancel();
        this.mListener = null;
    }

    protected boolean enableMonitorReport() {
        return true;
    }

    @Override // com.kwad.sdk.core.network.a
    protected void fetchImpl() {
        try {
            try {
                this.mMonitorRecorder.e();
                R createRequest = createRequest();
                notifyOnStartRequest(createRequest);
                this.mMonitorRecorder.a(createRequest.getUrl()).b(createRequest.getUrl());
                setMonitorRequestId(createRequest);
                if (!ac.b(((com.kwad.sdk.service.kwai.d) ServiceProvider.a(com.kwad.sdk.service.kwai.d.class)).a())) {
                    notifyOnErrorListener((l<R, T>) createRequest, f.d.p, f.d.q);
                    this.mMonitorRecorder.a(f.d.p).c(f.d.q);
                } else {
                    c cVar = null;
                    try {
                        String url = createRequest.getUrl();
                        AdHttpProxy adHttpProxy = (AdHttpProxy) ((com.kwad.sdk.service.kwai.e) ServiceProvider.a(com.kwad.sdk.service.kwai.e.class)).a();
                        (adHttpProxy instanceof com.kwad.sdk.core.network.b.b ? this.mMonitorRecorder.d("ok_http") : this.mMonitorRecorder.d("http")).d();
                        cVar = isPostByJson() ? adHttpProxy.doPost(url, createRequest.getHeader(), createRequest.getBody()) : adHttpProxy.doPost(url, createRequest.getHeader(), createRequest.getBodyMap());
                    } catch (Exception e) {
                        com.kwad.sdk.core.d.b.b(e);
                        com.kwad.sdk.core.network.a.b bVar = this.mMonitorRecorder;
                        bVar.c("requestError:" + e.getMessage());
                    }
                    this.mMonitorRecorder.b().c().d(com.kwad.sdk.f.kwai.a.e());
                    try {
                        onResponse(createRequest, cVar);
                    } catch (Exception e2) {
                        com.kwad.sdk.core.network.a.b bVar2 = this.mMonitorRecorder;
                        bVar2.c("onResponseError:" + e2.getMessage());
                        com.kwad.sdk.core.d.b.b(e2);
                    }
                }
                try {
                    if (!enableMonitorReport()) {
                        return;
                    }
                    this.mMonitorRecorder.h();
                } catch (Exception unused) {
                }
            } catch (Throwable th) {
                try {
                    if (enableMonitorReport()) {
                        this.mMonitorRecorder.h();
                    }
                } catch (Exception unused2) {
                }
                throw th;
            }
        } catch (Exception e3) {
            try {
                com.kwad.sdk.core.network.a.b bVar3 = this.mMonitorRecorder;
                bVar3.c("requestError:" + e3.getMessage());
            } catch (Exception unused3) {
            }
            com.kwad.sdk.core.d.b.a(e3);
            try {
                if (!enableMonitorReport()) {
                    return;
                }
                this.mMonitorRecorder.h();
            } catch (Exception unused4) {
            }
        }
    }

    protected boolean isPostByJson() {
        return true;
    }

    @Override // com.kwad.sdk.core.network.a
    public void onResponse(R r, c cVar) {
        if (cVar == null) {
            notifyOnErrorListener((l<R, T>) r, f.d.p, f.d.q);
            this.mMonitorRecorder.c("responseBase is null");
            com.kwad.sdk.core.d.b.e(TAG, "request responseBase is null");
            return;
        }
        this.mMonitorRecorder.a(cVar.f3331a);
        checkIpDirect(cVar);
        if (TextUtils.isEmpty(cVar.d) || cVar.f3331a != 200) {
            notifyOnErrorListener((l<R, T>) r, cVar, "网络错误");
            com.kwad.sdk.core.network.a.b bVar = this.mMonitorRecorder;
            bVar.c("httpCodeError:" + cVar.f3331a + ":" + cVar.d);
            StringBuilder sb = new StringBuilder("request responseBase httpCodeError:");
            sb.append(cVar.f3331a);
            com.kwad.sdk.core.d.b.e(TAG, sb.toString());
            return;
        }
        try {
            parseCommonData(r.getUrl(), cVar.d);
            T mo2342parseData = mo2342parseData(cVar.d);
            if (cVar.d != null) {
                this.mMonitorRecorder.a(cVar.d.length()).f().c(mo2342parseData.result);
            }
            if (mo2342parseData.isResultOk()) {
                if (mo2342parseData.isDataEmpty()) {
                    notifyOnErrorListener((l<R, T>) r, f.f.p, f.f.q);
                    return;
                }
                checkAndSetHasData(mo2342parseData);
                notifyOnSuccess(r, mo2342parseData);
                return;
            }
            notifyOnErrorListener((l<R, T>) r, mo2342parseData.result, mo2342parseData.errorMsg);
            com.kwad.sdk.core.network.a.b bVar2 = this.mMonitorRecorder;
            bVar2.c("serverCodeError:" + mo2342parseData.result + ":" + mo2342parseData.errorMsg);
        } catch (Exception e) {
            notifyOnErrorListener((l<R, T>) r, f.e.p, f.e.q);
            com.kwad.sdk.core.d.b.b(e);
            com.kwad.sdk.core.network.a.b bVar3 = this.mMonitorRecorder;
            bVar3.c("parseDataError:" + e.getMessage());
        }
    }

    /* renamed from: parseData */
    protected abstract T mo2342parseData(String str);

    public void request(h<R, T> hVar) {
        onRequest(hVar);
        fetch();
    }
}

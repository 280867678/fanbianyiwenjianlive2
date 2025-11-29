package com.sensorsdata.analytics.android.sdk.http;

import android.os.Handler;
import android.os.Looper;
import java.io.IOException;
import java.util.Map;
import okhttp3.AbstractC19973ac;
import okhttp3.AbstractC19999e;
import okhttp3.AbstractC20001f;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.C20151s;
import okhttp3.C20164z;

/* loaded from: classes4.dex */
public class OkHttpProcessor implements IhttpProcessor {
    public static final String TAG = "OkHttpProcessor";
    private static C20164z mOkHttpClient;
    private Handler mHandler = new Handler(Looper.getMainLooper());

    @Override // com.sensorsdata.analytics.android.sdk.http.IhttpProcessor
    public void post(String str, String str2, ICallBack iCallBack) {
    }

    public OkHttpProcessor() {
        mOkHttpClient = new C20164z();
    }

    @Override // com.sensorsdata.analytics.android.sdk.http.IhttpProcessor
    public void get(String str, Map<String, Object> map, final ICallBack iCallBack) {
        mOkHttpClient.mo7596a(new C19971ab.C19972a().m8558a(str).m8544d()).mo8430a(new AbstractC20001f() { // from class: com.sensorsdata.analytics.android.sdk.http.OkHttpProcessor.1
            @Override // okhttp3.AbstractC20001f
            public void onFailure(AbstractC19999e eVar, IOException iOException) {
                iCallBack.onFailed(iOException.toString());
            }

            @Override // okhttp3.AbstractC20001f
            public void onResponse(AbstractC19999e eVar, C19977ad adVar) throws IOException {
                OkHttpProcessor.this.postParams(iCallBack, adVar.m8535d(), adVar);
            }
        });
    }

    @Override // com.sensorsdata.analytics.android.sdk.http.IhttpProcessor
    public void post(String str, Map<String, Object> map, final ICallBack iCallBack) {
        mOkHttpClient.mo7596a(new C19971ab.C19972a().m8554a(appendBody(map)).m8558a(str).m8544d()).mo8430a(new AbstractC20001f() { // from class: com.sensorsdata.analytics.android.sdk.http.OkHttpProcessor.2
            @Override // okhttp3.AbstractC20001f
            public void onFailure(AbstractC19999e eVar, IOException iOException) {
                iCallBack.onFailed(iOException.toString());
            }

            @Override // okhttp3.AbstractC20001f
            public void onResponse(AbstractC19999e eVar, C19977ad adVar) throws IOException {
                OkHttpProcessor.this.postParams(iCallBack, adVar.m8535d(), adVar);
            }
        });
    }

    private AbstractC19973ac appendBody(Map<String, Object> map) {
        C20151s.C20152a aVar = new C20151s.C20152a();
        if (map == null || map.isEmpty()) {
            return aVar.m7761a();
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            aVar.m7760a(entry.getKey(), entry.getValue().toString());
        }
        return aVar.m7761a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postParams(final ICallBack iCallBack, final boolean z, final C19977ad adVar) {
        final String[] strArr = {""};
        this.mHandler.post(new Runnable() { // from class: com.sensorsdata.analytics.android.sdk.http.OkHttpProcessor.3
            @Override // java.lang.Runnable
            public void run() {
                if (z) {
                    strArr[0] = adVar.m8531h().toString();
                    iCallBack.onSuccess(strArr[0]);
                    return;
                }
                strArr[0] = adVar.m8534e().toString();
                iCallBack.onFailed(strArr[0]);
            }
        });
    }
}

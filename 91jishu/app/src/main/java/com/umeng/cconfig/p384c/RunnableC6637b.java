package com.umeng.cconfig.p384c;

import android.text.TextUtils;
import com.umeng.cconfig.UMRemoteConfig;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.umeng.cconfig.c.b */
/* loaded from: classes.dex */
public final class RunnableC6637b implements Runnable {

    /* renamed from: a */
    private String f27632a;

    /* renamed from: b */
    private String f27633b;

    public RunnableC6637b(String str, JSONArray jSONArray) {
        this.f27632a = str;
        this.f27633b = jSONArray.toString();
    }

    public RunnableC6637b(String str, JSONObject jSONObject) {
        this.f27632a = str;
        this.f27633b = jSONObject.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034 A[Catch: all -> 0x003c, Exception -> 0x003e, TRY_LEAVE, TryCatch #2 {Exception -> 0x003e, blocks: (B:2:0x0000, B:6:0x0024, B:8:0x002a, B:11:0x0034, B:13:0x0017), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a A[Catch: all -> 0x003c, Exception -> 0x003e, TryCatch #2 {Exception -> 0x003e, blocks: (B:2:0x0000, B:6:0x0024, B:8:0x002a, B:11:0x0034, B:13:0x0017), top: B:1:0x0000 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        try {
            String m3421a = C6635a.m3421a(this.f27632a, this.f27633b);
            int i = -1;
            if (this.f27632a.contains("https://ucc.umeng.com/v1/fetch")) {
                i = 1;
            } else if (!this.f27632a.contains("https://pslog.umeng.com/ablog")) {
                str = null;
                if (!TextUtils.isEmpty(m3421a)) {
                    UMRemoteConfig.getInstance().handlerMessage(i, str, this.f27633b);
                    return;
                } else {
                    UMRemoteConfig.getInstance().handlerMessage(i, str, null);
                    return;
                }
            } else {
                i = 2;
            }
            str = m3421a;
            if (!TextUtils.isEmpty(m3421a)) {
            }
        } catch (Exception unused) {
        }
    }
}

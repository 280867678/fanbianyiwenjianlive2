package com.umeng.cconfig.p389c;

import android.text.TextUtils;
import com.umeng.cconfig.UMRemoteConfig;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.umeng.cconfig.c.b */
/* loaded from: classes2.dex */
public final class RunnableC6979b implements Runnable {

    /* renamed from: a */
    private String f28390a;

    /* renamed from: b */
    private String f28391b;

    public RunnableC6979b(String str, JSONArray jSONArray) {
        this.f28390a = str;
        this.f28391b = jSONArray.toString();
    }

    public RunnableC6979b(String str, JSONObject jSONObject) {
        this.f28390a = str;
        this.f28391b = jSONObject.toString();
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
            String m3550a = C6977a.m3550a(this.f28390a, this.f28391b);
            int i = -1;
            if (this.f28390a.contains("https://ucc.umeng.com/v1/fetch")) {
                i = 1;
            } else if (!this.f28390a.contains("https://pslog.umeng.com/ablog")) {
                str = null;
                if (!TextUtils.isEmpty(m3550a)) {
                    UMRemoteConfig.getInstance().handlerMessage(i, str, this.f28391b);
                    return;
                } else {
                    UMRemoteConfig.getInstance().handlerMessage(i, str, null);
                    return;
                }
            } else {
                i = 2;
            }
            str = m3550a;
            if (!TextUtils.isEmpty(m3550a)) {
            }
        } catch (Exception unused) {
        }
    }
}

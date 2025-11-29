package com.umeng.cconfig.p385c;

import android.text.TextUtils;
import com.umeng.cconfig.UMRemoteConfig;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.umeng.cconfig.c.b */
/* loaded from: classes.dex */
public final class RunnableC6610b implements Runnable {

    /* renamed from: a */
    private String f24786a;

    /* renamed from: b */
    private String f24787b;

    public RunnableC6610b(String str, JSONArray jSONArray) {
        this.f24786a = str;
        this.f24787b = jSONArray.toString();
    }

    public RunnableC6610b(String str, JSONObject jSONObject) {
        this.f24786a = str;
        this.f24787b = jSONObject.toString();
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
            String m28843a = C6608a.m28843a(this.f24786a, this.f24787b);
            int i = -1;
            if (this.f24786a.contains("https://ucc.umeng.com/v1/fetch")) {
                i = 1;
            } else if (!this.f24786a.contains("https://pslog.umeng.com/ablog")) {
                str = null;
                if (!TextUtils.isEmpty(m28843a)) {
                    UMRemoteConfig.getInstance().handlerMessage(i, str, this.f24787b);
                    return;
                } else {
                    UMRemoteConfig.getInstance().handlerMessage(i, str, null);
                    return;
                }
            } else {
                i = 2;
            }
            str = m28843a;
            if (!TextUtils.isEmpty(m28843a)) {
            }
        } catch (Exception unused) {
        }
    }
}

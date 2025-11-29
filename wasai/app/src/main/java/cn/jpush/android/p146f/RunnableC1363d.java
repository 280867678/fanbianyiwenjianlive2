package cn.jpush.android.p146f;

import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cn.jpush.android.f.d */
/* loaded from: classes.dex */
public final class RunnableC1363d implements Runnable {

    /* renamed from: a */
    private String f6764a;

    /* renamed from: b */
    private long f6765b;

    /* renamed from: c */
    private JSONObject f6766c;

    public RunnableC1363d(String str, long j, JSONObject jSONObject) {
        this.f6764a = str;
        this.f6765b = j;
        this.f6766c = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1362c.m18409a(this.f6764a, this.f6765b, this.f6766c);
    }
}

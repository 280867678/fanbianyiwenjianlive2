package com.tencent.p387mm.opensdk.diffdev.p390a;

import android.os.AsyncTask;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.tencent.p387mm.opensdk.diffdev.IDiffDevOAuth;
import com.tencent.p387mm.opensdk.diffdev.OAuthListener;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.mm.opensdk.diffdev.a.a */
/* loaded from: classes5.dex */
public final class C13044a implements IDiffDevOAuth {

    /* renamed from: aa */
    private AsyncTaskC13047d f45636aa;
    private Handler handler = null;

    /* renamed from: Z */
    private List<OAuthListener> f45635Z = new ArrayList();

    /* renamed from: ab */
    private OAuthListener f45637ab = new C13045b(this);

    @Override // com.tencent.p387mm.opensdk.diffdev.IDiffDevOAuth
    public final void addListener(OAuthListener oAuthListener) {
        if (!this.f45635Z.contains(oAuthListener)) {
            this.f45635Z.add(oAuthListener);
        }
    }

    @Override // com.tencent.p387mm.opensdk.diffdev.IDiffDevOAuth
    public final boolean auth(String str, String str2, String str3, String str4, String str5, OAuthListener oAuthListener) {
        Log.i("MicroMsg.SDK.DiffDevOAuth", "start auth, appId = " + str);
        if (str == null || str.length() <= 0 || str2 == null || str2.length() <= 0) {
            Log.d("MicroMsg.SDK.DiffDevOAuth", String.format("auth fail, invalid argument, appId = %s, scope = %s", str, str2));
            return false;
        }
        if (this.handler == null) {
            this.handler = new Handler(Looper.getMainLooper());
        }
        addListener(oAuthListener);
        if (this.f45636aa != null) {
            Log.d("MicroMsg.SDK.DiffDevOAuth", "auth, already running, no need to start auth again");
            return true;
        }
        this.f45636aa = new AsyncTaskC13047d(str, str2, str3, str4, str5, this.f45637ab);
        AsyncTaskC13047d dVar = this.f45636aa;
        if (Build.VERSION.SDK_INT >= 11) {
            dVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        } else {
            dVar.execute(new Void[0]);
        }
        return true;
    }

    @Override // com.tencent.p387mm.opensdk.diffdev.IDiffDevOAuth
    public final void detach() {
        Log.i("MicroMsg.SDK.DiffDevOAuth", "detach");
        this.f45635Z.clear();
        stopAuth();
    }

    @Override // com.tencent.p387mm.opensdk.diffdev.IDiffDevOAuth
    public final void removeAllListeners() {
        this.f45635Z.clear();
    }

    @Override // com.tencent.p387mm.opensdk.diffdev.IDiffDevOAuth
    public final void removeListener(OAuthListener oAuthListener) {
        this.f45635Z.remove(oAuthListener);
    }

    @Override // com.tencent.p387mm.opensdk.diffdev.IDiffDevOAuth
    public final boolean stopAuth() {
        boolean z;
        Log.i("MicroMsg.SDK.DiffDevOAuth", "stopAuth");
        try {
            z = this.f45636aa == null ? true : this.f45636aa.m27384q();
        } catch (Exception e) {
            Log.w("MicroMsg.SDK.DiffDevOAuth", "stopAuth fail, ex = " + e.getMessage());
            z = false;
        }
        this.f45636aa = null;
        return z;
    }
}

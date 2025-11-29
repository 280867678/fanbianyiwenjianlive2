package com.tencent.p409mm.opensdk.diffdev.p411a;

import android.os.AsyncTask;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.tencent.p409mm.opensdk.diffdev.IDiffDevOAuth;
import com.tencent.p409mm.opensdk.diffdev.OAuthListener;
import com.tencent.p409mm.opensdk.utils.Log;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.mm.opensdk.diffdev.a.a */
/* loaded from: classes.dex */
public final class C4165a implements IDiffDevOAuth {

    /* renamed from: d */
    private AsyncTaskC4168d f18793d;
    private Handler handler = null;

    /* renamed from: c */
    private List<OAuthListener> f18792c = new ArrayList();

    /* renamed from: e */
    private OAuthListener f18794e = new C4166b(this);

    @Override // com.tencent.p409mm.opensdk.diffdev.IDiffDevOAuth
    public final void addListener(OAuthListener oAuthListener) {
        if (!this.f18792c.contains(oAuthListener)) {
            this.f18792c.add(oAuthListener);
        }
    }

    @Override // com.tencent.p409mm.opensdk.diffdev.IDiffDevOAuth
    public final boolean auth(String str, String str2, String str3, String str4, String str5, OAuthListener oAuthListener) {
        Log.m5668i("MicroMsg.SDK.DiffDevOAuth", "start auth, appId = " + str);
        if (str == null || str.length() <= 0 || str2 == null || str2.length() <= 0) {
            Log.m5670d("MicroMsg.SDK.DiffDevOAuth", String.format("auth fail, invalid argument, appId = %s, scope = %s", str, str2));
            return false;
        }
        if (this.handler == null) {
            this.handler = new Handler(Looper.getMainLooper());
        }
        addListener(oAuthListener);
        if (this.f18793d != null) {
            Log.m5670d("MicroMsg.SDK.DiffDevOAuth", "auth, already running, no need to start auth again");
            return true;
        }
        this.f18793d = new AsyncTaskC4168d(str, str2, str3, str4, str5, this.f18794e);
        AsyncTaskC4168d dVar = this.f18793d;
        if (Build.VERSION.SDK_INT >= 11) {
            dVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        } else {
            dVar.execute(new Void[0]);
        }
        return true;
    }

    @Override // com.tencent.p409mm.opensdk.diffdev.IDiffDevOAuth
    public final void detach() {
        Log.m5668i("MicroMsg.SDK.DiffDevOAuth", "detach");
        this.f18792c.clear();
        stopAuth();
    }

    @Override // com.tencent.p409mm.opensdk.diffdev.IDiffDevOAuth
    public final void removeAllListeners() {
        this.f18792c.clear();
    }

    @Override // com.tencent.p409mm.opensdk.diffdev.IDiffDevOAuth
    public final void removeListener(OAuthListener oAuthListener) {
        this.f18792c.remove(oAuthListener);
    }

    @Override // com.tencent.p409mm.opensdk.diffdev.IDiffDevOAuth
    public final boolean stopAuth() {
        boolean z;
        Log.m5668i("MicroMsg.SDK.DiffDevOAuth", "stopAuth");
        try {
            z = this.f18793d == null ? true : this.f18793d.m5679a();
        } catch (Exception e) {
            Log.m5666w("MicroMsg.SDK.DiffDevOAuth", "stopAuth fail, ex = " + e.getMessage());
            z = false;
        }
        this.f18793d = null;
        return z;
    }
}

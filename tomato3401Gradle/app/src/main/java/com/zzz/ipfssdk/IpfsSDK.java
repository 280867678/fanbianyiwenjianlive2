package com.zzz.ipfssdk;

import android.content.Context;
import android.util.Pair;
import b.c.a.D;
import b.c.a.H;
import b.c.a.RunnableC0149v;
import b.c.a.RunnableC0151x;
import b.c.a.RunnableC0153z;
import b.c.a.b.a;
import b.c.a.ca;
import b.c.a.ja;
import com.zzz.ipfssdk.callback.OnStateChangeListenner;
import com.zzz.ipfssdk.callback.exception.CodeState;
import com.zzz.ipfssdk.crypt.DoneCallBack;
import com.zzz.ipfssdk.crypt.ResultCallBack;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes4.dex */
public class IpfsSDK implements ja {

    /* renamed from: a  reason: collision with root package name */
    public static IpfsSDK f2034a;

    /* renamed from: b  reason: collision with root package name */
    public ExecutorService f2035b = Executors.newFixedThreadPool(1);

    public static IpfsSDK getInstance() {
        if (f2034a == null) {
            synchronized (IpfsSDK.class) {
                if (f2034a == null) {
                    f2034a = new IpfsSDK();
                }
            }
        }
        return f2034a;
    }

    public void enableIpfs(String str, boolean z) {
        H.a().a(str, z);
    }

    public void enableIpfs(boolean z) {
        H.a().a(z);
    }

    public String getVersion() {
        H.a();
        return H.c();
    }

    public Pair<String, CodeState> getVodResourceUrl(String str, String str2, int i) {
        return H.a().a(str, str2, i);
    }

    public void getVodResourceUrl(String str, String str2, int i, ResultCallBack resultCallBack) {
        this.f2035b.execute(new RunnableC0149v(this, str, str2, i, resultCallBack));
    }

    public int getWorkMode(String str) {
        return H.a().b(str);
    }

    public void init(Context context, String str, String str2) {
        H.a().a(context, str, str2);
    }

    public boolean isCdnEnable() {
        return H.a().e();
    }

    public void release() {
        H.a().f();
    }

    public void setCdnAutoEnable(boolean z) {
        H.a().b(z);
    }

    public boolean setMaxPlays(int i) {
        if (i > 5) {
            return false;
        }
        a.f181b = i;
        ca.d().f();
        return true;
    }

    public void setOnStateChangeListenner(OnStateChangeListenner onStateChangeListenner) {
        H.a().a(new D(this, onStateChangeListenner));
    }

    public void stop(String str) {
        H.a().c(str);
    }

    public void stop(String str, DoneCallBack doneCallBack) {
        this.f2035b.execute(new RunnableC0151x(this, str, doneCallBack));
    }

    public void stopAll() {
        H.a().g();
    }

    public void stopAll(DoneCallBack doneCallBack) {
        this.f2035b.execute(new RunnableC0153z(this, doneCallBack));
    }
}

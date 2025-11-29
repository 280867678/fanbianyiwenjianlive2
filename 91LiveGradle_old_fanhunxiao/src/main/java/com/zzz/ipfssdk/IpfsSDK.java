package com.zzz.ipfssdk;

import android.content.Context;
import android.util.Pair;
import com.zzz.ipfssdk.callback.OnStateChangeListenner;
import com.zzz.ipfssdk.callback.exception.CodeState;
import com.zzz.ipfssdk.crypt.DoneCallBack;
import com.zzz.ipfssdk.crypt.ResultCallBack;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p007b.p023c.p024a.AbstractC0791ja;
import p007b.p023c.p024a.C0726D;
import p007b.p023c.p024a.C0730H;
import p007b.p023c.p024a.C0757ca;
import p007b.p023c.p024a.RunnableC0807v;
import p007b.p023c.p024a.RunnableC0809x;
import p007b.p023c.p024a.RunnableC0811z;
import p007b.p023c.p024a.p026b.C0752a;

public class IpfsSDK implements AbstractC0791ja {

    /* renamed from: a */
    public static IpfsSDK f2960a;

    /* renamed from: b */
    public ExecutorService f2961b = Executors.newFixedThreadPool(1);

    public static IpfsSDK getInstance() {
        if (f2960a == null) {
            synchronized (IpfsSDK.class) {
                if (f2960a == null) {
                    f2960a = new IpfsSDK();
                }
            }
        }
        return f2960a;
    }

    public void enableIpfs(String str, boolean z) {
        C0730H.m414a().mo11490a(str, z);
    }

    public void enableIpfs(boolean z) {
        C0730H.m414a().mo11491a(z);
    }

    public String getVersion() {
        C0730H.m414a();
        return C0730H.m418c();
    }

    public Pair<String, CodeState> getVodResourceUrl(String str, String str2, int i) {
        return C0730H.m414a().mo11485a(str, str2, i);
    }

    public void getVodResourceUrl(String str, String str2, int i, ResultCallBack resultCallBack) {
        this.f2961b.execute(new RunnableC0807v(this, str, str2, i, resultCallBack));
    }

    public int getWorkMode(String str) {
        return C0730H.m414a().mo11492b(str);
    }

    public void init(Context context, String str, String str2) {
        C0730H.m414a().mo11488a(context, str, str2);
    }

    public boolean isCdnEnable() {
        return C0730H.m414a().mo11497e();
    }

    public void release() {
        C0730H.m414a().mo11498f();
    }

    public void setCdnAutoEnable(boolean z) {
        C0730H.m414a().mo11494b(z);
    }

    public boolean setMaxPlays(int i) {
        if (i > 5) {
            return false;
        }
        C0752a.f495b = i;
        C0757ca.m553d().mo11597f();
        return true;
    }

    public void setOnStateChangeListenner(OnStateChangeListenner onStateChangeListenner) {
        C0730H.m414a().mo11489a(new C0726D(this, onStateChangeListenner));
    }

    public void stop(String str) {
        C0730H.m414a().mo11495c(str);
    }

    public void stop(String str, DoneCallBack doneCallBack) {
        this.f2961b.execute(new RunnableC0809x(this, str, doneCallBack));
    }

    public void stopAll() {
        C0730H.m414a().mo11499g();
    }

    public void stopAll(DoneCallBack doneCallBack) {
        this.f2961b.execute(new RunnableC0811z(this, doneCallBack));
    }
}

package com.limit.cache.p343f.p344j;

import android.os.Handler;
import com.efs.sdk.net.OkHttpInterceptor;
import com.efs.sdk.net.OkHttpListener;
import p063c.p089d.p090a.p093l.C1474g;
import p451h.AbstractC7682i0;
import p451h.AbstractC7684j0;
import p451h.C7635a0;
import p451h.C7663e0;
import p466i.C7955i;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.f.j.g */
/* loaded from: classes.dex */
public class C5601g extends AbstractC7684j0 {

    /* renamed from: a */
    private static C5601g f23423a;

    /* renamed from: b */
    private String f23424b;

    /* renamed from: c */
    private AbstractC7682i0 f23425c;

    /* renamed from: d */
    private EnumC5597c f23426d;

    /* renamed from: f */
    private AbstractC5600f f23428f;

    /* renamed from: e */
    private C7635a0 f23427e = new C7635a0.C7636a().m1837h(OkHttpListener.get()).m1843b(new OkHttpInterceptor()).m1842c();

    /* renamed from: g */
    private final Handler f23429g = new Handler();

    /* renamed from: h */
    private long f23430h = 0;

    /* renamed from: i */
    private final Runnable f23431i = new RunnableC5602a();

    /* renamed from: com.limit.cache.f.j.g$a */
    /* loaded from: classes.dex */
    class RunnableC5602a implements Runnable {
        RunnableC5602a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (System.currentTimeMillis() - C5601g.this.f23430h >= 20000) {
                if (C5601g.this.f23425c != null) {
                    boolean m7814s = C5601g.this.m7814s("{\n    \"type\": \"ping\"\n}");
                    C5603h.f23433a.m7812b();
                    C1474g.m21707b("WebSocket链接", "isSuccess=" + m7814s + "\n{\n    \"type\": \"ping\"\n}");
                    if (!m7814s || C5601g.this.f23426d != EnumC5597c.Open) {
                        C1474g.m21707b("WebSocket链接", "发送心跳包-------------长连接已断开");
                        C5601g.this.f23429g.removeCallbacks(C5601g.this.f23431i);
                        C5601g.this.m7820m();
                        C5601g.this.m7816q();
                    } else {
                        C1474g.m21707b("WebSocket链接", "发送心跳包-------------长连接处于连接状态");
                    }
                }
                C5601g.this.f23430h = System.currentTimeMillis();
            }
            C5601g.this.f23429g.postDelayed(this, 20000L);
        }
    }

    private C5601g(String str) {
        this.f23424b = str;
    }

    /* renamed from: o */
    public static C5601g m7818o(String str) {
        if (f23423a == null) {
            synchronized (C5601g.class) {
                f23423a = new C5601g(str);
            }
        }
        return f23423a;
    }

    @Override // p451h.AbstractC7684j0
    /* renamed from: a */
    public void mo1653a(AbstractC7682i0 abstractC7682i0, int i, String str) {
        super.mo1653a(abstractC7682i0, i, str);
        C1474g.m21707b("WebSocket链接", "onClosed");
        this.f23426d = EnumC5597c.Closed;
        AbstractC5600f abstractC5600f = this.f23428f;
        if (abstractC5600f != null) {
            abstractC5600f.m7830a();
        }
    }

    @Override // p451h.AbstractC7684j0
    /* renamed from: b */
    public void mo1652b(AbstractC7682i0 abstractC7682i0, int i, String str) {
        super.mo1652b(abstractC7682i0, i, str);
        this.f23426d = EnumC5597c.Closing;
        C1474g.m21707b("WebSocket链接", "onClosing");
    }

    @Override // p451h.AbstractC7684j0
    /* renamed from: c */
    public void mo1651c(AbstractC7682i0 abstractC7682i0, Throwable th, C7663e0 c7663e0) {
        super.mo1651c(abstractC7682i0, th, c7663e0);
        C1474g.m21707b("WebSocket链接", "onFailure: " + th.toString());
        th.printStackTrace();
        this.f23426d = EnumC5597c.Canceled;
        AbstractC5600f abstractC5600f = this.f23428f;
        if (abstractC5600f != null) {
            abstractC5600f.m7828c(th);
        }
    }

    @Override // p451h.AbstractC7684j0
    /* renamed from: d */
    public void mo1650d(AbstractC7682i0 abstractC7682i0, String str) {
        super.mo1650d(abstractC7682i0, str);
        C1474g.m21707b("WebSocket链接", "onMessage:String= " + str);
        AbstractC5600f abstractC5600f = this.f23428f;
        if (abstractC5600f != null) {
            abstractC5600f.m7827d(str);
        }
    }

    @Override // p451h.AbstractC7684j0
    /* renamed from: e */
    public void mo1649e(AbstractC7682i0 abstractC7682i0, C7955i c7955i) {
        super.mo1649e(abstractC7682i0, c7955i);
        C1474g.m21707b("WebSocket链接", "onMessage:bytes= " + c7955i.toString());
    }

    @Override // p451h.AbstractC7684j0
    /* renamed from: f */
    public void mo1648f(AbstractC7682i0 abstractC7682i0, C7663e0 c7663e0) {
        super.mo1648f(abstractC7682i0, c7663e0);
        C1474g.m21707b("WebSocket链接", "WebSocket链接onOpen");
        this.f23426d = EnumC5597c.Open;
        AbstractC5600f abstractC5600f = this.f23428f;
        if (abstractC5600f != null) {
            abstractC5600f.m7829b();
        }
        this.f23429g.postDelayed(this.f23431i, 20000L);
        C5603h.f23433a.m7808f();
    }

    /* renamed from: m */
    public void m7820m() {
        AbstractC7682i0 abstractC7682i0 = this.f23425c;
        if (abstractC7682i0 != null) {
            abstractC7682i0.cancel();
        }
    }

    /* renamed from: n */
    public boolean m7819n() {
        boolean z;
        if (this.f23425c != null) {
            this.f23429g.removeCallbacks(this.f23431i);
            m7820m();
            m7815r();
            z = this.f23425c.mo957e(IjkMediaCodecInfo.RANK_MAX, null);
        } else {
            z = false;
        }
        f23423a = null;
        this.f23425c = null;
        return z;
    }

    /* renamed from: p */
    public EnumC5597c m7817p() {
        return this.f23426d;
    }

    /* renamed from: q */
    public void m7816q() {
        AbstractC7682i0 abstractC7682i0 = this.f23425c;
        if (abstractC7682i0 != null) {
            this.f23425c = this.f23427e.m1862z(abstractC7682i0.mo959S(), this);
        }
    }

    /* renamed from: r */
    public void m7815r() {
        this.f23428f = null;
    }

    /* renamed from: s */
    public boolean m7814s(String str) {
        AbstractC7682i0 abstractC7682i0 = this.f23425c;
        if (abstractC7682i0 != null) {
            boolean mo958a = abstractC7682i0.mo958a(str);
            C1474g.m21707b("WebSocket链接", "WebSocket链接send： " + str);
            C1474g.m21707b("WebSocket链接", "WebSocket链接isSend： " + mo958a);
            return mo958a;
        }
        return false;
    }
}

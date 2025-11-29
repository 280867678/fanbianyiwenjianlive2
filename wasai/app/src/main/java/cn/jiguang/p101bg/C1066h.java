package cn.jiguang.p101bg;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p099be.C1054b;
import cn.jiguang.p103bi.C1103f;
import cn.jiguang.p103bi.C1106h;
import cn.jiguang.p106bl.AbstractC1124a;
import cn.jiguang.p106bl.C1125b;
import cn.jiguang.p108bn.C1130a;
import cn.jiguang.p110bp.AbstractRunnableC1142b;
import cn.jiguang.p110bp.C1146d;
import cn.jiguang.p113d.C1170a;
import cn.jiguang.p113d.C1171b;
import cn.jiguang.p116f.C1180a;
import cn.jiguang.p116f.C1191i;
import java.nio.ByteBuffer;

/* renamed from: cn.jiguang.bg.h */
/* loaded from: classes.dex */
public class C1066h extends AbstractRunnableC1142b {

    /* renamed from: a */
    public boolean f5675a;

    /* renamed from: b */
    private Context f5676b;

    /* renamed from: c */
    private AbstractC1124a f5677c = new C1125b(8128, 20);

    static {
        C1054b.m20243a("NetworkingClient");
    }

    public C1066h(Context context) {
        this.f5676b = context;
        this.f5980h = "NetworkingClient";
    }

    /* renamed from: a */
    private void m20187a(ByteBuffer byteBuffer) {
        C1054b.m20239b(new C1079q(this.f5676b, byteBuffer.array()), new int[0]);
    }

    /* renamed from: a */
    private boolean m20189a(int i) {
        if (this.f5675a) {
            return false;
        }
        if (i <= 0) {
            C1037c.m20342d("NetworkingClient", "login error,retry login too many times");
            m20180g();
            m20181f();
            return false;
        }
        C1037c.m20344c("NetworkingClient", "loginTimes:" + i);
        if (!m20182e()) {
            return false;
        }
        int a = C1058c.m20220a(this.f5676b, this.f5677c);
        if (a < 0) {
            m20181f();
            return false;
        } else if (a > 0) {
            m20180g();
            if (a == 108) {
                C1054b.m20255a(this.f5676b);
                return m20189a(i - 1);
            }
            m20185b(a);
            return false;
        } else {
            C1106h.m19962a().m19959a(this.f5676b, "tcp_a10", null);
            return true;
        }
    }

    /* renamed from: a */
    private boolean m20188a(Context context) {
        C1037c.m20344c("NetworkingClient", "google:false");
        C1130a.m19827a(context);
        try {
            this.f5677c = new C1068j(C1069k.m20162a(context)).m20171a(this);
            if (m20189a(2)) {
                return true;
            }
            C1037c.m20337g("NetworkingClient", "login failed");
            return false;
        } catch (Exception e) {
            m20181f();
            C1037c.m20337g("NetworkingClient", "sis and connect failed:" + e);
            return false;
        }
    }

    /* renamed from: b */
    private void m20185b(int i) {
        C1037c.m20348a("NetworkingClient", "Action - onLoginFailed - respCode:" + i);
        Bundle bundle = new Bundle();
        bundle.putInt("resCode", i);
        C1106h.m19962a().m19959a(this.f5676b, "tcp_a12", bundle);
    }

    /* renamed from: e */
    private boolean m20182e() {
        if (C1171b.m19579a(this.f5676b) && !TextUtils.isEmpty(C1170a.m19584i(this.f5676b))) {
            return true;
        }
        int b = C1058c.m20214b(this.f5676b, this.f5677c);
        if (b != 0) {
            Bundle bundle = new Bundle();
            bundle.putInt("resCode", b);
            C1106h.m19962a().m19959a(this.f5676b, "tcp_a13", bundle);
            m20180g();
            m20181f();
            return false;
        }
        C1106h.m19962a().m19959a(this.f5676b, "tcp_a11", null);
        return true;
    }

    /* renamed from: f */
    private void m20181f() {
        C1037c.m20342d("NetworkingClient", "Action - closeConnection");
        C1191i.m19397a(this.f5677c);
        C1106h.m19962a().m19959a(this.f5676b, "tcp_a19", null);
    }

    /* renamed from: g */
    private void m20180g() {
        C1058c.m20215b(this.f5676b);
    }

    @Override // cn.jiguang.p110bp.AbstractRunnableC1142b
    /* renamed from: a */
    public void mo19294a() {
        C1037c.m20338f("NetworkingClient", "Begin to run in ConnectingThread - id:" + Thread.currentThread().getId());
        try {
        } catch (Throwable th) {
            C1037c.m20339e("NetworkingClient", "run exception", th);
        }
        if (!m20188a(this.f5676b)) {
            C1037c.m20342d("NetworkingClient", "prepare Push Channel failed , returned");
            return;
        }
        while (!this.f5675a) {
            C1037c.m20342d("NetworkingClient", "Network listening...");
            try {
                ByteBuffer a = this.f5677c.m19842a();
                m20187a(a);
                C1037c.m20342d("NetworkingClient", "Received bytes - len:" + a.array().length + ", pkg:" + C1180a.m19495b(this.f5676b));
            } catch (C1103f e) {
                C1037c.m20337g("NetworkingClient", " recv failed with error:" + e + " ,No Break!!");
            }
        }
        if (this.f5675a) {
            C1037c.m20342d("NetworkingClient", "Break receiving by wantStop");
        }
        m20181f();
    }

    /* renamed from: b */
    public synchronized void m20186b() {
        try {
            C1146d.m19769a("TCP_CONN_TASK", this);
        } catch (Throwable th) {
            C1037c.m20336h("NetworkingClient", "execute networkingClient exception :" + th);
        }
    }

    /* renamed from: c */
    public synchronized void m20184c() {
        C1037c.m20342d("NetworkingClient", "Action - stop");
        C1191i.m19397a(this.f5677c);
        this.f5675a = true;
        C1146d.m19770a("TCP_CONN_TASK");
    }

    /* renamed from: d */
    public AbstractC1124a m20183d() {
        return this.f5677c;
    }
}

package cn.jiguang.p103bi;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p067a.C0909a;
import cn.jiguang.p096bb.C1027b;
import cn.jiguang.p096bb.C1029c;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p099be.C1054b;
import cn.jiguang.p101bg.C1058c;
import cn.jiguang.p101bg.C1066h;
import cn.jiguang.p105bk.C1120b;
import cn.jiguang.p107bm.AbstractC1126a;
import cn.jiguang.p107bm.C1127b;
import cn.jiguang.p110bp.AbstractRunnableC1142b;
import cn.jiguang.p113d.C1170a;
import cn.jiguang.p115e.C1177a;
import cn.jiguang.p116f.C1180a;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import com.p416ut.device.AidConstants;
import com.pili.pldroid.player.AVOptions;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: cn.jiguang.bi.h */
/* loaded from: classes.dex */
public class C1106h {

    /* renamed from: i */
    private static volatile C1106h f5825i;

    /* renamed from: j */
    private static final Object f5826j = new Object();

    /* renamed from: a */
    private C1066h f5827a;

    /* renamed from: b */
    private int f5828b;

    /* renamed from: c */
    private int f5829c;

    /* renamed from: f */
    private long f5832f;

    /* renamed from: g */
    private boolean f5833g;

    /* renamed from: k */
    private Context f5835k;

    /* renamed from: d */
    private int f5830d = 0;

    /* renamed from: e */
    private int f5831e = 0;

    /* renamed from: l */
    private boolean f5836l = false;

    /* renamed from: m */
    private final AtomicBoolean f5837m = new AtomicBoolean(false);

    /* renamed from: n */
    private AbstractC1126a f5838n = new AbstractC1126a() { // from class: cn.jiguang.bi.h.1
        @Override // cn.jiguang.p107bm.AbstractC1126a
        /* renamed from: a */
        public void mo18996a(Message message) {
            C1106h hVar;
            Context context;
            String str;
            Bundle bundle;
            boolean z;
            String str2;
            if (message != null) {
                int i = message.what;
                if (i == 1011) {
                    hVar = C1106h.this;
                    context = hVar.f5835k;
                    str = "tcp_a14";
                } else if (i == 1022) {
                    hVar = C1106h.this;
                    context = hVar.f5835k;
                    str = "tcp_a17";
                } else if (i != 2000) {
                    switch (i) {
                        case 1004:
                            bundle = new Bundle();
                            str2 = "force";
                            z = true;
                            break;
                        case 1005:
                            bundle = new Bundle();
                            str2 = "force";
                            z = false;
                            break;
                        case 1006:
                        case 1007:
                            hVar = C1106h.this;
                            context = hVar.f5835k;
                            str = "tcp_a2";
                            break;
                        default:
                            return;
                    }
                    bundle.putBoolean(str2, z);
                    C1106h hVar2 = C1106h.this;
                    hVar2.m19959a(hVar2.f5835k, "tcp_a16", bundle);
                    return;
                } else {
                    C1114k.m19883a().m19882a(C1106h.this.f5835k);
                    return;
                }
                hVar.m19959a(context, str, null);
            }
        }
    };

    /* renamed from: o */
    private boolean f5839o = false;

    /* renamed from: p */
    private int f5840p = 0;

    /* renamed from: q */
    private int f5841q = 0;

    /* renamed from: h */
    private boolean f5834h = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.jiguang.bi.h$a */
    /* loaded from: classes.dex */
    public class C1108a extends AbstractRunnableC1142b {

        /* renamed from: b */
        private Context f5844b;

        /* renamed from: c */
        private String f5845c;

        /* renamed from: d */
        private Bundle f5846d;

        public C1108a(Context context, String str, Bundle bundle) {
            this.f5844b = context;
            this.f5845c = str;
            this.f5846d = bundle;
            this.f5980h = "TcpManager";
        }

        @Override // cn.jiguang.p110bp.AbstractRunnableC1142b
        /* renamed from: a */
        public void mo19294a() {
            C1106h hVar;
            long j;
            try {
                if (!this.f5845c.equals("tcp_a1")) {
                    if (!this.f5845c.equals("tcp_a3") && !this.f5845c.equals("tcp_a4") && !this.f5845c.equals("tcp_a20")) {
                        if (this.f5845c.equals("tcp_a5")) {
                            if (this.f5846d != null) {
                                byte[] byteArray = this.f5846d.getByteArray("body");
                                int i = this.f5846d.getInt("cmd", -1);
                                int i2 = this.f5846d.getInt("ver", -1);
                                long j2 = this.f5846d.getLong("rid", -1L);
                                String string = this.f5846d.getString("sdk_type");
                                long j3 = this.f5846d.getLong(AVOptions.KEY_PREPARE_TIMEOUT);
                                C1037c.m20344c("JCoreTCPManager", "send quest,cmd:" + i + ",ver:" + i2 + ",rid:" + j2 + ",body size:" + byteArray.length);
                                if (i >= 0 && i2 >= 0 && j2 >= 0 && !TextUtils.isEmpty(string)) {
                                    C1112j.m19892a().m19887a(this.f5844b, j2, i, i2, byteArray, string, j3);
                                    return;
                                }
                                return;
                            }
                            return;
                        } else if (this.f5845c.equals("tcp_a19")) {
                            C1106h.this.m19925l();
                            return;
                        } else if (this.f5845c.equals("tcp_a11")) {
                            C1037c.m20342d("JCoreTCPManager", "resgiter success:" + C1170a.m19591b(this.f5844b));
                            C1180a.m19478h(this.f5844b);
                            C1099b.m19994a().m19991a(this.f5844b, 0, 0, C1170a.m19591b(this.f5844b));
                            C1102e.m19972a(this.f5844b, "on_register", null);
                            return;
                        } else if (this.f5845c.equals("tcp_a10")) {
                            C1106h.this.m19927j();
                            return;
                        } else if (this.f5845c.equals("tcp_a9")) {
                            C1106h.this.m19939d(this.f5844b);
                            return;
                        } else if (this.f5845c.equals("tcp_a8")) {
                            C1106h.this.m19951b(this.f5844b);
                            return;
                        } else if (this.f5845c.equals("tcp_a2")) {
                            C1104g.m19970a().m19968a(this.f5844b, false);
                            C1106h.this.m19958a(this.f5846d);
                            return;
                        } else if (this.f5845c.equals("tcp_a13")) {
                            C1037c.m20342d("JCoreTCPManager", "resgiter failed");
                            if (this.f5846d != null) {
                                int i3 = this.f5846d.getInt("resCode", 0);
                                C1106h.this.f5829c = i3;
                                C1058c.m20223a(this.f5844b, i3);
                                return;
                            }
                            return;
                        } else if (this.f5845c.equals("tcp_a12")) {
                            C1037c.m20342d("JCoreTCPManager", "login failed");
                            if (this.f5846d != null) {
                                C1106h.this.m19961a(this.f5846d.getInt("resCode", 0));
                                return;
                            }
                            return;
                        } else if (this.f5845c.equals("tcp_a14")) {
                            hVar = C1106h.this;
                        } else if (this.f5845c.equals("tcp_a15")) {
                            C1106h.this.m19950b(this.f5846d);
                            return;
                        } else if (this.f5845c.equals("tcp_a16")) {
                            C1106h.this.m19944c(this.f5846d);
                            return;
                        } else if (this.f5845c.equals("tcp_a17")) {
                            C1106h.this.m19920q();
                            return;
                        } else if (this.f5845c.equals("tcp_a18")) {
                            C1106h.this.m19918s();
                            return;
                        } else if (this.f5845c.equals("tcp_a6")) {
                            if (this.f5846d != null) {
                                long j4 = this.f5846d.getLong("rid", -1L);
                                if (j4 > 0) {
                                    C1112j.m19892a().m19884b(this.f5844b, j4);
                                    return;
                                }
                                return;
                            }
                            return;
                        } else if (this.f5845c.equals("tcp_a7")) {
                            if (this.f5846d != null) {
                                long j5 = this.f5846d.getLong("rid", -1L);
                                if (j5 > 0) {
                                    C1112j.m19892a().m19889a(this.f5844b, j5);
                                    return;
                                }
                                return;
                            }
                            return;
                        } else if (this.f5845c.equals("tcp_a21")) {
                            C1106h.this.m19926k();
                            return;
                        } else if (this.f5845c.equals("tcp_a22")) {
                            C1106h.this.m19952b();
                            return;
                        } else if (this.f5845c.equals("tcp_a23")) {
                            C1106h.this.m19945c(this.f5844b);
                            return;
                        } else if (this.f5845c.equals("tcp_a24")) {
                            C1106h.this.m19924m();
                            C1106h.this.f5829c = 0;
                            C1106h.this.f5828b = 0;
                            hVar = C1106h.this;
                        } else {
                            return;
                        }
                    }
                    if (C1106h.this.f5827a == null) {
                        C1037c.m20344c("JCoreTCPManager", "send data failed:tcp breaked,will restart");
                        hVar = C1106h.this;
                    } else if (C1106h.this.f5827a.m20183d() != null) {
                        byte[] byteArray2 = this.f5846d.getByteArray("body");
                        int i4 = this.f5846d.getInt("cmd", -1);
                        int i5 = this.f5846d.getInt("ver", -1);
                        long j6 = this.f5846d.getLong("rid", -1L);
                        String string2 = this.f5846d.getString("sdk_type");
                        C1037c.m20344c("JCoreTCPManager", "send data,cmd:" + i4 + ",ver:" + i5 + ",rid:" + j6 + ",body size:" + byteArray2.length);
                        if (i4 >= 0 && i5 >= 0 && j6 >= 0) {
                            if (this.f5845c.equals("tcp_a3")) {
                                C1112j.m19892a().m19888a(this.f5844b, j6, i4, i5, byteArray2, string2);
                                return;
                            }
                            if (this.f5845c.equals("tcp_a20")) {
                                long j7 = this.f5846d.getLong("uid", 0L);
                                if (j7 == 0) {
                                    C1037c.m20337g("JCoreTCPManager", "share response uid is 0");
                                    return;
                                }
                                j = j7;
                            } else {
                                j = 0;
                            }
                            C1106h.m19962a().m19946c().m20183d().mo19836a(C1120b.m19849a(this.f5844b, i4, i5, j6, byteArray2, j));
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else if (C1106h.this.f5827a == null) {
                    hVar = C1106h.this;
                } else {
                    return;
                }
                hVar.m19922o();
            } catch (Throwable th) {
                C1037c.m20336h("JCoreTCPManager", "tcp action failed:" + th.getMessage());
            }
        }
    }

    private C1106h() {
    }

    /* renamed from: a */
    public static C1106h m19962a() {
        if (f5825i == null) {
            synchronized (f5826j) {
                if (f5825i == null) {
                    f5825i = new C1106h();
                }
            }
        }
        return f5825i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m19961a(int i) {
        this.f5828b = i;
        if (i == 1012) {
            C1058c.m20224a(this.f5835k);
        }
        m19924m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m19951b(Context context) {
        C1037c.m20344c("JCoreTCPManager", "handleStop...");
        if (((Boolean) C1193b.m19325a(context, C1192a.m19387D())).booleanValue()) {
            C1037c.m20342d("JCoreTCPManager", "tcp already stoped");
        } else if (!C1099b.m19994a().m19993a(0)) {
            C1037c.m20344c("JCoreTCPManager", "Action: handleStopPush - can't stop tcp");
        } else {
            C1193b.m19321a(context, C1192a.m19387D().m19365a((C1192a<Boolean>) true));
            m19924m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m19945c(Context context) {
        C1037c.m20344c("JCoreTCPManager", "handleUnRegister...");
        if (!((Boolean) C1193b.m19325a(context, C1192a.m19336q())).booleanValue()) {
            C1037c.m20342d("JCoreTCPManager", "tcp already stoped");
        } else if (!C1099b.m19994a().m19993a(0)) {
            C1037c.m20344c("JCoreTCPManager", "Action: handleUnRegister - can't stop tcp");
        } else {
            C1193b.m19321a(context, C1192a.m19336q().m19365a((C1192a<Boolean>) false));
            m19924m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m19944c(Bundle bundle) {
        String str;
        String str2;
        if (this.f5837m.get()) {
            str = "JCoreTCPManager";
            str2 = "isBeating, skip this time";
        } else {
            boolean z = false;
            if (bundle != null) {
                z = bundle.getBoolean("force", false);
            }
            if (z || !m19921p()) {
                C1037c.m20342d("JCoreTCPManager", "Send heart beat");
                C1127b.m19834a().m19829b(1005);
                if (this.f5833g) {
                    m19919r();
                    return;
                } else {
                    C1037c.m20344c("JCoreTCPManager", "socket is closed or push isn't login");
                    return;
                }
            } else {
                str = "JCoreTCPManager";
                str2 = "No need to rtc, Because it have succeed recently";
            }
        }
        C1037c.m20344c(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m19939d(Context context) {
        String str;
        String str2;
        C1037c.m20344c("JCoreTCPManager", "handleResume...");
        C1193b.m19321a(context, C1192a.m19387D().m19365a((C1192a<Boolean>) false));
        if (this.f5833g) {
            str = "JCoreTCPManager";
            str2 = "[handleResume] is loggedin";
        } else if (this.f5827a != null) {
            str = "JCoreTCPManager";
            str2 = "[handleResume] tcp is connecting...";
        } else {
            m19922o();
            return;
        }
        C1037c.m20344c(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m19927j() {
        C1037c.m20342d("JCoreTCPManager", "Action - onLoggedIn");
        if (!this.f5833g) {
            this.f5833g = true;
            C1099b.m19994a().m19991a(this.f5835k, 1, 0, "success");
        }
        m19952b();
        this.f5830d = 0;
        this.f5831e = 0;
        C1037c.m20344c("JCoreTCPManager", "Force to send 12s heartbeat after login");
        C0909a.m20886a(this.f5835k, true, 12000L);
        Bundle bundle = new Bundle();
        bundle.putBoolean("login", true);
        C1102e.m19972a(this.f5835k, "periodtask", bundle);
        if (m19926k()) {
            C1127b.m19834a().m19828b(2000, 2000L, this.f5838n);
            C1177a.m19532b().m19545a(this.f5835k);
            C1112j.m19892a().m19890a(this.f5835k);
            C1104g.m19970a().m19968a(this.f5835k, true);
            C1027b.m20409a(this.f5835k);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public boolean m19926k() {
        if (C1029c.m20392a().m20391a(this.f5835k) || C1114k.m19883a().m19877b(this.f5835k)) {
            return true;
        }
        C1037c.m20344c("JCoreTCPManager", "not keep tcp");
        this.f5834h = false;
        m19924m();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m19925l() {
        C1037c.m20342d("JCoreTCPManager", "Action - onDisconnected");
        if (this.f5833g) {
            this.f5833g = false;
            C1099b.m19994a().m19991a(this.f5835k, -1, -1, "push connect break");
        }
        if (this.f5827a != null || !((Boolean) C1193b.m19325a(this.f5835k, C1192a.m19387D())).booleanValue()) {
            this.f5831e = 0;
            m19924m();
            m19923n();
            this.f5830d++;
            return;
        }
        C1037c.m20344c("JCoreTCPManager", "push already stopped!!!");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void m19924m() {
        C1066h hVar = this.f5827a;
        if (hVar != null) {
            hVar.m20184c();
            this.f5827a = null;
            return;
        }
        C1037c.m20344c("JCoreTCPManager", "tcp has stopeed");
    }

    /* renamed from: n */
    private void m19923n() {
        String str;
        String str2;
        String str3;
        String str4;
        C1037c.m20342d("JCoreTCPManager", "Action - retryConnect - disconnectedTimes:" + this.f5830d);
        if (!C1180a.m19486d(this.f5835k.getApplicationContext())) {
            str3 = "JCoreTCPManager";
            str4 = "[retryConnect] network is not connect";
        } else if (this.f5829c > 0) {
            str3 = "JCoreTCPManager";
            str4 = "[retryConnect] registerErrCode >0,registerErrCode:" + this.f5829c;
        } else {
            int c = C1180a.m19488c(this.f5835k.getApplicationContext());
            int pow = (int) (Math.pow(2.0d, this.f5830d) * 3.0d * 1000.0d);
            int f = m19935f();
            int i = (f * AidConstants.EVENT_REQUEST_STARTED) / 2;
            if (pow > i) {
                pow = i;
            }
            C1037c.m20344c("JCoreTCPManager", "[retryConnect] mDisconnectedTimes:" + this.f5830d + ",chargedLever:" + c + ",heartbeatInterval:" + f + ",delayTime:" + pow);
            if (c != 1 ? this.f5830d >= 5 : this.f5830d >= 30) {
                str2 = "JCoreTCPManager";
                str = "Give up to retry connect.";
            } else if (!C1127b.m19834a().m19833a(1011)) {
                C1127b.m19834a().m19828b(1011, pow, this.f5838n);
                return;
            } else {
                str2 = "JCoreTCPManager";
                str = "Already has MSG_RESTART_CONN";
            }
            C1037c.m20344c(str2, str);
            return;
        }
        C1037c.m20344c(str3, str4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public synchronized void m19922o() {
        C1037c.m20342d("JCoreTCPManager", "Action - restartNetworkingClient, pid:" + Process.myPid());
        if (!this.f5834h) {
            C1037c.m20338f("JCoreTCPManager", "need not keep tcp,next start app will re login");
        } else if (!C1180a.m19486d(this.f5835k.getApplicationContext())) {
            C1037c.m20338f("JCoreTCPManager", "No network connection. Give up to start connection thread.");
        } else if (((Boolean) C1193b.m19325a(this.f5835k, C1192a.m19387D())).booleanValue()) {
            C1037c.m20342d("JCoreTCPManager", "[restartNetworkingClient] tcp has close by active");
        } else if (!((Boolean) C1193b.m19325a(this.f5835k, C1192a.m19336q())).booleanValue()) {
            C1037c.m20342d("JCoreTCPManager", "[restartNetworkingClient] tcp has close by ups.unregister");
        } else {
            if (!(this.f5829c == 1005 || this.f5829c == 1006 || this.f5829c == 1008 || this.f5829c == 1009)) {
                if (this.f5828b == 102) {
                    C1037c.m20336h("JCoreTCPManager", "login failed:102,give up start connection thread.reset from next app start");
                    return;
                } else if (this.f5827a != null) {
                    C1037c.m20342d("JCoreTCPManager", "NetworkingClient is running");
                    return;
                } else {
                    this.f5827a = new C1066h(this.f5835k.getApplicationContext());
                    this.f5827a.m20186b();
                    return;
                }
            }
            C1037c.m20344c("JCoreTCPManager", "[restartNetworkingClient] registerErrCode >0,registerErrCode:" + this.f5829c);
            C1099b.m19994a().m19991a(this.f5835k, 2002, this.f5829c, "");
        }
    }

    /* renamed from: p */
    private boolean m19921p() {
        return this.f5840p > 0 ? System.currentTimeMillis() - this.f5832f < ((long) (this.f5840p + (-4))) * 1000 : System.currentTimeMillis() - this.f5832f < 18000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public void m19920q() {
        this.f5837m.set(false);
        this.f5831e++;
        C1037c.m20342d("JCoreTCPManager", "Action - onHeartbeatTimeout - timeoutTimes:" + this.f5831e);
        C1037c.m20346b("JCoreTCPManager", "============================================================");
        if (this.f5827a != null && !this.f5833g) {
            C1037c.m20342d("JCoreTCPManager", "Is connecting now. Give up to retry.");
        } else if (!this.f5833g || this.f5831e > 1) {
            m19924m();
            m19923n();
        } else {
            C1037c.m20342d("JCoreTCPManager", "Already logged in. Give up to retry.");
            C1127b.m19834a().m19828b(1005, 5000L, this.f5838n);
        }
    }

    /* renamed from: r */
    private void m19919r() {
        this.f5837m.set(true);
        C1127b.m19834a().m19829b(1022);
        Long valueOf = Long.valueOf(C1058c.m20212c(this.f5835k));
        long f = C1170a.m19587f(this.f5835k);
        int i = C1054b.f5642b;
        C1037c.m20344c("JCoreTCPManager", "heartbeat - juid:" + f + ", flag:1 ,userType:" + i);
        byte[] a = C1120b.m19848a(this.f5835k, C1120b.m19854a(valueOf.longValue(), JConstants.tcpSessionId, f, (short) 1, i));
        if (a != null) {
            this.f5827a.m20183d().mo19836a(a);
        } else {
            C1037c.m20336h("JCoreTCPManager", "send hb failed:sendData is null");
        }
        C1127b.m19834a().m19828b(1022, 10000L, this.f5838n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m19918s() {
        C1037c.m20342d("JCoreTCPManager", "Action - onHeartbeatSucceed");
        C1099b.m19994a().m19991a(this.f5835k, 19, 0, "ack success");
    }

    /* renamed from: a */
    public synchronized void m19960a(Context context) {
        if (!this.f5836l) {
            if (context == null) {
                C1037c.m20344c("JCoreTCPManager", "init context is null");
                return;
            }
            C1037c.m20344c("JCoreTCPManager", "init tcp manager...");
            this.f5835k = context.getApplicationContext();
            C1054b.m20243a("JCoreTCPManager");
            C1127b.m19834a().m19831a(this.f5835k);
            C1104g.m19970a().m19968a(context, true);
            this.f5836l = true;
        }
    }

    /* renamed from: a */
    public void m19959a(Context context, String str, Bundle bundle) {
        m19960a(context);
        C1054b.m20237c(new C1108a(context, str, bundle), new int[0]);
    }

    /* renamed from: a */
    public void m19958a(Bundle bundle) {
        long j;
        if (((Boolean) C1193b.m19325a(this.f5835k, C1192a.m19387D())).booleanValue()) {
            C1037c.m20342d("JCoreTCPManager", "[rtc] tcp has close by active");
            return;
        }
        boolean z = true;
        if (bundle != null) {
            z = bundle.getBoolean("force", true);
            j = bundle.getLong("delay_time", 0L);
        } else {
            j = 0;
        }
        if (this.f5827a == null) {
            m19922o();
            return;
        }
        if (j <= 0) {
            m19944c(bundle);
        } else {
            int i = 1004;
            if (z) {
                C1127b.m19834a().m19829b(1005);
                C1127b.m19834a().m19829b(1004);
            }
            C1127b a = C1127b.m19834a();
            if (!z) {
                i = 1005;
            }
            a.m19828b(i, j, this.f5838n);
        }
        C1037c.m20340e("JCoreTCPManager", "send rtc force=" + z + " delay=" + j);
    }

    /* renamed from: a */
    public void m19953a(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                this.f5839o = jSONObject.optBoolean("use_ssp");
                if (this.f5839o) {
                    int optInt = jSONObject.optInt("hb_interval");
                    if (optInt <= 0) {
                        C1037c.m20337g("JCoreTCPManager", "hb_interval is less than 0, will use 15s");
                        this.f5840p = 15;
                    } else if (optInt >= JConstants.DEFAULT_HEARTBEAT_INTERVAL / 2) {
                        C1037c.m20337g("JCoreTCPManager", "hb_interval is more than " + JConstants.DEFAULT_HEARTBEAT_INTERVAL + ", will use " + JConstants.DEFAULT_HEARTBEAT_INTERVAL + "s");
                        this.f5840p = JConstants.DEFAULT_HEARTBEAT_INTERVAL;
                        this.f5840p = 0;
                    } else {
                        C1037c.m20337g("JCoreTCPManager", "set ssp heartbeat interval:" + optInt);
                        this.f5840p = optInt;
                    }
                    if (this.f5840p > 0) {
                        m19929i();
                    }
                }
            } catch (Throwable th) {
                C1037c.m20337g("JCoreTCPManager", "[TcpManager] handleCtrlHeartBeatCmd error:" + th);
            }
        }
    }

    /* renamed from: b */
    public void m19952b() {
        C1127b.m19834a().m19829b(1022);
        this.f5832f = System.currentTimeMillis();
        this.f5831e = 0;
        this.f5837m.set(false);
        C1037c.m20340e("JCoreTCPManager", "update rtc state");
    }

    /* renamed from: b */
    public void m19950b(Bundle bundle) {
        if (((Boolean) C1193b.m19325a(this.f5835k, C1192a.m19387D())).booleanValue()) {
            C1037c.m20337g("JCoreTCPManager", "[netWorkChanged] tcp has close by active");
            return;
        }
        C1127b.m19834a().m19829b(1006);
        C1127b.m19834a().m19829b(1007);
        if (bundle.getBoolean("connected", false)) {
            C1037c.m20344c("JCoreTCPManager", "Handle connected state.");
            if (this.f5827a == null) {
                m19922o();
            } else {
                C1127b.m19834a().m19828b(1006, 3000L, this.f5838n);
            }
        } else {
            C1037c.m20344c("JCoreTCPManager", "Handle disconnected state.");
            C1127b.m19834a().m19828b(1007, 3000L, this.f5838n);
        }
    }

    /* renamed from: c */
    public C1066h m19946c() {
        return this.f5827a;
    }

    /* renamed from: d */
    public boolean m19940d() {
        return this.f5833g;
    }

    /* renamed from: e */
    public void m19937e() {
        int i;
        C1037c.m20344c("JCoreTCPManager", "updateHeartBeatInterval  -- current HeartBeatInterval = " + this.f5841q);
        int i2 = this.f5840p;
        if (i2 > 0) {
            int i3 = this.f5841q;
            if (i3 != 0) {
                if (i3 * 2 < JConstants.DEFAULT_HEARTBEAT_INTERVAL / 2) {
                    i2 = this.f5841q;
                } else {
                    i = JConstants.DEFAULT_HEARTBEAT_INTERVAL;
                    this.f5841q = i;
                }
            }
            i = i2 * 2;
            this.f5841q = i;
        }
    }

    /* renamed from: f */
    public int m19935f() {
        C1037c.m20344c("JCoreTCPManager", "getHeartBeatInterval  -- current HeartBeatInterval = " + this.f5841q);
        int i = this.f5840p;
        if (i <= 0) {
            return JConstants.DEFAULT_HEARTBEAT_INTERVAL;
        }
        int i2 = this.f5841q;
        return i2 == 0 ? i : i2;
    }

    /* renamed from: g */
    public int m19933g() {
        int i;
        C1037c.m20344c("JCoreTCPManager", "getNextHbIntervalForLog  -- current HeartBeatInterval = " + this.f5841q);
        int i2 = this.f5840p;
        if (i2 <= 0) {
            return JConstants.DEFAULT_HEARTBEAT_INTERVAL;
        }
        int i3 = this.f5841q;
        if (i3 == 0) {
            if (i2 * 2 >= JConstants.DEFAULT_HEARTBEAT_INTERVAL / 2) {
                return JConstants.DEFAULT_HEARTBEAT_INTERVAL;
            }
            i = this.f5840p;
        } else if (i3 * 2 >= JConstants.DEFAULT_HEARTBEAT_INTERVAL / 2) {
            return JConstants.DEFAULT_HEARTBEAT_INTERVAL;
        } else {
            i = this.f5841q;
        }
        return i * 2;
    }

    /* renamed from: h */
    public int m19931h() {
        C1037c.m20344c("JCoreTCPManager", "getAlarmDelay  -- current HeartBeatInterval = " + this.f5841q);
        int i = this.f5840p;
        if (i <= 0) {
            return JConstants.DEFAULT_ALARM_DELAY;
        }
        int i2 = this.f5841q;
        return i2 == 0 ? i + 5 : i2 + 5;
    }

    /* renamed from: i */
    public void m19929i() {
        this.f5841q = 0;
        C1104g.m19970a().m19965b();
    }
}

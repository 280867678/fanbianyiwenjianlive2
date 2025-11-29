package com.xiaomi.push.service;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.C16737c;
import com.xiaomi.mipush.sdk.C16738d;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.p442a.p443a.p444a.C16661b;
import com.xiaomi.p445b.p446a.C16664a;
import com.xiaomi.push.AbstractC16936ep;
import com.xiaomi.push.AbstractC16940es;
import com.xiaomi.push.AbstractC16942eu;
import com.xiaomi.push.AbstractC16959fj;
import com.xiaomi.push.C16790am;
import com.xiaomi.push.C16799ar;
import com.xiaomi.push.C16804aw;
import com.xiaomi.push.C16838by;
import com.xiaomi.push.C16852ch;
import com.xiaomi.push.C16894dh;
import com.xiaomi.push.C16903dq;
import com.xiaomi.push.C16905dr;
import com.xiaomi.push.C16911dx;
import com.xiaomi.push.C16915e;
import com.xiaomi.push.C16920ee;
import com.xiaomi.push.C16931el;
import com.xiaomi.push.C16938eq;
import com.xiaomi.push.C16947ez;
import com.xiaomi.push.C16956fh;
import com.xiaomi.push.C16958fi;
import com.xiaomi.push.C16973fw;
import com.xiaomi.push.C16974fx;
import com.xiaomi.push.C16985ge;
import com.xiaomi.push.C16988gf;
import com.xiaomi.push.C16991gh;
import com.xiaomi.push.C16994gj;
import com.xiaomi.push.C16998gm;
import com.xiaomi.push.C17000go;
import com.xiaomi.push.C17001gp;
import com.xiaomi.push.C17026hj;
import com.xiaomi.push.C17045ib;
import com.xiaomi.push.C17048ie;
import com.xiaomi.push.C17049if;
import com.xiaomi.push.C17063it;
import com.xiaomi.push.C17065iv;
import com.xiaomi.push.C17076je;
import com.xiaomi.push.C17088m;
import com.xiaomi.push.C17228t;
import com.xiaomi.push.EnumC17022hf;
import com.xiaomi.push.EnumC17027hk;
import com.xiaomi.push.EnumC17092o;
import com.xiaomi.push.service.C17145av;
import com.xiaomi.push.service.C17170bl;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class XMPushService extends Service implements AbstractC16940es {

    /* renamed from: c */
    private C16938eq f54470c;

    /* renamed from: d */
    private C17129ah f54471d;

    /* renamed from: e */
    private String f54472e;

    /* renamed from: f */
    private C17106e f54473f;

    /* renamed from: g */
    private C17117p f54474g;

    /* renamed from: k */
    private C16931el f54478k;

    /* renamed from: l */
    private AbstractC16936ep f54479l;

    /* renamed from: m */
    private C17167bi f54480m;

    /* renamed from: s */
    private ContentObserver f54486s;

    /* renamed from: t */
    private ContentObserver f54487t;

    /* renamed from: h */
    private int f54475h = 0;

    /* renamed from: i */
    private int f54476i = 0;

    /* renamed from: j */
    private long f54477j = 0;

    /* renamed from: a */
    protected Class f54468a = XMJobService.class;

    /* renamed from: n */
    private C17224w f54481n = null;

    /* renamed from: o */
    private C17170bl f54482o = null;

    /* renamed from: b */
    Messenger f54469b = null;

    /* renamed from: p */
    private Collection<AbstractC17206k> f54483p = Collections.synchronizedCollection(new ArrayList());

    /* renamed from: q */
    private ArrayList<AbstractC17113l> f54484q = new ArrayList<>();

    /* renamed from: r */
    private AbstractC16942eu f54485r = new C17143at(this);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.service.XMPushService$a */
    /* loaded from: classes5.dex */
    public class C17102a extends AbstractC17110i {

        /* renamed from: a */
        C17145av.C17147b f54488a;

        public C17102a(C17145av.C17147b bVar) {
            super(9);
            this.f54488a = null;
            this.f54488a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
        /* renamed from: a */
        public void mo19076a() {
            String str;
            try {
                if (!XMPushService.this.m19540f()) {
                    AbstractC16662c.m22013d("trying bind while the connection is not created, quit!");
                    return;
                }
                C17145av.C17147b b = C17145av.m19409a().m19400b(this.f54488a.f54623h, this.f54488a.f54617b);
                if (b == null) {
                    str = "ignore bind because the channel " + this.f54488a.f54623h + " is removed ";
                } else if (b.f54628m == C17145av.EnumC17151c.unbind) {
                    b.m19385a(C17145av.EnumC17151c.binding, 0, 0, (String) null, (String) null);
                    XMPushService.this.f54479l.mo20663a(b);
                    C16991gh.m20411a(XMPushService.this, b);
                    return;
                } else {
                    str = "trying duplicate bind, ingore! " + b.f54628m;
                }
                AbstractC16662c.m22023a(str);
            } catch (Exception e) {
                AbstractC16662c.m22020a(e);
                XMPushService.this.m19583a(10, e);
            } catch (Throwable unused) {
            }
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
        /* renamed from: b */
        public String mo19075b() {
            return "bind the client. " + this.f54488a.f54623h;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.service.XMPushService$b */
    /* loaded from: classes5.dex */
    public static class C17103b extends AbstractC17110i {

        /* renamed from: a */
        private final C17145av.C17147b f54490a;

        public C17103b(C17145av.C17147b bVar) {
            super(12);
            this.f54490a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
        /* renamed from: a */
        public void mo19076a() {
            this.f54490a.m19385a(C17145av.EnumC17151c.unbind, 1, 21, (String) null, (String) null);
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
        /* renamed from: b */
        public String mo19075b() {
            return "bind time out. chid=" + this.f54490a.f54623h;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C17103b)) {
                return false;
            }
            return TextUtils.equals(((C17103b) obj).f54490a.f54623h, this.f54490a.f54623h);
        }

        public int hashCode() {
            return this.f54490a.f54623h.hashCode();
        }
    }

    /* renamed from: com.xiaomi.push.service.XMPushService$c */
    /* loaded from: classes5.dex */
    class C17104c extends AbstractC17110i {

        /* renamed from: b */
        private C16920ee f54492b;

        public C17104c(C16920ee eeVar) {
            super(8);
            this.f54492b = null;
            this.f54492b = eeVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
        /* renamed from: a */
        public void mo19076a() {
            XMPushService.this.f54481n.m19083a(this.f54492b);
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
        /* renamed from: b */
        public String mo19075b() {
            return "receive a message.";
        }
    }

    /* renamed from: com.xiaomi.push.service.XMPushService$d */
    /* loaded from: classes5.dex */
    public class C17105d extends AbstractC17110i {
        /* JADX INFO: Access modifiers changed from: package-private */
        public C17105d() {
            super(1);
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
        /* renamed from: a */
        public void mo19076a() {
            if (XMPushService.this.m19558b()) {
                XMPushService xMPushService = XMPushService.this;
                if (xMPushService.m19581a(xMPushService.getApplicationContext())) {
                    XMPushService.this.m19522s();
                    return;
                }
            }
            AbstractC16662c.m22023a("should not connect. quit the job.");
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
        /* renamed from: b */
        public String mo19075b() {
            return "do reconnect..";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.service.XMPushService$e */
    /* loaded from: classes5.dex */
    public class C17106e extends BroadcastReceiver {
        C17106e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            XMPushService.this.onStart(intent, 1);
        }
    }

    /* renamed from: com.xiaomi.push.service.XMPushService$f */
    /* loaded from: classes5.dex */
    public class C17107f extends AbstractC17110i {

        /* renamed from: a */
        public int f54495a;

        /* renamed from: b */
        public Exception f54496b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C17107f(int i, Exception exc) {
            super(2);
            this.f54495a = i;
            this.f54496b = exc;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
        /* renamed from: a */
        public void mo19076a() {
            XMPushService.this.m19583a(this.f54495a, this.f54496b);
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
        /* renamed from: b */
        public String mo19075b() {
            return "disconnect the connection.";
        }
    }

    /* renamed from: com.xiaomi.push.service.XMPushService$g */
    /* loaded from: classes5.dex */
    class C17108g extends AbstractC17110i {
        C17108g() {
            super(65535);
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
        /* renamed from: a */
        public void mo19076a() {
            XMPushService.this.m19529l();
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
        /* renamed from: b */
        public String mo19075b() {
            return "Init Job";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.service.XMPushService$h */
    /* loaded from: classes5.dex */
    public class C17109h extends AbstractC17110i {

        /* renamed from: b */
        private Intent f54500b;

        public C17109h(Intent intent) {
            super(15);
            this.f54500b = null;
            this.f54500b = intent;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
        /* renamed from: a */
        public void mo19076a() {
            XMPushService.this.m19549c(this.f54500b);
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
        /* renamed from: b */
        public String mo19075b() {
            return "Handle intent action = " + this.f54500b.getAction();
        }
    }

    /* renamed from: com.xiaomi.push.service.XMPushService$i */
    /* loaded from: classes5.dex */
    public static abstract class AbstractC17110i extends C17170bl.AbstractRunnableC17172b {
        public AbstractC17110i(int i) {
            super(i);
        }

        /* renamed from: a */
        public abstract void mo19076a();

        /* renamed from: b */
        public abstract String mo19075b();

        @Override // java.lang.Runnable
        public void run() {
            if (!(this.f54685f == 4 || this.f54685f == 8)) {
                AbstractC16662c.m22022a(C16661b.f52371a, mo19075b());
            }
            mo19076a();
        }
    }

    /* renamed from: com.xiaomi.push.service.XMPushService$j */
    /* loaded from: classes5.dex */
    class C17111j extends AbstractC17110i {
        public C17111j() {
            super(5);
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
        /* renamed from: a */
        public void mo19076a() {
            XMPushService.this.f54482o.m19341b();
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
        /* renamed from: b */
        public String mo19075b() {
            return "ask the job queue to quit";
        }
    }

    /* renamed from: com.xiaomi.push.service.XMPushService$k */
    /* loaded from: classes5.dex */
    class C17112k extends AbstractC17110i {

        /* renamed from: b */
        private AbstractC16959fj f54503b;

        public C17112k(AbstractC16959fj fjVar) {
            super(8);
            this.f54503b = null;
            this.f54503b = fjVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
        /* renamed from: a */
        public void mo19076a() {
            XMPushService.this.f54481n.m19081a(this.f54503b);
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
        /* renamed from: b */
        public String mo19075b() {
            return "receive a message.";
        }
    }

    /* renamed from: com.xiaomi.push.service.XMPushService$l */
    /* loaded from: classes5.dex */
    public interface AbstractC17113l {
        /* renamed from: a */
        void mo19515a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.service.XMPushService$m */
    /* loaded from: classes5.dex */
    public class C17114m extends AbstractC17110i {

        /* renamed from: a */
        boolean f54504a;

        public C17114m(boolean z) {
            super(4);
            this.f54504a = z;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
        /* renamed from: a */
        public void mo19076a() {
            if (XMPushService.this.m19540f()) {
                try {
                    if (!this.f54504a) {
                        C16991gh.m20416a();
                    }
                    XMPushService.this.f54479l.mo20576b(this.f54504a);
                } catch (C16973fw e) {
                    AbstractC16662c.m22020a(e);
                    XMPushService.this.m19583a(10, e);
                }
            }
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
        /* renamed from: b */
        public String mo19075b() {
            return "send ping..";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.service.XMPushService$n */
    /* loaded from: classes5.dex */
    public class C17115n extends AbstractC17110i {

        /* renamed from: a */
        C17145av.C17147b f54506a;

        public C17115n(C17145av.C17147b bVar) {
            super(4);
            this.f54506a = null;
            this.f54506a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
        /* renamed from: a */
        public void mo19076a() {
            try {
                this.f54506a.m19385a(C17145av.EnumC17151c.unbind, 1, 16, (String) null, (String) null);
                XMPushService.this.f54479l.mo20661a(this.f54506a.f54623h, this.f54506a.f54617b);
                this.f54506a.m19385a(C17145av.EnumC17151c.binding, 1, 16, (String) null, (String) null);
                XMPushService.this.f54479l.mo20663a(this.f54506a);
            } catch (C16973fw e) {
                AbstractC16662c.m22020a(e);
                XMPushService.this.m19583a(10, e);
            }
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
        /* renamed from: b */
        public String mo19075b() {
            return "rebind the client. " + this.f54506a.f54623h;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.service.XMPushService$o */
    /* loaded from: classes5.dex */
    public class C17116o extends AbstractC17110i {
        C17116o() {
            super(3);
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
        /* renamed from: a */
        public void mo19076a() {
            XMPushService.this.m19583a(11, (Exception) null);
            if (XMPushService.this.m19558b()) {
                XMPushService xMPushService = XMPushService.this;
                if (xMPushService.m19581a(xMPushService.getApplicationContext())) {
                    XMPushService.this.m19522s();
                }
            }
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
        /* renamed from: b */
        public String mo19075b() {
            return "reset the connection.";
        }
    }

    /* renamed from: com.xiaomi.push.service.XMPushService$p */
    /* loaded from: classes5.dex */
    class C17117p extends BroadcastReceiver {
        C17117p() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            XMPushService.this.onStart(intent, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.service.XMPushService$q */
    /* loaded from: classes5.dex */
    public class C17118q extends AbstractC17110i {

        /* renamed from: a */
        C17145av.C17147b f54510a;

        /* renamed from: b */
        int f54511b;

        /* renamed from: c */
        String f54512c;

        /* renamed from: d */
        String f54513d;

        public C17118q(C17145av.C17147b bVar, int i, String str, String str2) {
            super(9);
            this.f54510a = null;
            this.f54510a = bVar;
            this.f54511b = i;
            this.f54512c = str;
            this.f54513d = str2;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
        /* renamed from: a */
        public void mo19076a() {
            if (!(this.f54510a.f54628m == C17145av.EnumC17151c.unbind || XMPushService.this.f54479l == null)) {
                try {
                    XMPushService.this.f54479l.mo20661a(this.f54510a.f54623h, this.f54510a.f54617b);
                } catch (C16973fw e) {
                    AbstractC16662c.m22020a(e);
                    XMPushService.this.m19583a(10, e);
                }
            }
            this.f54510a.m19385a(C17145av.EnumC17151c.unbind, this.f54511b, 0, this.f54513d, this.f54512c);
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
        /* renamed from: b */
        public String mo19075b() {
            return "unbind the channel. " + this.f54510a.f54623h;
        }
    }

    static {
        C16838by.m21231a("cn.app.chat.xiaomi.net", "cn.app.chat.xiaomi.net");
    }

    /* renamed from: a */
    private AbstractC16959fj m19574a(AbstractC16959fj fjVar, String str, String str2) {
        StringBuilder sb;
        String str3;
        C17145av a = C17145av.m19409a();
        List<String> b = a.m19401b(str);
        if (b.isEmpty()) {
            sb = new StringBuilder();
            str3 = "open channel should be called first before sending a packet, pkg=";
        } else {
            fjVar.m20519o(str);
            str = fjVar.m20526l();
            if (TextUtils.isEmpty(str)) {
                str = b.get(0);
                fjVar.m20525l(str);
            }
            C17145av.C17147b b2 = a.m19400b(str, fjVar.m20522n());
            if (!m19540f()) {
                sb = new StringBuilder();
                str3 = "drop a packet as the channel is not connected, chid=";
            } else if (b2 == null || b2.f54628m != C17145av.EnumC17151c.binded) {
                sb = new StringBuilder();
                str3 = "drop a packet as the channel is not opened, chid=";
            } else if (TextUtils.equals(str2, b2.f54625j)) {
                return fjVar;
            } else {
                sb = new StringBuilder();
                sb.append("invalid session. ");
                sb.append(str2);
                AbstractC16662c.m22023a(sb.toString());
                return null;
            }
        }
        sb.append(str3);
        sb.append(str);
        AbstractC16662c.m22023a(sb.toString());
        return null;
    }

    /* renamed from: a */
    private void m19582a(BroadcastReceiver broadcastReceiver) {
        if (broadcastReceiver != null) {
            try {
                unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException e) {
                AbstractC16662c.m22020a(e);
            }
        }
    }

    /* renamed from: a */
    private void m19580a(Intent intent) {
        long j;
        String stringExtra = intent.getStringExtra(AbstractC17120aa.f54525A);
        String stringExtra2 = intent.getStringExtra(AbstractC17120aa.f54528D);
        Bundle bundleExtra = intent.getBundleExtra("ext_packet");
        C17145av a = C17145av.m19409a();
        C16920ee eeVar = null;
        if (bundleExtra != null) {
            C16958fi fiVar = (C16958fi) m19574a(new C16958fi(bundleExtra), stringExtra, stringExtra2);
            if (fiVar != null) {
                eeVar = C16920ee.m20724a(fiVar, a.m19400b(fiVar.m20526l(), fiVar.m20522n()).f54624i);
            } else {
                return;
            }
        } else {
            byte[] byteArrayExtra = intent.getByteArrayExtra("ext_raw_packet");
            if (byteArrayExtra != null) {
                try {
                    j = Long.parseLong(intent.getStringExtra(AbstractC17120aa.f54551p));
                } catch (NumberFormatException unused) {
                    j = 0;
                }
                String stringExtra3 = intent.getStringExtra(AbstractC17120aa.f54552q);
                String stringExtra4 = intent.getStringExtra(AbstractC17120aa.f54553r);
                String stringExtra5 = intent.getStringExtra("ext_chid");
                C17145av.C17147b b = a.m19400b(stringExtra5, String.valueOf(j));
                if (b != null) {
                    C16920ee eeVar2 = new C16920ee();
                    try {
                        eeVar2.m20726a(Integer.parseInt(stringExtra5));
                    } catch (NumberFormatException unused2) {
                    }
                    eeVar2.m20722a("SECMSG", (String) null);
                    if (TextUtils.isEmpty(stringExtra3)) {
                        stringExtra3 = "xiaomi.com";
                    }
                    eeVar2.m20725a(j, stringExtra3, stringExtra4);
                    eeVar2.m20723a(intent.getStringExtra("ext_pkt_id"));
                    eeVar2.m20720a(byteArrayExtra, b.f54624i);
                    AbstractC16662c.m22023a("send a message: chid=" + stringExtra5 + ", packetId=" + intent.getStringExtra("ext_pkt_id"));
                    eeVar = eeVar2;
                }
            }
        }
        if (eeVar != null) {
            m19548c(new C17130ai(this, eeVar));
        }
    }

    /* renamed from: a */
    private void m19579a(Intent intent, int i) {
        byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
        boolean booleanExtra = intent.getBooleanExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
        C17048ie ieVar = new C17048ie();
        try {
            C17001gp.m20340a(ieVar, byteArrayExtra);
            C17088m.m19613a(getApplicationContext()).m19611a((C17088m.AbstractRunnableC17089a) new C17121ab(ieVar, new WeakReference(this), booleanExtra), i);
        } catch (C17065iv unused) {
            AbstractC16662c.m22013d("aw_ping : send help app ping  error");
        }
    }

    /* renamed from: a */
    private void m19565a(String str, int i) {
        Collection<C17145av.C17147b> c = C17145av.m19409a().m19398c(str);
        if (c != null) {
            for (C17145av.C17147b bVar : c) {
                if (bVar != null) {
                    m19573a(new C17118q(bVar, i, null, null));
                }
            }
        }
        C17145av.m19409a().m19404a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m19581a(Context context) {
        try {
            C17228t.m19074a();
            for (int i = 100; i > 0; i--) {
                if (C16790am.m21397d(context)) {
                    AbstractC16662c.m22023a("network connectivity ok.");
                    return true;
                }
                try {
                    Thread.sleep(100L);
                } catch (Exception unused) {
                }
            }
            return false;
        } catch (Exception unused2) {
            return true;
        }
    }

    /* renamed from: a */
    private boolean m19564a(String str, Intent intent) {
        C17145av.C17147b b = C17145av.m19409a().m19400b(str, intent.getStringExtra(AbstractC17120aa.f54551p));
        boolean z = false;
        if (b == null || str == null) {
            return false;
        }
        String stringExtra = intent.getStringExtra(AbstractC17120aa.f54528D);
        String stringExtra2 = intent.getStringExtra(AbstractC17120aa.f54558w);
        if (!TextUtils.isEmpty(b.f54625j) && !TextUtils.equals(stringExtra, b.f54625j)) {
            AbstractC16662c.m22023a("session changed. old session=" + b.f54625j + ", new session=" + stringExtra + " chid = " + str);
            z = true;
        }
        if (stringExtra2.equals(b.f54624i)) {
            return z;
        }
        AbstractC16662c.m22023a("security changed. chid = " + str + " sechash = " + C16799ar.m21357a(stringExtra2));
        return true;
    }

    /* renamed from: b */
    private C17145av.C17147b m19552b(String str, Intent intent) {
        C17145av.C17147b b = C17145av.m19409a().m19400b(str, intent.getStringExtra(AbstractC17120aa.f54551p));
        if (b == null) {
            b = new C17145av.C17147b(this);
        }
        b.f54623h = intent.getStringExtra(AbstractC17120aa.f54554s);
        b.f54617b = intent.getStringExtra(AbstractC17120aa.f54551p);
        b.f54618c = intent.getStringExtra(AbstractC17120aa.f54556u);
        b.f54616a = intent.getStringExtra(AbstractC17120aa.f54525A);
        b.f54621f = intent.getStringExtra(AbstractC17120aa.f54560y);
        b.f54622g = intent.getStringExtra(AbstractC17120aa.f54561z);
        b.f54620e = intent.getBooleanExtra(AbstractC17120aa.f54559x, false);
        b.f54624i = intent.getStringExtra(AbstractC17120aa.f54558w);
        b.f54625j = intent.getStringExtra(AbstractC17120aa.f54528D);
        b.f54619d = intent.getStringExtra(AbstractC17120aa.f54557v);
        b.f54626k = this.f54480m;
        b.m19390a((Messenger) intent.getParcelableExtra(AbstractC17120aa.f54532H));
        b.f54627l = getApplicationContext();
        C17145av.m19409a().m19405a(b);
        return b;
    }

    /* renamed from: b */
    private void m19556b(Intent intent) {
        String stringExtra = intent.getStringExtra(AbstractC17120aa.f54525A);
        String stringExtra2 = intent.getStringExtra(AbstractC17120aa.f54528D);
        Parcelable[] parcelableArrayExtra = intent.getParcelableArrayExtra("ext_packets");
        C16958fi[] fiVarArr = new C16958fi[parcelableArrayExtra.length];
        intent.getBooleanExtra("ext_encrypt", true);
        for (int i = 0; i < parcelableArrayExtra.length; i++) {
            fiVarArr[i] = new C16958fi((Bundle) parcelableArrayExtra[i]);
            fiVarArr[i] = (C16958fi) m19574a(fiVarArr[i], stringExtra, stringExtra2);
            if (fiVarArr[i] == null) {
                return;
            }
        }
        C17145av a = C17145av.m19409a();
        C16920ee[] eeVarArr = new C16920ee[fiVarArr.length];
        for (int i2 = 0; i2 < fiVarArr.length; i2++) {
            C16958fi fiVar = fiVarArr[i2];
            eeVarArr[i2] = C16920ee.m20724a(fiVar, a.m19400b(fiVar.m20526l(), fiVar.m20522n()).f54624i);
        }
        m19548c(new C17160bd(this, eeVarArr));
    }

    /* renamed from: b */
    private void m19551b(boolean z) {
        this.f54477j = System.currentTimeMillis();
        if (m19540f()) {
            if (C16790am.m21398c(this)) {
                m19548c(new C17114m(z));
                return;
            }
            m19548c(new C17107f(17, null));
        }
        m19561a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m19549c(Intent intent) {
        String str;
        String str2;
        C17167bi biVar;
        boolean z;
        int i;
        AbstractC17110i nVar;
        String str3;
        int i2;
        String str4;
        String str5;
        C17130ai aiVar;
        C17145av a = C17145av.m19409a();
        boolean z2 = true;
        if (AbstractC17120aa.f54539d.equalsIgnoreCase(intent.getAction()) || AbstractC17120aa.f54545j.equalsIgnoreCase(intent.getAction())) {
            String stringExtra = intent.getStringExtra(AbstractC17120aa.f54554s);
            if (TextUtils.isEmpty(intent.getStringExtra(AbstractC17120aa.f54558w))) {
                str = "security is empty. ignore.";
            } else if (stringExtra != null) {
                boolean a2 = m19564a(stringExtra, intent);
                C17145av.C17147b b = m19552b(stringExtra, intent);
                if (!C16790am.m21398c(this)) {
                    biVar = this.f54480m;
                    z = false;
                    i = 2;
                } else {
                    if (m19540f()) {
                        if (b.f54628m == C17145av.EnumC17151c.unbind) {
                            nVar = new C17102a(b);
                        } else if (a2) {
                            nVar = new C17115n(b);
                        } else if (b.f54628m == C17145av.EnumC17151c.binding) {
                            str = String.format("the client is binding. %1$s %2$s.", b.f54623h, C17145av.C17147b.m19384a(b.f54617b));
                        } else if (b.f54628m == C17145av.EnumC17151c.binded) {
                            biVar = this.f54480m;
                            z = true;
                            i = 0;
                        } else {
                            return;
                        }
                        m19548c(nVar);
                        return;
                    }
                    m19561a(true);
                    return;
                }
                biVar.m19361a(this, b, z, i, null);
                return;
            } else {
                str2 = "channel id is empty, do nothing!";
                AbstractC16662c.m22013d(str2);
                return;
            }
            AbstractC16662c.m22023a(str);
        } else if (AbstractC17120aa.f54544i.equalsIgnoreCase(intent.getAction())) {
            String stringExtra2 = intent.getStringExtra(AbstractC17120aa.f54525A);
            String stringExtra3 = intent.getStringExtra(AbstractC17120aa.f54554s);
            String stringExtra4 = intent.getStringExtra(AbstractC17120aa.f54551p);
            AbstractC16662c.m22023a("Service called close channel chid = " + stringExtra3 + " res = " + C17145av.C17147b.m19384a(stringExtra4));
            if (TextUtils.isEmpty(stringExtra3)) {
                for (String str6 : a.m19401b(stringExtra2)) {
                    m19565a(str6, 2);
                }
            } else if (TextUtils.isEmpty(stringExtra4)) {
                m19565a(stringExtra3, 2);
            } else {
                m19563a(stringExtra3, stringExtra4, 2, null, null);
            }
        } else if (AbstractC17120aa.f54540e.equalsIgnoreCase(intent.getAction())) {
            m19580a(intent);
        } else if (AbstractC17120aa.f54542g.equalsIgnoreCase(intent.getAction())) {
            m19556b(intent);
        } else {
            if (AbstractC17120aa.f54541f.equalsIgnoreCase(intent.getAction())) {
                AbstractC16959fj a3 = m19574a(new C16956fh(intent.getBundleExtra("ext_packet")), intent.getStringExtra(AbstractC17120aa.f54525A), intent.getStringExtra(AbstractC17120aa.f54528D));
                if (a3 != null) {
                    aiVar = new C17130ai(this, C16920ee.m20724a(a3, a.m19400b(a3.m20526l(), a3.m20522n()).f54624i));
                } else {
                    return;
                }
            } else if (AbstractC17120aa.f54543h.equalsIgnoreCase(intent.getAction())) {
                AbstractC16959fj a4 = m19574a(new C16985ge(intent.getBundleExtra("ext_packet")), intent.getStringExtra(AbstractC17120aa.f54525A), intent.getStringExtra(AbstractC17120aa.f54528D));
                if (a4 != null) {
                    aiVar = new C17130ai(this, C16920ee.m20724a(a4, a.m19400b(a4.m20526l(), a4.m20522n()).f54624i));
                } else {
                    return;
                }
            } else {
                if (AbstractC17120aa.f54546k.equals(intent.getAction())) {
                    String stringExtra5 = intent.getStringExtra(AbstractC17120aa.f54554s);
                    String stringExtra6 = intent.getStringExtra(AbstractC17120aa.f54551p);
                    if (stringExtra5 != null) {
                        AbstractC16662c.m22023a("request reset connection from chid = " + stringExtra5);
                        C17145av.C17147b b2 = C17145av.m19409a().m19400b(stringExtra5, stringExtra6);
                        if (b2 != null && b2.f54624i.equals(intent.getStringExtra(AbstractC17120aa.f54558w)) && b2.f54628m == C17145av.EnumC17151c.binded) {
                            AbstractC16936ep h = m19536h();
                            if (h == null || !h.m20667a(System.currentTimeMillis() - 15000)) {
                                nVar = new C17116o();
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    C17145av.C17147b bVar = null;
                    if (AbstractC17120aa.f54547l.equals(intent.getAction())) {
                        String stringExtra7 = intent.getStringExtra(AbstractC17120aa.f54525A);
                        List<String> b3 = a.m19401b(stringExtra7);
                        if (b3.isEmpty()) {
                            str5 = "open channel should be called first before update info, pkg=" + stringExtra7;
                        } else {
                            String stringExtra8 = intent.getStringExtra(AbstractC17120aa.f54554s);
                            String stringExtra9 = intent.getStringExtra(AbstractC17120aa.f54551p);
                            if (TextUtils.isEmpty(stringExtra8)) {
                                stringExtra8 = b3.get(0);
                            }
                            if (TextUtils.isEmpty(stringExtra9)) {
                                Collection<C17145av.C17147b> c = a.m19398c(stringExtra8);
                                if (c != null && !c.isEmpty()) {
                                    bVar = c.iterator().next();
                                }
                            } else {
                                bVar = a.m19400b(stringExtra8, stringExtra9);
                            }
                            if (bVar != null) {
                                if (intent.hasExtra(AbstractC17120aa.f54560y)) {
                                    bVar.f54621f = intent.getStringExtra(AbstractC17120aa.f54560y);
                                }
                                if (intent.hasExtra(AbstractC17120aa.f54561z)) {
                                    bVar.f54622g = intent.getStringExtra(AbstractC17120aa.f54561z);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    } else {
                        if ("android.intent.action.SCREEN_ON".equals(intent.getAction()) || "android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                            if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
                                if (!m19520u()) {
                                    AbstractC16662c.m22023a("exit falldown mode, activate alarm.");
                                    m19523r();
                                    if (m19540f() || m19538g()) {
                                        return;
                                    }
                                    m19561a(true);
                                    return;
                                }
                                return;
                            } else if ("android.intent.action.SCREEN_OFF".equals(intent.getAction()) && m19520u() && C16911dx.m20744b()) {
                                str3 = "enter falldown mode, stop alarm.";
                            } else {
                                return;
                            }
                        } else if ("com.xiaomi.mipush.REGISTER_APP".equals(intent.getAction())) {
                            if (!C17126ae.m19468a(getApplicationContext()).m19469a() || C17126ae.m19468a(getApplicationContext()).m19467b() != 0) {
                                byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
                                String stringExtra10 = intent.getStringExtra("mipush_app_package");
                                boolean booleanExtra = intent.getBooleanExtra("mipush_env_chanage", false);
                                int intExtra = intent.getIntExtra("mipush_env_type", 1);
                                C17182br.m19295a(this).m19288g(stringExtra10);
                                if (!booleanExtra || "com.xiaomi.xmsf".equals(getPackageName())) {
                                    m19560a(byteArrayExtra, stringExtra10);
                                    return;
                                }
                                nVar = new C17163bg(this, 14, intExtra, byteArrayExtra, stringExtra10);
                            } else {
                                str5 = "register without being provisioned. " + intent.getStringExtra("mipush_app_package");
                            }
                        } else if ("com.xiaomi.mipush.SEND_MESSAGE".equals(intent.getAction()) || "com.xiaomi.mipush.UNREGISTER_APP".equals(intent.getAction())) {
                            String stringExtra11 = intent.getStringExtra("mipush_app_package");
                            byte[] byteArrayExtra2 = intent.getByteArrayExtra("mipush_payload");
                            boolean booleanExtra2 = intent.getBooleanExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
                            if ("com.xiaomi.mipush.UNREGISTER_APP".equals(intent.getAction())) {
                                C17182br.m19295a(this).m19291d(stringExtra11);
                            }
                            m19562a(stringExtra11, byteArrayExtra2, booleanExtra2);
                            return;
                        } else if (AbstractC17127af.f54570a.equals(intent.getAction())) {
                            String stringExtra12 = intent.getStringExtra("uninstall_pkg_name");
                            if (stringExtra12 != null && !TextUtils.isEmpty(stringExtra12.trim())) {
                                try {
                                    getPackageManager().getPackageInfo(stringExtra12, 0);
                                    z2 = false;
                                } catch (PackageManager.NameNotFoundException unused) {
                                }
                                if (!"com.xiaomi.channel".equals(stringExtra12) || C17145av.m19409a().m19398c("1").isEmpty() || !z2) {
                                    SharedPreferences sharedPreferences = getSharedPreferences("pref_registered_pkg_names", 0);
                                    String string = sharedPreferences.getString(stringExtra12, null);
                                    if (!TextUtils.isEmpty(string) && z2) {
                                        SharedPreferences.Editor edit = sharedPreferences.edit();
                                        edit.remove(stringExtra12);
                                        edit.commit();
                                        if (C17197e.m19196e(this, stringExtra12)) {
                                            C17197e.m19199d(this, stringExtra12);
                                        }
                                        C17197e.m19209b(this, stringExtra12);
                                        if (m19540f() && string != null) {
                                            try {
                                                C17194cc.m19256a(this, C17194cc.m19249a(stringExtra12, string));
                                                AbstractC16662c.m22023a("uninstall " + stringExtra12 + " msg sent");
                                                return;
                                            } catch (C16973fw e) {
                                                AbstractC16662c.m22013d("Fail to send Message: " + e.getMessage());
                                                m19583a(10, e);
                                                return;
                                            }
                                        } else {
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                } else {
                                    m19565a("1", 0);
                                    str5 = "close the miliao channel as the app is uninstalled.";
                                }
                            } else {
                                return;
                            }
                        } else if (AbstractC17127af.f54571b.equals(intent.getAction())) {
                            String stringExtra13 = intent.getStringExtra("data_cleared_pkg_name");
                            if (!(stringExtra13 == null || TextUtils.isEmpty(stringExtra13.trim()))) {
                                AbstractC16662c.m22023a("clear notifications of package " + stringExtra13);
                                C17197e.m19209b(this, stringExtra13);
                                C17208m.m19171a(this, stringExtra13);
                                return;
                            }
                            return;
                        } else if ("com.xiaomi.mipush.CLEAR_NOTIFICATION".equals(intent.getAction())) {
                            String stringExtra14 = intent.getStringExtra(AbstractC17120aa.f54525A);
                            int intExtra2 = intent.getIntExtra(AbstractC17120aa.f54526B, -2);
                            if (TextUtils.isEmpty(stringExtra14)) {
                                return;
                            }
                            if (intExtra2 >= -1) {
                                C17197e.m19230a(this, stringExtra14, intExtra2);
                                return;
                            } else {
                                C17197e.m19226a(this, stringExtra14, intent.getStringExtra(AbstractC17120aa.f54530F), intent.getStringExtra(AbstractC17120aa.f54531G));
                                return;
                            }
                        } else if ("com.xiaomi.mipush.SET_NOTIFICATION_TYPE".equals(intent.getAction())) {
                            String stringExtra15 = intent.getStringExtra(AbstractC17120aa.f54525A);
                            String stringExtra16 = intent.getStringExtra(AbstractC17120aa.f54529E);
                            if (intent.hasExtra(AbstractC17120aa.f54527C)) {
                                i2 = intent.getIntExtra(AbstractC17120aa.f54527C, 0);
                                str4 = C16799ar.m21356b(stringExtra15 + i2);
                                z2 = false;
                            } else {
                                str4 = C16799ar.m21356b(stringExtra15);
                                i2 = 0;
                            }
                            if (TextUtils.isEmpty(stringExtra15) || !TextUtils.equals(stringExtra16, str4)) {
                                str2 = "invalid notification for " + stringExtra15;
                                AbstractC16662c.m22013d(str2);
                                return;
                            } else if (z2) {
                                C17197e.m19199d(this, stringExtra15);
                                return;
                            } else {
                                C17197e.m19208b(this, stringExtra15, i2);
                                return;
                            }
                        } else if ("com.xiaomi.mipush.DISABLE_PUSH".equals(intent.getAction())) {
                            String stringExtra17 = intent.getStringExtra("mipush_app_package");
                            if (!TextUtils.isEmpty(stringExtra17)) {
                                C17182br.m19295a(this).m19290e(stringExtra17);
                            }
                            if (!"com.xiaomi.xmsf".equals(getPackageName())) {
                                m19583a(19, (Exception) null);
                                m19523r();
                                stopSelf();
                                return;
                            }
                            return;
                        } else if ("com.xiaomi.mipush.DISABLE_PUSH_MESSAGE".equals(intent.getAction()) || "com.xiaomi.mipush.ENABLE_PUSH_MESSAGE".equals(intent.getAction())) {
                            String stringExtra18 = intent.getStringExtra("mipush_app_package");
                            byte[] byteArrayExtra3 = intent.getByteArrayExtra("mipush_payload");
                            String stringExtra19 = intent.getStringExtra("mipush_app_id");
                            String stringExtra20 = intent.getStringExtra("mipush_app_token");
                            if ("com.xiaomi.mipush.DISABLE_PUSH_MESSAGE".equals(intent.getAction())) {
                                C17182br.m19295a(this).m19289f(stringExtra18);
                            }
                            if ("com.xiaomi.mipush.ENABLE_PUSH_MESSAGE".equals(intent.getAction())) {
                                C17182br.m19295a(this).m19287h(stringExtra18);
                                C17182br.m19295a(this).m19286i(stringExtra18);
                            }
                            if (byteArrayExtra3 == null) {
                                C17184bt.m19284a(this, stringExtra18, byteArrayExtra3, C16738d.f52615e, "null payload");
                                return;
                            }
                            C17184bt.m19280b(stringExtra18, byteArrayExtra3);
                            m19573a(new C17183bs(this, stringExtra18, stringExtra19, stringExtra20, byteArrayExtra3));
                            if ("com.xiaomi.mipush.ENABLE_PUSH_MESSAGE".equals(intent.getAction()) && this.f54473f == null) {
                                this.f54473f = new C17106e();
                                registerReceiver(this.f54473f, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                                return;
                            }
                            return;
                        } else if ("com.xiaomi.mipush.SEND_TINYDATA".equals(intent.getAction())) {
                            String stringExtra21 = intent.getStringExtra("mipush_app_package");
                            byte[] byteArrayExtra4 = intent.getByteArrayExtra("mipush_payload");
                            C17026hj hjVar = new C17026hj();
                            try {
                                C17001gp.m20340a(hjVar, byteArrayExtra4);
                                C16998gm.m20386a(this).m20384a(hjVar, stringExtra21);
                                return;
                            } catch (C17065iv e2) {
                                AbstractC16662c.m22020a(e2);
                                return;
                            }
                        } else {
                            if ("com.xiaomi.push.timer".equalsIgnoreCase(intent.getAction())) {
                                AbstractC16662c.m22023a("Service called on timer");
                                if (!m19520u()) {
                                    C16911dx.m20745a(false);
                                    if (!m19527n()) {
                                        return;
                                    }
                                } else if (C16911dx.m20744b()) {
                                    str3 = "enter falldown mode, stop alarm";
                                } else {
                                    return;
                                }
                            } else if ("com.xiaomi.push.check_alive".equalsIgnoreCase(intent.getAction())) {
                                AbstractC16662c.m22023a("Service called on check alive.");
                                if (!m19527n()) {
                                    return;
                                }
                            } else if ("com.xiaomi.mipush.thirdparty".equals(intent.getAction())) {
                                AbstractC16662c.m22023a("on thirdpart push :" + intent.getStringExtra("com.xiaomi.mipush.thirdparty_DESC"));
                                C16911dx.m20746a(this, intent.getIntExtra("com.xiaomi.mipush.thirdparty_LEVEL", 0));
                                return;
                            } else if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                                m19528m();
                                return;
                            } else if ("action_cr_config".equals(intent.getAction())) {
                                boolean booleanExtra3 = intent.getBooleanExtra("action_cr_event_switch", false);
                                long longExtra = intent.getLongExtra("action_cr_event_frequency", 86400L);
                                boolean booleanExtra4 = intent.getBooleanExtra("action_cr_perf_switch", false);
                                long longExtra2 = intent.getLongExtra("action_cr_perf_frequency", 86400L);
                                boolean booleanExtra5 = intent.getBooleanExtra("action_cr_event_en", true);
                                long longExtra3 = intent.getLongExtra("action_cr_max_file_size", 1048576L);
                                C16664a a5 = C16664a.m22009a().m21994b(booleanExtra3).m21996b(longExtra).m21991c(booleanExtra4).m21993c(longExtra2).m21998a(C16804aw.m21337a(getApplicationContext())).m21997a(booleanExtra5).m22001a(longExtra3).m22000a(getApplicationContext());
                                if (!"com.xiaomi.xmsf".equals(getPackageName()) && longExtra > 0 && longExtra2 > 0 && longExtra3 > 0) {
                                    C16903dq.m20811a(getApplicationContext(), a5);
                                    return;
                                }
                                return;
                            } else if ("action_help_ping".equals(intent.getAction())) {
                                boolean booleanExtra6 = intent.getBooleanExtra("extra_help_ping_switch", false);
                                int intExtra3 = intent.getIntExtra("extra_help_ping_frequency", 0);
                                if (intExtra3 >= 0 && intExtra3 < 30) {
                                    AbstractC16662c.m22015c("aw_ping: frquency need > 30s.");
                                    intExtra3 = 30;
                                }
                                if (intExtra3 < 0) {
                                    booleanExtra6 = false;
                                }
                                AbstractC16662c.m22023a("aw_ping: receive a aw_ping message. switch: " + booleanExtra6 + " frequency: " + intExtra3);
                                if (booleanExtra6 && intExtra3 > 0 && !"com.xiaomi.xmsf".equals(getPackageName())) {
                                    m19579a(intent, intExtra3);
                                    return;
                                }
                                return;
                            } else if ("action_aw_app_logic".equals(intent.getAction())) {
                                m19544d(intent);
                                return;
                            } else {
                                return;
                            }
                            m19551b(false);
                            return;
                        }
                        AbstractC16662c.m22023a(str3);
                        C16911dx.m20748a();
                        return;
                    }
                    AbstractC16662c.m22023a(str5);
                    return;
                }
                m19548c(nVar);
                return;
            }
            m19548c(aiVar);
        }
    }

    /* renamed from: c */
    private void m19548c(AbstractC17110i iVar) {
        this.f54482o.m19343a(iVar);
    }

    /* renamed from: c */
    private void m19546c(boolean z) {
        try {
            if (!C17076je.m19644c()) {
                return;
            }
            if (z) {
                sendBroadcast(new Intent("miui.intent.action.NETWORK_CONNECTED"));
                for (AbstractC17206k kVar : (AbstractC17206k[]) this.f54483p.toArray(new AbstractC17206k[0])) {
                    kVar.mo19179a();
                }
                return;
            }
            sendBroadcast(new Intent("miui.intent.action.NETWORK_BLOCKED"));
        } catch (Exception e) {
            AbstractC16662c.m22020a(e);
        }
    }

    /* renamed from: d */
    private void m19544d(Intent intent) {
        int i;
        try {
            C16894dh.m20838a(getApplicationContext()).m20835a(new C17125ad());
            String stringExtra = intent.getStringExtra("mipush_app_package");
            byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
            if (byteArrayExtra != null) {
                C17048ie ieVar = new C17048ie();
                C17001gp.m20340a(ieVar, byteArrayExtra);
                String b = ieVar.m19964b();
                Map<String, String> a = ieVar.m19977a();
                if (a != null) {
                    String str = a.get("extra_help_aw_info");
                    String str2 = a.get("extra_aw_app_online_cmd");
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            i = Integer.parseInt(str2);
                        } catch (NumberFormatException unused) {
                            i = 0;
                        }
                        if (!TextUtils.isEmpty(stringExtra) && !TextUtils.isEmpty(b) && !TextUtils.isEmpty(str)) {
                            C16894dh.m20838a(getApplicationContext()).m20837a(this, str, i, stringExtra, b);
                        }
                    }
                }
            }
        } catch (C17065iv e) {
            AbstractC16662c.m22013d("aw_logic: translate fail. " + e.getMessage());
        }
    }

    /* renamed from: j */
    private int[] m19532j() {
        String[] split;
        String a = C17219s.m19098a(getApplicationContext()).m19100a(EnumC17027hk.FallDownTimeRange.m20262a(), "");
        if (!TextUtils.isEmpty(a) && (split = a.split(C16737c.f52602r)) != null && split.length >= 2) {
            int[] iArr = new int[2];
            try {
                iArr[0] = Integer.valueOf(split[0]).intValue();
                iArr[1] = Integer.valueOf(split[1]).intValue();
                if (iArr[0] >= 0 && iArr[0] <= 23 && iArr[1] >= 0 && iArr[1] <= 23) {
                    if (iArr[0] != iArr[1]) {
                        return iArr;
                    }
                }
            } catch (NumberFormatException e) {
                AbstractC16662c.m22013d("parse falldown time range failure: " + e);
            }
        }
        return null;
    }

    /* renamed from: k */
    private String m19530k() {
        String str;
        C17228t.m19074a();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Object obj = new Object();
        String str2 = null;
        if ("com.xiaomi.xmsf".equals(getPackageName())) {
            C17126ae a = C17126ae.m19468a(this);
            str = null;
            while (true) {
                if (!TextUtils.isEmpty(str) && a.m19467b() != 0) {
                    break;
                }
                if (TextUtils.isEmpty(str)) {
                    str = C17063it.m19709a("ro.miui.region");
                    if (TextUtils.isEmpty(str)) {
                        str = C17063it.m19709a("ro.product.locale.region");
                    }
                }
                try {
                    synchronized (obj) {
                        obj.wait(100L);
                    }
                } catch (InterruptedException unused) {
                }
            }
        } else {
            str = C17063it.m19700f();
        }
        if (!TextUtils.isEmpty(str)) {
            C17156b.m19375a(getApplicationContext()).m19370b(str);
            str2 = C17063it.m19704c(str).name();
        }
        AbstractC16662c.m22023a("wait region :" + str2 + " cost = " + (SystemClock.elapsedRealtime() - elapsedRealtime));
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m19529l() {
        String str;
        C17156b a = C17156b.m19375a(getApplicationContext());
        String a2 = a.m19376a();
        AbstractC16662c.m22023a("region of cache is " + a2);
        if (TextUtils.isEmpty(a2)) {
            a2 = m19530k();
        }
        if (!TextUtils.isEmpty(a2)) {
            this.f54472e = a2;
            a.m19372a(a2);
            if (EnumC17092o.Global.name().equals(this.f54472e)) {
                str = "app.chat.global.xiaomi.net";
            } else if (EnumC17092o.Europe.name().equals(this.f54472e)) {
                str = "fr.app.chat.global.xiaomi.net";
            } else if (EnumC17092o.Russia.name().equals(this.f54472e)) {
                str = "ru.app.chat.global.xiaomi.net";
            } else if (EnumC17092o.India.name().equals(this.f54472e)) {
                str = "idmb.app.chat.global.xiaomi.net";
            }
            C16938eq.m20641a(str);
        } else {
            this.f54472e = EnumC17092o.China.name();
        }
        if (EnumC17092o.China.name().equals(this.f54472e)) {
            C16938eq.m20641a("cn.app.chat.xiaomi.net");
        }
        if (m19524q()) {
            C17161be beVar = new C17161be(this, 11);
            m19573a(beVar);
            C17180bq.m19300a(new C17162bf(this, beVar));
        }
        try {
            if (C17076je.m19644c()) {
                this.f54480m.m19365a(this);
            }
        } catch (Exception e) {
            AbstractC16662c.m22020a(e);
        }
    }

    /* renamed from: m */
    private void m19528m() {
        NetworkInfo networkInfo;
        try {
            networkInfo = ((ConnectivityManager) getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception e) {
            AbstractC16662c.m22020a(e);
            networkInfo = null;
        }
        if (networkInfo != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("network changed,");
            sb.append("[type: " + networkInfo.getTypeName() + "[" + networkInfo.getSubtypeName() + "], state: " + networkInfo.getState() + "/" + networkInfo.getDetailedState());
            AbstractC16662c.m22023a(sb.toString());
            NetworkInfo.State state = networkInfo.getState();
            if (state == NetworkInfo.State.SUSPENDED || state == NetworkInfo.State.UNKNOWN) {
                return;
            }
        } else {
            AbstractC16662c.m22023a("network changed, no active network");
        }
        if (C16988gf.m20423b() != null) {
            C16988gf.m20423b().m20437b();
        }
        C16974fx.m20477a(this);
        this.f54478k.m20645o();
        if (C16790am.m21398c(this)) {
            if (m19540f() && m19527n()) {
                m19551b(false);
            }
            if (!m19540f() && !m19538g()) {
                this.f54482o.m19340b(1);
                m19573a(new C17105d());
            }
            C16852ch.m21128a(this).m21130a();
        } else {
            m19573a(new C17107f(2, null));
        }
        m19523r();
    }

    /* renamed from: n */
    private boolean m19527n() {
        if (System.currentTimeMillis() - this.f54477j < 30000) {
            return false;
        }
        return C16790am.m21396e(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public boolean m19526o() {
        return "com.xiaomi.xmsf".equals(getPackageName()) && Settings.Secure.getInt(getContentResolver(), "EXTREME_POWER_MODE_ENABLE", 0) == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public boolean m19525p() {
        return "com.xiaomi.xmsf".equals(getPackageName()) && Settings.System.getInt(getContentResolver(), "power_supersave_mode_open", 0) == 1;
    }

    /* renamed from: q */
    private boolean m19524q() {
        return "com.xiaomi.xmsf".equals(getPackageName()) || !C17182br.m19295a(this).m19293b(getPackageName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m19523r() {
        if (!m19558b()) {
            C16911dx.m20748a();
        } else if (!C16911dx.m20744b()) {
            C16911dx.m20745a(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m19522s() {
        String str;
        AbstractC16936ep epVar = this.f54479l;
        if (epVar == null || !epVar.m20650j()) {
            AbstractC16936ep epVar2 = this.f54479l;
            if (epVar2 == null || !epVar2.m20649k()) {
                this.f54470c.m20637b(C16790am.m21389l(this));
                m19521t();
                if (this.f54479l == null) {
                    C17145av.m19409a().m19408a(this);
                    m19546c(false);
                    return;
                }
                return;
            }
            str = "try to connect while is connected.";
        } else {
            str = "try to connect while connecting.";
        }
        AbstractC16662c.m22013d(str);
    }

    /* renamed from: t */
    private void m19521t() {
        try {
            this.f54478k.m20665a(this.f54485r, new C17153ax(this));
            this.f54478k.m20571q();
            this.f54479l = this.f54478k;
        } catch (C16973fw e) {
            AbstractC16662c.m22021a("fail to create Slim connection", e);
            this.f54478k.mo20578b(3, e);
        }
    }

    /* renamed from: u */
    private boolean m19520u() {
        return getApplicationContext().getPackageName().equals("com.xiaomi.xmsf") && m19519v() && !C17000go.m20347o(this) && !C17000go.m20348n(getApplicationContext());
    }

    /* renamed from: v */
    private boolean m19519v() {
        int intValue = Integer.valueOf(String.format("%tH", new Date())).intValue();
        int i = this.f54475h;
        int i2 = this.f54476i;
        if (i > i2) {
            if (intValue >= i || intValue < i2) {
                return true;
            }
        } else if (i < i2 && intValue >= i && intValue < i2) {
            return true;
        }
        return false;
    }

    /* renamed from: w */
    private boolean m19518w() {
        if (TextUtils.equals(getPackageName(), "com.xiaomi.xmsf")) {
            return false;
        }
        return C17219s.m19098a(this).m19099a(EnumC17027hk.ForegroundServiceSwitch.m20262a(), false);
    }

    /* renamed from: x */
    private void m19517x() {
    }

    /* renamed from: y */
    private void m19516y() {
        synchronized (this.f54484q) {
            this.f54484q.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m19585a() {
        if (System.currentTimeMillis() - this.f54477j >= C16947ez.m20590b() && C16790am.m21396e(this)) {
            m19551b(true);
        }
    }

    /* renamed from: a */
    public void m19584a(int i) {
        this.f54482o.m19340b(i);
    }

    /* renamed from: a */
    public void m19583a(int i, Exception exc) {
        StringBuilder sb = new StringBuilder();
        sb.append("disconnect ");
        sb.append(hashCode());
        sb.append(", ");
        AbstractC16936ep epVar = this.f54479l;
        sb.append(epVar == null ? null : Integer.valueOf(epVar.hashCode()));
        AbstractC16662c.m22023a(sb.toString());
        AbstractC16936ep epVar2 = this.f54479l;
        if (epVar2 != null) {
            epVar2.mo20578b(i, exc);
            this.f54479l = null;
        }
        m19584a(7);
        m19584a(4);
        C17145av.m19409a().m19407a(this, i);
    }

    /* renamed from: a */
    public void m19578a(C16920ee eeVar) {
        AbstractC16936ep epVar = this.f54479l;
        if (epVar != null) {
            epVar.mo20658b(eeVar);
            return;
        }
        throw new C16973fw("try send msg while connection is null.");
    }

    @Override // com.xiaomi.push.AbstractC16940es
    /* renamed from: a */
    public void mo19577a(AbstractC16936ep epVar) {
        C16988gf.m20423b().mo19577a(epVar);
        m19546c(true);
        this.f54471d.m19455a();
        if (!C16911dx.m20744b() && !m19520u()) {
            AbstractC16662c.m22023a("reconnection successful, reactivate alarm.");
            C16911dx.m20745a(true);
        }
        Iterator<C17145av.C17147b> it2 = C17145av.m19409a().m19402b().iterator();
        while (it2.hasNext()) {
            m19573a(new C17102a(it2.next()));
        }
    }

    @Override // com.xiaomi.push.AbstractC16940es
    /* renamed from: a */
    public void mo19576a(AbstractC16936ep epVar, int i, Exception exc) {
        C16988gf.m20423b().mo19576a(epVar, i, exc);
        if (!m19520u()) {
            m19561a(false);
        }
    }

    @Override // com.xiaomi.push.AbstractC16940es
    /* renamed from: a */
    public void mo19575a(AbstractC16936ep epVar, Exception exc) {
        C16988gf.m20423b().mo19575a(epVar, exc);
        m19546c(false);
        if (!m19520u()) {
            m19561a(false);
        }
    }

    /* renamed from: a */
    public void m19573a(AbstractC17110i iVar) {
        m19572a(iVar, 0L);
    }

    /* renamed from: a */
    public void m19572a(AbstractC17110i iVar, long j) {
        try {
            this.f54482o.m19342a(iVar, j);
        } catch (IllegalStateException e) {
            AbstractC16662c.m22023a("can't execute job err = " + e.getMessage());
        }
    }

    /* renamed from: a */
    public void m19571a(AbstractC17113l lVar) {
        synchronized (this.f54484q) {
            this.f54484q.add(lVar);
        }
    }

    /* renamed from: a */
    public void m19566a(C17145av.C17147b bVar) {
        if (bVar != null) {
            long b = bVar.m19383b();
            AbstractC16662c.m22023a("schedule rebind job in " + (b / 1000));
            m19572a(new C17102a(bVar), b);
        }
    }

    /* renamed from: a */
    public void m19563a(String str, String str2, int i, String str3, String str4) {
        C17145av.C17147b b = C17145av.m19409a().m19400b(str, str2);
        if (b != null) {
            m19573a(new C17118q(b, i, str4, str3));
        }
        C17145av.m19409a().m19403a(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m19562a(String str, byte[] bArr, boolean z) {
        Collection<C17145av.C17147b> c = C17145av.m19409a().m19398c("5");
        if (c.isEmpty()) {
            if (!z) {
                return;
            }
        } else if (c.iterator().next().f54628m == C17145av.EnumC17151c.binded) {
            m19573a(new C17144au(this, 4, str, bArr));
            return;
        } else if (!z) {
            return;
        }
        C17184bt.m19280b(str, bArr);
    }

    /* renamed from: a */
    public void m19561a(boolean z) {
        this.f54471d.m19454a(z);
    }

    /* renamed from: a */
    public void m19560a(byte[] bArr, String str) {
        if (bArr == null) {
            C17184bt.m19284a(this, str, bArr, C16738d.f52615e, "null payload");
            AbstractC16662c.m22023a("register request without payload");
            return;
        }
        C17045ib ibVar = new C17045ib();
        try {
            C17001gp.m20340a(ibVar, bArr);
            if (ibVar.f54072a == EnumC17022hf.Registration) {
                C17049if ifVar = new C17049if();
                try {
                    C17001gp.m20340a(ifVar, ibVar.m20011a());
                    C17184bt.m19282a(ibVar.m20001b(), bArr);
                    m19573a(new C17183bs(this, ibVar.m20001b(), ifVar.m19931b(), ifVar.m19926c(), bArr));
                    C16905dr.m20798a(getApplicationContext()).m20792a(ibVar.m20001b(), "E100003", ifVar.m19940a(), 6002, null);
                } catch (C17065iv e) {
                    AbstractC16662c.m22013d("app register error. " + e);
                    C17184bt.m19284a(this, str, bArr, C16738d.f52615e, " data action error.");
                }
            } else {
                C17184bt.m19284a(this, str, bArr, C16738d.f52615e, " registration action required.");
                AbstractC16662c.m22023a("register request with invalid payload");
            }
        } catch (C17065iv e2) {
            AbstractC16662c.m22013d("app register fail. " + e2);
            C17184bt.m19284a(this, str, bArr, C16738d.f52615e, " data container error.");
        }
    }

    /* renamed from: a */
    public void m19559a(C16920ee[] eeVarArr) {
        AbstractC16936ep epVar = this.f54479l;
        if (epVar != null) {
            epVar.mo20579a(eeVarArr);
            return;
        }
        throw new C16973fw("try send msg while connection is null.");
    }

    @Override // com.xiaomi.push.AbstractC16940es
    /* renamed from: b */
    public void mo19555b(AbstractC16936ep epVar) {
        AbstractC16662c.m22015c("begin to connect...");
        C16988gf.m20423b().mo19555b(epVar);
    }

    /* renamed from: b */
    public void m19554b(AbstractC17110i iVar) {
        this.f54482o.m19344a(iVar.f54685f, iVar);
    }

    /* renamed from: b */
    public boolean m19558b() {
        boolean c = C16790am.m21398c(this);
        boolean z = C17145av.m19409a().m19399c() > 0;
        boolean z2 = !m19550c();
        boolean q = m19524q();
        boolean z3 = !m19525p();
        boolean z4 = !m19526o();
        boolean z5 = c && z && z2 && q && z3 && z4;
        if (!z5) {
            AbstractC16662c.m22011f(String.format("not conn, net=%s;cnt=%s;!dis=%s;enb=%s;!spm=%s;!eps=%s", Boolean.valueOf(c), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(q), Boolean.valueOf(z3), Boolean.valueOf(z4)));
        }
        return z5;
    }

    /* renamed from: b */
    public boolean m19557b(int i) {
        return this.f54482o.m19345a(i);
    }

    /* renamed from: c */
    public boolean m19550c() {
        try {
            Class<?> a = C17076je.m19647a(this, "miui.os.Build");
            Field field = a.getField("IS_CM_CUSTOMIZATION_TEST");
            Field field2 = a.getField("IS_CU_CUSTOMIZATION_TEST");
            Field field3 = a.getField("IS_CT_CUSTOMIZATION_TEST");
            if (!field.getBoolean(null) && !field2.getBoolean(null)) {
                if (!field3.getBoolean(null)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: d */
    public C17167bi m19545d() {
        return new C17167bi();
    }

    /* renamed from: e */
    public C17167bi m19542e() {
        return this.f54480m;
    }

    /* renamed from: f */
    public boolean m19540f() {
        AbstractC16936ep epVar = this.f54479l;
        return epVar != null && epVar.m20649k();
    }

    /* renamed from: g */
    public boolean m19538g() {
        AbstractC16936ep epVar = this.f54479l;
        return epVar != null && epVar.m20650j();
    }

    /* renamed from: h */
    public AbstractC16936ep m19536h() {
        return this.f54479l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void m19534i() {
        Iterator it2 = new ArrayList(this.f54484q).iterator();
        while (it2.hasNext()) {
            ((AbstractC17113l) it2.next()).mo19515a();
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f54469b.getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        String[] split;
        super.onCreate();
        AbstractC16662c.m22026a(getApplicationContext());
        C17076je.m19648a(this);
        C17179bp a = C17180bq.m19303a(this);
        if (a != null) {
            C16915e.m20736a(a.f54713g);
        }
        this.f54469b = new Messenger(new HandlerC17154ay(this));
        C17122ac.m19475a(this);
        this.f54470c = new C17155az(this, null, 5222, "xiaomi.com", null);
        this.f54470c.m20639a(true);
        this.f54478k = new C16931el(this, this.f54470c);
        this.f54480m = m19545d();
        C16911dx.m20747a(this);
        this.f54478k.m20666a(this);
        this.f54481n = new C17224w(this);
        this.f54471d = new C17129ah(this);
        new C17168bj().m19355a();
        C16988gf.m20428a().m20424a(this);
        this.f54482o = new C17170bl("Connection Controller Thread");
        C17145av a2 = C17145av.m19409a();
        a2.m19395e();
        a2.m19406a(new C17157ba(this));
        if (m19518w()) {
            m19517x();
        }
        C16998gm.m20386a(this).m20385a(new C17177bn(this), "UPLOADER_PUSH_CHANNEL");
        m19571a(new C16994gj(this));
        m19573a(new C17108g());
        this.f54483p.add(C17135am.m19432a(this));
        if (m19524q()) {
            this.f54473f = new C17106e();
            registerReceiver(this.f54473f, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
        if ("com.xiaomi.xmsf".equals(getPackageName())) {
            Uri uriFor = Settings.Secure.getUriFor("EXTREME_POWER_MODE_ENABLE");
            if (uriFor != null) {
                this.f54486s = new C17158bb(this, new Handler(Looper.getMainLooper()));
                try {
                    getContentResolver().registerContentObserver(uriFor, false, this.f54486s);
                } catch (Throwable th) {
                    AbstractC16662c.m22023a("register observer err:" + th.getMessage());
                }
            }
            Uri uriFor2 = Settings.System.getUriFor("power_supersave_mode_open");
            if (uriFor2 != null) {
                this.f54487t = new C17159bc(this, new Handler(Looper.getMainLooper()));
                try {
                    getContentResolver().registerContentObserver(uriFor2, false, this.f54487t);
                } catch (Throwable th2) {
                    AbstractC16662c.m22013d("register super-power-mode observer err:" + th2.getMessage());
                }
            }
            int[] j = m19532j();
            if (j != null) {
                this.f54474g = new C17117p();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                registerReceiver(this.f54474g, intentFilter);
                this.f54475h = j[0];
                this.f54476i = j[1];
                AbstractC16662c.m22023a("falldown initialized: " + this.f54475h + C16737c.f52602r + this.f54476i);
            }
        }
        String str = "";
        if (a != null) {
            try {
                if (!TextUtils.isEmpty(a.f54707a) && (split = a.f54707a.split("@")) != null && split.length > 0) {
                    str = split[0];
                }
            } catch (Exception unused) {
            }
        }
        AbstractC16662c.m22011f("XMPushService created. pid=" + Process.myPid() + ", uid=" + Process.myUid() + ", uuid=" + str);
    }

    @Override // android.app.Service
    public void onDestroy() {
        C17106e eVar = this.f54473f;
        if (eVar != null) {
            m19582a(eVar);
            this.f54473f = null;
        }
        C17117p pVar = this.f54474g;
        if (pVar != null) {
            m19582a(pVar);
            this.f54474g = null;
        }
        if ("com.xiaomi.xmsf".equals(getPackageName()) && this.f54486s != null) {
            try {
                getContentResolver().unregisterContentObserver(this.f54486s);
            } catch (Throwable th) {
                AbstractC16662c.m22023a("unregister observer err:" + th.getMessage());
            }
        }
        if ("com.xiaomi.xmsf".equals(getPackageName()) && this.f54487t != null) {
            try {
                getContentResolver().unregisterContentObserver(this.f54487t);
            } catch (Throwable th2) {
                AbstractC16662c.m22013d("unregister super-power-mode err:" + th2.getMessage());
            }
        }
        this.f54483p.clear();
        this.f54482o.m19338c();
        m19573a(new C17152aw(this, 2));
        m19573a(new C17111j());
        C17145av.m19409a().m19395e();
        C17145av.m19409a().m19407a(this, 15);
        C17145av.m19409a().m19397d();
        this.f54478k.m20657b(this);
        C17132ak.m19452a().m19446b();
        C16911dx.m20748a();
        m19516y();
        super.onDestroy();
        AbstractC16662c.m22023a("Service destroyed");
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i) {
        C17109h hVar;
        long currentTimeMillis = System.currentTimeMillis();
        if (intent == null) {
            AbstractC16662c.m22013d("onStart() with intent NULL");
        } else {
            AbstractC16662c.m22023a(String.format("onStart() with intent.Action = %s, chid = %s, pkg = %s|%s", intent.getAction(), intent.getStringExtra(AbstractC17120aa.f54554s), intent.getStringExtra(AbstractC17120aa.f54525A), intent.getStringExtra("mipush_app_package")));
        }
        if (!(intent == null || intent.getAction() == null)) {
            if ("com.xiaomi.push.timer".equalsIgnoreCase(intent.getAction()) || "com.xiaomi.push.check_alive".equalsIgnoreCase(intent.getAction())) {
                if (this.f54482o.m19337d()) {
                    AbstractC16662c.m22013d("ERROR, the job controller is blocked.");
                    C17145av.m19409a().m19407a(this, 14);
                    stopSelf();
                } else {
                    hVar = new C17109h(intent);
                    m19573a(hVar);
                }
            } else if (!"com.xiaomi.push.network_status_changed".equalsIgnoreCase(intent.getAction())) {
                hVar = new C17109h(intent);
                m19573a(hVar);
            }
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 50) {
            AbstractC16662c.m22015c("[Prefs] spend " + currentTimeMillis2 + " ms, too more times.");
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        onStart(intent, i2);
        return 1;
    }
}

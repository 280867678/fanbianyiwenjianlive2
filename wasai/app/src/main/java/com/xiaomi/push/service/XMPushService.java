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
import com.tencent.imsdk.BaseConstants;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.p446a.p447a.p448a.C6187b;
import com.xiaomi.p449b.p450a.C6190a;
import com.xiaomi.push.AbstractC6485fl;
import com.xiaomi.push.AbstractC6489fo;
import com.xiaomi.push.AbstractC6491fq;
import com.xiaomi.push.AbstractC6506gc;
import com.xiaomi.push.C6295ab;
import com.xiaomi.push.C6302ai;
import com.xiaomi.push.C6312ao;
import com.xiaomi.push.C6337bg;
import com.xiaomi.push.C6346bl;
import com.xiaomi.push.C6351bq;
import com.xiaomi.push.C6386cs;
import com.xiaomi.push.C6399db;
import com.xiaomi.push.C6440ea;
import com.xiaomi.push.C6450ek;
import com.xiaomi.push.C6452el;
import com.xiaomi.push.C6458er;
import com.xiaomi.push.C6469fa;
import com.xiaomi.push.C6480fh;
import com.xiaomi.push.C6487fm;
import com.xiaomi.push.C6492fr;
import com.xiaomi.push.C6497fw;
import com.xiaomi.push.C6503ga;
import com.xiaomi.push.C6505gb;
import com.xiaomi.push.C6508ge;
import com.xiaomi.push.C6523gq;
import com.xiaomi.push.C6532gx;
import com.xiaomi.push.C6535gz;
import com.xiaomi.push.C6538ha;
import com.xiaomi.push.C6542hd;
import com.xiaomi.push.C6548hj;
import com.xiaomi.push.C6565i;
import com.xiaomi.push.C6567ib;
import com.xiaomi.push.C6570ie;
import com.xiaomi.push.C6571if;
import com.xiaomi.push.C6581ip;
import com.xiaomi.push.C6588iv;
import com.xiaomi.push.C6613l;
import com.xiaomi.push.C6749t;
import com.xiaomi.push.EnumC6544hf;
import com.xiaomi.push.EnumC6549hk;
import com.xiaomi.push.EnumC6616o;
import com.xiaomi.push.service.C6671av;
import com.xiaomi.push.service.C6723h;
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
public class XMPushService extends Service implements AbstractC6489fo {

    /* renamed from: a */
    private ContentObserver f25773a;

    /* renamed from: a */
    private C6480fh f25775a;

    /* renamed from: a */
    private AbstractC6485fl f25776a;

    /* renamed from: a */
    private C6487fm f25777a;

    /* renamed from: a */
    private C6628e f25779a;

    /* renamed from: a */
    private C6639p f25780a;

    /* renamed from: a */
    private C6690bf f25782a;

    /* renamed from: a */
    private C6720e f25783a;

    /* renamed from: a */
    private String f25786a;

    /* renamed from: b */
    private ContentObserver f25790b;

    /* renamed from: a */
    private int f25771a = 0;

    /* renamed from: b */
    private int f25789b = 0;

    /* renamed from: a */
    private long f25772a = 0;

    /* renamed from: a */
    protected Class f25785a = XMJobService.class;

    /* renamed from: a */
    private C6670au f25781a = null;

    /* renamed from: a */
    private C6723h f25784a = null;

    /* renamed from: a */
    Messenger f25774a = null;

    /* renamed from: a */
    private Collection<AbstractC6653ai> f25788a = Collections.synchronizedCollection(new ArrayList());

    /* renamed from: a */
    private ArrayList<AbstractC6635l> f25787a = new ArrayList<>();

    /* renamed from: a */
    private AbstractC6491fq f25778a = new C6704br(this);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.service.XMPushService$a */
    /* loaded from: classes2.dex */
    public class C6624a extends AbstractC6632i {

        /* renamed from: a */
        C6671av.C6673b f25792a;

        public C6624a(C6671av.C6673b bVar) {
            super(9);
            this.f25792a = null;
            this.f25792a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
        /* renamed from: a */
        public String mo26389a() {
            return "bind the client. " + this.f25792a.f25908g;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
        /* renamed from: a  reason: collision with other method in class */
        public void mo26389a() {
            String str;
            try {
                if (!XMPushService.this.m846c()) {
                    AbstractC6188c.m3163d("trying bind while the connection is not created, quit!");
                    return;
                }
                C6671av.C6673b a = C6671av.m655a().m644a(this.f25792a.f25908g, this.f25792a.f25902b);
                if (a == null) {
                    str = "ignore bind because the channel " + this.f25792a.f25908g + " is removed ";
                } else if (a.f25896a == C6671av.EnumC6677c.unbind) {
                    a.m630a(C6671av.EnumC6677c.binding, 0, 0, (String) null, (String) null);
                    XMPushService.this.f25776a.mo1870a(a);
                    C6535gz.m1673a(XMPushService.this, a);
                    return;
                } else {
                    str = "trying duplicate bind, ingore! " + a.f25896a;
                }
                AbstractC6188c.m3173a(str);
            } catch (Exception e) {
                AbstractC6188c.m3170a(e);
                XMPushService.this.m888a(10, e);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.service.XMPushService$b */
    /* loaded from: classes2.dex */
    public static class C6625b extends AbstractC6632i {

        /* renamed from: a */
        private final C6671av.C6673b f25793a;

        public C6625b(C6671av.C6673b bVar) {
            super(12);
            this.f25793a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
        /* renamed from: a */
        public String mo26389a() {
            return "bind time out. chid=" + this.f25793a.f25908g;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
        /* renamed from: a  reason: collision with other method in class */
        public void mo26389a() {
            this.f25793a.m630a(C6671av.EnumC6677c.unbind, 1, 21, (String) null, (String) null);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C6625b)) {
                return false;
            }
            return TextUtils.equals(((C6625b) obj).f25793a.f25908g, this.f25793a.f25908g);
        }

        public int hashCode() {
            return this.f25793a.f25908g.hashCode();
        }
    }

    /* renamed from: com.xiaomi.push.service.XMPushService$c */
    /* loaded from: classes2.dex */
    class C6626c extends AbstractC6632i {

        /* renamed from: a */
        private C6469fa f25794a;

        public C6626c(C6469fa faVar) {
            super(8);
            this.f25794a = null;
            this.f25794a = faVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
        /* renamed from: a */
        public String mo26389a() {
            return "receive a message.";
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
        /* renamed from: a  reason: collision with other method in class */
        public void mo26389a() {
            XMPushService.this.f25781a.m662a(this.f25794a);
        }
    }

    /* renamed from: com.xiaomi.push.service.XMPushService$d */
    /* loaded from: classes2.dex */
    public class C6627d extends AbstractC6632i {
        /* JADX INFO: Access modifiers changed from: package-private */
        public C6627d() {
            super(1);
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
        /* renamed from: a */
        public String mo26389a() {
            return "do reconnect..";
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
        /* renamed from: a  reason: collision with other method in class */
        public void mo26389a() {
            if (XMPushService.this.m892a()) {
                XMPushService xMPushService = XMPushService.this;
                if (xMPushService.m886a(xMPushService.getApplicationContext())) {
                    XMPushService.this.m836f();
                    return;
                }
            }
            AbstractC6188c.m3173a("should not connect. quit the job.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.service.XMPushService$e */
    /* loaded from: classes2.dex */
    public class C6628e extends BroadcastReceiver {
        C6628e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            XMPushService.this.onStart(intent, 1);
        }
    }

    /* renamed from: com.xiaomi.push.service.XMPushService$f */
    /* loaded from: classes2.dex */
    public class C6629f extends AbstractC6632i {

        /* renamed from: a */
        public Exception f25799a;

        /* renamed from: b */
        public int f25800b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C6629f(int i, Exception exc) {
            super(2);
            this.f25800b = i;
            this.f25799a = exc;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
        /* renamed from: a */
        public String mo26389a() {
            return "disconnect the connection.";
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
        /* renamed from: a  reason: collision with other method in class */
        public void mo26389a() {
            XMPushService.this.m888a(this.f25800b, this.f25799a);
        }
    }

    /* renamed from: com.xiaomi.push.service.XMPushService$g */
    /* loaded from: classes2.dex */
    class C6630g extends AbstractC6632i {
        C6630g() {
            super(65535);
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
        /* renamed from: a */
        public String mo26389a() {
            return "Init Job";
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
        /* renamed from: a  reason: collision with other method in class */
        public void mo26389a() {
            XMPushService.this.m847c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.service.XMPushService$h */
    /* loaded from: classes2.dex */
    public class C6631h extends AbstractC6632i {

        /* renamed from: a */
        private Intent f25802a;

        public C6631h(Intent intent) {
            super(15);
            this.f25802a = null;
            this.f25802a = intent;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
        /* renamed from: a */
        public String mo26389a() {
            return "Handle intent action = " + this.f25802a.getAction();
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
        /* renamed from: a  reason: collision with other method in class */
        public void mo26389a() {
            XMPushService.this.m845c(this.f25802a);
        }
    }

    /* renamed from: com.xiaomi.push.service.XMPushService$i */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC6632i extends C6723h.AbstractRunnableC6725b {
        public AbstractC6632i(int i) {
            super(i);
        }

        /* renamed from: a */
        public abstract String mo26389a();

        /* renamed from: a */
        public abstract void m826a();

        @Override // java.lang.Runnable
        public void run() {
            if (!(this.f26039a == 4 || this.f26039a == 8)) {
                AbstractC6188c.m3172a(C6187b.f23732a, mo26389a());
            }
            m826a();
        }
    }

    /* renamed from: com.xiaomi.push.service.XMPushService$j */
    /* loaded from: classes2.dex */
    class C6633j extends AbstractC6632i {
        public C6633j() {
            super(5);
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
        /* renamed from: a */
        public String mo26389a() {
            return "ask the job queue to quit";
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
        /* renamed from: a  reason: collision with other method in class */
        public void mo26389a() {
            XMPushService.this.f25784a.m529a();
        }
    }

    /* renamed from: com.xiaomi.push.service.XMPushService$k */
    /* loaded from: classes2.dex */
    class C6634k extends AbstractC6632i {

        /* renamed from: a */
        private AbstractC6506gc f25805a;

        public C6634k(AbstractC6506gc gcVar) {
            super(8);
            this.f25805a = null;
            this.f25805a = gcVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
        /* renamed from: a */
        public String mo26389a() {
            return "receive a message.";
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
        /* renamed from: a  reason: collision with other method in class */
        public void mo26389a() {
            XMPushService.this.f25781a.m660a(this.f25805a);
        }
    }

    /* renamed from: com.xiaomi.push.service.XMPushService$l */
    /* loaded from: classes2.dex */
    public interface AbstractC6635l {
        /* renamed from: a */
        void mo825a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.service.XMPushService$m */
    /* loaded from: classes2.dex */
    public class C6636m extends AbstractC6632i {

        /* renamed from: a */
        boolean f25808a;

        public C6636m(boolean z) {
            super(4);
            this.f25808a = z;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
        /* renamed from: a */
        public String mo26389a() {
            return "send ping..";
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
        /* renamed from: a  reason: collision with other method in class */
        public void mo26389a() {
            if (XMPushService.this.m846c()) {
                try {
                    if (!this.f25808a) {
                        C6535gz.m1679a();
                    }
                    XMPushService.this.f25776a.mo1830b(this.f25808a);
                } catch (C6497fw e) {
                    AbstractC6188c.m3170a(e);
                    XMPushService.this.m888a(10, e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.service.XMPushService$n */
    /* loaded from: classes2.dex */
    public class C6637n extends AbstractC6632i {

        /* renamed from: a */
        C6671av.C6673b f25810a;

        public C6637n(C6671av.C6673b bVar) {
            super(4);
            this.f25810a = null;
            this.f25810a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
        /* renamed from: a */
        public String mo26389a() {
            return "rebind the client. " + this.f25810a.f25908g;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
        /* renamed from: a  reason: collision with other method in class */
        public void mo26389a() {
            try {
                this.f25810a.m630a(C6671av.EnumC6677c.unbind, 1, 16, (String) null, (String) null);
                XMPushService.this.f25776a.mo1869a(this.f25810a.f25908g, this.f25810a.f25902b);
                this.f25810a.m630a(C6671av.EnumC6677c.binding, 1, 16, (String) null, (String) null);
                XMPushService.this.f25776a.mo1870a(this.f25810a);
            } catch (C6497fw e) {
                AbstractC6188c.m3170a(e);
                XMPushService.this.m888a(10, e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.service.XMPushService$o */
    /* loaded from: classes2.dex */
    public class C6638o extends AbstractC6632i {
        C6638o() {
            super(3);
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
        /* renamed from: a */
        public String mo26389a() {
            return "reset the connection.";
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
        /* renamed from: a  reason: collision with other method in class */
        public void mo26389a() {
            XMPushService.this.m888a(11, (Exception) null);
            if (XMPushService.this.m892a()) {
                XMPushService xMPushService = XMPushService.this;
                if (xMPushService.m886a(xMPushService.getApplicationContext())) {
                    XMPushService.this.m836f();
                }
            }
        }
    }

    /* renamed from: com.xiaomi.push.service.XMPushService$p */
    /* loaded from: classes2.dex */
    class C6639p extends BroadcastReceiver {
        C6639p() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            XMPushService.this.onStart(intent, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.service.XMPushService$q */
    /* loaded from: classes2.dex */
    public class C6640q extends AbstractC6632i {

        /* renamed from: a */
        C6671av.C6673b f25814a;

        /* renamed from: a */
        String f25815a;

        /* renamed from: b */
        int f25816b;

        /* renamed from: b */
        String f25817b;

        public C6640q(C6671av.C6673b bVar, int i, String str, String str2) {
            super(9);
            this.f25814a = null;
            this.f25814a = bVar;
            this.f25816b = i;
            this.f25815a = str;
            this.f25817b = str2;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
        /* renamed from: a */
        public String mo26389a() {
            return "unbind the channel. " + this.f25814a.f25908g;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
        /* renamed from: a  reason: collision with other method in class */
        public void mo26389a() {
            if (!(this.f25814a.f25896a == C6671av.EnumC6677c.unbind || XMPushService.this.f25776a == null)) {
                try {
                    XMPushService.this.f25776a.mo1869a(this.f25814a.f25908g, this.f25814a.f25902b);
                } catch (C6497fw e) {
                    AbstractC6188c.m3170a(e);
                    XMPushService.this.m888a(10, e);
                }
            }
            this.f25814a.m630a(C6671av.EnumC6677c.unbind, this.f25816b, 0, this.f25817b, this.f25815a);
        }
    }

    static {
        C6386cs.m2349a("cn.app.chat.xiaomi.net", "cn.app.chat.xiaomi.net");
    }

    /* renamed from: a */
    private AbstractC6506gc m879a(AbstractC6506gc gcVar, String str, String str2) {
        StringBuilder sb;
        String str3;
        C6671av a = C6671av.m655a();
        List<String> a2 = a.m646a(str);
        if (a2.isEmpty()) {
            sb = new StringBuilder();
            str3 = "open channel should be called first before sending a packet, pkg=";
        } else {
            gcVar.m1758o(str);
            str = gcVar.m1767k();
            if (TextUtils.isEmpty(str)) {
                str = a2.get(0);
                gcVar.m1764l(str);
            }
            C6671av.C6673b a3 = a.m644a(str, gcVar.m1763m());
            if (!m846c()) {
                sb = new StringBuilder();
                str3 = "drop a packet as the channel is not connected, chid=";
            } else if (a3 == null || a3.f25896a != C6671av.EnumC6677c.binded) {
                sb = new StringBuilder();
                str3 = "drop a packet as the channel is not opened, chid=";
            } else if (TextUtils.equals(str2, a3.f25910i)) {
                return gcVar;
            } else {
                sb = new StringBuilder();
                sb.append("invalid session. ");
                sb.append(str2);
                AbstractC6188c.m3173a(sb.toString());
                return null;
            }
        }
        sb.append(str3);
        sb.append(str);
        AbstractC6188c.m3173a(sb.toString());
        return null;
    }

    /* renamed from: a */
    private C6671av.C6673b m863a(String str, Intent intent) {
        C6671av.C6673b a = C6671av.m655a().m644a(str, intent.getStringExtra(AbstractC6681az.f25952p));
        if (a == null) {
            a = new C6671av.C6673b(this);
        }
        a.f25908g = intent.getStringExtra(AbstractC6681az.f25955s);
        a.f25902b = intent.getStringExtra(AbstractC6681az.f25952p);
        a.f25904c = intent.getStringExtra(AbstractC6681az.f25957u);
        a.f25898a = intent.getStringExtra(AbstractC6681az.f25926A);
        a.f25906e = intent.getStringExtra(AbstractC6681az.f25961y);
        a.f25907f = intent.getStringExtra(AbstractC6681az.f25962z);
        a.f25900a = intent.getBooleanExtra(AbstractC6681az.f25960x, false);
        a.f25909h = intent.getStringExtra(AbstractC6681az.f25959w);
        a.f25910i = intent.getStringExtra(AbstractC6681az.f25929D);
        a.f25905d = intent.getStringExtra(AbstractC6681az.f25958v);
        a.f25897a = this.f25783a;
        a.m636a((Messenger) intent.getParcelableExtra(AbstractC6681az.f25933H));
        a.f25890a = getApplicationContext();
        C6671av.m655a().m649a(a);
        return a;
    }

    /* renamed from: a */
    private String m894a() {
        String str;
        C6312ao.m2661a();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Object obj = new Object();
        String str2 = null;
        if ("com.xiaomi.xmsf".equals(getPackageName())) {
            C6687bc a = C6687bc.m612a(this);
            str = null;
            while (true) {
                if (!TextUtils.isEmpty(str) && a.m615a() != 0) {
                    break;
                }
                if (TextUtils.isEmpty(str)) {
                    str = C6613l.m931a("ro.miui.region");
                    if (TextUtils.isEmpty(str)) {
                        str = C6613l.m931a("ro.product.locale.region");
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
            str = C6613l.m929b();
        }
        if (!TextUtils.isEmpty(str)) {
            C6641a.m823a(getApplicationContext()).m818b(str);
            str2 = C6613l.m932a(str).name();
        }
        AbstractC6188c.m3173a("wait region :" + str2 + " cost = " + (SystemClock.elapsedRealtime() - elapsedRealtime));
        return str2;
    }

    /* renamed from: a */
    private void m887a(BroadcastReceiver broadcastReceiver) {
        if (broadcastReceiver != null) {
            try {
                unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException e) {
                AbstractC6188c.m3170a(e);
            }
        }
    }

    /* renamed from: a */
    private void m885a(Intent intent) {
        long j;
        String stringExtra = intent.getStringExtra(AbstractC6681az.f25926A);
        String stringExtra2 = intent.getStringExtra(AbstractC6681az.f25929D);
        Bundle bundleExtra = intent.getBundleExtra("ext_packet");
        C6671av a = C6671av.m655a();
        C6469fa faVar = null;
        if (bundleExtra != null) {
            C6505gb gbVar = (C6505gb) m879a(new C6505gb(bundleExtra), stringExtra, stringExtra2);
            if (gbVar != null) {
                faVar = C6469fa.m1932a(gbVar, a.m644a(gbVar.m1767k(), gbVar.m1763m()).f25909h);
            } else {
                return;
            }
        } else {
            byte[] byteArrayExtra = intent.getByteArrayExtra("ext_raw_packet");
            if (byteArrayExtra != null) {
                try {
                    j = Long.parseLong(intent.getStringExtra(AbstractC6681az.f25952p));
                } catch (NumberFormatException unused) {
                    j = 0;
                }
                String stringExtra3 = intent.getStringExtra(AbstractC6681az.f25953q);
                String stringExtra4 = intent.getStringExtra(AbstractC6681az.f25954r);
                String stringExtra5 = intent.getStringExtra("ext_chid");
                C6671av.C6673b a2 = a.m644a(stringExtra5, String.valueOf(j));
                if (a2 != null) {
                    C6469fa faVar2 = new C6469fa();
                    try {
                        faVar2.m1934a(Integer.parseInt(stringExtra5));
                    } catch (NumberFormatException unused2) {
                    }
                    faVar2.m1929a("SECMSG", (String) null);
                    if (TextUtils.isEmpty(stringExtra3)) {
                        stringExtra3 = "xiaomi.com";
                    }
                    faVar2.m1933a(j, stringExtra3, stringExtra4);
                    faVar2.m1931a(intent.getStringExtra("ext_pkt_id"));
                    faVar2.m1926a(byteArrayExtra, a2.f25909h);
                    AbstractC6188c.m3173a("send a message: chid=" + stringExtra5 + ", packetId=" + intent.getStringExtra("ext_pkt_id"));
                    faVar = faVar2;
                }
            }
        }
        if (faVar != null) {
            m844c(new C6691bg(this, faVar));
        }
    }

    /* renamed from: a */
    private void m884a(Intent intent, int i) {
        byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
        boolean booleanExtra = intent.getBooleanExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
        C6570ie ieVar = new C6570ie();
        try {
            C6581ip.m1016a(ieVar, byteArrayExtra);
            C6302ai.m2687a(getApplicationContext()).m2684a((C6302ai.AbstractRunnableC6303a) new C6682b(ieVar, new WeakReference(this), booleanExtra), i);
        } catch (C6588iv unused) {
            AbstractC6188c.m3163d("aw_ping : send help app ping  error");
        }
    }

    /* renamed from: a */
    private void m864a(String str, int i) {
        Collection<C6671av.C6673b> a = C6671av.m655a().m647a(str);
        if (a != null) {
            for (C6671av.C6673b bVar : a) {
                if (bVar != null) {
                    m878a(new C6640q(bVar, i, null, null));
                }
            }
        }
        C6671av.m655a().m645a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m886a(Context context) {
        try {
            C6312ao.m2661a();
            for (int i = 100; i > 0; i--) {
                if (C6337bg.m2562c(context)) {
                    AbstractC6188c.m3173a("network connectivity ok.");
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
    private boolean m862a(String str, Intent intent) {
        C6671av.C6673b a = C6671av.m655a().m644a(str, intent.getStringExtra(AbstractC6681az.f25952p));
        boolean z = false;
        if (a == null || str == null) {
            return false;
        }
        String stringExtra = intent.getStringExtra(AbstractC6681az.f25929D);
        String stringExtra2 = intent.getStringExtra(AbstractC6681az.f25959w);
        if (!TextUtils.isEmpty(a.f25910i) && !TextUtils.equals(stringExtra, a.f25910i)) {
            AbstractC6188c.m3173a("session changed. old session=" + a.f25910i + ", new session=" + stringExtra + " chid = " + str);
            z = true;
        }
        if (stringExtra2.equals(a.f25909h)) {
            return z;
        }
        AbstractC6188c.m3173a("security changed. chid = " + str + " sechash = " + C6346bl.m2524a(stringExtra2));
        return true;
    }

    /* renamed from: a */
    private int[] m891a() {
        String[] split;
        String a = C6665aq.m676a(getApplicationContext()).m678a(EnumC6549hk.FallDownTimeRange.m1596a(), "");
        if (!TextUtils.isEmpty(a) && (split = a.split(",")) != null && split.length >= 2) {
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
                AbstractC6188c.m3163d("parse falldown time range failure: " + e);
            }
        }
        return null;
    }

    /* renamed from: b */
    private void m853b(Intent intent) {
        String stringExtra = intent.getStringExtra(AbstractC6681az.f25926A);
        String stringExtra2 = intent.getStringExtra(AbstractC6681az.f25929D);
        Parcelable[] parcelableArrayExtra = intent.getParcelableArrayExtra("ext_packets");
        C6505gb[] gbVarArr = new C6505gb[parcelableArrayExtra.length];
        intent.getBooleanExtra("ext_encrypt", true);
        for (int i = 0; i < parcelableArrayExtra.length; i++) {
            gbVarArr[i] = new C6505gb((Bundle) parcelableArrayExtra[i]);
            gbVarArr[i] = (C6505gb) m879a(gbVarArr[i], stringExtra, stringExtra2);
            if (gbVarArr[i] == null) {
                return;
            }
        }
        C6671av a = C6671av.m655a();
        C6469fa[] faVarArr = new C6469fa[gbVarArr.length];
        for (int i2 = 0; i2 < gbVarArr.length; i2++) {
            C6505gb gbVar = gbVarArr[i2];
            faVarArr[i2] = C6469fa.m1932a(gbVar, a.m644a(gbVar.m1767k(), gbVar.m1763m()).f25909h);
        }
        m844c(new C6713c(this, faVarArr));
    }

    /* renamed from: b */
    private void m848b(boolean z) {
        this.f25772a = System.currentTimeMillis();
        if (m846c()) {
            if (C6337bg.m2563b(this)) {
                m844c(new C6636m(z));
                return;
            }
            m844c(new C6629f(17, null));
        }
        m859a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m847c() {
        String str;
        C6641a a = C6641a.m823a(getApplicationContext());
        String a2 = a.m824a();
        AbstractC6188c.m3173a("region of cache is " + a2);
        if (TextUtils.isEmpty(a2)) {
            a2 = m894a();
        }
        if (!TextUtils.isEmpty(a2)) {
            this.f25786a = a2;
            a.m820a(a2);
            if (EnumC6616o.Global.name().equals(this.f25786a)) {
                str = "app.chat.global.xiaomi.net";
            } else if (EnumC6616o.Europe.name().equals(this.f25786a)) {
                str = "fr.app.chat.global.xiaomi.net";
            } else if (EnumC6616o.Russia.name().equals(this.f25786a)) {
                str = "ru.app.chat.global.xiaomi.net";
            } else if (EnumC6616o.India.name().equals(this.f25786a)) {
                str = "idmb.app.chat.global.xiaomi.net";
            }
            C6487fm.m1854a(str);
        } else {
            this.f25786a = EnumC6616o.China.name();
        }
        if (EnumC6616o.China.name().equals(this.f25786a)) {
            C6487fm.m1854a("cn.app.chat.xiaomi.net");
        }
        if (m831h()) {
            C6714ca caVar = new C6714ca(this, 11);
            m878a(caVar);
            C6733m.m481a(new C6715cb(this, caVar));
        }
        try {
            if (C6749t.m421a()) {
                this.f25783a.m549a(this);
            }
        } catch (Exception e) {
            AbstractC6188c.m3170a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m845c(Intent intent) {
        String str;
        String str2;
        C6720e eVar;
        boolean z;
        int i;
        AbstractC6632i nVar;
        String str3;
        int i2;
        String str4;
        String str5;
        C6691bg bgVar;
        C6671av a = C6671av.m655a();
        boolean z2 = true;
        if (AbstractC6681az.f25940d.equalsIgnoreCase(intent.getAction()) || AbstractC6681az.f25946j.equalsIgnoreCase(intent.getAction())) {
            String stringExtra = intent.getStringExtra(AbstractC6681az.f25955s);
            if (TextUtils.isEmpty(intent.getStringExtra(AbstractC6681az.f25959w))) {
                str = "security is empty. ignore.";
            } else if (stringExtra != null) {
                boolean a2 = m862a(stringExtra, intent);
                C6671av.C6673b a3 = m863a(stringExtra, intent);
                if (!C6337bg.m2563b(this)) {
                    eVar = this.f25783a;
                    z = false;
                    i = 2;
                } else {
                    if (m846c()) {
                        if (a3.f25896a == C6671av.EnumC6677c.unbind) {
                            nVar = new C6624a(a3);
                        } else if (a2) {
                            nVar = new C6637n(a3);
                        } else if (a3.f25896a == C6671av.EnumC6677c.binding) {
                            str = String.format("the client is binding. %1$s %2$s.", a3.f25908g, C6671av.C6673b.m629a(a3.f25902b));
                        } else if (a3.f25896a == C6671av.EnumC6677c.binded) {
                            eVar = this.f25783a;
                            z = true;
                            i = 0;
                        } else {
                            return;
                        }
                        m844c(nVar);
                        return;
                    }
                    m859a(true);
                    return;
                }
                eVar.m545a(this, a3, z, i, null);
                return;
            } else {
                str2 = "channel id is empty, do nothing!";
                AbstractC6188c.m3163d(str2);
                return;
            }
            AbstractC6188c.m3173a(str);
        } else if (AbstractC6681az.f25945i.equalsIgnoreCase(intent.getAction())) {
            String stringExtra2 = intent.getStringExtra(AbstractC6681az.f25926A);
            String stringExtra3 = intent.getStringExtra(AbstractC6681az.f25955s);
            String stringExtra4 = intent.getStringExtra(AbstractC6681az.f25952p);
            AbstractC6188c.m3173a("Service called close channel chid = " + stringExtra3 + " res = " + C6671av.C6673b.m629a(stringExtra4));
            if (TextUtils.isEmpty(stringExtra3)) {
                for (String str6 : a.m646a(stringExtra2)) {
                    m864a(str6, 2);
                }
            } else if (TextUtils.isEmpty(stringExtra4)) {
                m864a(stringExtra3, 2);
            } else {
                m861a(stringExtra3, stringExtra4, 2, null, null);
            }
        } else if (AbstractC6681az.f25941e.equalsIgnoreCase(intent.getAction())) {
            m885a(intent);
        } else if (AbstractC6681az.f25943g.equalsIgnoreCase(intent.getAction())) {
            m853b(intent);
        } else {
            if (AbstractC6681az.f25942f.equalsIgnoreCase(intent.getAction())) {
                AbstractC6506gc a4 = m879a(new C6503ga(intent.getBundleExtra("ext_packet")), intent.getStringExtra(AbstractC6681az.f25926A), intent.getStringExtra(AbstractC6681az.f25929D));
                if (a4 != null) {
                    bgVar = new C6691bg(this, C6469fa.m1932a(a4, a.m644a(a4.m1767k(), a4.m1763m()).f25909h));
                } else {
                    return;
                }
            } else if (AbstractC6681az.f25944h.equalsIgnoreCase(intent.getAction())) {
                AbstractC6506gc a5 = m879a(new C6508ge(intent.getBundleExtra("ext_packet")), intent.getStringExtra(AbstractC6681az.f25926A), intent.getStringExtra(AbstractC6681az.f25929D));
                if (a5 != null) {
                    bgVar = new C6691bg(this, C6469fa.m1932a(a5, a.m644a(a5.m1767k(), a5.m1763m()).f25909h));
                } else {
                    return;
                }
            } else {
                if (AbstractC6681az.f25947k.equals(intent.getAction())) {
                    String stringExtra5 = intent.getStringExtra(AbstractC6681az.f25955s);
                    String stringExtra6 = intent.getStringExtra(AbstractC6681az.f25952p);
                    if (stringExtra5 != null) {
                        AbstractC6188c.m3173a("request reset connection from chid = " + stringExtra5);
                        C6671av.C6673b a6 = C6671av.m655a().m644a(stringExtra5, stringExtra6);
                        if (a6 != null && a6.f25909h.equals(intent.getStringExtra(AbstractC6681az.f25959w)) && a6.f25896a == C6671av.EnumC6677c.binded) {
                            AbstractC6485fl a7 = m896a();
                            if (a7 == null || !a7.m1874a(System.currentTimeMillis() - 15000)) {
                                nVar = new C6638o();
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
                    C6671av.C6673b bVar = null;
                    if (AbstractC6681az.f25948l.equals(intent.getAction())) {
                        String stringExtra7 = intent.getStringExtra(AbstractC6681az.f25926A);
                        List<String> a8 = a.m646a(stringExtra7);
                        if (a8.isEmpty()) {
                            str5 = "open channel should be called first before update info, pkg=" + stringExtra7;
                        } else {
                            String stringExtra8 = intent.getStringExtra(AbstractC6681az.f25955s);
                            String stringExtra9 = intent.getStringExtra(AbstractC6681az.f25952p);
                            if (TextUtils.isEmpty(stringExtra8)) {
                                stringExtra8 = a8.get(0);
                            }
                            if (TextUtils.isEmpty(stringExtra9)) {
                                Collection<C6671av.C6673b> a9 = a.m647a(stringExtra8);
                                if (a9 != null && !a9.isEmpty()) {
                                    bVar = a9.iterator().next();
                                }
                            } else {
                                bVar = a.m644a(stringExtra8, stringExtra9);
                            }
                            if (bVar != null) {
                                if (intent.hasExtra(AbstractC6681az.f25961y)) {
                                    bVar.f25906e = intent.getStringExtra(AbstractC6681az.f25961y);
                                }
                                if (intent.hasExtra(AbstractC6681az.f25962z)) {
                                    bVar.f25907f = intent.getStringExtra(AbstractC6681az.f25962z);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    } else {
                        if ("android.intent.action.SCREEN_ON".equals(intent.getAction()) || "android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                            if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
                                if (!m829i()) {
                                    AbstractC6188c.m3173a("exit falldown mode, activate alarm.");
                                    m838e();
                                    if (m846c() || m840d()) {
                                        return;
                                    }
                                    m859a(true);
                                    return;
                                }
                                return;
                            } else if ("android.intent.action.SCREEN_OFF".equals(intent.getAction()) && m829i() && C6458er.m1992a()) {
                                str3 = "enter falldown mode, stop alarm.";
                            } else {
                                return;
                            }
                        } else if ("com.xiaomi.mipush.REGISTER_APP".equals(intent.getAction())) {
                            if (!C6687bc.m612a(getApplicationContext()).m613a() || C6687bc.m612a(getApplicationContext()).m615a() != 0) {
                                byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
                                String stringExtra10 = intent.getStringExtra("mipush_app_package");
                                boolean booleanExtra = intent.getBooleanExtra("mipush_env_chanage", false);
                                int intExtra = intent.getIntExtra("mipush_env_type", 1);
                                C6735n.m479a(this).m472d(stringExtra10);
                                if (!booleanExtra || "com.xiaomi.xmsf".equals(getPackageName())) {
                                    m858a(byteArrayExtra, stringExtra10);
                                    return;
                                }
                                nVar = new C6716cc(this, 14, intExtra, byteArrayExtra, stringExtra10);
                            } else {
                                str5 = "register without being provisioned. " + intent.getStringExtra("mipush_app_package");
                            }
                        } else if ("com.xiaomi.mipush.SEND_MESSAGE".equals(intent.getAction()) || "com.xiaomi.mipush.UNREGISTER_APP".equals(intent.getAction())) {
                            String stringExtra11 = intent.getStringExtra("mipush_app_package");
                            byte[] byteArrayExtra2 = intent.getByteArrayExtra("mipush_payload");
                            boolean booleanExtra2 = intent.getBooleanExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
                            if ("com.xiaomi.mipush.UNREGISTER_APP".equals(intent.getAction())) {
                                C6735n.m479a(this).m478a(stringExtra11);
                            }
                            m860a(stringExtra11, byteArrayExtra2, booleanExtra2);
                            return;
                        } else if (AbstractC6688bd.f25971a.equals(intent.getAction())) {
                            String stringExtra12 = intent.getStringExtra("uninstall_pkg_name");
                            if (stringExtra12 != null && !TextUtils.isEmpty(stringExtra12.trim())) {
                                try {
                                    getPackageManager().getPackageInfo(stringExtra12, 0);
                                    z2 = false;
                                } catch (PackageManager.NameNotFoundException unused) {
                                }
                                if (!"com.xiaomi.channel".equals(stringExtra12) || C6671av.m655a().m647a("1").isEmpty() || !z2) {
                                    SharedPreferences sharedPreferences = getSharedPreferences("pref_registered_pkg_names", 0);
                                    String string = sharedPreferences.getString(stringExtra12, null);
                                    if (!TextUtils.isEmpty(string) && z2) {
                                        SharedPreferences.Editor edit = sharedPreferences.edit();
                                        edit.remove(stringExtra12);
                                        edit.commit();
                                        if (C6644ac.m774b((Context) this, stringExtra12)) {
                                            C6644ac.m775b((Context) this, stringExtra12);
                                        }
                                        C6644ac.m802a((Context) this, stringExtra12);
                                        if (m846c() && string != null) {
                                            try {
                                                C6747y.m436a(this, C6747y.m429a(stringExtra12, string));
                                                AbstractC6188c.m3173a("uninstall " + stringExtra12 + " msg sent");
                                                return;
                                            } catch (C6497fw e) {
                                                AbstractC6188c.m3163d("Fail to send Message: " + e.getMessage());
                                                m888a(10, e);
                                                return;
                                            }
                                        } else {
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                } else {
                                    m864a("1", 0);
                                    str5 = "close the miliao channel as the app is uninstalled.";
                                }
                            } else {
                                return;
                            }
                        } else if (AbstractC6688bd.f25972b.equals(intent.getAction())) {
                            String stringExtra13 = intent.getStringExtra("data_cleared_pkg_name");
                            if (!(stringExtra13 == null || TextUtils.isEmpty(stringExtra13.trim()))) {
                                AbstractC6188c.m3173a("clear notifications of package " + stringExtra13);
                                C6644ac.m802a((Context) this, stringExtra13);
                                C6655ak.m746a((Context) this, stringExtra13);
                                return;
                            }
                            return;
                        } else if ("com.xiaomi.mipush.CLEAR_NOTIFICATION".equals(intent.getAction())) {
                            String stringExtra14 = intent.getStringExtra(AbstractC6681az.f25926A);
                            int intExtra2 = intent.getIntExtra(AbstractC6681az.f25927B, -2);
                            if (TextUtils.isEmpty(stringExtra14)) {
                                return;
                            }
                            if (intExtra2 >= -1) {
                                C6644ac.m800a(this, stringExtra14, intExtra2);
                                return;
                            } else {
                                C6644ac.m795a(this, stringExtra14, intent.getStringExtra(AbstractC6681az.f25931F), intent.getStringExtra(AbstractC6681az.f25932G));
                                return;
                            }
                        } else if ("com.xiaomi.mipush.SET_NOTIFICATION_TYPE".equals(intent.getAction())) {
                            String stringExtra15 = intent.getStringExtra(AbstractC6681az.f25926A);
                            String stringExtra16 = intent.getStringExtra(AbstractC6681az.f25930E);
                            if (intent.hasExtra(AbstractC6681az.f25928C)) {
                                i2 = intent.getIntExtra(AbstractC6681az.f25928C, 0);
                                str4 = C6346bl.m2523b(stringExtra15 + i2);
                                z2 = false;
                            } else {
                                str4 = C6346bl.m2523b(stringExtra15);
                                i2 = 0;
                            }
                            if (TextUtils.isEmpty(stringExtra15) || !TextUtils.equals(stringExtra16, str4)) {
                                str2 = "invalid notification for " + stringExtra15;
                                AbstractC6188c.m3163d(str2);
                                return;
                            } else if (z2) {
                                C6644ac.m775b((Context) this, stringExtra15);
                                return;
                            } else {
                                C6644ac.m773b(this, stringExtra15, i2);
                                return;
                            }
                        } else if ("com.xiaomi.mipush.DISABLE_PUSH".equals(intent.getAction())) {
                            String stringExtra17 = intent.getStringExtra("mipush_app_package");
                            if (!TextUtils.isEmpty(stringExtra17)) {
                                C6735n.m479a(this).m476b(stringExtra17);
                            }
                            if (!"com.xiaomi.xmsf".equals(getPackageName())) {
                                m888a(19, (Exception) null);
                                m838e();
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
                                C6735n.m479a(this).m474c(stringExtra18);
                            }
                            if ("com.xiaomi.mipush.ENABLE_PUSH_MESSAGE".equals(intent.getAction())) {
                                C6735n.m479a(this).m471e(stringExtra18);
                                C6735n.m479a(this).m470f(stringExtra18);
                            }
                            if (byteArrayExtra3 == null) {
                                C6737p.m468a(this, stringExtra18, byteArrayExtra3, 70000003, "null payload");
                                return;
                            }
                            C6737p.m464b(stringExtra18, byteArrayExtra3);
                            m878a(new C6736o(this, stringExtra18, stringExtra19, stringExtra20, byteArrayExtra3));
                            if ("com.xiaomi.mipush.ENABLE_PUSH_MESSAGE".equals(intent.getAction()) && this.f25779a == null) {
                                this.f25779a = new C6628e();
                                registerReceiver(this.f25779a, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                                return;
                            }
                            return;
                        } else if ("com.xiaomi.mipush.SEND_TINYDATA".equals(intent.getAction())) {
                            String stringExtra21 = intent.getStringExtra("mipush_app_package");
                            byte[] byteArrayExtra4 = intent.getByteArrayExtra("mipush_payload");
                            C6548hj hjVar = new C6548hj();
                            try {
                                C6581ip.m1016a(hjVar, byteArrayExtra4);
                                C6542hd.m1648a(this).m1646a(hjVar, stringExtra21);
                                return;
                            } catch (C6588iv e2) {
                                AbstractC6188c.m3170a(e2);
                                return;
                            }
                        } else {
                            if ("com.xiaomi.push.timer".equalsIgnoreCase(intent.getAction())) {
                                AbstractC6188c.m3173a("Service called on timer");
                                if (!m829i()) {
                                    C6458er.m1989a(false);
                                    if (!m837e()) {
                                        return;
                                    }
                                } else if (C6458er.m1992a()) {
                                    str3 = "enter falldown mode, stop alarm";
                                } else {
                                    return;
                                }
                            } else if ("com.xiaomi.push.check_alive".equalsIgnoreCase(intent.getAction())) {
                                AbstractC6188c.m3173a("Service called on check alive.");
                                if (!m837e()) {
                                    return;
                                }
                            } else if ("com.xiaomi.mipush.thirdparty".equals(intent.getAction())) {
                                AbstractC6188c.m3173a("on thirdpart push :" + intent.getStringExtra("com.xiaomi.mipush.thirdparty_DESC"));
                                C6458er.m1990a(this, intent.getIntExtra("com.xiaomi.mipush.thirdparty_LEVEL", 0));
                                return;
                            } else if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                                m841d();
                                return;
                            } else if ("action_cr_config".equals(intent.getAction())) {
                                boolean booleanExtra3 = intent.getBooleanExtra("action_cr_event_switch", false);
                                long longExtra = intent.getLongExtra("action_cr_event_frequency", 86400L);
                                boolean booleanExtra4 = intent.getBooleanExtra("action_cr_perf_switch", false);
                                long longExtra2 = intent.getLongExtra("action_cr_perf_frequency", 86400L);
                                boolean booleanExtra5 = intent.getBooleanExtra("action_cr_event_en", true);
                                long longExtra3 = intent.getLongExtra("action_cr_max_file_size", BaseConstants.MEGA);
                                C6190a a10 = C6190a.m3159a().m3144b(booleanExtra3).m3146b(longExtra).m3141c(booleanExtra4).m3143c(longExtra2).m3148a(C6351bq.m2504a(getApplicationContext())).m3147a(booleanExtra5).m3151a(longExtra3).m3150a(getApplicationContext());
                                if (!"com.xiaomi.xmsf".equals(getPackageName()) && longExtra > 0 && longExtra2 > 0 && longExtra3 > 0) {
                                    C6450ek.m2047a(getApplicationContext(), a10);
                                    return;
                                }
                                return;
                            } else if ("action_help_ping".equals(intent.getAction())) {
                                boolean booleanExtra6 = intent.getBooleanExtra("extra_help_ping_switch", false);
                                int intExtra3 = intent.getIntExtra("extra_help_ping_frequency", 0);
                                if (intExtra3 >= 0 && intExtra3 < 30) {
                                    AbstractC6188c.m3165c("aw_ping: frquency need > 30s.");
                                    intExtra3 = 30;
                                }
                                if (intExtra3 < 0) {
                                    booleanExtra6 = false;
                                }
                                AbstractC6188c.m3173a("aw_ping: receive a aw_ping message. switch: " + booleanExtra6 + " frequency: " + intExtra3);
                                if (booleanExtra6 && intExtra3 > 0 && !"com.xiaomi.xmsf".equals(getPackageName())) {
                                    m884a(intent, intExtra3);
                                    return;
                                }
                                return;
                            } else if ("action_aw_app_logic".equals(intent.getAction())) {
                                m839d(intent);
                                return;
                            } else {
                                return;
                            }
                            m848b(false);
                            return;
                        }
                        AbstractC6188c.m3173a(str3);
                        C6458er.m1993a();
                        return;
                    }
                    AbstractC6188c.m3173a(str5);
                    return;
                }
                m844c(nVar);
                return;
            }
            m844c(bgVar);
        }
    }

    /* renamed from: c */
    private void m844c(AbstractC6632i iVar) {
        this.f25784a.m524a(iVar);
    }

    /* renamed from: c */
    private void m842c(boolean z) {
        try {
            if (!C6749t.m421a()) {
                return;
            }
            if (z) {
                sendBroadcast(new Intent("miui.intent.action.NETWORK_CONNECTED"));
                for (AbstractC6653ai aiVar : (AbstractC6653ai[]) this.f25788a.toArray(new AbstractC6653ai[0])) {
                    aiVar.mo577a();
                }
                return;
            }
            sendBroadcast(new Intent("miui.intent.action.NETWORK_BLOCKED"));
        } catch (Exception e) {
            AbstractC6188c.m3170a(e);
        }
    }

    /* renamed from: d */
    private void m841d() {
        NetworkInfo networkInfo;
        try {
            networkInfo = ((ConnectivityManager) getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception e) {
            AbstractC6188c.m3170a(e);
            networkInfo = null;
        }
        if (networkInfo != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("network changed,");
            sb.append("[type: " + networkInfo.getTypeName() + "[" + networkInfo.getSubtypeName() + "], state: " + networkInfo.getState() + "/" + networkInfo.getDetailedState());
            AbstractC6188c.m3173a(sb.toString());
            NetworkInfo.State state = networkInfo.getState();
            if (state == NetworkInfo.State.SUSPENDED || state == NetworkInfo.State.UNKNOWN) {
                return;
            }
        } else {
            AbstractC6188c.m3173a("network changed, no active network");
        }
        if (C6532gx.m1689a() != null) {
            C6532gx.m1689a().m1694a();
        }
        C6523gq.m1714a((Context) this);
        this.f25775a.m1860d();
        if (C6337bg.m2563b(this)) {
            if (m846c() && m837e()) {
                m848b(false);
            }
            if (!m846c() && !m840d()) {
                this.f25784a.m527a(1);
                m878a(new C6627d());
            }
            C6399db.m2293a(this).m2295a();
        } else {
            m878a(new C6629f(2, null));
        }
        m838e();
    }

    /* renamed from: d */
    private void m839d(Intent intent) {
        int i;
        try {
            C6440ea.m2075a(getApplicationContext()).m2069a(new C6686bb());
            String stringExtra = intent.getStringExtra("mipush_app_package");
            byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
            if (byteArrayExtra != null) {
                C6570ie ieVar = new C6570ie();
                C6581ip.m1016a(ieVar, byteArrayExtra);
                String b = ieVar.m1260b();
                Map<String, String> a = ieVar.m1273a();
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
                            C6440ea.m2075a(getApplicationContext()).m2073a(this, str, i, stringExtra, b);
                        }
                    }
                }
            }
        } catch (C6588iv e) {
            AbstractC6188c.m3163d("aw_logic: translate fail. " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m838e() {
        if (!m892a()) {
            C6458er.m1993a();
        } else if (!C6458er.m1992a()) {
            C6458er.m1989a(true);
        }
    }

    /* renamed from: e */
    private boolean m837e() {
        if (System.currentTimeMillis() - this.f25772a < BaseConstants.DEFAULT_MSG_TIMEOUT) {
            return false;
        }
        return C6337bg.m2561d(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m836f() {
        String str;
        AbstractC6485fl flVar = this.f25776a;
        if (flVar == null || !flVar.m1865b()) {
            AbstractC6485fl flVar2 = this.f25776a;
            if (flVar2 == null || !flVar2.m1861c()) {
                this.f25777a.m1850b(C6337bg.m2576a((Context) this));
                m834g();
                if (this.f25776a == null) {
                    C6671av.m655a().m652a(this);
                    m842c(false);
                    return;
                }
                return;
            }
            str = "try to connect while is connected.";
        } else {
            str = "try to connect while connecting.";
        }
        AbstractC6188c.m3163d(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public boolean m835f() {
        return "com.xiaomi.xmsf".equals(getPackageName()) && Settings.Secure.getInt(getContentResolver(), "EXTREME_POWER_MODE_ENABLE", 0) == 1;
    }

    /* renamed from: g */
    private void m834g() {
        try {
            this.f25775a.m1872a(this.f25778a, new C6707bu(this));
            this.f25775a.m1827e();
            this.f25776a = this.f25775a;
        } catch (C6497fw e) {
            AbstractC6188c.m3171a("fail to create Slim connection", e);
            this.f25775a.mo1831b(3, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public boolean m833g() {
        return "com.xiaomi.xmsf".equals(getPackageName()) && Settings.System.getInt(getContentResolver(), "power_supersave_mode_open", 0) == 1;
    }

    /* renamed from: h */
    private void m832h() {
    }

    /* renamed from: h */
    private boolean m831h() {
        return "com.xiaomi.xmsf".equals(getPackageName()) || !C6735n.m479a(this).m475b(getPackageName());
    }

    /* renamed from: i */
    private void m830i() {
        synchronized (this.f25787a) {
            this.f25787a.clear();
        }
    }

    /* renamed from: i */
    private boolean m829i() {
        return getApplicationContext().getPackageName().equals("com.xiaomi.xmsf") && m828j() && !C6565i.m1353b((Context) this) && !C6565i.m1363a(getApplicationContext());
    }

    /* renamed from: j */
    private boolean m828j() {
        int intValue = Integer.valueOf(String.format("%tH", new Date())).intValue();
        int i = this.f25771a;
        int i2 = this.f25789b;
        if (i > i2) {
            if (intValue >= i || intValue < i2) {
                return true;
            }
        } else if (i < i2 && intValue >= i && intValue < i2) {
            return true;
        }
        return false;
    }

    /* renamed from: k */
    private boolean m827k() {
        if (TextUtils.equals(getPackageName(), "com.xiaomi.xmsf")) {
            return false;
        }
        return C6665aq.m676a(this).m677a(EnumC6549hk.ForegroundServiceSwitch.m1596a(), false);
    }

    /* renamed from: a */
    public AbstractC6485fl m896a() {
        return this.f25776a;
    }

    /* renamed from: a */
    public C6720e m895a() {
        return new C6720e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m893a() {
        if (System.currentTimeMillis() - this.f25772a >= C6492fr.m1846a() && C6337bg.m2561d(this)) {
            m848b(true);
        }
    }

    /* renamed from: a */
    public void m890a(int i) {
        this.f25784a.m527a(i);
    }

    /* renamed from: a */
    public void m888a(int i, Exception exc) {
        StringBuilder sb = new StringBuilder();
        sb.append("disconnect ");
        sb.append(hashCode());
        sb.append(", ");
        AbstractC6485fl flVar = this.f25776a;
        sb.append(flVar == null ? null : Integer.valueOf(flVar.hashCode()));
        AbstractC6188c.m3173a(sb.toString());
        AbstractC6485fl flVar2 = this.f25776a;
        if (flVar2 != null) {
            flVar2.mo1831b(i, exc);
            this.f25776a = null;
        }
        m890a(7);
        m890a(4);
        C6671av.m655a().m651a(this, i);
    }

    /* renamed from: a */
    public void m883a(C6469fa faVar) {
        AbstractC6485fl flVar = this.f25776a;
        if (flVar != null) {
            flVar.mo1864b(faVar);
            return;
        }
        throw new C6497fw("try send msg while connection is null.");
    }

    @Override // com.xiaomi.push.AbstractC6489fo
    /* renamed from: a */
    public void mo882a(AbstractC6485fl flVar) {
        AbstractC6188c.m3165c("begin to connect...");
        C6532gx.m1689a().mo882a(flVar);
    }

    @Override // com.xiaomi.push.AbstractC6489fo
    /* renamed from: a */
    public void mo881a(AbstractC6485fl flVar, int i, Exception exc) {
        C6532gx.m1689a().mo881a(flVar, i, exc);
        if (!m829i()) {
            m859a(false);
        }
    }

    @Override // com.xiaomi.push.AbstractC6489fo
    /* renamed from: a */
    public void mo880a(AbstractC6485fl flVar, Exception exc) {
        C6532gx.m1689a().mo880a(flVar, exc);
        m842c(false);
        if (!m829i()) {
            m859a(false);
        }
    }

    /* renamed from: a */
    public void m878a(AbstractC6632i iVar) {
        m877a(iVar, 0L);
    }

    /* renamed from: a */
    public void m877a(AbstractC6632i iVar, long j) {
        try {
            this.f25784a.m523a(iVar, j);
        } catch (IllegalStateException e) {
            AbstractC6188c.m3173a("can't execute job err = " + e.getMessage());
        }
    }

    /* renamed from: a */
    public void m876a(AbstractC6635l lVar) {
        synchronized (this.f25787a) {
            this.f25787a.add(lVar);
        }
    }

    /* renamed from: a */
    public void m865a(C6671av.C6673b bVar) {
        if (bVar != null) {
            long a = bVar.m641a();
            AbstractC6188c.m3173a("schedule rebind job in " + (a / 1000));
            m877a(new C6624a(bVar), a);
        }
    }

    /* renamed from: a */
    public void m861a(String str, String str2, int i, String str3, String str4) {
        C6671av.C6673b a = C6671av.m655a().m644a(str, str2);
        if (a != null) {
            m878a(new C6640q(a, i, str4, str3));
        }
        C6671av.m655a().m643a(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m860a(String str, byte[] bArr, boolean z) {
        Collection<C6671av.C6673b> a = C6671av.m655a().m647a("5");
        if (a.isEmpty()) {
            if (!z) {
                return;
            }
        } else if (a.iterator().next().f25896a == C6671av.EnumC6677c.binded) {
            m878a(new C6705bs(this, 4, str, bArr));
            return;
        } else if (!z) {
            return;
        }
        C6737p.m464b(str, bArr);
    }

    /* renamed from: a */
    public void m859a(boolean z) {
        this.f25782a.m599a(z);
    }

    /* renamed from: a */
    public void m858a(byte[] bArr, String str) {
        if (bArr == null) {
            C6737p.m468a(this, str, bArr, 70000003, "null payload");
            AbstractC6188c.m3173a("register request without payload");
            return;
        }
        C6567ib ibVar = new C6567ib();
        try {
            C6581ip.m1016a(ibVar, bArr);
            if (ibVar.f25372a == EnumC6544hf.Registration) {
                C6571if ifVar = new C6571if();
                try {
                    C6581ip.m1016a(ifVar, ibVar.m1307a());
                    C6737p.m466a(ibVar.m1297b(), bArr);
                    m878a(new C6736o(this, ibVar.m1297b(), ifVar.m1227b(), ifVar.m1222c(), bArr));
                    C6452el.m2038a(getApplicationContext()).m2032a(ibVar.m1297b(), "E100003", ifVar.m1236a(), BaseConstants.ERR_SERIALIZE_REQ_FAILED, null);
                } catch (C6588iv e) {
                    AbstractC6188c.m3163d("app register error. " + e);
                    C6737p.m468a(this, str, bArr, 70000003, " data action error.");
                }
            } else {
                C6737p.m468a(this, str, bArr, 70000003, " registration action required.");
                AbstractC6188c.m3173a("register request with invalid payload");
            }
        } catch (C6588iv e2) {
            AbstractC6188c.m3163d("app register fail. " + e2);
            C6737p.m468a(this, str, bArr, 70000003, " data container error.");
        }
    }

    /* renamed from: a */
    public void m857a(C6469fa[] faVarArr) {
        AbstractC6485fl flVar = this.f25776a;
        if (flVar != null) {
            flVar.mo1832a(faVarArr);
            return;
        }
        throw new C6497fw("try send msg while connection is null.");
    }

    /* renamed from: a */
    public boolean m892a() {
        boolean b = C6337bg.m2563b(this);
        boolean z = C6671av.m655a().m656a() > 0;
        boolean z2 = !m854b();
        boolean h = m831h();
        boolean z3 = !m833g();
        boolean z4 = !m835f();
        boolean z5 = b && z && z2 && h && z3 && z4;
        if (!z5) {
            AbstractC6188c.m3161f(String.format("not conn, net=%s;cnt=%s;!dis=%s;enb=%s;!spm=%s;!eps=%s", Boolean.valueOf(b), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(h), Boolean.valueOf(z3), Boolean.valueOf(z4)));
        }
        return z5;
    }

    /* renamed from: a */
    public boolean m889a(int i) {
        return this.f25784a.m526a(i);
    }

    /* renamed from: b */
    public C6720e m856b() {
        return this.f25783a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m855b() {
        Iterator it2 = new ArrayList(this.f25787a).iterator();
        while (it2.hasNext()) {
            ((AbstractC6635l) it2.next()).mo825a();
        }
    }

    @Override // com.xiaomi.push.AbstractC6489fo
    /* renamed from: b */
    public void mo852b(AbstractC6485fl flVar) {
        C6532gx.m1689a().mo852b(flVar);
        m842c(true);
        this.f25782a.m600a();
        if (!C6458er.m1992a() && !m829i()) {
            AbstractC6188c.m3173a("reconnection successful, reactivate alarm.");
            C6458er.m1989a(true);
        }
        Iterator<C6671av.C6673b> it2 = C6671av.m655a().m654a().iterator();
        while (it2.hasNext()) {
            m878a(new C6624a(it2.next()));
        }
    }

    /* renamed from: b */
    public void m851b(AbstractC6632i iVar) {
        this.f25784a.m525a(iVar.f26039a, iVar);
    }

    /* renamed from: b */
    public boolean m854b() {
        try {
            Class<?> a = C6749t.m417a(this, "miui.os.Build");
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

    /* renamed from: c */
    public boolean m846c() {
        AbstractC6485fl flVar = this.f25776a;
        return flVar != null && flVar.m1861c();
    }

    /* renamed from: d */
    public boolean m840d() {
        AbstractC6485fl flVar = this.f25776a;
        return flVar != null && flVar.m1865b();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f25774a.getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        String[] split;
        super.onCreate();
        AbstractC6188c.m3176a(getApplicationContext());
        C6749t.m419a((Context) this);
        C6732l a = C6733m.m487a((Context) this);
        if (a != null) {
            C6295ab.m2698a(a.f26061a);
        }
        this.f25774a = new Messenger(new HandlerC6708bv(this));
        C6683ba.m621a(this);
        this.f25777a = new C6709bw(this, null, 5222, "xiaomi.com", null);
        this.f25777a.m1852a(true);
        this.f25775a = new C6480fh(this, this.f25777a);
        this.f25783a = m895a();
        C6458er.m1991a(this);
        this.f25775a.m1873a(this);
        this.f25781a = new C6670au(this);
        this.f25782a = new C6690bf(this);
        new C6721f().m539a();
        C6532gx.m1688a().m1681a(this);
        this.f25784a = new C6723h("Connection Controller Thread");
        C6671av a2 = C6671av.m655a();
        a2.m642b();
        a2.m650a(new C6710bx(this));
        if (m827k()) {
            m832h();
        }
        C6542hd.m1648a(this).m1647a(new C6730j(this), "UPLOADER_PUSH_CHANNEL");
        m876a(new C6538ha(this));
        m878a(new C6630g());
        this.f25788a.add(C6696bk.m576a(this));
        if (m831h()) {
            this.f25779a = new C6628e();
            registerReceiver(this.f25779a, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
        if ("com.xiaomi.xmsf".equals(getPackageName())) {
            Uri uriFor = Settings.Secure.getUriFor("EXTREME_POWER_MODE_ENABLE");
            if (uriFor != null) {
                this.f25773a = new C6711by(this, new Handler(Looper.getMainLooper()));
                try {
                    getContentResolver().registerContentObserver(uriFor, false, this.f25773a);
                } catch (Throwable th) {
                    AbstractC6188c.m3173a("register observer err:" + th.getMessage());
                }
            }
            Uri uriFor2 = Settings.System.getUriFor("power_supersave_mode_open");
            if (uriFor2 != null) {
                this.f25790b = new C6712bz(this, new Handler(Looper.getMainLooper()));
                try {
                    getContentResolver().registerContentObserver(uriFor2, false, this.f25790b);
                } catch (Throwable th2) {
                    AbstractC6188c.m3163d("register super-power-mode observer err:" + th2.getMessage());
                }
            }
            int[] a3 = m891a();
            if (a3 != null) {
                this.f25780a = new C6639p();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                registerReceiver(this.f25780a, intentFilter);
                this.f25771a = a3[0];
                this.f25789b = a3[1];
                AbstractC6188c.m3173a("falldown initialized: " + this.f25771a + "," + this.f25789b);
            }
        }
        String str = "";
        if (a != null) {
            try {
                if (!TextUtils.isEmpty(a.f26062a) && (split = a.f26062a.split("@")) != null && split.length > 0) {
                    str = split[0];
                }
            } catch (Exception unused) {
            }
        }
        AbstractC6188c.m3161f("XMPushService created. pid=" + Process.myPid() + ", uid=" + Process.myUid() + ", uuid=" + str);
    }

    @Override // android.app.Service
    public void onDestroy() {
        C6628e eVar = this.f25779a;
        if (eVar != null) {
            m887a(eVar);
            this.f25779a = null;
        }
        C6639p pVar = this.f25780a;
        if (pVar != null) {
            m887a(pVar);
            this.f25780a = null;
        }
        if ("com.xiaomi.xmsf".equals(getPackageName()) && this.f25773a != null) {
            try {
                getContentResolver().unregisterContentObserver(this.f25773a);
            } catch (Throwable th) {
                AbstractC6188c.m3173a("unregister observer err:" + th.getMessage());
            }
        }
        if ("com.xiaomi.xmsf".equals(getPackageName()) && this.f25790b != null) {
            try {
                getContentResolver().unregisterContentObserver(this.f25790b);
            } catch (Throwable th2) {
                AbstractC6188c.m3163d("unregister super-power-mode err:" + th2.getMessage());
            }
        }
        this.f25788a.clear();
        this.f25784a.m521b();
        m878a(new C6706bt(this, 2));
        m878a(new C6633j());
        C6671av.m655a().m642b();
        C6671av.m655a().m651a(this, 15);
        C6671av.m655a().m653a();
        this.f25775a.m1863b(this);
        C6693bi.m596a().m594a();
        C6458er.m1993a();
        m830i();
        super.onDestroy();
        AbstractC6188c.m3173a("Service destroyed");
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i) {
        C6631h hVar;
        long currentTimeMillis = System.currentTimeMillis();
        if (intent == null) {
            AbstractC6188c.m3163d("onStart() with intent NULL");
        } else {
            AbstractC6188c.m3173a(String.format("onStart() with intent.Action = %s, chid = %s, pkg = %s|%s", intent.getAction(), intent.getStringExtra(AbstractC6681az.f25955s), intent.getStringExtra(AbstractC6681az.f25926A), intent.getStringExtra("mipush_app_package")));
        }
        if (!(intent == null || intent.getAction() == null)) {
            if ("com.xiaomi.push.timer".equalsIgnoreCase(intent.getAction()) || "com.xiaomi.push.check_alive".equalsIgnoreCase(intent.getAction())) {
                if (this.f25784a.m528a()) {
                    AbstractC6188c.m3163d("ERROR, the job controller is blocked.");
                    C6671av.m655a().m651a(this, 14);
                    stopSelf();
                } else {
                    hVar = new C6631h(intent);
                    m878a(hVar);
                }
            } else if (!"com.xiaomi.push.network_status_changed".equalsIgnoreCase(intent.getAction())) {
                hVar = new C6631h(intent);
                m878a(hVar);
            }
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 50) {
            AbstractC6188c.m3165c("[Prefs] spend " + currentTimeMillis2 + " ms, too more times.");
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        onStart(intent, i2);
        return 1;
    }
}

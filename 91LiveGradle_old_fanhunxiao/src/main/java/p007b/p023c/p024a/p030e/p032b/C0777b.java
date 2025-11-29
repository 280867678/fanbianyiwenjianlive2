package p007b.p023c.p024a.p030e.p032b;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.zzz.ipfssdk.LogUtil;
import com.zzz.ipfssdk.util.net.NetworkType;

/* renamed from: b.c.a.e.b.b */
public class C0777b {

    /* renamed from: a */
    public static C0777b f609a;

    /* renamed from: b */
    public AbstractC0779b f610b;

    /* renamed from: c */
    public C0778a f611c;

    /* renamed from: d */
    public Context f612d;

    /* renamed from: e */
    public long f613e;

    /* access modifiers changed from: package-private */
    /* renamed from: b.c.a.e.b.b$a */
    public class C0778a extends BroadcastReceiver {

        /* renamed from: a */
        public NetworkType f614a = null;

        public C0778a() {
        }

        public void onReceive(Context context, Intent intent) {
            if (System.currentTimeMillis() - C0777b.this.f613e < 300) {
                LogUtil.m3267d(LogUtil.TAG_IPFS_SDK_CZ, "粘性广播的意外回调，忽略。。。");
            } else if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                NetworkType a = C0776a.m694a(context);
                LogUtil.m3267d("NetWorkWatcher", "NetStateChangeReceiver onReceive: " + a + ",action = " + intent.getAction());
                if (this.f614a != a && a != NetworkType.NETWORK_NO) {
                    this.f614a = a;
                    if (C0777b.this.f610b != null) {
                        C0777b.this.f610b.mo11483a(a != NetworkType.NETWORK_NO, a);
                    }
                }
            }
        }
    }

    /* renamed from: b.c.a.e.b.b$b */
    public interface AbstractC0779b {
        /* renamed from: a */
        void mo11483a(boolean z, NetworkType networkType);
    }

    /* renamed from: a */
    public static C0777b m697a() {
        if (f609a == null) {
            synchronized (C0777b.class) {
                f609a = new C0777b();
            }
        }
        return f609a;
    }

    /* renamed from: a */
    public void mo11722a(Context context, AbstractC0779b bVar) {
        this.f613e = System.currentTimeMillis();
        this.f610b = bVar;
        this.f612d = context;
        this.f611c = new C0778a();
        this.f612d.registerReceiver(this.f611c, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    /* renamed from: b */
    public void mo11723b() {
        Context context = this.f612d;
        if (context != null) {
            context.unregisterReceiver(this.f611c);
            this.f612d = null;
            this.f611c = null;
            this.f610b = null;
        }
    }
}

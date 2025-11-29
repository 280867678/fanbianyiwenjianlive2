package b.c.a.e.b;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.zzz.ipfssdk.LogUtil;
import com.zzz.ipfssdk.util.net.NetworkType;

/* loaded from: classes2.dex */
public class b {

    /* renamed from: a */
    public static b f202a;

    /* renamed from: b */
    public AbstractC0005b f203b;
    public a c;
    public Context d;
    public long e;

    /* loaded from: classes2.dex */
    public class a extends BroadcastReceiver {

        /* renamed from: a */
        public NetworkType f204a = null;

        public a() {
            b.this = r1;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (System.currentTimeMillis() - b.this.e < 300) {
                LogUtil.d(LogUtil.TAG_IPFS_SDK_CZ, "粘性广播的意外回调，忽略。。。");
            } else if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                NetworkType a2 = b.c.a.e.b.a.a(context);
                LogUtil.d("NetWorkWatcher", "NetStateChangeReceiver onReceive: " + a2 + ",action = " + intent.getAction());
                if (this.f204a != a2 && a2 != NetworkType.NETWORK_NO) {
                    this.f204a = a2;
                    if (b.this.f203b != null) {
                        b.this.f203b.a(a2 != NetworkType.NETWORK_NO, a2);
                    }
                }
            }
        }
    }

    /* renamed from: b.c.a.e.b.b$b */
    /* loaded from: classes2.dex */
    public interface AbstractC0005b {
        void a(boolean z, NetworkType networkType);
    }

    public static b a() {
        if (f202a == null) {
            synchronized (b.class) {
                f202a = new b();
            }
        }
        return f202a;
    }

    public void a(Context context, AbstractC0005b bVar) {
        this.e = System.currentTimeMillis();
        this.f203b = bVar;
        this.d = context;
        this.c = new a();
        this.d.registerReceiver(this.c, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    public void b() {
        Context context = this.d;
        if (context != null) {
            context.unregisterReceiver(this.c);
            this.d = null;
            this.c = null;
            this.f203b = null;
        }
    }
}

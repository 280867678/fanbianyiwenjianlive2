package cn.jpush.android.p140ac;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.cache.C1351Sp;
import cn.jpush.android.cache.Key;
import cn.jpush.android.helper.C1382g;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p138aa.C1304c;
import java.util.HashMap;
import java.util.Map;

/* renamed from: cn.jpush.android.ac.a */
/* loaded from: classes.dex */
public class C1312a {

    /* renamed from: b */
    private static volatile C1312a f6491b;

    /* renamed from: a */
    private Map<Byte, C1313a> f6492a = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cn.jpush.android.ac.a$a */
    /* loaded from: classes.dex */
    public class C1313a {

        /* renamed from: a */
        public byte f6493a;

        /* renamed from: b */
        public String f6494b;

        /* renamed from: c */
        public long f6495c;

        /* renamed from: d */
        public byte[] f6496d;

        /* renamed from: e */
        public int f6497e = 0;

        public C1313a(byte b, String str, long j, byte[] bArr) {
            this.f6493a = b;
            this.f6494b = str;
            this.f6495c = j;
            this.f6496d = bArr;
        }

        public String toString() {
            return "PluginPlatformRegIDBean{pluginPlatformType=" + ((int) this.f6493a) + ", regid='" + this.f6494b + "', rid=" + this.f6495c + ", retryCount=" + this.f6497e + '}';
        }
    }

    private C1312a() {
    }

    /* renamed from: a */
    private C1313a m18713a(long j) {
        for (Map.Entry<Byte, C1313a> entry : this.f6492a.entrySet()) {
            if (entry.getValue().f6495c == j) {
                return entry.getValue();
            }
        }
        Logger.m18398d("PluginPlatformRidUpdate", "can not find uploadBean by rid");
        return null;
    }

    /* renamed from: a */
    public static C1312a m18714a() {
        if (f6491b == null) {
            synchronized (C1312a.class) {
                if (f6491b == null) {
                    f6491b = new C1312a();
                }
            }
        }
        return f6491b;
    }

    /* renamed from: a */
    private synchronized void m18709a(Context context, C1313a aVar) {
        JCoreHelper.sendRequest(context, JPushConstants.SDK_TYPE, 27, 1, aVar.f6495c, 10000L, aVar.f6496d);
    }

    /* renamed from: b */
    private void m18708b(Context context, byte b, String str) {
        long a = C1382g.m18350a();
        Logger.m18390v("PluginPlatformRidUpdate", "sendUpdateRidInfo regid:" + str + ",rid:" + a + ",whichPlatform:" + ((int) b));
        C1313a aVar = new C1313a(b, str, a, C1304c.m18776a(str, b));
        this.f6492a.put(Byte.valueOf(b), aVar);
        m18709a(context, aVar);
    }

    /* renamed from: a */
    public synchronized void m18712a(Context context, byte b, String str) {
        if (b == 0) {
            Logger.m18388w("PluginPlatformRidUpdate", "unknown plugin platform type");
        } else if (!JPushConstants.isTcpConnected()) {
            Logger.m18398d("PluginPlatformRidUpdate", "tcp disconnected");
        } else if (!this.f6492a.containsKey(Byte.valueOf(b)) || !TextUtils.equals(this.f6492a.get(Byte.valueOf(b)).f6494b, str)) {
            m18708b(context, b, str);
        } else {
            Logger.m18398d("PluginPlatformRidUpdate", "same regid request, drop it");
        }
    }

    /* renamed from: a */
    public void m18711a(Context context, long j) {
        C1313a a = m18713a(j);
        Logger.m18391ii("PluginPlatformRidUpdate", "onUpdateRidSuccess rid:" + j + " ,pluginPlatformRegIDBean:" + a);
        if (a != null) {
            C1351Sp.set(context, Key.ThirdPush_RegID(a.f6493a).set(a.f6494b));
            C1351Sp.set(context, Key.ThirdPush_RegUpload(a.f6493a).set(true));
            this.f6492a.remove(Byte.valueOf(a.f6493a));
            C1315c.m18700a().m18697a(context, (int) a.f6493a, a.f6494b);
        }
    }

    /* renamed from: a */
    public void m18710a(Context context, long j, int i) {
        C1313a a = m18713a(j);
        Logger.m18391ii("PluginPlatformRidUpdate", "onUpdateRidFailed rid:" + j + ",errorCode:" + i + " ,pluginPlatformRegIDBean:" + a);
        if (a == null) {
            return;
        }
        if (a.f6497e < 3) {
            a.f6497e++;
            m18709a(context, a);
            return;
        }
        Logger.m18398d("PluginPlatformRidUpdate", "updateRegId failed");
        this.f6492a.remove(Byte.valueOf(a.f6493a));
    }

    /* renamed from: b */
    public void m18707b(Context context, long j) {
        C1313a a = m18713a(j);
        Logger.m18391ii("PluginPlatformRidUpdate", "onUpdateRidTimeout rid:" + j + " ,pluginPlatformRegIDBean:" + a);
        if (a == null) {
            return;
        }
        if (a.f6497e < 3) {
            a.f6497e++;
            m18709a(context, a);
            return;
        }
        Logger.m18398d("PluginPlatformRidUpdate", "updateRegId failed by timeout");
        this.f6492a.remove(Byte.valueOf(a.f6493a));
    }
}

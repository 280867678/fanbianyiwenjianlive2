package com.xiaomi.push.service;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import com.umeng.socialize.net.dplus.C16398a;
import com.xiaomi.mipush.sdk.C16737c;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16790am;
import com.xiaomi.push.C16910dw;
import com.xiaomi.push.C16915e;
import com.xiaomi.push.C16955fg;
import com.xiaomi.push.C16956fh;
import com.xiaomi.push.C16958fi;
import com.xiaomi.push.C16970ft;
import com.xiaomi.push.C16985ge;
import com.xiaomi.push.C17063it;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.http.NameValuePair;

/* renamed from: com.xiaomi.push.service.a */
/* loaded from: classes3.dex */
public class C17119a {

    /* renamed from: a */
    private static C17119a f54515a;

    /* renamed from: e */
    private static String f54516e;

    /* renamed from: f */
    private static String f54517f = C16970ft.m20488a(5) + C16737c.f52603s;

    /* renamed from: g */
    private static long f54518g = 0;

    /* renamed from: b */
    private Context f54519b;

    /* renamed from: d */
    private boolean f54521d;

    /* renamed from: j */
    private Messenger f54524j;

    /* renamed from: c */
    private Messenger f54520c = null;

    /* renamed from: h */
    private List<Message> f54522h = new ArrayList();

    /* renamed from: i */
    private boolean f54523i = false;

    private C17119a(Context context) {
        this.f54521d = false;
        this.f54519b = context.getApplicationContext();
        if (m19482e()) {
            AbstractC16662c.m22015c("use miui push service");
            this.f54521d = true;
        }
    }

    /* renamed from: a */
    public static C17119a m19513a(Context context) {
        if (f54515a == null) {
            f54515a = new C17119a(context);
        }
        return f54515a;
    }

    /* renamed from: a */
    private String m19495a(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        int i = 1;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append(entry.getKey());
            sb.append(C16737c.f52579I);
            sb.append(entry.getValue());
            if (i < map.size()) {
                sb.append(C16737c.f52602r);
            }
            i++;
        }
        return sb.toString();
    }

    /* renamed from: a */
    private Map<String, String> m19496a(List<NameValuePair> list) {
        HashMap hashMap = new HashMap();
        if (list != null && list.size() > 0) {
            for (NameValuePair nameValuePair : list) {
                if (nameValuePair != null) {
                    hashMap.put(nameValuePair.getName(), nameValuePair.getValue());
                }
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    private void m19511a(Intent intent, String str, String str2, String str3, String str4, String str5, boolean z, Map<String, String> map, Map<String, String> map2) {
        intent.putExtra(AbstractC17120aa.f54551p, str);
        intent.putExtra(AbstractC17120aa.f54554s, str2);
        intent.putExtra(AbstractC17120aa.f54556u, str3);
        intent.putExtra(AbstractC17120aa.f54558w, str5);
        intent.putExtra(AbstractC17120aa.f54557v, str4);
        intent.putExtra(AbstractC17120aa.f54559x, z);
        intent.putExtra(AbstractC17120aa.f54528D, f54516e);
        intent.putExtra(AbstractC17120aa.f54532H, this.f54520c);
        if (map != null && map.size() > 0) {
            String a = m19495a(map);
            if (!TextUtils.isEmpty(a)) {
                intent.putExtra(AbstractC17120aa.f54560y, a);
            }
        }
        if (map2 != null && map2.size() > 0) {
            String a2 = m19495a(map2);
            if (!TextUtils.isEmpty(a2)) {
                intent.putExtra(AbstractC17120aa.f54561z, a2);
            }
        }
    }

    /* renamed from: b */
    private synchronized void m19491b(Intent intent) {
        if (this.f54523i) {
            Message c = m19485c(intent);
            if (this.f54522h.size() >= 50) {
                this.f54522h.remove(0);
            }
            this.f54522h.add(c);
            return;
        }
        if (this.f54524j == null) {
            Context context = this.f54519b;
            ServiceConnectionC17131aj ajVar = new ServiceConnectionC17131aj(this);
            Context context2 = this.f54519b;
            context.bindService(intent, ajVar, 1);
            this.f54523i = true;
            this.f54522h.clear();
            this.f54522h.add(m19485c(intent));
        } else {
            try {
                this.f54524j.send(m19485c(intent));
            } catch (RemoteException unused) {
                this.f54524j = null;
                this.f54523i = false;
            }
        }
    }

    /* renamed from: b */
    public static void m19489b(String str) {
        f54516e = str;
    }

    /* renamed from: c */
    private Message m19485c(Intent intent) {
        Message obtain = Message.obtain();
        obtain.what = 17;
        obtain.obj = intent;
        return obtain;
    }

    /* renamed from: c */
    public static String m19486c() {
        return f54516e;
    }

    /* renamed from: e */
    private boolean m19482e() {
        if (C16915e.f53126f) {
            return false;
        }
        try {
            PackageInfo packageInfo = this.f54519b.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4);
            if (packageInfo == null) {
                return false;
            }
            return packageInfo.versionCode >= 104;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: f */
    private String m19481f() {
        try {
            return this.f54519b.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4).versionCode >= 106 ? "com.xiaomi.push.service.XMPushService" : "com.xiaomi.xmsf.push.service.XMPushService";
        } catch (Exception unused) {
            return "com.xiaomi.xmsf.push.service.XMPushService";
        }
    }

    /* renamed from: g */
    private Intent m19480g() {
        if (m19514a()) {
            Intent intent = new Intent();
            intent.setPackage("com.xiaomi.xmsf");
            intent.setClassName("com.xiaomi.xmsf", m19481f());
            intent.putExtra(AbstractC17120aa.f54525A, this.f54519b.getPackageName());
            m19479h();
            return intent;
        }
        Intent intent2 = new Intent(this.f54519b, XMPushService.class);
        intent2.putExtra(AbstractC17120aa.f54525A, this.f54519b.getPackageName());
        m19478i();
        return intent2;
    }

    /* renamed from: h */
    private void m19479h() {
        this.f54519b.getPackageManager().setComponentEnabledSetting(new ComponentName(this.f54519b, XMPushService.class), 2, 1);
    }

    /* renamed from: i */
    private void m19478i() {
        this.f54519b.getPackageManager().setComponentEnabledSetting(new ComponentName(this.f54519b, XMPushService.class), 1, 1);
    }

    /* renamed from: a */
    public int m19501a(String str, String str2, String str3, String str4, String str5, Map<String, String> map, Map<String, String> map2, boolean z) {
        Intent g = m19480g();
        g.setAction(AbstractC17120aa.f54539d);
        m19511a(g, str, str2, str3, str4, str5, z, map, map2);
        m19512a(g);
        return 0;
    }

    @Deprecated
    /* renamed from: a */
    public int m19500a(String str, String str2, String str3, String str4, String str5, boolean z, List<NameValuePair> list, List<NameValuePair> list2) {
        return m19501a(str, str2, str3, str4, str5, m19496a(list), m19496a(list2), z);
    }

    /* renamed from: a */
    public void m19510a(Messenger messenger) {
        this.f54520c = messenger;
    }

    @Deprecated
    /* renamed from: a */
    public void m19498a(String str, List<NameValuePair> list, List<NameValuePair> list2) {
        m19497a(str, m19496a(list), m19496a(list2));
    }

    /* renamed from: a */
    public void m19497a(String str, Map<String, String> map, Map<String, String> map2) {
        Intent g = m19480g();
        g.setAction(AbstractC17120aa.f54547l);
        if (map != null) {
            String a = m19495a(map);
            if (!TextUtils.isEmpty(a)) {
                g.putExtra(AbstractC17120aa.f54560y, a);
            }
        }
        if (map2 != null) {
            String a2 = m19495a(map2);
            if (!TextUtils.isEmpty(a2)) {
                g.putExtra(AbstractC17120aa.f54561z, a2);
            }
        }
        g.putExtra(AbstractC17120aa.f54554s, str);
        m19512a(g);
    }

    /* renamed from: a */
    public boolean m19514a() {
        return this.f54521d;
    }

    /* renamed from: a */
    public boolean m19512a(Intent intent) {
        try {
            if (C17063it.m19711a() || Build.VERSION.SDK_INT < 26) {
                this.f54519b.startService(intent);
                return true;
            }
            m19491b(intent);
            return true;
        } catch (Exception e) {
            AbstractC16662c.m22020a(e);
            return false;
        }
    }

    /* renamed from: a */
    public boolean m19509a(C16956fh fhVar) {
        if (!C16790am.m21398c(this.f54519b)) {
            return false;
        }
        Intent g = m19480g();
        Bundle b = fhVar.mo20430b();
        if (b == null) {
            return false;
        }
        AbstractC16662c.m22015c("SEND:" + fhVar.mo20429c());
        g.setAction(AbstractC17120aa.f54541f);
        g.putExtra(AbstractC17120aa.f54528D, f54516e);
        g.putExtra("ext_packet", b);
        return m19512a(g);
    }

    /* renamed from: a */
    public boolean m19508a(C16958fi fiVar, boolean z) {
        if (!C16790am.m21398c(this.f54519b)) {
            return false;
        }
        Intent g = m19480g();
        String a = C16910dw.m20749a();
        if (!TextUtils.isEmpty(a)) {
            String[] strArr = null;
            C16955fg fgVar = new C16955fg(C16398a.f51320o, null, strArr, strArr);
            C16955fg fgVar2 = new C16955fg("sent", null, strArr, strArr);
            fgVar2.m20560b(a);
            fgVar.m20565a(fgVar2);
            fiVar.m20532a(fgVar);
        }
        Bundle b = fiVar.mo20430b();
        if (b == null) {
            return false;
        }
        AbstractC16662c.m22015c("SEND:" + fiVar.mo20429c());
        g.setAction(AbstractC17120aa.f54540e);
        g.putExtra(AbstractC17120aa.f54528D, f54516e);
        g.putExtra("ext_packet", b);
        g.putExtra("ext_encrypt", z);
        return m19512a(g);
    }

    /* renamed from: a */
    public boolean m19507a(C16985ge geVar) {
        if (!C16790am.m21398c(this.f54519b)) {
            return false;
        }
        Intent g = m19480g();
        Bundle b = geVar.mo20430b();
        if (b == null) {
            return false;
        }
        AbstractC16662c.m22015c("SEND:" + geVar.mo20429c());
        g.setAction(AbstractC17120aa.f54543h);
        g.putExtra(AbstractC17120aa.f54528D, f54516e);
        g.putExtra("ext_packet", b);
        return m19512a(g);
    }

    /* renamed from: a */
    public boolean m19503a(String str) {
        Intent g = m19480g();
        g.setAction(AbstractC17120aa.f54544i);
        g.putExtra(AbstractC17120aa.f54554s, str);
        return m19512a(g);
    }

    /* renamed from: a */
    public boolean m19502a(String str, String str2) {
        Intent g = m19480g();
        g.setAction(AbstractC17120aa.f54544i);
        g.putExtra(AbstractC17120aa.f54554s, str);
        g.putExtra(AbstractC17120aa.f54551p, str2);
        return m19512a(g);
    }

    /* renamed from: a */
    public boolean m19499a(String str, String str2, String str3, String str4, String str5, boolean z, Map<String, String> map, Map<String, String> map2) {
        Intent g = m19480g();
        g.setAction(AbstractC17120aa.f54545j);
        m19511a(g, str, str2, str3, str4, str5, z, map, map2);
        return m19512a(g);
    }

    /* renamed from: a */
    public boolean m19494a(byte[] bArr, String str, String str2) {
        String str3;
        if (!C16790am.m21398c(this.f54519b) || bArr == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            AbstractC16662c.m22023a("Failed to send message: message|userId|chid may be empty, or the network is unavailable.");
            return false;
        }
        Intent g = m19480g();
        if (bArr == null) {
            return false;
        }
        g.setAction(AbstractC17120aa.f54540e);
        g.putExtra(AbstractC17120aa.f54528D, f54516e);
        g.putExtra("ext_raw_packet", bArr);
        int indexOf = str.indexOf("@");
        String str4 = null;
        String substring = indexOf != -1 ? str.substring(0, indexOf) : null;
        int lastIndexOf = str.lastIndexOf("/");
        if (lastIndexOf != -1) {
            str4 = str.substring(indexOf + 1, lastIndexOf);
            str3 = str.substring(lastIndexOf + 1);
        } else {
            str3 = null;
        }
        g.putExtra(AbstractC17120aa.f54551p, substring);
        g.putExtra(AbstractC17120aa.f54552q, str4);
        g.putExtra(AbstractC17120aa.f54553r, str3);
        StringBuilder sb = new StringBuilder();
        sb.append(f54517f);
        long j = f54518g;
        f54518g = 1 + j;
        sb.append(j);
        String sb2 = sb.toString();
        g.putExtra("ext_pkt_id", sb2);
        g.putExtra("ext_chid", str2);
        AbstractC16662c.m22011f("SEND: chid=" + str2 + ", packetId=" + sb2);
        return m19512a(g);
    }

    /* renamed from: a */
    public boolean m19493a(C16958fi[] fiVarArr, boolean z) {
        if (!C16790am.m21398c(this.f54519b)) {
            return false;
        }
        Intent g = m19480g();
        Bundle[] bundleArr = new Bundle[fiVarArr.length];
        for (int i = 0; i < fiVarArr.length; i++) {
            String a = C16910dw.m20749a();
            if (!TextUtils.isEmpty(a)) {
                String[] strArr = null;
                C16955fg fgVar = new C16955fg(C16398a.f51320o, null, strArr, strArr);
                C16955fg fgVar2 = new C16955fg("sent", null, strArr, strArr);
                fgVar2.m20560b(a);
                fgVar.m20565a(fgVar2);
                fiVarArr[i].m20532a(fgVar);
            }
            AbstractC16662c.m22015c("SEND:" + fiVarArr[i].mo20429c());
            bundleArr[i] = fiVarArr[i].mo20430b();
        }
        if (bundleArr.length <= 0) {
            return false;
        }
        g.setAction(AbstractC17120aa.f54542g);
        g.putExtra(AbstractC17120aa.f54528D, f54516e);
        g.putExtra("ext_packets", bundleArr);
        g.putExtra("ext_encrypt", z);
        return m19512a(g);
    }

    /* renamed from: b */
    public void m19487b(String str, String str2, String str3, String str4, String str5, boolean z, Map<String, String> map, Map<String, String> map2) {
        Intent g = m19480g();
        g.setAction(AbstractC17120aa.f54546k);
        m19511a(g, str, str2, str3, str4, str5, z, map, map2);
        m19512a(g);
    }

    /* renamed from: b */
    public boolean m19492b() {
        Intent g = m19480g();
        g.setAction(AbstractC17120aa.f54544i);
        return m19512a(g);
    }

    @Deprecated
    /* renamed from: b */
    public boolean m19488b(String str, String str2, String str3, String str4, String str5, boolean z, List<NameValuePair> list, List<NameValuePair> list2) {
        return m19499a(str, str2, str3, str4, str5, z, m19496a(list), m19496a(list2));
    }

    @Deprecated
    /* renamed from: c */
    public void m19484c(String str, String str2, String str3, String str4, String str5, boolean z, List<NameValuePair> list, List<NameValuePair> list2) {
        m19487b(str, str2, str3, str4, str5, z, m19496a(list), m19496a(list2));
    }

    /* renamed from: d */
    public void m19483d() {
        Intent g = m19480g();
        g.setAction("com.xiaomi.push.check_alive");
        m19512a(g);
    }
}

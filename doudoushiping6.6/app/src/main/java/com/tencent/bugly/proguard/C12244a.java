package com.tencent.bugly.proguard;

import android.content.Context;
import android.text.TextUtils;
import com.p137d.p138a.p140b.C4332g;
import com.tencent.bugly.AbstractC12197a;
import com.tencent.bugly.C12198b;
import com.tencent.bugly.crashreport.biz.UserInfoBean;
import com.tencent.bugly.crashreport.common.info.C12213a;
import com.tencent.bugly.crashreport.common.info.C12214b;
import com.tencent.bugly.crashreport.common.strategy.C12216a;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.xiaomi.mipush.sdk.C16737c;
import java.lang.reflect.Array;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: com.tencent.bugly.proguard.a */
/* loaded from: classes5.dex */
public class C12244a {

    /* renamed from: e */
    private static Proxy f41697e;

    /* renamed from: a */
    protected HashMap<String, HashMap<String, byte[]>> f41698a = new HashMap<>();

    /* renamed from: d */
    private HashMap<String, Object> f41701d = new HashMap<>();

    /* renamed from: b */
    protected String f41699b = "GBK";

    /* renamed from: c */
    C12273i f41700c = new C12273i();

    /* renamed from: a */
    public static AbstractC12254aj m30785a(int i) {
        if (i == 1) {
            return new C12253ai();
        }
        if (i == 3) {
            return new C12252ah();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C12244a() {
        new HashMap();
    }

    /* renamed from: a */
    public static void m30780a(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            f41697e = null;
        } else {
            f41697e = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(str, i));
        }
    }

    /* renamed from: a */
    public static void m30779a(InetAddress inetAddress, int i) {
        if (inetAddress == null) {
            f41697e = null;
        } else {
            f41697e = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(inetAddress, i));
        }
    }

    /* renamed from: a */
    public void mo30750a(String str) {
        this.f41699b = str;
    }

    /* renamed from: b */
    public static Proxy m30773b() {
        return f41697e;
    }

    /* renamed from: a */
    public static C12264at m30783a(UserInfoBean userInfoBean) {
        if (userInfoBean == null) {
            return null;
        }
        C12264at atVar = new C12264at();
        atVar.f41811a = userInfoBean.f41333e;
        atVar.f41815e = userInfoBean.f41338j;
        atVar.f41814d = userInfoBean.f41331c;
        atVar.f41813c = userInfoBean.f41332d;
        atVar.f41817g = C12213a.m30989b().m30972i();
        atVar.f41818h = userInfoBean.f41343o == 1;
        int i = userInfoBean.f41330b;
        if (i == 1) {
            atVar.f41812b = (byte) 1;
        } else if (i == 2) {
            atVar.f41812b = (byte) 4;
        } else if (i == 3) {
            atVar.f41812b = (byte) 2;
        } else if (i == 4) {
            atVar.f41812b = (byte) 3;
        } else if (userInfoBean.f41330b < 10 || userInfoBean.f41330b >= 20) {
            C12296x.m30569e("unknown uinfo type %d ", Integer.valueOf(userInfoBean.f41330b));
            return null;
        } else {
            atVar.f41812b = (byte) userInfoBean.f41330b;
        }
        atVar.f41816f = new HashMap();
        if (userInfoBean.f41344p >= 0) {
            Map<String, String> map = atVar.f41816f;
            StringBuilder sb = new StringBuilder();
            sb.append(userInfoBean.f41344p);
            map.put("C01", sb.toString());
        }
        if (userInfoBean.f41345q >= 0) {
            Map<String, String> map2 = atVar.f41816f;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(userInfoBean.f41345q);
            map2.put("C02", sb2.toString());
        }
        if (userInfoBean.f41346r != null && userInfoBean.f41346r.size() > 0) {
            for (Map.Entry<String, String> entry : userInfoBean.f41346r.entrySet()) {
                Map<String, String> map3 = atVar.f41816f;
                map3.put("C03_" + entry.getKey(), entry.getValue());
            }
        }
        if (userInfoBean.f41347s != null && userInfoBean.f41347s.size() > 0) {
            for (Map.Entry<String, String> entry2 : userInfoBean.f41347s.entrySet()) {
                Map<String, String> map4 = atVar.f41816f;
                map4.put("C04_" + entry2.getKey(), entry2.getValue());
            }
        }
        Map<String, String> map5 = atVar.f41816f;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(!userInfoBean.f41340l);
        map5.put("A36", sb3.toString());
        Map<String, String> map6 = atVar.f41816f;
        StringBuilder sb4 = new StringBuilder();
        sb4.append(userInfoBean.f41335g);
        map6.put("F02", sb4.toString());
        Map<String, String> map7 = atVar.f41816f;
        StringBuilder sb5 = new StringBuilder();
        sb5.append(userInfoBean.f41336h);
        map7.put("F03", sb5.toString());
        Map<String, String> map8 = atVar.f41816f;
        map8.put("F04", userInfoBean.f41338j);
        Map<String, String> map9 = atVar.f41816f;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(userInfoBean.f41337i);
        map9.put("F05", sb6.toString());
        Map<String, String> map10 = atVar.f41816f;
        map10.put("F06", userInfoBean.f41341m);
        Map<String, String> map11 = atVar.f41816f;
        StringBuilder sb7 = new StringBuilder();
        sb7.append(userInfoBean.f41339k);
        map11.put("F10", sb7.toString());
        C12296x.m30571c("summary type %d vm:%d", Byte.valueOf(atVar.f41812b), Integer.valueOf(atVar.f41816f.size()));
        return atVar;
    }

    /* renamed from: a */
    public static String m30778a(ArrayList<String> arrayList) {
        int i;
        int i2;
        int i3;
        StringBuffer stringBuffer = new StringBuffer();
        int i4 = 0;
        while (true) {
            String str = "map";
            if (i4 < arrayList.size()) {
                String str2 = arrayList.get(i4);
                if (str2.equals("java.lang.Integer") || str2.equals("int")) {
                    str = "int32";
                } else if (str2.equals("java.lang.Boolean") || str2.equals("boolean")) {
                    str = "bool";
                } else if (str2.equals("java.lang.Byte") || str2.equals("byte")) {
                    str = "char";
                } else if (str2.equals("java.lang.Double") || str2.equals("double")) {
                    str = "double";
                } else if (str2.equals("java.lang.Float") || str2.equals("float")) {
                    str = "float";
                } else if (str2.equals("java.lang.Long") || str2.equals("long")) {
                    str = "int64";
                } else if (str2.equals("java.lang.Short") || str2.equals("short")) {
                    str = "short";
                } else if (str2.equals("java.lang.Character")) {
                    throw new IllegalArgumentException("can not support java.lang.Character");
                } else if (str2.equals("java.lang.String")) {
                    str = "string";
                } else if (str2.equals("java.util.List")) {
                    str = "list";
                } else if (!str2.equals("java.util.Map")) {
                    str = str2;
                }
                arrayList.set(i4, str);
                i4++;
            } else {
                Collections.reverse(arrayList);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    String str3 = arrayList.get(i5);
                    if (str3.equals("list")) {
                        arrayList.set(i5 - 1, "<" + arrayList.get(i3));
                        arrayList.set(0, arrayList.get(0) + ">");
                    } else if (str3.equals(str)) {
                        arrayList.set(i5 - 1, "<" + arrayList.get(i2) + C16737c.f52602r);
                        arrayList.set(0, arrayList.get(0) + ">");
                    } else if (str3.equals("Array")) {
                        arrayList.set(i5 - 1, "<" + arrayList.get(i));
                        arrayList.set(0, arrayList.get(0) + ">");
                    }
                }
                Collections.reverse(arrayList);
                Iterator<String> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    stringBuffer.append(it2.next());
                }
                return stringBuffer.toString();
            }
        }
    }

    /* renamed from: a */
    public <T> void mo30747a(String str, T t) {
        if (str == null) {
            throw new IllegalArgumentException("put key can not is null");
        } else if (t == null) {
            throw new IllegalArgumentException("put value can not is null");
        } else if (!(t instanceof Set)) {
            C12275j jVar = new C12275j();
            jVar.m30694a(this.f41699b);
            jVar.m30695a(t, 0);
            byte[] a = C12277l.m30679a(jVar.m30701a());
            HashMap<String, byte[]> hashMap = new HashMap<>(1);
            ArrayList<String> arrayList = new ArrayList<>(1);
            m30777a(arrayList, t);
            hashMap.put(m30778a(arrayList), a);
            this.f41701d.remove(str);
            this.f41698a.put(str, hashMap);
        } else {
            throw new IllegalArgumentException("can not support Set");
        }
    }

    /* renamed from: a */
    public static C12265au m30776a(List<UserInfoBean> list, int i) {
        C12213a b;
        if (list == null || list.size() == 0 || (b = C12213a.m30989b()) == null) {
            return null;
        }
        b.m30961t();
        C12265au auVar = new C12265au();
        auVar.f41822b = b.f41437d;
        auVar.f41823c = b.m30973h();
        ArrayList<C12264at> arrayList = new ArrayList<>();
        for (UserInfoBean userInfoBean : list) {
            C12264at a = m30783a(userInfoBean);
            if (a != null) {
                arrayList.add(a);
            }
        }
        auVar.f41824d = arrayList;
        auVar.f41825e = new HashMap();
        Map<String, String> map = auVar.f41825e;
        map.put("A7", b.f41440g);
        Map<String, String> map2 = auVar.f41825e;
        map2.put("A6", b.m30962s());
        Map<String, String> map3 = auVar.f41825e;
        map3.put("A5", b.m30963r());
        Map<String, String> map4 = auVar.f41825e;
        StringBuilder sb = new StringBuilder();
        sb.append(b.m30965p());
        map4.put("A2", sb.toString());
        Map<String, String> map5 = auVar.f41825e;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(b.m30965p());
        map5.put("A1", sb2.toString());
        Map<String, String> map6 = auVar.f41825e;
        map6.put("A24", b.f41442i);
        Map<String, String> map7 = auVar.f41825e;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(b.m30964q());
        map7.put("A17", sb3.toString());
        Map<String, String> map8 = auVar.f41825e;
        map8.put("A15", b.m30958w());
        Map<String, String> map9 = auVar.f41825e;
        StringBuilder sb4 = new StringBuilder();
        sb4.append(b.m30957x());
        map9.put("A13", sb4.toString());
        Map<String, String> map10 = auVar.f41825e;
        map10.put("F08", b.f41456w);
        Map<String, String> map11 = auVar.f41825e;
        map11.put("F09", b.f41457x);
        Map<String, String> G = b.m31009G();
        if (G != null && G.size() > 0) {
            for (Map.Entry<String, String> entry : G.entrySet()) {
                Map<String, String> map12 = auVar.f41825e;
                map12.put("C04_" + entry.getKey(), entry.getValue());
            }
        }
        if (i == 1) {
            auVar.f41821a = (byte) 1;
        } else if (i != 2) {
            C12296x.m30569e("unknown up type %d ", Integer.valueOf(i));
            return null;
        } else {
            auVar.f41821a = (byte) 2;
        }
        return auVar;
    }

    /* renamed from: a */
    public static <T extends AbstractC12276k> T m30775a(byte[] bArr, Class<T> cls) {
        if (bArr != null && bArr.length > 0) {
            try {
                T newInstance = cls.newInstance();
                C12273i iVar = new C12273i(bArr);
                iVar.m30716a("utf-8");
                newInstance.mo30685a(iVar);
                return newInstance;
            } catch (Throwable th) {
                if (!C12296x.m30572b(th)) {
                    th.printStackTrace();
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public static C12260ap m30784a(Context context, int i, byte[] bArr) {
        C12213a b = C12213a.m30989b();
        StrategyBean c = C12216a.m30917a().m30907c();
        if (b == null || c == null) {
            C12296x.m30569e("Can not create request pkg for parameters is invalid.", new Object[0]);
            return null;
        }
        try {
            C12260ap apVar = new C12260ap();
            synchronized (b) {
                apVar.f41759a = 1;
                apVar.f41760b = b.m30977f();
                apVar.f41761c = b.f41436c;
                apVar.f41762d = b.f41444k;
                apVar.f41763e = b.f41446m;
                apVar.f41764f = b.f41439f;
                apVar.f41765g = i;
                apVar.f41766h = bArr == null ? "".getBytes() : bArr;
                apVar.f41767i = b.f41441h;
                apVar.f41768j = b.f41442i;
                apVar.f41769k = new HashMap();
                apVar.f41770l = b.m30979e();
                apVar.f41771m = c.f41480p;
                apVar.f41773o = b.m30973h();
                apVar.f41774p = C12214b.m30948c(context);
                apVar.f41775q = System.currentTimeMillis();
                apVar.f41776r = b.m30970k();
                apVar.f41777s = b.m30971j();
                apVar.f41778t = b.m30968m();
                apVar.f41779u = b.m30969l();
                apVar.f41780v = b.m30967n();
                apVar.f41781w = apVar.f41774p;
                b.getClass();
                apVar.f41772n = "com.tencent.bugly";
                Map<String, String> map = apVar.f41769k;
                map.put("A26", b.m30956y());
                Map<String, String> map2 = apVar.f41769k;
                map2.put("A60", b.m30955z());
                Map<String, String> map3 = apVar.f41769k;
                map3.put("A61", b.m31015A());
                Map<String, String> map4 = apVar.f41769k;
                StringBuilder sb = new StringBuilder();
                sb.append(b.m30998R());
                map4.put("A62", sb.toString());
                Map<String, String> map5 = apVar.f41769k;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(b.m30997S());
                map5.put("A63", sb2.toString());
                Map<String, String> map6 = apVar.f41769k;
                StringBuilder sb3 = new StringBuilder();
                sb3.append(b.f41382B);
                map6.put("F11", sb3.toString());
                Map<String, String> map7 = apVar.f41769k;
                StringBuilder sb4 = new StringBuilder();
                sb4.append(b.f41381A);
                map7.put("F12", sb4.toString());
                Map<String, String> map8 = apVar.f41769k;
                map8.put("G1", b.m30960u());
                Map<String, String> map9 = apVar.f41769k;
                map9.put("A64", b.m30996T());
                if (b.f41384D) {
                    Map<String, String> map10 = apVar.f41769k;
                    map10.put("G2", b.m31004L());
                    Map<String, String> map11 = apVar.f41769k;
                    map11.put("G3", b.m31003M());
                    Map<String, String> map12 = apVar.f41769k;
                    map12.put("G4", b.m31002N());
                    Map<String, String> map13 = apVar.f41769k;
                    map13.put("G5", b.m31001O());
                    Map<String, String> map14 = apVar.f41769k;
                    map14.put("G6", b.m31000P());
                    Map<String, String> map15 = apVar.f41769k;
                    map15.put("G7", Long.toString(b.m30999Q()));
                }
                Map<String, String> map16 = apVar.f41769k;
                map16.put("D3", b.f41445l);
                if (C12198b.f41322b != null) {
                    for (AbstractC12197a aVar : C12198b.f41322b) {
                        if (!(aVar.versionKey == null || aVar.version == null)) {
                            apVar.f41769k.put(aVar.versionKey, aVar.version);
                        }
                    }
                }
                apVar.f41769k.put("G15", C12300z.m30514b("G15", ""));
                apVar.f41769k.put("D4", C12300z.m30514b("D4", "0"));
            }
            C12289u a = C12289u.m30621a();
            if (!(a == null || a.f41908a || bArr == null)) {
                apVar.f41766h = C12300z.m30524a(apVar.f41766h, 2, 1, c.f41485u);
                if (apVar.f41766h == null) {
                    C12296x.m30569e("reqPkg sbuffer error!", new Object[0]);
                    return null;
                }
            }
            Map<String, String> F = b.m31010F();
            if (F != null) {
                for (Map.Entry<String, String> entry : F.entrySet()) {
                    apVar.f41769k.put(entry.getKey(), entry.getValue());
                }
            }
            return apVar;
        } catch (Throwable th) {
            if (!C12296x.m30572b(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* renamed from: a */
    private void m30777a(ArrayList<String> arrayList, Object obj) {
        if (obj.getClass().isArray()) {
            if (!obj.getClass().getComponentType().toString().equals("byte")) {
                throw new IllegalArgumentException("only byte[] is supported");
            } else if (Array.getLength(obj) > 0) {
                arrayList.add("java.util.List");
                m30777a(arrayList, Array.get(obj, 0));
            } else {
                arrayList.add("Array");
                arrayList.add("?");
            }
        } else if (obj instanceof Array) {
            throw new IllegalArgumentException("can not support Array, please use List");
        } else if (obj instanceof List) {
            arrayList.add("java.util.List");
            List list = (List) obj;
            if (list.size() > 0) {
                m30777a(arrayList, list.get(0));
            } else {
                arrayList.add("?");
            }
        } else if (obj instanceof Map) {
            arrayList.add("java.util.Map");
            Map map = (Map) obj;
            if (map.size() > 0) {
                Object next = map.keySet().iterator().next();
                Object obj2 = map.get(next);
                arrayList.add(next.getClass().getName());
                m30777a(arrayList, obj2);
                return;
            }
            arrayList.add("?");
            arrayList.add("?");
        } else {
            arrayList.add(obj.getClass().getName());
        }
    }

    /* renamed from: a */
    public byte[] mo30748a() {
        C12275j jVar = new C12275j(0);
        jVar.m30694a(this.f41699b);
        jVar.m30691a((Map) this.f41698a, 0);
        return C12277l.m30679a(jVar.m30701a());
    }

    /* renamed from: a */
    public void mo30746a(byte[] bArr) {
        this.f41700c.m30712a(bArr);
        this.f41700c.m30716a(this.f41699b);
        HashMap hashMap = new HashMap(1);
        HashMap hashMap2 = new HashMap(1);
        hashMap2.put("", new byte[0]);
        hashMap.put("", hashMap2);
        this.f41698a = this.f41700c.m30715a((Map) hashMap, 0, false);
    }

    /* renamed from: a */
    public static byte[] m30781a(Object obj) {
        try {
            C12268d dVar = new C12268d();
            dVar.mo30743c();
            dVar.mo30750a("utf-8");
            dVar.m30745b(1);
            dVar.m30744b("RqdServer");
            dVar.m30742c(C4332g.f12696a);
            dVar.mo30747a("detail", (String) obj);
            return dVar.mo30748a();
        } catch (Throwable th) {
            if (C12296x.m30572b(th)) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static C12261aq m30774a(byte[] bArr, boolean z) {
        C12261aq aqVar;
        if (bArr != null) {
            try {
                C12268d dVar = new C12268d();
                dVar.mo30743c();
                dVar.mo30750a("utf-8");
                dVar.mo30746a(bArr);
                Object b = dVar.m30749b("detail", new C12261aq());
                if (C12261aq.class.isInstance(b)) {
                    aqVar = (C12261aq) C12261aq.class.cast(b);
                } else {
                    aqVar = null;
                }
                if (!z && aqVar != null && aqVar.f41787c != null && aqVar.f41787c.length > 0) {
                    C12296x.m30571c("resp buf %d", Integer.valueOf(aqVar.f41787c.length));
                    aqVar.f41787c = C12300z.m30510b(aqVar.f41787c, 2, 1, StrategyBean.f41468d);
                    if (aqVar.f41787c == null) {
                        C12296x.m30569e("resp sbuffer error!", new Object[0]);
                        return null;
                    }
                }
                return aqVar;
            } catch (Throwable th) {
                if (!C12296x.m30572b(th)) {
                    th.printStackTrace();
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public static byte[] m30782a(AbstractC12276k kVar) {
        try {
            C12275j jVar = new C12275j();
            jVar.m30694a("utf-8");
            kVar.mo30684a(jVar);
            return jVar.m30687b();
        } catch (Throwable th) {
            if (C12296x.m30572b(th)) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }
}

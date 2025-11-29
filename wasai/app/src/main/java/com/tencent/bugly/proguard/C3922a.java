package com.tencent.bugly.proguard;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.bugly.AbstractC3873a;
import com.tencent.bugly.C3874b;
import com.tencent.bugly.crashreport.biz.UserInfoBean;
import com.tencent.bugly.crashreport.common.info.C3888a;
import com.tencent.bugly.crashreport.common.info.C3889b;
import com.tencent.bugly.crashreport.common.strategy.C3891a;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.qcloud.tim.uikit.utils.TUIKitConstants;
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

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.proguard.a */
/* loaded from: classes.dex */
public class C3922a {

    /* renamed from: e */
    private static Proxy f18363e;

    /* renamed from: a */
    protected HashMap<String, HashMap<String, byte[]>> f18364a = new HashMap<>();

    /* renamed from: d */
    private HashMap<String, Object> f18367d = new HashMap<>();

    /* renamed from: b */
    protected String f18365b = "GBK";

    /* renamed from: c */
    C3948i f18366c = new C3948i();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3922a() {
        new HashMap();
    }

    /* renamed from: a */
    public static void m6053a(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            f18363e = null;
        } else {
            f18363e = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(str, i));
        }
    }

    /* renamed from: a */
    public static void m6052a(InetAddress inetAddress, int i) {
        if (inetAddress == null) {
            f18363e = null;
        } else {
            f18363e = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(inetAddress, i));
        }
    }

    /* renamed from: a */
    public void mo6026a(String str) {
        this.f18365b = str;
    }

    /* renamed from: b */
    public static Proxy m6047b() {
        return f18363e;
    }

    /* renamed from: a */
    public static C3939aq m6056a(UserInfoBean userInfoBean) {
        if (userInfoBean == null) {
            return null;
        }
        C3939aq aqVar = new C3939aq();
        aqVar.f18476a = userInfoBean.f18011e;
        aqVar.f18480e = userInfoBean.f18016j;
        aqVar.f18479d = userInfoBean.f18009c;
        aqVar.f18478c = userInfoBean.f18010d;
        aqVar.f18482g = userInfoBean.f18021o == 1;
        switch (userInfoBean.f18008b) {
            case 1:
                aqVar.f18477b = (byte) 1;
                break;
            case 2:
                aqVar.f18477b = (byte) 4;
                break;
            case 3:
                aqVar.f18477b = (byte) 2;
                break;
            case 4:
                aqVar.f18477b = (byte) 3;
                break;
            default:
                if (userInfoBean.f18008b >= 10 && userInfoBean.f18008b < 20) {
                    aqVar.f18477b = (byte) userInfoBean.f18008b;
                    break;
                } else {
                    C3971x.m5864e("unknown uinfo type %d ", Integer.valueOf(userInfoBean.f18008b));
                    return null;
                }
        }
        aqVar.f18481f = new HashMap();
        if (userInfoBean.f18022p >= 0) {
            Map<String, String> map = aqVar.f18481f;
            StringBuilder sb = new StringBuilder();
            sb.append(userInfoBean.f18022p);
            map.put("C01", sb.toString());
        }
        if (userInfoBean.f18023q >= 0) {
            Map<String, String> map2 = aqVar.f18481f;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(userInfoBean.f18023q);
            map2.put("C02", sb2.toString());
        }
        if (userInfoBean.f18024r != null && userInfoBean.f18024r.size() > 0) {
            for (Map.Entry<String, String> entry : userInfoBean.f18024r.entrySet()) {
                Map<String, String> map3 = aqVar.f18481f;
                map3.put("C03_" + entry.getKey(), entry.getValue());
            }
        }
        if (userInfoBean.f18025s != null && userInfoBean.f18025s.size() > 0) {
            for (Map.Entry<String, String> entry2 : userInfoBean.f18025s.entrySet()) {
                Map<String, String> map4 = aqVar.f18481f;
                map4.put("C04_" + entry2.getKey(), entry2.getValue());
            }
        }
        Map<String, String> map5 = aqVar.f18481f;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(!userInfoBean.f18018l);
        map5.put("A36", sb3.toString());
        Map<String, String> map6 = aqVar.f18481f;
        StringBuilder sb4 = new StringBuilder();
        sb4.append(userInfoBean.f18013g);
        map6.put("F02", sb4.toString());
        Map<String, String> map7 = aqVar.f18481f;
        StringBuilder sb5 = new StringBuilder();
        sb5.append(userInfoBean.f18014h);
        map7.put("F03", sb5.toString());
        Map<String, String> map8 = aqVar.f18481f;
        map8.put("F04", userInfoBean.f18016j);
        Map<String, String> map9 = aqVar.f18481f;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(userInfoBean.f18015i);
        map9.put("F05", sb6.toString());
        Map<String, String> map10 = aqVar.f18481f;
        map10.put("F06", userInfoBean.f18019m);
        Map<String, String> map11 = aqVar.f18481f;
        StringBuilder sb7 = new StringBuilder();
        sb7.append(userInfoBean.f18017k);
        map11.put("F10", sb7.toString());
        C3971x.m5866c("summary type %d vm:%d", Byte.valueOf(aqVar.f18477b), Integer.valueOf(aqVar.f18481f.size()));
        return aqVar;
    }

    /* renamed from: a */
    public static String m6051a(ArrayList<String> arrayList) {
        int i;
        int i2;
        int i3;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            String str = arrayList.get(i4);
            if (str.equals("java.lang.Integer") || str.equals("int")) {
                str = "int32";
            } else if (str.equals("java.lang.Boolean") || str.equals("boolean")) {
                str = "bool";
            } else if (str.equals("java.lang.Byte") || str.equals("byte")) {
                str = "char";
            } else if (str.equals("java.lang.Double") || str.equals("double")) {
                str = "double";
            } else if (str.equals("java.lang.Float") || str.equals("float")) {
                str = "float";
            } else if (str.equals("java.lang.Long") || str.equals("long")) {
                str = "int64";
            } else if (str.equals("java.lang.Short") || str.equals("short")) {
                str = "short";
            } else if (str.equals("java.lang.Character")) {
                throw new IllegalArgumentException("can not support java.lang.Character");
            } else if (str.equals("java.lang.String")) {
                str = "string";
            } else if (str.equals("java.util.List")) {
                str = TUIKitConstants.Selection.LIST;
            } else if (str.equals("java.util.Map")) {
                str = "map";
            }
            arrayList.set(i4, str);
        }
        Collections.reverse(arrayList);
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            String str2 = arrayList.get(i5);
            if (str2.equals(TUIKitConstants.Selection.LIST)) {
                arrayList.set(i5 - 1, "<" + arrayList.get(i3));
                arrayList.set(0, arrayList.get(0) + ">");
            } else if (str2.equals("map")) {
                arrayList.set(i5 - 1, "<" + arrayList.get(i2) + ",");
                arrayList.set(0, arrayList.get(0) + ">");
            } else if (str2.equals("Array")) {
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

    /* renamed from: a */
    public <T> void mo6022a(String str, T t) {
        if (str == null) {
            throw new IllegalArgumentException("put key can not is null");
        } else if (t == null) {
            throw new IllegalArgumentException("put value can not is null");
        } else if (!(t instanceof Set)) {
            C3950j jVar = new C3950j();
            jVar.m5970a(this.f18365b);
            jVar.m5971a(t, 0);
            byte[] a = C3952l.m5955a(jVar.m5977a());
            HashMap<String, byte[]> hashMap = new HashMap<>(1);
            ArrayList<String> arrayList = new ArrayList<>(1);
            m6050a(arrayList, t);
            hashMap.put(m6051a(arrayList), a);
            this.f18367d.remove(str);
            this.f18364a.put(str, hashMap);
        } else {
            throw new IllegalArgumentException("can not support Set");
        }
    }

    /* renamed from: a */
    public static C3940ar m6049a(List<UserInfoBean> list, int i) {
        C3888a b;
        if (list == null || list.size() == 0 || (b = C3888a.m6258b()) == null) {
            return null;
        }
        b.m6233p();
        C3940ar arVar = new C3940ar();
        arVar.f18487b = b.f18102d;
        arVar.f18488c = b.m6242h();
        ArrayList<C3939aq> arrayList = new ArrayList<>();
        for (UserInfoBean userInfoBean : list) {
            C3939aq a = m6056a(userInfoBean);
            if (a != null) {
                arrayList.add(a);
            }
        }
        arVar.f18489d = arrayList;
        arVar.f18490e = new HashMap();
        Map<String, String> map = arVar.f18490e;
        map.put("A7", b.f18105g);
        Map<String, String> map2 = arVar.f18490e;
        map2.put("A6", b.m6234o());
        Map<String, String> map3 = arVar.f18490e;
        map3.put("A5", b.m6235n());
        Map<String, String> map4 = arVar.f18490e;
        StringBuilder sb = new StringBuilder();
        sb.append(b.m6237l());
        map4.put("A2", sb.toString());
        Map<String, String> map5 = arVar.f18490e;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(b.m6237l());
        map5.put("A1", sb2.toString());
        Map<String, String> map6 = arVar.f18490e;
        map6.put("A24", b.f18106h);
        Map<String, String> map7 = arVar.f18490e;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(b.m6236m());
        map7.put("A17", sb3.toString());
        Map<String, String> map8 = arVar.f18490e;
        map8.put("A15", b.m6231r());
        Map<String, String> map9 = arVar.f18490e;
        StringBuilder sb4 = new StringBuilder();
        sb4.append(b.m6230s());
        map9.put("A13", sb4.toString());
        Map<String, String> map10 = arVar.f18490e;
        map10.put("F08", b.f18120v);
        Map<String, String> map11 = arVar.f18490e;
        map11.put("F09", b.f18121w);
        Map<String, String> z = b.m6223z();
        if (z != null && z.size() > 0) {
            for (Map.Entry<String, String> entry : z.entrySet()) {
                Map<String, String> map12 = arVar.f18490e;
                map12.put("C04_" + entry.getKey(), entry.getValue());
            }
        }
        switch (i) {
            case 1:
                arVar.f18486a = (byte) 1;
                break;
            case 2:
                arVar.f18486a = (byte) 2;
                break;
            default:
                C3971x.m5864e("unknown up type %d ", Integer.valueOf(i));
                return null;
        }
        return arVar;
    }

    /* renamed from: a */
    public static <T extends AbstractC3951k> T m6048a(byte[] bArr, Class<T> cls) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        try {
            T newInstance = cls.newInstance();
            C3948i iVar = new C3948i(bArr);
            iVar.m5992a("utf-8");
            newInstance.mo5961a(iVar);
            return newInstance;
        } catch (Throwable th) {
            if (!C3971x.m5867b(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* renamed from: a */
    public static C3935am m6057a(Context context, int i, byte[] bArr) {
        C3888a b = C3888a.m6258b();
        StrategyBean c = C3891a.m6196a().m6186c();
        if (b == null || c == null) {
            C3971x.m5864e("Can not create request pkg for parameters is invalid.", new Object[0]);
            return null;
        }
        try {
            C3935am amVar = new C3935am();
            synchronized (b) {
                amVar.f18424a = 1;
                amVar.f18425b = b.m6246f();
                amVar.f18426c = b.f18101c;
                amVar.f18427d = b.f18108j;
                amVar.f18428e = b.f18110l;
                amVar.f18429f = b.f18104f;
                amVar.f18430g = i;
                if (bArr == null) {
                    bArr = "".getBytes();
                }
                amVar.f18431h = bArr;
                amVar.f18432i = b.m6240i();
                amVar.f18433j = b.f18106h;
                amVar.f18434k = new HashMap();
                amVar.f18435l = b.m6248e();
                amVar.f18436m = c.f18141n;
                amVar.f18438o = b.m6242h();
                amVar.f18439p = C3889b.m6218b(context);
                amVar.f18440q = System.currentTimeMillis();
                amVar.f18441r = b.m6239j();
                amVar.f18442s = b.m6242h();
                amVar.f18443t = amVar.f18439p;
                b.getClass();
                amVar.f18437n = "com.tencent.bugly";
                Map<String, String> map = amVar.f18434k;
                map.put("A26", b.m6229t());
                Map<String, String> map2 = amVar.f18434k;
                StringBuilder sb = new StringBuilder();
                sb.append(b.m6266E());
                map2.put("A62", sb.toString());
                Map<String, String> map3 = amVar.f18434k;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(b.m6265F());
                map3.put("A63", sb2.toString());
                Map<String, String> map4 = amVar.f18434k;
                StringBuilder sb3 = new StringBuilder();
                sb3.append(b.f18059A);
                map4.put("F11", sb3.toString());
                Map<String, String> map5 = amVar.f18434k;
                StringBuilder sb4 = new StringBuilder();
                sb4.append(b.f18124z);
                map5.put("F12", sb4.toString());
                Map<String, String> map6 = amVar.f18434k;
                map6.put("D3", b.f18109k);
                if (C3874b.f18000b != null) {
                    for (AbstractC3873a aVar : C3874b.f18000b) {
                        if (!(aVar.versionKey == null || aVar.version == null)) {
                            amVar.f18434k.put(aVar.versionKey, aVar.version);
                        }
                    }
                }
                amVar.f18434k.put("G15", C3975z.m5807c("G15", ""));
                amVar.f18434k.put("G10", C3975z.m5807c("G10", ""));
                amVar.f18434k.put("D4", C3975z.m5807c("D4", "0"));
            }
            Map<String, String> y = b.m6224y();
            if (y != null) {
                for (Map.Entry<String, String> entry : y.entrySet()) {
                    amVar.f18434k.put(entry.getKey(), entry.getValue());
                }
            }
            return amVar;
        } catch (Throwable th) {
            if (!C3971x.m5867b(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* renamed from: a */
    private void m6050a(ArrayList<String> arrayList, Object obj) {
        if (obj.getClass().isArray()) {
            if (!obj.getClass().getComponentType().toString().equals("byte")) {
                throw new IllegalArgumentException("only byte[] is supported");
            } else if (Array.getLength(obj) > 0) {
                arrayList.add("java.util.List");
                m6050a(arrayList, Array.get(obj, 0));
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
                m6050a(arrayList, list.get(0));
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
                m6050a(arrayList, obj2);
                return;
            }
            arrayList.add("?");
            arrayList.add("?");
        } else {
            arrayList.add(obj.getClass().getName());
        }
    }

    /* renamed from: a */
    public byte[] mo6024a() {
        C3950j jVar = new C3950j(0);
        jVar.m5970a(this.f18365b);
        jVar.m5967a((Map) this.f18364a, 0);
        return C3952l.m5955a(jVar.m5977a());
    }

    /* renamed from: a */
    public static byte[] m6054a(Object obj) {
        try {
            C3943d dVar = new C3943d();
            dVar.mo6019c();
            dVar.mo6026a("utf-8");
            dVar.m6023a(1);
            dVar.m6020b("RqdServer");
            dVar.m6018c("sync");
            dVar.mo6022a("detail", (String) obj);
            return dVar.mo6024a();
        } catch (Throwable th) {
            if (C3971x.m5867b(th)) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public void mo6021a(byte[] bArr) {
        this.f18366c.m5988a(bArr);
        this.f18366c.m5992a(this.f18365b);
        HashMap hashMap = new HashMap(1);
        HashMap hashMap2 = new HashMap(1);
        hashMap2.put("", new byte[0]);
        hashMap.put("", hashMap2);
        this.f18364a = this.f18366c.m5991a((Map) hashMap, 0, false);
    }

    /* renamed from: b */
    public static C3936an m6046b(byte[] bArr) {
        if (bArr != null) {
            try {
                C3943d dVar = new C3943d();
                dVar.mo6019c();
                dVar.mo6026a("utf-8");
                dVar.mo6021a(bArr);
                Object b = dVar.m6025b("detail", new C3936an());
                if (C3936an.class.isInstance(b)) {
                    return (C3936an) C3936an.class.cast(b);
                }
                return null;
            } catch (Throwable th) {
                if (!C3971x.m5867b(th)) {
                    th.printStackTrace();
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public static byte[] m6055a(AbstractC3951k kVar) {
        try {
            C3950j jVar = new C3950j();
            jVar.m5970a("utf-8");
            kVar.mo5960a(jVar);
            return jVar.m5963b();
        } catch (Throwable th) {
            if (C3971x.m5867b(th)) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }
}

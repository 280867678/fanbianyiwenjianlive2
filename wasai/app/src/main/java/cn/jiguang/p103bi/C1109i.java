package cn.jiguang.p103bi;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import cn.jiguang.analytics.page.PushSA;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.api.ReportCallBack;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p099be.C1054b;
import cn.jiguang.p100bf.C1055a;
import cn.jiguang.p101bg.C1065g;
import cn.jiguang.p106bl.AbstractC1124a;
import cn.jiguang.p106bl.C1125b;
import cn.jiguang.p107bm.AbstractC1126a;
import cn.jiguang.p107bm.C1127b;
import cn.jiguang.p108bn.C1131b;
import cn.jiguang.p110bp.C1146d;
import cn.jiguang.p116f.C1180a;
import cn.jiguang.p116f.C1189g;
import cn.jiguang.p116f.C1191i;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import com.tencent.cos.xml.BuildConfig;
import java.io.Closeable;
import java.io.File;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.bi.i */
/* loaded from: classes.dex */
public class C1109i {

    /* renamed from: a */
    private static C1109i f5847a;

    /* renamed from: e */
    private static int f5848e;

    /* renamed from: b */
    private final AtomicBoolean f5849b = new AtomicBoolean(false);

    /* renamed from: c */
    private final Map<C1065g, Pair<Integer, AbstractC1124a>> f5850c = new ConcurrentHashMap();

    /* renamed from: d */
    private final Map<C1065g, ConcurrentHashMap<Integer, C1111b>> f5851d = new ConcurrentHashMap();

    /* renamed from: f */
    private Map<String, Set<C1065g>> f5852f = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.jiguang.bi.i$a */
    /* loaded from: classes.dex */
    public static class RunnableC1110a extends AbstractC1126a implements Runnable {

        /* renamed from: a */
        private Context f5853a;

        /* renamed from: d */
        private int f5854d;

        /* renamed from: e */
        private final Object f5855e;

        /* renamed from: f */
        private int f5856f;

        RunnableC1110a(Context context, int i, Object obj) {
            this.f5853a = context;
            this.f5854d = i;
            this.f5855e = obj;
        }

        RunnableC1110a(Context context, Object obj) {
            this.f5853a = context;
            this.f5855e = obj;
        }

        @Override // cn.jiguang.p107bm.AbstractC1126a
        /* renamed from: a */
        public void mo18996a(Message message) {
            if (message.what >= 60000) {
                if (this.f5855e instanceof C1065g) {
                    C1037c.m20344c("TcpReporter", "time to idle=" + this.f5855e);
                    C1109i.m19917a().m19912a(this.f5853a, (C1065g) this.f5855e, 0);
                }
            } else if (message.what >= 50000) {
                Object obj = this.f5855e;
                if (obj instanceof C1111b) {
                    C1111b bVar = (C1111b) obj;
                    C1037c.m20344c("TcpReporter", "onTimeout=" + bVar);
                    C1109i.m19917a().m19904a(bVar.f5863g, bVar.f5862f);
                    C1109i.m19917a().m19910a(this.f5853a, bVar);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                switch (this.f5854d) {
                    case 1:
                        if (this.f5855e instanceof C1065g) {
                            C1109i.m19917a().m19913a(this.f5853a, (C1065g) this.f5855e);
                            break;
                        }
                        break;
                    case 2:
                        if (this.f5855e instanceof C1065g) {
                            C1109i.m19917a().m19896b(this.f5853a, (C1065g) this.f5855e);
                            break;
                        }
                        break;
                    case 3:
                        if (this.f5855e instanceof C1111b) {
                            C1111b bVar = (C1111b) this.f5855e;
                            C1037c.m20344c("TcpReporter", "onResult, data=" + bVar + " code=" + this.f5856f);
                            JCoreManager.onEvent(this.f5853a, JConstants.SDK_TYPE, 61, "", null, Integer.valueOf(this.f5856f), bVar.f5858b, bVar.f5859c, Integer.valueOf(bVar.f5857a), bVar.f5860d, bVar.f5861e, bVar.f5866j);
                            break;
                        }
                        break;
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: cn.jiguang.bi.i$b */
    /* loaded from: classes.dex */
    public static class C1111b {

        /* renamed from: a */
        int f5857a;

        /* renamed from: b */
        JSONObject f5858b;

        /* renamed from: c */
        byte[] f5859c;

        /* renamed from: d */
        File f5860d;

        /* renamed from: e */
        Set<String> f5861e;

        /* renamed from: f */
        int f5862f = -1;

        /* renamed from: g */
        C1065g f5863g;

        /* renamed from: h */
        LinkedHashSet<C1065g> f5864h;

        /* renamed from: i */
        boolean f5865i;

        /* renamed from: j */
        transient ReportCallBack f5866j;

        public String toString() {
            return "TcpReportData{types=" + this.f5861e + ", seqId=" + this.f5862f + ", ipPort=" + this.f5863g + ", restUrls=" + this.f5864h + '}';
        }
    }

    private C1109i() {
    }

    /* renamed from: a */
    public static synchronized int m19916a(Context context) {
        int intValue;
        synchronized (C1109i.class) {
            Integer num = (Integer) C1193b.m19318b(context, C1192a.m19379L());
            if (num == null) {
                num = Integer.valueOf(Math.abs(new SecureRandom().nextInt(10000)));
            }
            Integer valueOf = Integer.valueOf((num.intValue() + 1) % 10000);
            C1193b.m19321a(context, C1192a.m19379L().m19365a((C1192a<Integer>) valueOf));
            intValue = valueOf.intValue();
        }
        return intValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public C1111b m19904a(C1065g gVar, int i) {
        ConcurrentHashMap<Integer, C1111b> concurrentHashMap;
        if (gVar == null || (concurrentHashMap = this.f5851d.get(gVar)) == null) {
            return null;
        }
        C1111b bVar = concurrentHashMap.get(Integer.valueOf(i));
        concurrentHashMap.remove(Integer.valueOf(i));
        return bVar;
    }

    /* renamed from: a */
    public static C1109i m19917a() {
        if (f5847a == null) {
            synchronized (C1109i.class) {
                if (f5847a == null) {
                    f5847a = new C1109i();
                }
            }
        }
        return f5847a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    private String m19900a(String str) {
        if (TextUtils.isEmpty(str)) {
            return BuildConfig.FLAVOR;
        }
        char c = 65535;
        switch (str.hashCode()) {
            case -1245458676:
                if (str.equals(PushSA.REPORT_ACTIVE_LAUNCH)) {
                    c = 7;
                    break;
                }
                break;
            case -1177318867:
                if (str.equals("account")) {
                    c = '\f';
                    break;
                }
                break;
            case -1091230153:
                if (str.equals("android_awake_target2")) {
                    c = 2;
                    break;
                }
                break;
            case -1051289244:
                if (str.equals("active_user")) {
                    c = '\t';
                    break;
                }
                break;
            case -1039745817:
                if (str.equals(BuildConfig.FLAVOR)) {
                    c = 14;
                    break;
                }
                break;
            case -820729752:
                if (str.equals(PushSA.REPORT_ACTIVE_TERMINATE)) {
                    c = '\b';
                    break;
                }
                break;
            case -693746763:
                if (str.equals("android_awake")) {
                    c = 1;
                    break;
                }
                break;
            case -295020531:
                if (str.equals("android_notification_state")) {
                    c = '\r';
                    break;
                }
                break;
            case -31313123:
                if (str.equals("android_awake2")) {
                    c = 0;
                    break;
                }
                break;
            case 96275:
                if (str.equals("aa3")) {
                    c = 5;
                    break;
                }
                break;
            case 2986591:
                if (str.equals("aat3")) {
                    c = 6;
                    break;
                }
                break;
            case 93223301:
                if (str.equals("awake")) {
                    c = 4;
                    break;
                }
                break;
            case 907150721:
                if (str.equals("detach_account")) {
                    c = 11;
                    break;
                }
                break;
            case 1350272347:
                if (str.equals("android_awake_target")) {
                    c = 3;
                    break;
                }
                break;
            case 1973539834:
                if (str.equals("identify_account")) {
                    c = '\n';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return "awake";
            case 7:
            case '\b':
            case '\t':
                return "active_user";
            case '\n':
            case 11:
            case '\f':
                return "account";
            case '\r':
                return "android_notification_state";
            case 14:
                break;
            default:
                if (this.f5852f.containsKey(str)) {
                    return str;
                }
                break;
        }
        return BuildConfig.FLAVOR;
    }

    /* renamed from: a */
    private LinkedHashSet<C1065g> m19907a(Context context, Set<String> set) {
        LinkedHashSet<C1065g> linkedHashSet = new LinkedHashSet<>();
        C1065g a = C1065g.m20194a(C1055a.m20228d());
        if (a == null || !a.m20195a()) {
            Set<C1065g> b = m19895b(context, set);
            if (b != null) {
                for (C1065g gVar : b) {
                    if (gVar != null && gVar.m20195a()) {
                        linkedHashSet.add(gVar);
                    }
                }
            }
        } else {
            linkedHashSet.add(a);
        }
        C1037c.m20344c("TcpReporter", "tcp report find urls=" + linkedHashSet);
        return linkedHashSet;
    }

    /* renamed from: a */
    private void m19915a(Context context, int i, AbstractC1124a aVar, C1065g gVar, C1111b bVar) {
        byte[] a = m19905a(context, bVar.f5859c, bVar.f5857a, bVar.f5862f);
        if (a == null || a.length == 0) {
            C1037c.m20344c("TcpReporter", "package data failed, give up, data=" + bVar);
            m19909a(context, bVar, -1);
            return;
        }
        C1037c.m20344c("TcpReporter", "send tcp data, len=" + a.length + ", data=" + bVar);
        bVar.f5865i = true;
        aVar.mo19836a(a);
        C1127b.m19834a().m19828b(i + 60000, 31000L, new RunnableC1110a(context, gVar));
        C1127b.m19834a().m19828b(bVar.f5862f + 50000, 15000L, new RunnableC1110a(context, bVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m19913a(Context context, C1065g gVar) {
        AbstractC1124a aVar;
        String str;
        String str2;
        if (gVar != null) {
            try {
                Pair<Integer, AbstractC1124a> pair = this.f5850c.get(gVar);
                if (!(pair == null || (aVar = (AbstractC1124a) pair.second) == null || aVar.m19841b())) {
                    C1037c.m20344c("TcpReporter", "start tcp socket(" + pair.first + "):" + gVar);
                    if (aVar.mo19837a(gVar.f5672a, gVar.f5673b) != 0) {
                        m19912a(context, gVar, 0);
                    } else {
                        C1054b.m20237c(new RunnableC1110a(context, 2, gVar), new int[0]);
                        RunnableC1110a aVar2 = new RunnableC1110a(context, gVar);
                        while (!this.f5849b.get()) {
                            try {
                                m19908a(context, aVar.m19842a(), gVar);
                                C1127b.m19834a().m19828b(((Integer) pair.first).intValue() + 60000, 31000L, aVar2);
                            } catch (C1103f e) {
                                if (e.f5818a != -997) {
                                    C1037c.m20337g("TcpReporter", "recv failed with error:" + e);
                                }
                            }
                        }
                    }
                    m19912a(context, gVar, 0);
                    if (this.f5849b.get()) {
                        str = "TcpReporter";
                        str2 = "Break receiving by wantStop";
                    } else {
                        str = "TcpReporter";
                        str2 = "disconnected";
                    }
                    C1037c.m20337g(str, str2);
                }
            } catch (Throwable th) {
                C1037c.m20347a("TcpReporter", "socket exception", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m19912a(Context context, C1065g gVar, int i) {
        int i2;
        StringBuilder sb;
        String str;
        Pair<Integer, AbstractC1124a> remove = this.f5850c.remove(gVar);
        if (remove != null) {
            i2 = ((Integer) remove.first).intValue();
            C1191i.m19397a((Closeable) remove.second);
        } else {
            i2 = 0;
        }
        ConcurrentHashMap<Integer, C1111b> remove2 = this.f5851d.remove(gVar);
        if (i == 0 && !C1180a.m19486d(context)) {
            i = -2;
        }
        if (remove2 != null && remove2.size() > 0) {
            if (i == 0) {
                str = "TcpReporter";
                sb = new StringBuilder();
                sb.append("socket(");
                sb.append(i2);
                sb.append(") at ");
                sb.append(gVar);
                sb.append(" is disconnected, go on send waiting request");
            } else {
                str = "TcpReporter";
                sb = new StringBuilder();
                sb.append("socket(");
                sb.append(i2);
                sb.append(") at ");
                sb.append(gVar);
                sb.append(" is disconnected, finish waiting request, code=");
                sb.append(i);
            }
            C1037c.m20344c(str, sb.toString());
            for (C1111b bVar : remove2.values()) {
                if (bVar != null) {
                    C1127b.m19834a().m19829b(bVar.f5862f + 50000);
                    if (i == 0) {
                        m19910a(context, bVar);
                    } else {
                        RunnableC1110a aVar = new RunnableC1110a(context, 3, bVar);
                        aVar.f5856f = i;
                        C1054b.m20237c(aVar, new int[0]);
                    }
                }
            }
        } else if (i2 > 0) {
            C1037c.m20344c("TcpReporter", "socket(" + i2 + ") at " + gVar + " is disconnected, no task left");
        }
    }

    /* renamed from: a */
    private synchronized void m19911a(Context context, C1065g gVar, C1111b bVar) {
        Pair<Integer, AbstractC1124a> pair = this.f5850c.get(gVar);
        AbstractC1124a aVar = pair != null ? (AbstractC1124a) pair.second : null;
        if (aVar == null) {
            this.f5850c.put(gVar, new Pair<>(Integer.valueOf(m19898b()), new C1125b(30720, 19)));
            C1146d.m19769a("ONCE_TASK", new RunnableC1110a(context, 1, gVar));
        } else if (aVar.m19841b()) {
            m19915a(context, ((Integer) pair.first).intValue(), aVar, gVar, bVar);
        }
    }

    /* renamed from: a */
    private void m19909a(Context context, C1111b bVar, int i) {
        ConcurrentHashMap<Integer, C1111b> concurrentHashMap;
        if (!(bVar.f5863g == null || (concurrentHashMap = this.f5851d.get(bVar.f5863g)) == null)) {
            concurrentHashMap.remove(Integer.valueOf(bVar.f5862f));
        }
        C1127b.m19834a().m19829b(bVar.f5862f + 50000);
        RunnableC1110a aVar = new RunnableC1110a(context, 3, bVar);
        aVar.f5856f = i;
        C1054b.m20237c(aVar, new int[0]);
    }

    /* renamed from: a */
    private void m19908a(Context context, ByteBuffer byteBuffer, C1065g gVar) {
        try {
            C1037c.m20344c("TcpReporter", "Received bytes - len:" + byteBuffer.array().length);
            byte b = byteBuffer.get(2);
            if (!(b == 1 || b == 0)) {
                C1037c.m20337g("TcpReporter", "wrong version");
            }
            short s = byteBuffer.getShort(15);
            short s2 = byteBuffer.getShort(17);
            C1037c.m20344c("TcpReporter", "onResult seqId=" + ((int) s) + " code=" + ((int) s2));
            C1127b.m19834a().m19829b(50000 + s);
            C1111b a = m19904a(gVar, s);
            if (a != null) {
                if (s2 == 0) {
                    RunnableC1110a aVar = new RunnableC1110a(context, 3, a);
                    aVar.f5856f = s2;
                    C1054b.m20237c(aVar, new int[0]);
                } else if (s2 == 401) {
                    m19912a(context, gVar, s2);
                } else {
                    m19910a(context, a);
                }
            }
        } catch (Throwable th) {
            C1037c.m20337g("TcpReporter", "tcp reporter onReceive err:" + th);
        }
    }

    /* renamed from: a */
    private void m19899a(JSONObject jSONObject) {
        if (!(jSONObject == null || jSONObject.length() == 0)) {
            try {
                HashMap hashMap = new HashMap();
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    JSONArray optJSONArray = jSONObject.optJSONArray(next);
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    if (optJSONArray != null) {
                        for (int i = 0; i < optJSONArray.length(); i++) {
                            C1065g a = C1065g.m20194a(optJSONArray.getString(i));
                            if (a != null && a.m20195a()) {
                                linkedHashSet.add(a);
                            }
                        }
                    }
                    hashMap.put(next, linkedHashSet);
                }
                if (!hashMap.isEmpty()) {
                    this.f5852f = hashMap;
                }
            } catch (JSONException unused) {
            }
        }
    }

    /* renamed from: a */
    private static byte[] m19914a(Context context, long j, byte[] bArr) {
        String e = C1189g.m19414e((String) C1193b.m19325a(context, C1192a.m19347h()));
        String b = C1189g.m19417b(bArr);
        byte[] c = C1189g.m19416c(j + e + b);
        if (c == null) {
            return new byte[16];
        }
        if (c.length == 16) {
            return c;
        }
        byte[] bArr2 = new byte[16];
        System.arraycopy(bArr, 0, bArr2, 0, Math.min(c.length, 16));
        return bArr2;
    }

    /* renamed from: a */
    private byte[] m19905a(Context context, byte[] bArr, int i, int i2) {
        if (bArr == null || bArr.length == 0 || bArr.length > 30683) {
            return null;
        }
        C1131b bVar = new C1131b(bArr.length + 37);
        bVar.m19814b(0);
        bVar.m19822a(1);
        bVar.m19820a(C1099b.m19994a().m19984b());
        long longValue = ((Long) C1193b.m19325a(context, C1192a.m19351f())).longValue();
        bVar.m19812b(longValue);
        bVar.m19817a(m19914a(context, longValue, bArr));
        bVar.m19820a(i);
        bVar.m19814b(i2);
        bVar.m19817a(bArr);
        bVar.m19813b(bVar.m19823a(), 0);
        return bVar.m19815b();
    }

    /* renamed from: b */
    private static synchronized int m19898b() {
        int i;
        synchronized (C1109i.class) {
            f5848e = (f5848e + 1) % 10000;
            i = f5848e;
        }
        return i;
    }

    /* renamed from: b */
    private Set<C1065g> m19895b(Context context, Set<String> set) {
        m19897b(context);
        if (set != null && !set.isEmpty()) {
            Set<C1065g> set2 = null;
            for (String str : set) {
                Set<C1065g> set3 = this.f5852f.get(m19900a(str));
                if (set3 != null && !set3.isEmpty()) {
                    if (set2 == null) {
                        set2 = set3;
                    } else {
                        set2.retainAll(set3);
                    }
                    if (set2.isEmpty()) {
                    }
                }
            }
            return set2;
        }
        return this.f5852f.get(BuildConfig.FLAVOR);
    }

    /* renamed from: b */
    private void m19897b(Context context) {
        Map<String, Set<C1065g>> map = this.f5852f;
        if (map == null || map.isEmpty()) {
            String str = (String) C1193b.m19325a(context, C1192a.m19370U());
            if (!TextUtils.isEmpty(str)) {
                try {
                    m19899a(new JSONObject(str));
                } catch (JSONException unused) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m19896b(Context context, C1065g gVar) {
        AbstractC1124a aVar;
        C1037c.m20344c("TcpReporter", "socket at " + gVar + " is connected, deal with waiting request");
        ConcurrentHashMap<Integer, C1111b> concurrentHashMap = this.f5851d.get(gVar);
        Pair<Integer, AbstractC1124a> pair = this.f5850c.get(gVar);
        if (pair != null) {
            if (!(concurrentHashMap == null || (aVar = (AbstractC1124a) pair.second) == null || !aVar.m19841b())) {
                for (C1111b bVar : concurrentHashMap.values()) {
                    if (bVar != null && !bVar.f5865i) {
                        m19915a(context, ((Integer) pair.first).intValue(), aVar, gVar, bVar);
                    }
                }
            }
            C1127b.m19834a().m19828b(((Integer) pair.first).intValue() + 60000, 31000L, new RunnableC1110a(context, gVar));
        }
    }

    /* renamed from: a */
    public C1111b m19906a(Context context, JSONObject jSONObject, byte[] bArr, int i, File file, Set<String> set, ReportCallBack reportCallBack) {
        C1111b bVar = new C1111b();
        bVar.f5858b = jSONObject;
        bVar.f5857a = i;
        bVar.f5859c = bArr;
        bVar.f5860d = file;
        bVar.f5861e = set;
        bVar.f5862f = m19916a(context);
        bVar.f5866j = reportCallBack;
        return bVar;
    }

    /* renamed from: a */
    public void m19910a(Context context, C1111b bVar) {
        try {
            boolean z = bVar.f5864h == null;
            if (z) {
                C1127b.m19834a().m19831a(context);
                bVar.f5864h = m19907a(context, bVar.f5861e);
                C1037c.m20344c("TcpReporter", "tcp report begin=" + bVar);
            }
            if (!C1180a.m19486d(context)) {
                m19909a(context, bVar, -2);
                return;
            }
            if (bVar.f5864h != null && !bVar.f5864h.isEmpty()) {
                C1065g gVar = null;
                Iterator<C1065g> it2 = this.f5850c.keySet().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    C1065g next = it2.next();
                    if (bVar.f5864h.contains(next)) {
                        C1037c.m20344c("TcpReporter", "use exist ipPort=" + next);
                        gVar = next;
                        break;
                    }
                }
                if (gVar == null) {
                    gVar = bVar.f5864h.iterator().next();
                    C1037c.m20344c("TcpReporter", "use next ipPort=" + gVar);
                }
                bVar.f5863g = gVar;
                bVar.f5864h.remove(gVar);
                if (z) {
                    C1127b.m19834a().m19828b(bVar.f5862f + 50000, 15000L, new RunnableC1110a(context, bVar));
                }
                ConcurrentHashMap<Integer, C1111b> concurrentHashMap = this.f5851d.get(gVar);
                if (concurrentHashMap == null) {
                    concurrentHashMap = new ConcurrentHashMap<>();
                    this.f5851d.put(gVar, concurrentHashMap);
                }
                bVar.f5865i = false;
                concurrentHashMap.put(Integer.valueOf(bVar.f5862f), bVar);
                m19911a(context, gVar, bVar);
                return;
            }
            m19909a(context, bVar, -1);
        } catch (Throwable th) {
            C1037c.m20337g("TcpReporter", "tcp upload e:" + th);
        }
    }
}

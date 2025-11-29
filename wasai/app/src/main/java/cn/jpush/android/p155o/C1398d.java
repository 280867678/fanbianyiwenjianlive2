package cn.jpush.android.p155o;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.cache.C1352a;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p141ad.C1324c;
import cn.jpush.android.p141ad.C1333i;
import cn.jpush.android.p142b.C1344b;
import cn.jpush.android.p144d.C1356d;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.o.d */
/* loaded from: classes.dex */
public class C1398d {

    /* renamed from: c */
    public static int f6853c = 200;

    /* renamed from: f */
    private static C1398d f6854f;

    /* renamed from: a */
    protected Context f6855a;

    /* renamed from: b */
    protected int f6856b = 100;

    /* renamed from: d */
    private volatile LinkedHashMap<String, C1344b> f6857d;

    /* renamed from: e */
    private volatile LinkedHashMap<String, C1344b> f6858e;

    /* renamed from: g */
    private AbstractC1399a f6859g;

    /* renamed from: cn.jpush.android.o.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC1399a {
        /* renamed from: a */
        void mo18254a(C1344b bVar);

        /* renamed from: a */
        void mo18253a(C1344b bVar, C1344b bVar2);

        /* renamed from: a */
        void mo18252a(boolean z);

        /* renamed from: b */
        void mo18251b(C1344b bVar);
    }

    private C1398d() {
    }

    /* renamed from: a */
    private static C1344b m18270a(C1356d dVar) {
        C1344b bVar = new C1344b();
        bVar.f6577a = dVar.f6675af;
        bVar.f6578b = dVar.f6676ag;
        bVar.f6579c = dVar.f6677ah;
        bVar.f6580d = dVar.f6678ai;
        bVar.f6581e = dVar.f6680ak;
        bVar.f6582f = dVar.f6681al;
        bVar.f6583g = dVar.f6682am;
        bVar.f6584h = dVar.f6683an;
        return bVar;
    }

    /* renamed from: a */
    public static C1398d m18275a() {
        if (f6854f == null) {
            synchronized (C1398d.class) {
                if (f6854f == null) {
                    f6854f = new C1398d();
                }
            }
        }
        return f6854f;
    }

    /* renamed from: a */
    private LinkedHashMap<String, C1344b> m18272a(Context context, int i) {
        Throwable th;
        FileInputStream fileInputStream = null;
        if (context == null) {
            Logger.m18388w("GeofenceDataHelper", "unexcepted , context is null");
            return null;
        }
        LinkedHashMap<String, C1344b> linkedHashMap = new LinkedHashMap<>();
        try {
            File a = C1324c.m18618a(context, i == 2 ? "jpush_geofence_v5_report" : "jpush_geofence_v5");
            if (a.exists()) {
                FileInputStream fileInputStream2 = new FileInputStream(a);
                try {
                    JSONObject jSONObject = new JSONObject(new String(C1333i.m18577a((InputStream) fileInputStream2)));
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        C1344b a2 = C1344b.m18524a(context, jSONObject.getJSONObject(keys.next()));
                        if (a2 != null) {
                            linkedHashMap.put(a2.f6577a, a2);
                        }
                    }
                    fileInputStream = fileInputStream2;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    try {
                        Logger.m18388w("GeofenceDataHelper", "load objects error:" + th.getMessage());
                        return linkedHashMap;
                    } finally {
                        C1333i.m18578a((Closeable) fileInputStream);
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
        return linkedHashMap;
    }

    /* renamed from: a */
    private void m18267a(String str, JSONObject jSONObject, int i, boolean z) {
        AbstractC1399a aVar;
        LinkedHashMap<String, C1344b> d = m18257d(i);
        Logger.m18397dd("GeofenceDataHelper", "Before update.Current geofence size:" + d.size() + ",type:" + i);
        C1344b bVar = d.get(str);
        if (bVar == null) {
            Logger.m18387ww("GeofenceDataHelper", "can not update geofence because origin one not found");
            return;
        }
        bVar.m18521b(jSONObject);
        if (bVar.f6581e * 1000 <= System.currentTimeMillis()) {
            d.remove(str);
            m18271a(bVar);
        } else if (z && (aVar = this.f6859g) != null) {
            aVar.mo18253a(bVar, bVar);
        }
        m18256e(i);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:2|(4:66|3|(1:7)|8)|(13:13|(1:(2:31|(1:33)))(2:16|(5:20|(2:23|21)|67|24|(2:26|27)))|64|36|41|(1:43)|44|(1:46)(3:47|(4:50|(3:70|54|74)|71|48)|69)|55|(1:58)|(1:61)|62|63)(1:12)|35|64|36|41|(0)|44|(0)(0)|55|(0)|58|(0)|61|62|63|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c0, code lost:
        if (r7.f6857d.isEmpty() == false) goto L_0x00a0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00da, code lost:
        r8 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00de, code lost:
        cn.jpush.android.helper.Logger.m18397dd("GeofenceDataHelper", "recover geofence failed:" + r8);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0160 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0167 A[ADDED_TO_REGION] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m18262b(android.content.Context r8) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p155o.C1398d.m18262b(android.content.Context):void");
    }

    /* renamed from: b */
    private boolean m18263b(int i) {
        LinkedHashMap<String, C1344b> linkedHashMap = i == 2 ? this.f6858e : this.f6857d;
        boolean z = false;
        if (linkedHashMap != null && !linkedHashMap.isEmpty()) {
            Iterator<Map.Entry<String, C1344b>> it2 = linkedHashMap.entrySet().iterator();
            while (it2.hasNext()) {
                C1344b value = it2.next().getValue();
                if (value != null && value.f6581e * 1000 <= System.currentTimeMillis()) {
                    z = true;
                    Logger.m18397dd("GeofenceDataHelper", "Geofence " + value.f6577a + " is out of date!");
                    it2.remove();
                }
            }
        }
        return z;
    }

    /* renamed from: c */
    private void m18259c(int i) {
        LinkedHashMap<String, C1344b> linkedHashMap;
        String str;
        String str2;
        String str3;
        if (i == 0) {
            m18259c(2);
            m18259c(1);
            return;
        }
        if (i == 2) {
            linkedHashMap = this.f6858e;
            str3 = "jpush_geofence_v5_report";
            str2 = "GeofenceDataHelper";
            str = "save report geofence to file";
        } else {
            linkedHashMap = this.f6857d;
            str3 = "jpush_geofence_v5";
            str2 = "GeofenceDataHelper";
            str = "save show geofence to file";
        }
        Logger.m18397dd(str2, str);
        if (linkedHashMap != null) {
            try {
                File a = C1324c.m18618a(this.f6855a, str3);
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry<String, C1344b> entry : linkedHashMap.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue().m18525a());
                }
                C1324c.m18612a(a.getAbsolutePath(), jSONObject.toString());
            } catch (Throwable th) {
                Logger.m18387ww("GeofenceDataHelper", "save geo to file error:" + th.getMessage());
            }
        }
    }

    /* renamed from: c */
    private boolean m18258c(C1344b bVar) {
        if (bVar != null && !TextUtils.isEmpty(bVar.f6577a) && bVar.f6578b != -1 && bVar.f6583g >= -90.0d && bVar.f6583g <= 90.0d && bVar.f6582f >= -180.0d && bVar.f6582f <= 180.0d) {
            return true;
        }
        Logger.m18387ww("GeofenceDataHelper", "The geofence is invalid, won't operate!");
        return false;
    }

    /* renamed from: d */
    private LinkedHashMap<String, C1344b> m18257d(int i) {
        return i == 2 ? this.f6858e : this.f6857d;
    }

    /* renamed from: e */
    private void m18256e(int i) {
        m18259c(i);
        AbstractC1399a aVar = this.f6859g;
        if (aVar != null) {
            aVar.mo18252a(this.f6857d.isEmpty() && this.f6858e.isEmpty());
        }
    }

    /* renamed from: f */
    private void m18255f(int i) {
        int size = this.f6857d.size();
        if (size > i) {
            Logger.m18397dd("GeofenceDataHelper", "ShowGeofence count= " + size + ",limit=" + i + ",need remove earliest");
            Iterator<C1344b> it2 = this.f6857d.values().iterator();
            while (it2.hasNext() && size > i) {
                C1344b next = it2.next();
                if (next != null) {
                    m18271a(next);
                }
                it2.remove();
                size--;
            }
        }
    }

    /* renamed from: a */
    public void m18274a(int i) {
        C1352a.m18470d(this.f6855a, i);
        this.f6856b = i;
        m18255f(this.f6856b);
    }

    /* renamed from: a */
    public synchronized void m18273a(Context context) {
        if (context != null) {
            this.f6855a = context.getApplicationContext();
            this.f6856b = C1352a.m18466e(context, 10);
            m18262b(context);
            m18255f(this.f6856b);
        }
    }

    /* renamed from: a */
    public void m18271a(C1344b bVar) {
        if (bVar == null || !TextUtils.isEmpty(bVar.f6577a)) {
            int i = bVar.f6585i;
            String str = bVar.f6577a;
            LinkedHashMap<String, C1344b> d = m18257d(i);
            Logger.m18397dd("GeofenceDataHelper", "Before delete.Current geofence size:" + d.size() + ",type:" + i);
            if (d.remove(str) != null) {
                m18256e(i);
                AbstractC1399a aVar = this.f6859g;
                if (aVar != null) {
                    aVar.mo18251b(bVar);
                    return;
                }
                return;
            }
            Logger.m18398d("GeofenceDataHelper", "geofence=" + bVar.f6577a + " already not exists");
        }
    }

    /* renamed from: a */
    public void m18269a(AbstractC1399a aVar) {
        this.f6859g = aVar;
    }

    /* renamed from: a */
    public void m18268a(String str) {
        Logger.m18398d("GeofenceDataHelper", "will delete geofence=" + str);
        if (!TextUtils.isEmpty(str)) {
            C1344b bVar = this.f6857d.get(str);
            C1344b bVar2 = this.f6858e.get(str);
            if (bVar != null) {
                m18271a(bVar);
            }
            if (bVar2 != null) {
                m18271a(bVar2);
            }
            if (bVar == null && bVar2 == null) {
                Logger.m18398d("GeofenceDataHelper", "geofence=" + str + " already not exists");
            }
        }
    }

    /* renamed from: a */
    public void m18266a(String str, JSONObject jSONObject, boolean z) {
        int i;
        if (!TextUtils.isEmpty(str) && jSONObject != null && jSONObject.length() != 0) {
            if (jSONObject.has("type")) {
                i = jSONObject.optInt("type", 1);
            } else {
                m18267a(str, jSONObject, 1, z);
                i = 2;
            }
            m18267a(str, jSONObject, i, z);
        }
    }

    /* renamed from: a */
    public void m18265a(JSONArray jSONArray) {
        if (jSONArray != null) {
            LinkedHashMap<String, C1344b> linkedHashMap = new LinkedHashMap<>();
            int i = 0;
            while (true) {
                try {
                    if (i >= (jSONArray.length() <= f6853c ? jSONArray.length() : f6853c)) {
                        break;
                    }
                    C1344b a = C1344b.m18522a(jSONArray.getJSONObject(i));
                    linkedHashMap.put(a.f6577a, a);
                    i++;
                } catch (Throwable th) {
                    Logger.m18397dd("GeofenceDataHelper", "Replace report geofences failed:" + th.getMessage());
                    return;
                }
            }
            this.f6858e = linkedHashMap;
            m18256e(2);
            AbstractC1399a aVar = this.f6859g;
            if (aVar != null) {
                aVar.mo18253a(null, null);
            }
        }
    }

    /* renamed from: b */
    public LinkedHashMap<String, C1344b> m18264b() {
        LinkedHashMap<String, C1344b> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.putAll(this.f6858e);
        linkedHashMap.putAll(this.f6857d);
        return linkedHashMap;
    }

    /* renamed from: b */
    public void m18261b(C1344b bVar) {
        String str;
        StringBuilder sb;
        String str2;
        if (m18258c(bVar)) {
            int i = bVar.f6585i;
            LinkedHashMap<String, C1344b> d = m18257d(i);
            Logger.m18397dd("GeofenceDataHelper", "Before add.Current geofence size:" + d.size() + ",type:" + i);
            C1344b bVar2 = d.get(bVar.f6577a);
            if (bVar2 == null) {
                if (i == 2 && d.size() >= f6853c) {
                    str = "GeofenceDataHelper";
                    sb = new StringBuilder();
                    sb.append("Report geofence size limit :");
                    sb.append(f6853c);
                    sb.append(",won't add geofence");
                    str2 = bVar.f6577a;
                } else if (bVar.f6581e * 1000 <= System.currentTimeMillis()) {
                    str = "GeofenceDataHelper";
                    sb = new StringBuilder();
                    sb.append("The geofence ");
                    sb.append(bVar.f6577a);
                    str2 = " is out of date, will not create!";
                } else {
                    m18255f(this.f6856b - 1);
                    d.put(bVar.f6577a, bVar);
                    AbstractC1399a aVar = this.f6859g;
                    if (aVar != null) {
                        aVar.mo18254a(bVar);
                    }
                }
                sb.append(str2);
                Logger.m18397dd(str, sb.toString());
                return;
            } else if (bVar.f6581e * 1000 <= System.currentTimeMillis()) {
                d.remove(bVar.f6577a);
                m18271a(bVar2);
            } else {
                bVar.m18523a(bVar2);
                d.put(bVar.f6577a, bVar);
                AbstractC1399a aVar2 = this.f6859g;
                if (aVar2 != null) {
                    aVar2.mo18253a(bVar2, bVar);
                }
            }
            m18256e(i);
        }
    }

    /* renamed from: c */
    public int m18260c() {
        return this.f6857d.size() + this.f6858e.size();
    }
}

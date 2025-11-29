package com.amap.api.p213a.p214a;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.a.a.aw */
/* loaded from: classes.dex */
public class OfflineDBOperation {

    /* renamed from: a */
    private static volatile OfflineDBOperation f8701a;

    /* renamed from: b */
    private static DBOperation f8702b;

    /* renamed from: c */
    private Context f8703c;

    /* renamed from: a */
    public static OfflineDBOperation m16043a(Context context) {
        if (f8701a == null) {
            synchronized (OfflineDBOperation.class) {
                if (f8701a == null) {
                    f8701a = new OfflineDBOperation(context);
                }
            }
        }
        return f8701a;
    }

    private OfflineDBOperation(Context context) {
        this.f8703c = context;
        f8702b = m16035b(this.f8703c);
    }

    /* renamed from: b */
    private DBOperation m16035b(Context context) {
        try {
            return new DBOperation(context, OfflineDBCreator.m16045a());
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "OfflineDB", "getDB");
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    private boolean m16036b() {
        if (f8702b == null) {
            f8702b = m16035b(this.f8703c);
        }
        return f8702b != null;
    }

    /* renamed from: a */
    public ArrayList<UpdateItem> m16044a() {
        ArrayList<UpdateItem> arrayList = new ArrayList<>();
        if (!m16036b()) {
            return arrayList;
        }
        for (UpdateItem arVar : f8702b.m14731b("", UpdateItem.class)) {
            arrayList.add(arVar);
        }
        return arrayList;
    }

    /* renamed from: a */
    public synchronized UpdateItem m16041a(String str) {
        if (!m16036b()) {
            return null;
        }
        List b = f8702b.m14731b(UpdateItem.m16051e(str), UpdateItem.class);
        if (b.size() <= 0) {
            return null;
        }
        return (UpdateItem) b.get(0);
    }

    /* renamed from: a */
    public synchronized void m16042a(UpdateItem arVar) {
        if (m16036b()) {
            f8702b.m14743a(arVar, UpdateItem.m16049f(arVar.m16046i()));
            m16038a(arVar.m16050f(), arVar.m16061b());
        }
    }

    /* renamed from: a */
    private void m16038a(String str, String str2) {
        if (str2 != null && str2.length() > 0) {
            String a = DTFileInfo.m16056a(str);
            if (f8702b.m14731b(a, DTFileInfo.class).size() > 0) {
                f8702b.m14740a(a, DTFileInfo.class);
            }
            String[] split = str2.split(";");
            ArrayList arrayList = new ArrayList();
            for (String str3 : split) {
                arrayList.add(new DTFileInfo(str, str3));
            }
            f8702b.m14735a((List) arrayList);
        }
    }

    /* renamed from: b */
    public synchronized List<String> m16033b(String str) {
        ArrayList arrayList = new ArrayList();
        if (!m16036b()) {
            return arrayList;
        }
        arrayList.addAll(m16037a(f8702b.m14731b(DTFileInfo.m16056a(str), DTFileInfo.class)));
        return arrayList;
    }

    /* renamed from: a */
    private List<String> m16037a(List<DTFileInfo> list) {
        ArrayList arrayList = new ArrayList();
        if (list.size() > 0) {
            for (DTFileInfo atVar : list) {
                arrayList.add(atVar.m16057a());
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public synchronized void m16032c(String str) {
        if (m16036b()) {
            f8702b.m14740a(DTInfo.m16051e(str), DTInfo.class);
            f8702b.m14740a(DTFileInfo.m16056a(str), DTFileInfo.class);
            f8702b.m14740a(DTDownloadInfo.m16058a(str), DTDownloadInfo.class);
        }
    }

    /* renamed from: b */
    public synchronized void m16034b(UpdateItem arVar) {
        if (m16036b()) {
            f8702b.m14740a(DTInfo.m16049f(arVar.m16046i()), DTInfo.class);
            f8702b.m14740a(DTFileInfo.m16056a(arVar.m16050f()), DTFileInfo.class);
            f8702b.m14740a(DTDownloadInfo.m16058a(arVar.m16050f()), DTDownloadInfo.class);
        }
    }

    /* renamed from: a */
    public void m16040a(String str, int i, long j, long j2, long j3) {
        if (m16036b()) {
            m16039a(str, i, j, new long[]{j2, 0, 0, 0, 0}, new long[]{j3, 0, 0, 0, 0});
        }
    }

    /* renamed from: a */
    public synchronized void m16039a(String str, int i, long j, long[] jArr, long[] jArr2) {
        if (m16036b()) {
            f8702b.m14743a(new DTDownloadInfo(str, j, i, jArr[0], jArr2[0]), DTDownloadInfo.m16058a(str));
        }
    }

    /* renamed from: d */
    public synchronized String m16031d(String str) {
        String str2 = null;
        if (!m16036b()) {
            return null;
        }
        List b = f8702b.m14731b(DTInfo.m16049f(str), DTInfo.class);
        if (b.size() > 0) {
            str2 = ((DTInfo) b.get(0)).m16052e();
        }
        return str2;
    }
}

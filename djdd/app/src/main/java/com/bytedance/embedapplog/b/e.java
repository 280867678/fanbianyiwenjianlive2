package com.bytedance.embedapplog.b;

import android.app.Application;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bytedance.embedapplog.AppLog;
import com.bytedance.embedapplog.c.h;
import com.bytedance.embedapplog.c.i;
import com.bytedance.embedapplog.collector.Collector;
import com.bytedance.embedapplog.e.a;
import com.bytedance.embedapplog.e.b;
import com.bytedance.embedapplog.util.g;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* loaded from: classes.dex */
public class e implements Handler.Callback, Comparator<a> {

    /* renamed from: k  reason: collision with root package name */
    private static e f1332k;

    /* renamed from: a  reason: collision with root package name */
    private a f1333a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f1334b;

    /* renamed from: c  reason: collision with root package name */
    public Application f1335c;

    /* renamed from: d  reason: collision with root package name */
    private h f1336d;

    /* renamed from: e  reason: collision with root package name */
    private final ArrayList<a> f1337e = new ArrayList<>(32);

    /* renamed from: f  reason: collision with root package name */
    private b f1338f;

    /* renamed from: g  reason: collision with root package name */
    private i f1339g;

    /* renamed from: h  reason: collision with root package name */
    private Handler f1340h;

    /* renamed from: i  reason: collision with root package name */
    private k f1341i;

    /* renamed from: j  reason: collision with root package name */
    private Handler f1342j;

    private e() {
    }

    public static void b() {
        e eVar = f1332k;
        if (eVar != null) {
            eVar.b(null);
        }
    }

    public static e c() {
        if (f1332k == null) {
            synchronized (e.class) {
                if (f1332k == null) {
                    f1332k = new e();
                }
            }
        }
        return f1332k;
    }

    public static String d() {
        return e().f1364e;
    }

    public static k e() {
        e eVar = f1332k;
        if (eVar != null) {
            return eVar.f1341i;
        }
        com.bytedance.embedapplog.util.h.a(null);
        return null;
    }

    private void f() {
        if (!this.f1336d.S()) {
            a aVar = this.f1333a;
            if (aVar != null) {
                aVar.f();
                this.f1333a = null;
            }
        } else if (this.f1333a == null) {
            this.f1333a = new a(this.f1335c, this.f1339g, this.f1336d);
            this.f1340h.obtainMessage(6, this.f1333a).sendToTarget();
        }
    }

    private void g() {
        if (com.bytedance.embedapplog.util.h.f1489b) {
            com.bytedance.embedapplog.util.h.a(m603("抸֥靥ﾔ抉֪面ﾬ抭֪面\uffdf抧֪靥ﾚ拤פ").intern() + this.f1341i.f1364e + m603("拤פ靮ﾞ抬֑靏ￅ").intern() + this.f1341i.b(), null);
        }
        Handler handler = this.f1340h;
        if (handler != null) {
            handler.sendMessage(this.f1342j.obtainMessage(6, new f(this.f1335c, this.f1339g, this.f1338f)));
            this.f1340h.sendMessage(this.f1342j.obtainMessage(6, new g(this.f1335c, this.f1338f, this.f1336d, this.f1339g)));
        }
    }

    /* renamed from: ًًًٌٌٌٌٍَََُِِّّّْْٕٟٜٕٜٗٔٓٓٚٔٝٞٗٞٞٛٝٓٓٙ  reason: not valid java name and contains not printable characters */
    private static String m603(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 25288));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 1476));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 38662));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍََِِِّّّْٕٟٟٖٟٟٟٟٜٜٝٓٗٙ٘ٗٔٛٓٙٙٔٞٝٗٙ  reason: not valid java name and contains not printable characters */
    private static int m604(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-689901288);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a(Application application, h hVar, i iVar, com.bytedance.embedapplog.collector.a aVar) {
        this.f1335c = application;
        this.f1338f = new b(application, iVar, hVar);
        this.f1336d = hVar;
        this.f1339g = iVar;
        this.f1341i = new k(this.f1339g, this.f1336d);
        this.f1335c.registerActivityLifecycleCallbacks(aVar);
        HandlerThread handlerThread = new HandlerThread(m603("抪֠静ﾋ抺֥靥ﾔ抭ֶ静ﾈ").intern());
        handlerThread.start();
        this.f1342j = new Handler(handlerThread.getLooper(), this);
        boolean z = true;
        this.f1342j.sendEmptyMessage(1);
        if (hVar.F() == 0) {
            z = false;
        }
        g.a(z);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i2 = message.what;
        if (i2 == 1) {
            com.bytedance.embedapplog.util.h.f1488a = this.f1336d.T();
            if (!this.f1339g.e()) {
                this.f1342j.removeMessages(1);
                this.f1342j.sendEmptyMessageDelayed(1, 1000L);
            } else if (this.f1336d.O()) {
                HandlerThread handlerThread = new HandlerThread(m603("抪֠静ﾋ抺֥靥ﾔ抭ֶ静ﾑ").intern());
                handlerThread.start();
                this.f1340h = new Handler(handlerThread.getLooper(), this);
                this.f1340h.sendEmptyMessage(2);
                if (this.f1337e.size() > 0) {
                    this.f1342j.removeMessages(4);
                    this.f1342j.sendEmptyMessageDelayed(4, 1000L);
                }
                com.bytedance.embedapplog.util.h.d(m603("抦֡靲ﾃ抿֫靴ﾔ抭ֶ霦ﾌ押֥靴ﾋ").intern(), null);
            }
            com.bytedance.embedapplog.c.b.a();
        } else if (i2 == 2) {
            ArrayList arrayList = new ArrayList(4);
            arrayList.add(new i(this.f1335c, this.f1339g, this.f1341i));
            arrayList.add(new d(this.f1335c, this.f1339g, this.f1336d));
            arrayList.add(new h(this.f1335c, this.f1339g, this.f1338f));
            arrayList.add(new j(this.f1335c, this.f1338f, this.f1336d, this.f1339g));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c cVar = (c) it.next();
                long h2 = cVar.h();
                if (h2 < 864000000) {
                    this.f1340h.sendMessageDelayed(this.f1342j.obtainMessage(6, cVar), h2);
                }
            }
            f();
        } else if (i2 == 4) {
            b(null);
        } else if (i2 == 5) {
            b((String[]) message.obj);
        } else if (i2 == 6) {
            c cVar2 = (c) message.obj;
            if (!cVar2.g()) {
                long h3 = cVar2.h();
                if (h3 < 864000000) {
                    this.f1340h.sendMessageDelayed(this.f1342j.obtainMessage(6, cVar2), h3);
                }
                f();
            }
        } else if (i2 != 7) {
            com.bytedance.embedapplog.util.h.a(null);
        } else {
            synchronized (this.f1337e) {
                this.f1337e.add(k.d());
            }
            b(null);
        }
        return true;
    }

    private void b(String[] strArr) {
        ArrayList<a> arrayList;
        synchronized (this.f1337e) {
            arrayList = (ArrayList) this.f1337e.clone();
            this.f1337e.clear();
        }
        int i2 = 0;
        if (strArr != null) {
            arrayList.ensureCapacity(arrayList.size() + strArr.length);
            for (String str : strArr) {
                arrayList.add(a.a(str));
            }
        }
        boolean a2 = this.f1336d.a(arrayList);
        if (arrayList.size() <= 0) {
            return;
        }
        if (!this.f1336d.O()) {
            Intent intent = new Intent(this.f1335c, Collector.class);
            int size = arrayList.size();
            String[] strArr2 = new String[size];
            int i3 = 0;
            while (i2 < size) {
                strArr2[i2] = arrayList.get(i2).e().toString();
                i3 += strArr2[i2].length();
                i2++;
            }
            if (i3 >= 307200) {
                com.bytedance.embedapplog.util.h.a(null);
            }
            intent.putExtra(m603("抍։靄ﾺ抌֛靍ﾠ抌օ青ﾾ").intern(), strArr2);
            try {
                this.f1335c.sendBroadcast(intent);
            } catch (Exception e2) {
                com.bytedance.embedapplog.util.h.a(e2);
            }
        } else if (a2 || arrayList.size() > 100) {
            Collections.sort(arrayList, this);
            ArrayList<a> arrayList2 = new ArrayList<>(arrayList.size());
            Iterator<a> it = arrayList.iterator();
            boolean z = false;
            while (it.hasNext()) {
                a next = it.next();
                if (this.f1341i.a(next, arrayList2)) {
                    g();
                }
                if (next instanceof com.bytedance.embedapplog.e.h) {
                    z = k.b(next);
                    i2 = 1;
                }
            }
            if (i2 != 0) {
                if (z) {
                    this.f1342j.removeMessages(7);
                } else {
                    this.f1342j.sendEmptyMessageDelayed(7, this.f1336d.a());
                }
            }
            this.f1338f.a(arrayList2);
            if (!this.f1334b && this.f1341i.b() && this.f1340h != null && AppLog.getAutoActiveState()) {
                a();
            }
        } else {
            synchronized (this.f1337e) {
                this.f1337e.addAll(arrayList);
            }
        }
    }

    public boolean a() {
        this.f1334b = true;
        b bVar = new b(this.f1335c, this.f1339g);
        Handler handler = this.f1340h;
        if (handler == null) {
            return false;
        }
        handler.obtainMessage(6, bVar).sendToTarget();
        return true;
    }

    public static void a(a aVar) {
        int size;
        Handler handler;
        e eVar = f1332k;
        if (eVar == null) {
            com.bytedance.embedapplog.util.h.b(m603("抁֪靯ﾋ拨֧革ﾒ抭ַ霦ﾹ抡ֶ靵ﾋ择").intern(), null);
            com.bytedance.embedapplog.c.b.a(aVar);
            return;
        }
        if (aVar.f1434a == 0) {
            com.bytedance.embedapplog.util.h.a(null);
        }
        if (aVar instanceof com.bytedance.embedapplog.e.i) {
            ((com.bytedance.embedapplog.e.i) aVar).f1469k = eVar.f1336d.F();
        }
        synchronized (eVar.f1337e) {
            size = eVar.f1337e.size();
            eVar.f1337e.add(aVar);
        }
        if (size % 10 == 0 && (handler = eVar.f1342j) != null) {
            handler.removeMessages(4);
            eVar.f1342j.sendEmptyMessageDelayed(4, size == 0 ? 500L : 250L);
        }
    }

    public static void a(String[] strArr) {
        e eVar = f1332k;
        if (eVar == null) {
            com.bytedance.embedapplog.util.h.a(new RuntimeException(m603("抁֪靯ﾋ拨֧革ﾒ抭ַ霦ﾹ抡ֶ靵ﾋ择").intern()));
            return;
        }
        eVar.f1342j.removeMessages(4);
        eVar.f1342j.obtainMessage(5, strArr).sendToTarget();
    }

    /* renamed from: a */
    public int compare(a aVar, a aVar2) {
        long j2 = aVar.f1434a - aVar2.f1434a;
        if (j2 < 0) {
            return -1;
        }
        return j2 > 0 ? 1 : 0;
    }
}

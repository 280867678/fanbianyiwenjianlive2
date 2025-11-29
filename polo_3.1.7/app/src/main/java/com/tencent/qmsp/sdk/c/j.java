package com.tencent.qmsp.sdk.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.internal.MaterialProgressDrawable;
import com.tencent.beacon.pack.JceStruct;
import com.tencent.qmsp.sdk.c.a;
import com.tencent.qmsp.sdk.c.e;
import com.tencent.qmsp.sdk.c.i;
import com.tencent.qmsp.sdk.d.d;
import com.tencent.qmsp.sdk.f.k;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class j {

    /* renamed from: i  reason: collision with root package name */
    public static final byte[][] f6519i = {new byte[]{44, 116}, new byte[]{49, 105, -93, 69}, new byte[]{35, 124, -78, 71}, new byte[]{MaterialProgressDrawable.CIRCLE_DIAMETER, Byte.MAX_VALUE, -73, 69}, new byte[]{51, 117, -95}, new byte[]{20, 65, -125, 82, PublicSuffixDatabase.EXCEPTION_MARKER, 47, 114, -2, 49, 62, -126, 125, -96, 80}, new byte[]{20, 125, -96, 80, 29, JceStruct.STRUCT_END}};
    public static j j;

    /* renamed from: d  reason: collision with root package name */
    public com.tencent.qmsp.sdk.c.e f6523d;

    /* renamed from: f  reason: collision with root package name */
    public boolean f6525f = false;

    /* renamed from: g  reason: collision with root package name */
    public boolean f6526g = false;

    /* renamed from: h  reason: collision with root package name */
    public CopyOnWriteArrayList<e> f6527h = new CopyOnWriteArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    public CopyOnWriteArrayList<f> f6521b = new CopyOnWriteArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    public com.tencent.qmsp.sdk.c.i f6522c = new com.tencent.qmsp.sdk.c.i();

    /* renamed from: a  reason: collision with root package name */
    public ConcurrentHashMap<Integer, f> f6520a = new ConcurrentHashMap<>();

    /* renamed from: e  reason: collision with root package name */
    public Handler f6524e = new g(com.tencent.qmsp.sdk.app.b.e().c());

    /* loaded from: classes2.dex */
    public class a implements e.c {
        public a() {
        }

        @Override // com.tencent.qmsp.sdk.c.e.c
        public void a(List<Pair<Integer, Integer>> list) {
            Message obtainMessage = j.this.f6524e.obtainMessage(2);
            obtainMessage.obj = list;
            j.this.f6524e.sendMessage(obtainMessage);
        }
    }

    /* loaded from: classes2.dex */
    public final class b implements a.AbstractC0046a {

        /* renamed from: a  reason: collision with root package name */
        public f f6529a;

        public b(j jVar) {
        }

        @Override // com.tencent.qmsp.sdk.c.a.AbstractC0046a
        public void a() {
            this.f6529a.f6535d = 26;
        }

        @Override // com.tencent.qmsp.sdk.c.a.AbstractC0046a
        public void run() {
            int i2;
            f fVar;
            String str = this.f6529a.f6539h;
            if (str == null || str.contains("..")) {
                fVar = this.f6529a;
                i2 = 15;
            } else {
                File file = new File(this.f6529a.f6539h);
                if (!file.exists()) {
                    fVar = this.f6529a;
                    i2 = 12;
                } else {
                    this.f6529a.f6540i = new n();
                    int i3 = this.f6529a.f6533b;
                    if (!(i3 == 2 || i3 == 1) || com.tencent.qmsp.sdk.d.e.b(file, null)) {
                        Object[] objArr = new Object[1];
                        f fVar2 = this.f6529a;
                        fVar2.f6535d = com.tencent.qmsp.sdk.c.f.a(2L, fVar2.f6533b, fVar2.f6532a, 0L, fVar2.f6539h, null, null, objArr);
                        if (objArr[0] != null && (objArr[0] instanceof Integer)) {
                            this.f6529a.f6537f = ((Integer) objArr[0]).intValue();
                            return;
                        }
                        return;
                    }
                    this.f6529a.f6535d = 10;
                    return;
                }
            }
            fVar.f6535d = i2;
        }
    }

    /* loaded from: classes2.dex */
    public class c extends i {
        public c() {
            super(j.this, null);
        }

        @Override // com.tencent.qmsp.sdk.c.j.i
        public void a() {
            if (this.f6543a) {
                j.this.f6522c.a();
            }
        }

        @Override // com.tencent.qmsp.sdk.c.j.i
        public void a(String str, String str2, int i2, int i3, int i4, int i5) {
            com.tencent.qmsp.sdk.f.g.a("Qp.QLM", 1, String.format("visitQSecSFUItem libPath = %s libVer = %s libId = %d", str, str2, Integer.valueOf(i2)));
            if (!TextUtils.isEmpty(str2)) {
                if (i5 == 1 || i5 == 2) {
                    i.a a2 = j.this.f6522c.a(i2);
                    if (a2 != null) {
                        j.this.f6522c.a(a2.f6514a, false);
                    } else {
                        a2 = new i.a();
                    }
                    a2.f6514a = i2;
                    a2.f6515b = i3;
                    a2.f6516c = i4;
                    a2.f6518e = str;
                    a2.f6517d = str2;
                    j.this.f6522c.a(a2, false);
                    this.f6543a = true;
                    com.tencent.qmsp.sdk.f.g.a("Qp.QLM", 1, String.format("visitQSecSFUItem libId = %d", Integer.valueOf(i2)));
                    if (i5 == 1 && j.this.f6523d.a(i2) == 1) {
                        f fVar = (f) j.this.f6520a.get(Integer.valueOf(i2));
                        if (fVar != null) {
                            j.this.a(fVar, str2, str);
                            if (fVar.f6535d != 0) {
                                j.this.f6520a.remove(Integer.valueOf(fVar.f6532a));
                                return;
                            }
                            return;
                        }
                        j.this.c(j.this.a(a2));
                        return;
                    }
                    return;
                }
                com.tencent.qmsp.sdk.f.g.a("Qp.QLM", 1, String.format("Invalid mode: %d", Integer.valueOf(i5)));
            }
        }
    }

    /* loaded from: classes2.dex */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j.this.i();
        }
    }

    /* loaded from: classes2.dex */
    public interface e {
        void a(int i2, int i3);
    }

    /* loaded from: classes2.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        public int f6532a;

        /* renamed from: b  reason: collision with root package name */
        public int f6533b;

        /* renamed from: c  reason: collision with root package name */
        public int f6534c;

        /* renamed from: d  reason: collision with root package name */
        public int f6535d;

        /* renamed from: e  reason: collision with root package name */
        public int f6536e;

        /* renamed from: f  reason: collision with root package name */
        public int f6537f;

        /* renamed from: g  reason: collision with root package name */
        public String f6538g;

        /* renamed from: h  reason: collision with root package name */
        public String f6539h;

        /* renamed from: i  reason: collision with root package name */
        public n f6540i;

        public f() {
            this.f6535d = -1;
            this.f6538g = "";
            this.f6539h = "";
        }

        public /* synthetic */ f(a aVar) {
            this();
        }
    }

    /* loaded from: classes2.dex */
    public class g extends Handler {
        public g(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object obj;
            int i2 = message.what;
            if (i2 == 1) {
                j.this.g();
            } else if (i2 == 2) {
                Object obj2 = message.obj;
                if (obj2 != null) {
                    j.this.b((List) obj2);
                }
            } else if (i2 == 3) {
                j.this.h();
            } else if (i2 == 4) {
                j.this.i();
            } else if (i2 == 5 && (obj = message.obj) != null) {
                j.this.c((e) obj);
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class h {

        /* renamed from: a  reason: collision with root package name */
        public i f6542a;

        public h(i iVar) {
            this.f6542a = iVar;
        }

        public void a(int i2) {
            i iVar;
            com.tencent.qmsp.sdk.f.g.a("Qp.QLM", 1, String.format("QSecSFUReader read, bid = %d ", Integer.valueOf(i2)));
            try {
                try {
                    List<d.b> a2 = new com.tencent.qmsp.sdk.d.b().a(1L);
                    if (a2 != null) {
                        com.tencent.qmsp.sdk.f.g.a("Qp.QLM", 1, String.format("QSecSFUReader read updateSections count = %d ", Integer.valueOf(a2.size())));
                        for (d.b bVar : a2) {
                            if (bVar.f6589b == i2 && bVar.o != null) {
                                for (d.a aVar : bVar.o) {
                                    if (!TextUtils.isEmpty(aVar.f6587i)) {
                                        String str = aVar.f6584f;
                                        if (!TextUtils.isEmpty(aVar.f6585g)) {
                                            str = aVar.f6585g;
                                        }
                                        if (str != null) {
                                            com.tencent.qmsp.sdk.f.g.a("Qp.QLM", 1, String.format("ExtraInfo: %s path: %s", aVar.f6587i, str));
                                            JSONObject jSONObject = new JSONObject(aVar.f6587i);
                                            int i3 = jSONObject.getInt(j.b(0));
                                            int i4 = jSONObject.getInt(j.b(1));
                                            int i5 = jSONObject.getInt(j.b(2));
                                            int i6 = jSONObject.getInt(j.b(3));
                                            String string = jSONObject.getString(j.b(4));
                                            if (this.f6542a != null) {
                                                this.f6542a.a(str, string, i3, i4, i5, i6);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    iVar = this.f6542a;
                    if (iVar == null) {
                        return;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    iVar = this.f6542a;
                    if (iVar == null) {
                        return;
                    }
                }
                iVar.a();
            } catch (Throwable th) {
                i iVar2 = this.f6542a;
                if (iVar2 != null) {
                    iVar2.a();
                }
                throw th;
            }
        }
    }

    /* loaded from: classes2.dex */
    public class i {

        /* renamed from: a  reason: collision with root package name */
        public boolean f6543a;

        public i() {
            this.f6543a = false;
        }

        public /* synthetic */ i(j jVar, a aVar) {
            this();
        }

        public void a() {
            if (this.f6543a) {
                j.this.f6522c.a();
            }
        }

        public void a(String str, String str2, int i2, int i3, int i4, int i5) {
            com.tencent.qmsp.sdk.f.g.a("Qp.QLM", 1, String.format("visitQSecSFUItem libPath = %s libVer = %s libId = %d", str, str2, Integer.valueOf(i2)));
            if (!TextUtils.isEmpty(str2)) {
                i.a a2 = j.this.f6522c.a(i2);
                if (a2 == null || !str.equals(a2.f6518e) || !str2.equals(a2.f6517d) || i3 != a2.f6515b || i4 != a2.f6516c) {
                    if (a2 == null) {
                        a2 = new i.a();
                    } else {
                        j.this.f6522c.a(i2, false);
                        com.tencent.qmsp.sdk.f.g.a("Qp.QLM", 1, String.format("Database info mismatch for lib: %d", Integer.valueOf(i2)));
                    }
                    a2.f6514a = i2;
                    a2.f6515b = i3;
                    a2.f6516c = i4;
                    a2.f6518e = str;
                    a2.f6517d = str2;
                    com.tencent.qmsp.sdk.f.g.a("Qp.QLM", 1, String.format("Add lost lib: %d,%d,%d,%s", Integer.valueOf(a2.f6514a), Integer.valueOf(a2.f6515b), Integer.valueOf(a2.f6516c), a2.f6518e));
                    j.this.f6522c.a(a2, false);
                    this.f6543a = true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public f a(i.a aVar) {
        f fVar = new f(null);
        fVar.f6532a = aVar.f6514a;
        fVar.f6533b = aVar.f6515b;
        fVar.f6534c = aVar.f6516c;
        fVar.f6539h = aVar.f6518e;
        fVar.f6538g = aVar.f6517d;
        fVar.f6536e = 4;
        return fVar;
    }

    private void a(int i2, int i3) {
        Iterator<e> it = this.f6527h.iterator();
        while (it.hasNext()) {
            com.tencent.qmsp.sdk.f.g.a("Qp.QLM", 1, String.format("Notify listener [%d:%d]", Integer.valueOf(i2), Integer.valueOf(i3)));
            it.next().a(i2, i3);
        }
    }

    private void a(f fVar) {
        this.f6521b.add(fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(f fVar, String str, String str2) {
        e(fVar);
        if (fVar.f6536e == 4) {
            String str3 = fVar.f6539h;
            if (str3 != null && !str3.equals(str2)) {
                com.tencent.qmsp.sdk.f.d.a(fVar.f6539h, false);
                fVar.f6539h = str2;
            }
            String str4 = fVar.f6538g;
            if (str4 != null && !str4.equals(str)) {
                fVar.f6538g = str;
            }
            fVar.f6537f = 0;
            d(fVar);
            a(fVar);
        }
    }

    private void a(List<i.a> list) {
        for (i.a aVar : list) {
            this.f6522c.a(aVar.f6514a, false);
            String str = aVar.f6518e;
            if (str != null) {
                com.tencent.qmsp.sdk.f.d.a(str, false);
            }
        }
        this.f6522c.a();
    }

    public static String b(int i2) {
        return k.a(f6519i[i2]);
    }

    private void b(f fVar) {
        try {
            com.tencent.qmsp.sdk.a.g gVar = new com.tencent.qmsp.sdk.a.g();
            gVar.a(fVar.f6532a).a(fVar.f6538g).a(fVar.f6535d);
            com.tencent.qmsp.sdk.a.f.a(gVar.toString(), 3);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(List<Pair<Integer, Integer>> list) {
        if (list != null && this.f6525f) {
            LinkedList linkedList = new LinkedList();
            for (Pair<Integer, Integer> pair : list) {
                com.tencent.qmsp.sdk.f.g.a("Qp.QLM", 1, String.format("cb changed: id(%d), cb(%d)", pair.first, pair.second));
                f fVar = this.f6520a.get(pair.first);
                if (fVar == null) {
                    i.a a2 = this.f6522c.a(((Integer) pair.first).intValue());
                    if (a2 != null) {
                        if (((Integer) pair.second).intValue() == 1) {
                            c(a(a2));
                        } else if (((Integer) pair.second).intValue() == 2) {
                            linkedList.add(a2);
                        }
                    }
                } else if (((Integer) pair.second).intValue() == 1) {
                    if (fVar.f6536e == 4) {
                        d(fVar);
                        if (fVar.f6535d != 0) {
                            this.f6520a.remove(Integer.valueOf(fVar.f6532a));
                        }
                        a(fVar);
                    }
                } else if (((Integer) pair.second).intValue() == 2 && fVar.f6536e == 4) {
                    this.f6520a.remove(pair.first);
                    i.a a3 = this.f6522c.a(((Integer) pair.first).intValue());
                    if (a3 != null) {
                        linkedList.add(a3);
                    }
                }
            }
            if (!linkedList.isEmpty()) {
                a(linkedList);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(e eVar) {
        for (Map.Entry<Integer, f> entry : this.f6520a.entrySet()) {
            if (entry.getValue().f6536e == 1) {
                com.tencent.qmsp.sdk.f.g.a("Qp.QLM", 1, String.format("Notify listener [%d:%d]", 1, entry.getKey()));
                eVar.a(1, entry.getKey().intValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(f fVar) {
        d(fVar);
        if (fVar.f6535d == 0) {
            this.f6520a.put(Integer.valueOf(fVar.f6532a), fVar);
            a(1, fVar.f6532a);
        }
        a(fVar);
    }

    private void d() {
        com.tencent.qmsp.sdk.f.g.a("Qp.QLM", 1, "addLostUpgradeLibs");
        new h(new i(this, null)).a(1);
    }

    private void d(f fVar) {
        fVar.f6536e = 2;
        b bVar = new b(this);
        bVar.f6529a = fVar;
        int i2 = 1;
        new com.tencent.qmsp.sdk.c.a(String.format("Lib%d_%s", Integer.valueOf(fVar.f6532a), fVar.f6538g), 43200000L).a(bVar);
        Object[] objArr = new Object[3];
        String str = fVar.f6539h;
        if (str == null) {
            str = "null";
        }
        objArr[0] = str;
        objArr[1] = com.tencent.qmsp.sdk.a.c.a(fVar.f6537f);
        objArr[2] = Integer.valueOf(fVar.f6535d);
        com.tencent.qmsp.sdk.f.g.a("Qp.QLM", 1, String.format("load: %s ver: %s error: %08X", objArr));
        if (fVar.f6535d != 0) {
            i2 = 4;
        }
        fVar.f6536e = i2;
    }

    public static j e() {
        if (j == null) {
            synchronized (j.class) {
                if (j == null) {
                    j = new j();
                }
            }
        }
        return j;
    }

    private void e(f fVar) {
        com.tencent.qmsp.sdk.f.g.a("Qp.QLM", 1, String.format("Prepare to unload: %d,%d,%d,%d,%s,%s", Integer.valueOf(fVar.f6532a), Integer.valueOf(fVar.f6533b), Integer.valueOf(fVar.f6534c), Integer.valueOf(fVar.f6536e), fVar.f6538g, fVar.f6539h));
        if ((fVar.f6534c & 1) != 0 && fVar.f6536e == 1) {
            fVar.f6536e = 3;
            fVar.f6540i.c();
            int a2 = com.tencent.qmsp.sdk.c.f.a(3L, fVar.f6532a, 0L, 0L, null, null, null, null);
            com.tencent.qmsp.sdk.f.g.a("Qp.QLM", 1, String.format("Unload ret: %d", Integer.valueOf(a2)));
            if (a2 == 0) {
                fVar.f6536e = 4;
                a(2, fVar.f6532a);
                return;
            }
            fVar.f6536e = 5;
            fVar.f6535d = a2;
        }
    }

    private void f() {
        List<i.a> b2 = this.f6522c.b();
        if (!(b2 == null || b2.isEmpty())) {
            LinkedList linkedList = new LinkedList();
            for (i.a aVar : b2) {
                int a2 = this.f6523d.a(aVar.f6514a);
                Object[] objArr = new Object[6];
                objArr[0] = Integer.valueOf(aVar.f6514a);
                objArr[1] = Integer.valueOf(aVar.f6515b);
                objArr[2] = Integer.valueOf(aVar.f6516c);
                objArr[3] = aVar.f6517d;
                String str = aVar.f6518e;
                if (str == null) {
                    str = "null";
                }
                objArr[4] = str;
                objArr[5] = Integer.valueOf(a2);
                com.tencent.qmsp.sdk.f.g.a("Qp.QLM", 1, String.format("%d,%d,%d,%s,%s,%d", objArr));
                if (!(a2 == 0 || -1 == a2)) {
                    if (2 == a2) {
                        linkedList.add(aVar);
                    } else if (1 == a2) {
                        f a3 = a(aVar);
                        c(a3);
                        a(a3);
                    }
                    if (!linkedList.isEmpty()) {
                        a(linkedList);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (!this.f6525f) {
            this.f6526g = true;
            return;
        }
        this.f6526g = false;
        new h(new c()).a(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        com.tencent.qmsp.sdk.f.g.a("Qp.QLM", 1, "onLoadLocalLibs");
        if (!this.f6525f) {
            this.f6525f = true;
            d();
            f();
            if (this.f6526g) {
                b();
            }
            j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        Context context;
        long j2;
        Exception e2;
        String uid;
        String uid2;
        context = e.u.d.a.a.a.getContext();
        SharedPreferences sharedPreferences = context.getSharedPreferences(b(6), 0);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        try {
            Iterator<f> it = this.f6521b.iterator();
            j2 = 28800000;
            while (it.hasNext()) {
                try {
                    f next = it.next();
                    String str = next.f6538g;
                    if (next.f6537f != 0) {
                        str = com.tencent.qmsp.sdk.a.c.a(next.f6537f);
                    }
                    uid = e.u.d.a.a.a.getUid();
                    String format = String.format("Lib%d_%s_%s", Integer.valueOf(next.f6532a), uid, str);
                    uid2 = e.u.d.a.a.a.getUid();
                    String format2 = String.format("Lib%d_%s_%s_lpt", Integer.valueOf(next.f6532a), uid2, str);
                    int i2 = sharedPreferences.getInt(format, -1);
                    long currentTimeMillis = System.currentTimeMillis() - sharedPreferences.getLong(format2, 0L);
                    if (currentTimeMillis >= 28800000 || next.f6535d != i2) {
                        com.tencent.qmsp.sdk.f.g.a("Qp.QLM", 1, String.format("Rp: %d,%d,%s", Integer.valueOf(next.f6532a), Integer.valueOf(next.f6535d), str));
                        edit.putInt(format, next.f6535d);
                        edit.putLong(format2, System.currentTimeMillis());
                        b(next);
                        this.f6521b.remove(next);
                    } else {
                        com.tencent.qmsp.sdk.f.g.a("Qp.QLM", 1, String.format("Ignore rp for: %d,%08X,%s", Integer.valueOf(next.f6532a), Integer.valueOf(next.f6535d), str));
                        long j3 = 28800000 - currentTimeMillis;
                        if (j2 > j3) {
                            j2 = j3;
                        }
                    }
                } catch (Exception e3) {
                    e2 = e3;
                    e2.printStackTrace();
                    edit.commit();
                    com.tencent.qmsp.sdk.f.g.a("Qp.QLM", 1, "next rp interval: " + j2);
                    com.tencent.qmsp.sdk.c.f.i().c().postDelayed(new d(), j2);
                }
            }
        } catch (Exception e4) {
            e2 = e4;
            j2 = 28800000;
        }
        edit.commit();
        com.tencent.qmsp.sdk.f.g.a("Qp.QLM", 1, "next rp interval: " + j2);
        com.tencent.qmsp.sdk.c.f.i().c().postDelayed(new d(), j2);
    }

    private void j() {
        Handler handler = this.f6524e;
        handler.sendMessage(handler.obtainMessage(4));
    }

    public int a(int i2, int i3, int i4, Object[] objArr, Object[] objArr2) {
        int i5;
        f fVar = this.f6520a.get(Integer.valueOf(i2));
        if (fVar == null) {
            i5 = this.f6522c.a(i2) == null ? 4 : 17;
        } else if (i3 != 0 && i3 != fVar.f6537f) {
            i5 = 32;
        } else if (fVar.f6532a != i2) {
            i5 = 5;
        } else {
            int a2 = this.f6523d.a(i2);
            if (1 != a2 && a2 != -1) {
                i5 = 6;
            } else if (fVar.f6536e == 1 && fVar.f6540i.a()) {
                i5 = com.tencent.qmsp.sdk.c.f.a(4L, fVar.f6532a, i3, i4, null, null, objArr, objArr2);
                fVar.f6540i.b();
            } else {
                i5 = 7;
            }
        }
        com.tencent.qmsp.sdk.f.g.a("Qp.QLM", 1, String.format("dispatch to id: %d, cmd: %d, err: %d", Integer.valueOf(i2), Integer.valueOf(i4), Integer.valueOf(i5)));
        return i5;
    }

    public void a() {
        try {
            if (this.f6520a != null) {
                for (Map.Entry<Integer, f> entry : this.f6520a.entrySet()) {
                    entry.getValue().f6534c = 1;
                    e(entry.getValue());
                }
            }
            if (j != null) {
                j = null;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(com.tencent.qmsp.sdk.c.e eVar) {
        this.f6523d = eVar;
        this.f6523d.a(new a());
    }

    public void a(e eVar) {
        this.f6527h.add(eVar);
        Handler handler = this.f6524e;
        handler.sendMessage(handler.obtainMessage(5, eVar));
    }

    public void b() {
        Handler handler = this.f6524e;
        handler.sendMessage(handler.obtainMessage(1));
    }

    public void b(e eVar) {
        this.f6527h.remove(eVar);
    }

    public void c() {
        com.tencent.qmsp.sdk.f.g.a("Qp.QLM", 1, String.format("OnEveryLogin mHasLoadLocal = %b", Boolean.valueOf(this.f6525f)));
        if (!this.f6525f) {
            Handler handler = this.f6524e;
            handler.sendMessage(handler.obtainMessage(3));
        }
    }
}

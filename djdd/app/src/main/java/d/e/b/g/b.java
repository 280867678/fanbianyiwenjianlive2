package d.e.b.g;

import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.q;
import com.duoduo.util.w0.d;
import com.duoduo.util.w0.f;
import com.duoduo.util.w0.k;
import com.duoduo.util.w0.o;
import com.shoujiduoduo.dj.R;
import d.e.b.f.h;
import d.e.b.f.i;
import d.e.b.f.x;
import g.s;
import i.b.a.j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: CloudBaseMgr.java */
/* loaded from: classes.dex */
public class b<T> {

    /* renamed from: e  reason: collision with root package name */
    private static final String f7935e = "CloudBaseMgr";

    /* renamed from: a  reason: collision with root package name */
    private List<T> f7936a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private boolean f7937b;

    /* renamed from: c  reason: collision with root package name */
    private int f7938c;

    /* renamed from: d  reason: collision with root package name */
    private j<T> f7939d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CloudBaseMgr.java */
    /* loaded from: classes.dex */
    public class a implements d.c<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f7940a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f7941b;

        a(f fVar, int i2) {
            this.f7940a = fVar;
            this.f7941b = i2;
        }

        public void a(JSONObject jSONObject) {
            b.this.f7937b = false;
            com.duoduo.util.v0.a.c(b.f7935e, "网络收藏获取成功：" + this.f7940a.g());
            b.this.a(jSONObject, this.f7941b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CloudBaseMgr.java */
    /* renamed from: d.e.b.g.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0206b implements d.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f7943a;

        C0206b(f fVar) {
            this.f7943a = fVar;
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
            b.this.f7937b = false;
            com.duoduo.util.v0.a.b(b.f7935e, "收藏获取失败：" + this.f7943a.g());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CloudBaseMgr.java */
    /* loaded from: classes.dex */
    public class c implements o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f7945a;

        c(String str) {
            this.f7945a = str;
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            com.duoduo.util.v0.a.a(b.f7935e, iOException.getMessage());
        }

        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            String c2 = com.duoduo.util.s0.c.c(str);
            com.duoduo.util.v0.a.a(b.f7935e, c2);
            String str2 = k0.b((int) R.string.cloud_add) + b.this.f7939d.a();
            if (this.f7945a.endsWith("del")) {
                str2 = k0.b((int) R.string.cloud_delete) + b.this.f7939d.a();
            }
            try {
                JSONObject jSONObject = new JSONObject(c2);
                if (!jSONObject.has("RetCode") || jSONObject.getInt("RetCode") != 200) {
                    if (!jSONObject.has("RetCode") || jSONObject.getInt("RetCode") != 601) {
                        n0.c(str2 + k0.b((int) R.string.user_action_fail) + c2);
                    } else {
                        n0.c(str2 + k0.b((int) R.string.cloud_fail_tips));
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                com.duoduo.util.v0.a.a(b.f7935e, "未知错误：" + c2);
                n0.c(str2 + k0.b((int) R.string.user_action_fail) + c2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(j<T> jVar) {
        this.f7939d = jVar;
        c();
    }

    private void c() {
        if (q.k().f8060d) {
            this.f7938c = q.k().f8059c.f3717a;
            d(this.f7938c);
        } else {
            this.f7938c = 0;
            this.f7936a = b();
        }
        i.b.a.c.e().e(this);
    }

    private void d(int i2) {
        this.f7936a = b();
        if (!this.f7937b) {
            this.f7937b = true;
            f b2 = d.e.b.c.b(this.f7939d.b() + "list", i2);
            k.c().a(b2, new a(b2, i2), new C0206b(b2));
        }
    }

    public final boolean b(int i2) {
        this.f7939d.a(this.f7938c, i2);
        b(this.f7938c, i2);
        Iterator<T> it = this.f7936a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            T next = it.next();
            if (this.f7939d.a((j<T>) next) == i2) {
                this.f7936a.remove(next);
                break;
            }
        }
        i.b.a.c.e().c(new i(i.a.DataChanged, null));
        return true;
    }

    @j(sticky = true, threadMode = i.b.a.o.MAIN)
    public void onEventUserStateChanged(x xVar) {
        if (xVar.f7870a == h.UserLogin) {
            if (xVar.f7871b == 1) {
                if (this.f7938c != q.k().f8059c.f3717a) {
                    this.f7938c = q.k().f8059c.f3717a;
                    this.f7936a.clear();
                }
                d(this.f7938c);
            } else {
                this.f7938c = 0;
                this.f7936a = b();
            }
            i.b.a.c.e().c(new i(i.a.DataChanged, null));
        }
    }

    public void a(int i2) {
        a(this.f7938c, i2);
    }

    public final boolean a(T t) {
        if (t == null) {
            return false;
        }
        if (c(this.f7939d.a((j<T>) t))) {
            return true;
        }
        if (this.f7936a == null) {
            this.f7936a = new ArrayList();
        }
        this.f7936a.add(0, t);
        this.f7939d.a(this.f7938c, (int) t);
        a(this.f7938c, this.f7939d.a((j<T>) t));
        i.b.a.c.e().c(new i(i.a.DataChanged, null));
        return true;
    }

    private List<T> b() {
        List<T> a2 = this.f7939d.a(this.f7938c);
        if (this.f7938c != 0) {
            a2 = a(a2, this.f7939d.a(0));
        }
        return a2 == null ? new ArrayList() : a2;
    }

    public final boolean c(int i2) {
        List<T> list = this.f7936a;
        if (list == null) {
            return false;
        }
        for (T t : list) {
            if (this.f7939d.a((j<T>) t) == i2) {
                return true;
            }
        }
        return false;
    }

    private void b(int i2, int i3) {
        if (i3 >= 100000) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(i3));
            b(i2, arrayList);
        }
    }

    public final List<T> a() {
        if (this.f7936a == null) {
            this.f7936a = new ArrayList();
        }
        return this.f7936a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(org.json.JSONObject r6, int r7) {
        /*
            r5 = this;
            r0 = 200(0xc8, float:2.8E-43)
            r1 = 0
            if (r6 == 0) goto L_0x001d
            d.e.b.g.j<T> r2 = r5.f7939d
            java.util.List r2 = r2.a(r6)
            java.lang.String r3 = "RetCode"
            boolean r4 = r6.has(r3)
            if (r4 == 0) goto L_0x001e
            int r6 = r6.getInt(r3)     // Catch: Exception -> 0x0018
            goto L_0x0020
        L_0x0018:
            r6 = move-exception
            r6.printStackTrace()
            goto L_0x001e
        L_0x001d:
            r2 = r1
        L_0x001e:
            r6 = 200(0xc8, float:2.8E-43)
        L_0x0020:
            java.util.List r3 = r5.b()
            if (r6 != r0) goto L_0x0028
            r6 = 1
            goto L_0x0029
        L_0x0028:
            r6 = 0
        L_0x0029:
            java.util.List r6 = r5.a(r2, r3, r6, r7)
            r5.f7936a = r6
            i.b.a.c r6 = i.b.a.c.e()
            d.e.b.f.i r7 = new d.e.b.f.i
            d.e.b.f.i$a r0 = d.e.b.f.i.a.DataChanged
            r7.<init>(r0, r1)
            r6.c(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d.e.b.g.b.a(org.json.JSONObject, int):void");
    }

    private void b(int i2, List<Integer> list) {
        if (i2 >= 1000) {
            a(this.f7939d.b() + "del", i2, list);
        }
    }

    private List<T> a(List<T> list, List<T> list2, boolean z, int i2) {
        if ((list == null || list.size() == 0) && (list2 == null || list2.size() == 0)) {
            return new ArrayList();
        }
        if (list == null) {
            list = new ArrayList<>();
        }
        if (list2 == null) {
            list2 = new ArrayList<>();
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (T t : list2) {
            hashSet2.add(Integer.valueOf(this.f7939d.a((j<T>) t)));
        }
        for (T t2 : list) {
            hashSet.add(Integer.valueOf(this.f7939d.a((j<T>) t2)));
        }
        ArrayList arrayList = new ArrayList(list2);
        ArrayList arrayList2 = new ArrayList();
        for (T t3 : list) {
            if (this.f7939d.a((j<T>) t3) > 0 && !hashSet2.contains(Integer.valueOf(this.f7939d.a((j<T>) t3)))) {
                arrayList.add(0, t3);
                this.f7939d.a(this.f7938c, (int) t3);
            }
        }
        for (T t4 : list2) {
            if (this.f7939d.a((j<T>) t4) > 0 && !hashSet.contains(Integer.valueOf(this.f7939d.a((j<T>) t4)))) {
                arrayList2.add(Integer.valueOf(this.f7939d.a((j<T>) t4)));
            }
        }
        if (arrayList2.size() > 0 && z) {
            a(i2, arrayList2);
        }
        return arrayList;
    }

    private List<T> a(List<T> list, List<T> list2) {
        if ((list == null || list.size() == 0) && (list2 == null || list2.size() == 0)) {
            return new ArrayList();
        }
        if (list == null || list.size() == 0) {
            return new ArrayList(list2);
        }
        if (list2 == null || list2.size() == 0) {
            return new ArrayList(list);
        }
        ArrayList arrayList = new ArrayList(list);
        HashSet hashSet = new HashSet();
        for (T t : list) {
            hashSet.add(Integer.valueOf(this.f7939d.a((j<T>) t)));
        }
        for (T t2 : list2) {
            if (this.f7939d.a((j<T>) t2) > 0 && !hashSet.contains(Integer.valueOf(this.f7939d.a((j<T>) t2)))) {
                arrayList.add(t2);
            }
        }
        return arrayList;
    }

    private void a(int i2, int i3) {
        if (i3 >= 100000) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(i3));
            a(i2, arrayList);
        }
    }

    private void a(int i2, List<Integer> list) {
        if (i2 >= 1000 && q.k().f8060d) {
            com.duoduo.util.v0.a.a(f7935e, "本地有新增铃声，需要同步至服务器");
            a(this.f7939d.b() + "add", i2, list);
        }
    }

    private void a(String str, int i2, List<Integer> list) {
        s.a aVar = new s.a();
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            for (Integer num : list) {
                jSONArray.put(num);
            }
            jSONObject.put("Rids", jSONArray);
            jSONObject.put("Uid", i2);
        } catch (Exception unused) {
        }
        String jSONObject2 = jSONObject.toString();
        aVar.a("act", str);
        aVar.a("data", com.duoduo.util.s0.c.h(jSONObject2));
        q.a(d.e.b.c.i(), aVar, new c(str));
    }
}

package d.e.b.g;

import com.duoduo.data.model.Video;
import com.duoduo.data.model.r;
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
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: FavoriteMgr.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: d  reason: collision with root package name */
    private static final String f7961d = "FavoriteMgr";

    /* renamed from: e  reason: collision with root package name */
    private static g f7962e;

    /* renamed from: a  reason: collision with root package name */
    private List<r> f7963a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private boolean f7964b;

    /* renamed from: c  reason: collision with root package name */
    private int f7965c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FavoriteMgr.java */
    /* loaded from: classes.dex */
    public class a implements d.c<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f7966a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f7967b;

        a(f fVar, int i2) {
            this.f7966a = fVar;
            this.f7967b = i2;
        }

        public void a(JSONObject jSONObject) {
            g.this.f7964b = false;
            com.duoduo.util.v0.a.c(g.f7961d, "网络收藏获取成功：" + this.f7966a.g());
            g.this.a(jSONObject, this.f7967b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FavoriteMgr.java */
    /* loaded from: classes.dex */
    public class b implements d.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f7969a;

        b(f fVar) {
            this.f7969a = fVar;
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
            g.this.f7964b = false;
            com.duoduo.util.v0.a.b(g.f7961d, "收藏获取失败：" + this.f7969a.g());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FavoriteMgr.java */
    /* loaded from: classes.dex */
    public class c implements o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f7971a;

        c(String str) {
            this.f7971a = str;
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            com.duoduo.util.v0.a.a(g.f7961d, iOException.getMessage());
        }

        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            String c2 = com.duoduo.util.s0.c.c(str);
            com.duoduo.util.v0.a.a(g.f7961d, c2);
            String b2 = k0.b((int) R.string.cloud_add);
            if ("del".equals(this.f7971a)) {
                b2 = k0.b((int) R.string.cloud_delete);
            }
            try {
                JSONObject jSONObject = new JSONObject(c2);
                if (jSONObject.has("RetCode") && jSONObject.getInt("RetCode") == 200) {
                    n0.c(b2 + k0.b((int) R.string.fav_suc));
                } else if (!jSONObject.has("RetCode") || jSONObject.getInt("RetCode") != 601) {
                    n0.c(b2 + k0.b((int) R.string.fav_fail) + c2);
                } else {
                    n0.c(b2 + k0.b((int) R.string.fav_fail_tips));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                com.duoduo.util.v0.a.a(g.f7961d, "未知错误：" + c2);
                n0.c(b2 + k0.b((int) R.string.fav_fail) + c2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FavoriteMgr.java */
    /* loaded from: classes.dex */
    public class d implements o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f7973a;

        d(String str) {
            this.f7973a = str;
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            com.duoduo.util.v0.a.a(g.f7961d, iOException.getMessage());
        }

        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            String c2 = com.duoduo.util.s0.c.c(str);
            com.duoduo.util.v0.a.a(g.f7961d, c2);
            String b2 = k0.b((int) R.string.cloud_add);
            if ("sv_del".equals(this.f7973a)) {
                b2 = k0.b((int) R.string.cloud_delete);
            }
            try {
                JSONObject jSONObject = new JSONObject(c2);
                if (jSONObject.has("RetCode") && jSONObject.getInt("RetCode") == 200) {
                    n0.c(b2 + k0.b((int) R.string.fav_vd_suc));
                } else if (!jSONObject.has("RetCode") || jSONObject.getInt("RetCode") != 601) {
                    n0.c(b2 + k0.b((int) R.string.fav_fail) + c2);
                } else {
                    n0.c(b2 + k0.b((int) R.string.fav_vd_fail_tips));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                com.duoduo.util.v0.a.a(g.f7961d, "未知错误：" + c2);
                n0.c(b2 + k0.b((int) R.string.fav_fail) + c2);
            }
        }
    }

    private g() {
    }

    private List<r> b() {
        List<r> f2 = d.e.b.e.b.k().f(this.f7965c);
        if (this.f7965c != 0) {
            f2 = a(f2, d.e.b.e.b.k().f(0));
        }
        return f2 == null ? new ArrayList() : f2;
    }

    private void c() {
        if (q.k().f8060d) {
            this.f7965c = q.k().f8059c.f3717a;
            d(this.f7965c);
        } else {
            this.f7965c = 0;
            this.f7963a = b();
        }
        i.b.a.c.e().e(this);
    }

    public static g d() {
        if (f7962e == null) {
            f7962e = new g();
            f7962e.c();
        }
        return f7962e;
    }

    @j(threadMode = i.b.a.o.MAIN)
    public void onEventUserStateChanged(x xVar) {
        if (xVar.f7870a == h.UserLogin) {
            if (xVar.f7871b == 1) {
                if (this.f7965c != q.k().f8059c.f3717a) {
                    this.f7965c = q.k().f8059c.f3717a;
                    this.f7963a.clear();
                }
                d(this.f7965c);
            } else {
                this.f7965c = 0;
                this.f7963a = b();
            }
            i.b.a.c.e().c(new i(i.a.DataChanged, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(org.json.JSONObject r6, int r7) {
        /*
            r5 = this;
            r0 = 200(0xc8, float:2.8E-43)
            r1 = 0
            if (r6 == 0) goto L_0x001b
            java.util.List r2 = com.duoduo.data.model.r.b(r6)
            java.lang.String r3 = "RetCode"
            boolean r4 = r6.has(r3)
            if (r4 == 0) goto L_0x001c
            int r6 = r6.getInt(r3)     // Catch: Exception -> 0x0016
            goto L_0x001e
        L_0x0016:
            r6 = move-exception
            r6.printStackTrace()
            goto L_0x001c
        L_0x001b:
            r2 = r1
        L_0x001c:
            r6 = 200(0xc8, float:2.8E-43)
        L_0x001e:
            java.util.List r3 = r5.b()
            if (r6 != r0) goto L_0x0026
            r6 = 1
            goto L_0x0027
        L_0x0026:
            r6 = 0
        L_0x0027:
            java.util.List r6 = r5.a(r2, r3, r6, r7)
            r5.f7963a = r6
            i.b.a.c r6 = i.b.a.c.e()
            d.e.b.f.i r7 = new d.e.b.f.i
            d.e.b.f.i$a r0 = d.e.b.f.i.a.DataChanged
            r7.<init>(r0, r1)
            r6.c(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d.e.b.g.g.a(org.json.JSONObject, int):void");
    }

    private void d(int i2) {
        this.f7963a = b();
        if (!this.f7964b) {
            this.f7964b = true;
            f b2 = d.e.b.c.b("list", i2);
            k.c().a(b2, new a(b2, i2), new b(b2));
        }
    }

    private void b(int i2, int i3) {
        if (i3 >= 100000) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(i3));
            b(i2, arrayList);
        }
    }

    public final boolean c(int i2) {
        k a2 = k.a();
        return a2.e("VFav", "" + i2);
    }

    private void b(int i2, List<Integer> list) {
        if (i2 >= 1000) {
            a("del", i2, list);
        }
    }

    private List<r> a(List<r> list, List<r> list2, boolean z, int i2) {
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
        for (r rVar : list2) {
            hashSet2.add(Integer.valueOf(rVar.f3687a));
        }
        for (r rVar2 : list) {
            hashSet.add(Integer.valueOf(rVar2.f3687a));
        }
        ArrayList arrayList = new ArrayList(list2);
        ArrayList arrayList2 = new ArrayList();
        for (r rVar3 : list) {
            int i3 = rVar3.f3687a;
            if (i3 > 0 && !hashSet2.contains(Integer.valueOf(i3))) {
                arrayList.add(rVar3);
                d.e.b.e.b.k().b(this.f7965c, rVar3);
            }
        }
        for (r rVar4 : list2) {
            int i4 = rVar4.f3687a;
            if (i4 > 0 && !hashSet.contains(Integer.valueOf(i4))) {
                arrayList2.add(Integer.valueOf(rVar4.f3687a));
            }
        }
        if (arrayList2.size() > 0 && z) {
            a(i2, arrayList2);
        }
        return arrayList;
    }

    public final boolean b(int i2) {
        List<r> list = this.f7963a;
        if (list == null) {
            return false;
        }
        for (r rVar : list) {
            if (rVar.f3687a == i2) {
                return true;
            }
        }
        return false;
    }

    private void b(String str, int i2, List<Integer> list) {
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
        q.a(d.e.b.c.i(), aVar, new d(str));
    }

    private static List<r> a(List<r> list, List<r> list2) {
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
        for (r rVar : list) {
            hashSet.add(Integer.valueOf(rVar.f3687a));
        }
        for (r rVar2 : list2) {
            int i2 = rVar2.f3687a;
            if (i2 > 0 && !hashSet.contains(Integer.valueOf(i2))) {
                arrayList.add(rVar2);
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
            com.duoduo.util.v0.a.a(f7961d, "本地有新增铃声，需要同步至服务器");
            a("add", i2, list);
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

    public final boolean a(r rVar) {
        if (rVar == null) {
            return false;
        }
        if (b(rVar.f3687a)) {
            return true;
        }
        if (this.f7963a == null) {
            this.f7963a = new ArrayList();
        }
        this.f7963a.add(rVar);
        d.e.b.e.b.k().b(this.f7965c, rVar);
        a(this.f7965c, rVar.f3687a);
        i.b.a.c.e().c(new i(i.a.DataChanged, null));
        return true;
    }

    public final List<r> a() {
        if (this.f7963a == null) {
            this.f7963a = new ArrayList();
        }
        return this.f7963a;
    }

    public final boolean a(int i2) {
        d.e.b.e.b.k().b(this.f7965c, i2);
        b(this.f7965c, i2);
        for (r rVar : this.f7963a) {
            if (rVar.f3687a == i2) {
                this.f7963a.remove(rVar);
                return true;
            }
        }
        return true;
    }

    public final void a(Video video) {
        k a2 = k.a();
        if (!a2.e("VFav", "" + video.f3577a)) {
            k a3 = k.a();
            a3.d("VFav", "" + video.f3577a);
            if (q.k().f8060d) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Integer.valueOf(video.f3577a));
                b("sv_add", q.k().f8059c.f3717a, arrayList);
            }
        }
    }
}

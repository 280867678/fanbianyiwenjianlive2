package b.c.a;

import b.b.a.c.c.i;
import b.b.a.c.c.s;
import b.c.a.b.a;
import com.zzz.ipfssdk.LogUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class ca {

    /* renamed from: a  reason: collision with root package name */
    public static int f176a = a.f169b;

    /* renamed from: b  reason: collision with root package name */
    public static ca f177b = null;
    public i c = new i();
    public aa[] d;
    public int[] e;
    public Map<String, aa> f;

    public ca() {
        b.c.a.c.a.b().a();
        a();
    }

    public static ca d() {
        ca caVar;
        synchronized (ca.class) {
            if (f177b == null) {
                f177b = new ca();
            }
            caVar = f177b;
        }
        return caVar;
    }

    public final void a() {
        this.d = new aa[f176a];
        int i = 0;
        while (true) {
            int i2 = f176a;
            if (i < i2) {
                this.d[i] = new aa();
                i++;
            } else {
                this.e = new int[i2];
                this.f = new HashMap();
                return;
            }
        }
    }

    public void a(int i) {
        LogUtil.i(LogUtil.TAG_IPFS_SDK, "ProxyHttpServer init!");
        this.c.b(i);
        this.c.a(new ba(this));
    }

    public final void a(int i, int i2) {
        aa[] aaVarArr = new aa[i2];
        aa[] aaVarArr2 = this.d;
        System.arraycopy(aaVarArr2, 0, aaVarArr, 0, aaVarArr2.length);
        for (int i3 = 0; i3 < i2 - i; i3++) {
            aaVarArr[this.d.length + i3] = new aa();
        }
        this.d = aaVarArr;
        this.e = new int[i2];
    }

    public void a(String str) {
        LogUtil.d(LogUtil.TAG_IPFS_SDK_CZ, "deRegisterUri:" + str);
        aa aaVar = this.f.get(str);
        if (aaVar != null) {
            aaVar.c();
            synchronized (this) {
                for (int i = 0; i < f176a; i++) {
                    if (this.d[i] == aaVar) {
                        LogUtil.d(LogUtil.TAG_IPFS_SDK_CZ, "requestHandlerUsing set 0");
                        this.e[i] = 0;
                    }
                }
            }
            this.f.remove(str);
        }
    }

    public void a(String str, s sVar) {
        this.c.a(str, sVar);
    }

    public aa b(String str) {
        aa aaVar;
        synchronized (this) {
            aaVar = this.f.get(str);
        }
        return aaVar;
    }

    public synchronized void b() {
        LogUtil.d(LogUtil.TAG_IPFS_SDK_CZ, "deRegisterUriAll" + this.f.size());
        if (this.f.size() > 0) {
            int i = 0;
            for (Map.Entry<String, aa> entry : this.f.entrySet()) {
                aa value = entry.getValue();
                if (value != null) {
                    i++;
                    value.c();
                    LogUtil.d(LogUtil.TAG_IPFS_SDK_CZ, "deRegisterUriAll stopIndex " + i);
                    for (int i2 = 0; i2 < f176a; i2++) {
                        if (this.d[i2] == value) {
                            LogUtil.d(LogUtil.TAG_IPFS_SDK_CZ, "requestHandlerUsing set 0");
                            this.e[i2] = 0;
                        }
                    }
                }
            }
            this.f.clear();
        }
    }

    public aa c(String str) {
        LogUtil.d(LogUtil.TAG_IPFS_SDK_CZ, "registerUri:" + str);
        aa b2 = b(str);
        if (b2 != null) {
            return b2;
        }
        aa g = g();
        if (g != null) {
            this.f.put(str, g);
            a(str, g);
        }
        return g;
    }

    public ArrayList<aa> c() {
        ArrayList<aa> arrayList;
        synchronized (this) {
            arrayList = new ArrayList<>();
            for (Map.Entry<String, aa> entry : this.f.entrySet()) {
                arrayList.add(entry.getValue());
            }
        }
        return arrayList;
    }

    public void e() {
        synchronized (this) {
            for (int i = 0; i < f176a; i++) {
                if (this.e[i] == 1) {
                    this.d[i].b();
                }
            }
        }
    }

    public void f() {
        int i = f176a;
        f176a = a.f169b;
        int i2 = f176a;
        if (i2 > i) {
            a(i, i2);
        }
    }

    public aa g() {
        synchronized (this) {
            for (int i = 0; i < f176a; i++) {
                StringBuilder sb = new StringBuilder();
                sb.append("get handler at index ");
                sb.append(i);
                LogUtil.d(LogUtil.TAG_IPFS_SDK_CZ, sb.toString());
                if (this.e[i] == 0) {
                    this.e[i] = 1;
                    return this.d[i];
                }
            }
            return null;
        }
    }
}

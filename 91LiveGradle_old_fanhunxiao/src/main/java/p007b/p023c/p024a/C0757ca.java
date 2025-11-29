package p007b.p023c.p024a;

import com.zzz.ipfssdk.LogUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p007b.p012b.p013a.p016c.p019c.AbstractC0676s;
import p007b.p012b.p013a.p016c.p019c.C0662i;
import p007b.p023c.p024a.p026b.C0752a;
import p007b.p023c.p024a.p027c.C0755a;

/* renamed from: b.c.a.ca */
public class C0757ca {

    /* renamed from: a */
    public static int f509a = C0752a.f495b;

    /* renamed from: b */
    public static C0757ca f510b = null;

    /* renamed from: c */
    public C0662i f511c = new C0662i();

    /* renamed from: d */
    public C0750aa[] f512d;

    /* renamed from: e */
    public int[] f513e;

    /* renamed from: f */
    public Map<String, C0750aa> f514f;

    public C0757ca() {
        C0755a.m548b().mo11584a();
        mo11587a();
    }

    /* renamed from: d */
    public static C0757ca m553d() {
        C0757ca caVar;
        synchronized (C0757ca.class) {
            if (f510b == null) {
                f510b = new C0757ca();
            }
            caVar = f510b;
        }
        return caVar;
    }

    /* renamed from: a */
    public final void mo11587a() {
        this.f512d = new C0750aa[f509a];
        int i = 0;
        while (true) {
            int i2 = f509a;
            if (i < i2) {
                this.f512d[i] = new C0750aa();
                i++;
            } else {
                this.f513e = new int[i2];
                this.f514f = new HashMap();
                return;
            }
        }
    }

    /* renamed from: a */
    public void mo11588a(int i) {
        LogUtil.m3269i(LogUtil.TAG_IPFS_SDK, "ProxyHttpServer init!");
        this.f511c.mo11368b(i);
        this.f511c.mo11363a(new C0753ba(this));
    }

    /* renamed from: a */
    public final void mo11589a(int i, int i2) {
        C0750aa[] aaVarArr = new C0750aa[i2];
        C0750aa[] aaVarArr2 = this.f512d;
        System.arraycopy(aaVarArr2, 0, aaVarArr, 0, aaVarArr2.length);
        for (int i3 = 0; i3 < i2 - i; i3++) {
            aaVarArr[this.f512d.length + i3] = new C0750aa();
        }
        this.f512d = aaVarArr;
        this.f513e = new int[i2];
    }

    /* renamed from: a */
    public void mo11590a(String str) {
        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK_CZ, "deRegisterUri:" + str);
        C0750aa aaVar = this.f514f.get(str);
        if (aaVar != null) {
            aaVar.mo11576c();
            synchronized (this) {
                for (int i = 0; i < f509a; i++) {
                    if (this.f512d[i] == aaVar) {
                        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK_CZ, "requestHandlerUsing set 0");
                        this.f513e[i] = 0;
                    }
                }
            }
            this.f514f.remove(str);
        }
    }

    /* renamed from: a */
    public void mo11591a(String str, AbstractC0676s sVar) {
        this.f511c.mo11400a(str, sVar);
    }

    /* renamed from: b */
    public C0750aa mo11592b(String str) {
        C0750aa aaVar;
        synchronized (this) {
            aaVar = this.f514f.get(str);
        }
        return aaVar;
    }

    /* renamed from: b */
    public synchronized void mo11593b() {
        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK_CZ, "deRegisterUriAll" + this.f514f.size());
        if (this.f514f.size() > 0) {
            int i = 0;
            for (Map.Entry<String, C0750aa> entry : this.f514f.entrySet()) {
                C0750aa value = entry.getValue();
                if (value != null) {
                    i++;
                    value.mo11576c();
                    LogUtil.m3267d(LogUtil.TAG_IPFS_SDK_CZ, "deRegisterUriAll stopIndex " + i);
                    for (int i2 = 0; i2 < f509a; i2++) {
                        if (this.f512d[i2] == value) {
                            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK_CZ, "requestHandlerUsing set 0");
                            this.f513e[i2] = 0;
                        }
                    }
                }
            }
            this.f514f.clear();
        }
    }

    /* renamed from: c */
    public C0750aa mo11594c(String str) {
        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK_CZ, "registerUri:" + str);
        C0750aa b = mo11592b(str);
        if (b != null) {
            return b;
        }
        C0750aa g = mo11598g();
        if (g != null) {
            this.f514f.put(str, g);
            mo11591a(str, g);
        }
        return g;
    }

    /* renamed from: c */
    public ArrayList<C0750aa> mo11595c() {
        ArrayList<C0750aa> arrayList;
        synchronized (this) {
            arrayList = new ArrayList<>();
            for (Map.Entry<String, C0750aa> entry : this.f514f.entrySet()) {
                arrayList.add(entry.getValue());
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public void mo11596e() {
        synchronized (this) {
            for (int i = 0; i < f509a; i++) {
                if (this.f513e[i] == 1) {
                    this.f512d[i].mo11574b();
                }
            }
        }
    }

    /* renamed from: f */
    public void mo11597f() {
        int i = f509a;
        f509a = C0752a.f495b;
        int i2 = f509a;
        if (i2 > i) {
            mo11589a(i, i2);
        }
    }

    /* renamed from: g */
    public C0750aa mo11598g() {
        synchronized (this) {
            for (int i = 0; i < f509a; i++) {
                LogUtil.m3267d(LogUtil.TAG_IPFS_SDK_CZ, "get handler at index " + i);
                if (this.f513e[i] == 0) {
                    this.f513e[i] = 1;
                    return this.f512d[i];
                }
            }
            return null;
        }
    }
}

package p063c.p064a.p073b.p074a.p077c;

import android.content.Context;
import java.util.Map;
import p063c.p064a.p073b.p074a.p077c.p080e.C1419c;
import p063c.p064a.p073b.p074a.p077c.p081f.C1425e;

/* renamed from: c.a.b.a.c.a */
/* loaded from: classes.dex */
public class C1410a {

    /* renamed from: a */
    static final C1410a f6532a = new C1410a();

    /* renamed from: b */
    public Context f6533b = null;

    /* renamed from: c */
    public String f6534c = null;

    /* renamed from: d */
    public String f6535d = null;

    /* renamed from: e */
    public String f6536e = null;

    /* renamed from: f */
    public String f6537f = null;

    /* renamed from: g */
    public String f6538g = null;

    /* renamed from: h */
    public String f6539h = null;

    /* renamed from: i */
    public String f6540i = null;

    /* renamed from: j */
    public Boolean f6541j = Boolean.FALSE;

    /* renamed from: k */
    public String f6542k = null;

    /* renamed from: l */
    private C1412c f6543l = new C1412c();

    /* renamed from: a */
    private Boolean m20780a() {
        if (this.f6534c == null || this.f6537f == null || this.f6535d == null || this.f6533b == null) {
            C1425e.m20728b("have send args is null，you must init first. appId " + this.f6534c + " appVersion " + this.f6537f + " appKey " + this.f6535d);
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }

    /* renamed from: b */
    public void m20779b(Context context, String str, String str2, String str3, String str4, String str5) {
        this.f6533b = context;
        this.f6534c = str;
        this.f6535d = str2;
        this.f6537f = str3;
        this.f6538g = str4;
        this.f6539h = str5;
    }

    /* renamed from: c */
    public Boolean m20778c(String str, long j, String str2, int i, Object obj, Object obj2, Object obj3, Map<String, String> map) {
        String str3;
        if (m20780a().booleanValue()) {
            if (str == null) {
                String str4 = this.f6540i;
                if (str4 == null) {
                    str4 = "h-adashx.ut.taobao.com";
                }
                str3 = str4;
            } else {
                str3 = str;
            }
            return Boolean.valueOf(C1419c.m20763a(this, this.f6535d, this.f6533b, str3, j, str2, i, obj, obj2, obj3, map));
        }
        return Boolean.FALSE;
    }
}

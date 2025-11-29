package p063c.p064a.p073b.p074a.p077c;

import android.content.Context;
import java.util.Map;
import p063c.p064a.p073b.p074a.p077c.p080e.C1427c;
import p063c.p064a.p073b.p074a.p077c.p081f.C1433e;

/* renamed from: c.a.b.a.c.a */
/* loaded from: classes.dex */
public class C1418a {

    /* renamed from: a */
    static final C1418a f6519a = new C1418a();

    /* renamed from: b */
    public Context f6520b = null;

    /* renamed from: c */
    public String f6521c = null;

    /* renamed from: d */
    public String f6522d = null;

    /* renamed from: e */
    public String f6523e = null;

    /* renamed from: f */
    public String f6524f = null;

    /* renamed from: g */
    public String f6525g = null;

    /* renamed from: h */
    public String f6526h = null;

    /* renamed from: i */
    public String f6527i = null;

    /* renamed from: j */
    public Boolean f6528j = Boolean.FALSE;

    /* renamed from: k */
    public String f6529k = null;

    /* renamed from: l */
    private C1420c f6530l = new C1420c();

    /* renamed from: a */
    private Boolean m21825a() {
        if (this.f6521c == null || this.f6524f == null || this.f6522d == null || this.f6520b == null) {
            C1433e.m21773b("have send args is null，you must init first. appId " + this.f6521c + " appVersion " + this.f6524f + " appKey " + this.f6522d);
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }

    /* renamed from: b */
    public void m21824b(Context context, String str, String str2, String str3, String str4, String str5) {
        this.f6520b = context;
        this.f6521c = str;
        this.f6522d = str2;
        this.f6524f = str3;
        this.f6525g = str4;
        this.f6526h = str5;
    }

    /* renamed from: c */
    public Boolean m21823c(String str, long j, String str2, int i, Object obj, Object obj2, Object obj3, Map<String, String> map) {
        String str3;
        if (m21825a().booleanValue()) {
            if (str == null) {
                String str4 = this.f6527i;
                if (str4 == null) {
                    str4 = "h-adashx.ut.taobao.com";
                }
                str3 = str4;
            } else {
                str3 = str;
            }
            return Boolean.valueOf(C1427c.m21808a(this, this.f6522d, this.f6520b, str3, j, str2, i, obj, obj2, obj3, map));
        }
        return Boolean.FALSE;
    }
}

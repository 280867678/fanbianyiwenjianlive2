package p063c.p064a.p073b.p074a.p077c;

import android.content.Context;
import java.util.Map;
import p063c.p064a.p073b.p074a.p077c.p080e.C1401c;
import p063c.p064a.p073b.p074a.p077c.p081f.C1407e;

/* renamed from: c.a.b.a.c.a */
/* loaded from: classes.dex */
public class C1392a {

    /* renamed from: a */
    static final C1392a f6526a = new C1392a();

    /* renamed from: b */
    public Context f6527b = null;

    /* renamed from: c */
    public String f6528c = null;

    /* renamed from: d */
    public String f6529d = null;

    /* renamed from: e */
    public String f6530e = null;

    /* renamed from: f */
    public String f6531f = null;

    /* renamed from: g */
    public String f6532g = null;

    /* renamed from: h */
    public String f6533h = null;

    /* renamed from: i */
    public String f6534i = null;

    /* renamed from: j */
    public Boolean f6535j = Boolean.FALSE;

    /* renamed from: k */
    public String f6536k = null;

    /* renamed from: l */
    private C1394c f6537l = new C1394c();

    /* renamed from: a */
    private Boolean m7254a() {
        if (this.f6528c == null || this.f6531f == null || this.f6529d == null || this.f6527b == null) {
            C1407e.m7306b("have send args is null，you must init first. appId " + this.f6528c + " appVersion " + this.f6531f + " appKey " + this.f6529d);
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }

    /* renamed from: b */
    public void mo6721b(Context context, String str, String str2, String str3, String str4, String str5) {
        this.f6527b = context;
        this.f6528c = str;
        this.f6529d = str2;
        this.f6531f = str3;
        this.f6532g = str4;
        this.f6533h = str5;
    }

    /* renamed from: c */
    public Boolean mo6722c(String str, long j, String str2, int i, Object obj, Object obj2, Object obj3, Map<String, String> map) {
        String str3;
        if (m7254a().booleanValue()) {
            if (str == null) {
                String str4 = this.f6534i;
                if (str4 == null) {
                    str4 = "h-adashx.ut.taobao.com";
                }
                str3 = str4;
            } else {
                str3 = str;
            }
            return Boolean.valueOf(C1401c.m7271a(this, this.f6529d, this.f6527b, str3, j, str2, i, obj, obj2, obj3, map));
        }
        return Boolean.FALSE;
    }
}

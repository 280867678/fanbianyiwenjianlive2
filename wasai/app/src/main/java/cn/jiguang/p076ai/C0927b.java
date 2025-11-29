package cn.jiguang.p076ai;

import android.content.Context;
import android.net.Uri;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p125o.C1232d;

/* renamed from: cn.jiguang.ai.b */
/* loaded from: classes.dex */
public class C0927b {

    /* renamed from: a */
    private Context f5235a;

    /* renamed from: b */
    private Uri f5236b;

    public C0927b(Context context) {
        this.f5235a = context;
        String h = C1232d.m19086h("k97muQEI3n3mlJTZdD9q3lC6tvCVkeY7wPOrf0wd0l4zQtrGyn5uq0enBKOySISr");
        C0972a.m20678b("NubiaOpenIDHelper", "url: " + h);
        this.f5236b = Uri.parse(h);
    }

    /* renamed from: a */
    public String m20830a() {
        try {
            return C0926a.m20832a(this.f5235a, this.f5235a.getPackageName(), this.f5236b);
        } catch (Exception e) {
            C0972a.m20675e("NubiaOpenIDHelper", "get Ids-aa error: " + e.getMessage());
            return "";
        }
    }

    /* renamed from: b */
    public String m20829b() {
        try {
            return C0926a.m20833a(this.f5235a, this.f5236b);
        } catch (Exception e) {
            C0972a.m20675e("NubiaOpenIDHelper", "get Ids-oa error: " + e.getMessage());
            return "";
        }
    }

    /* renamed from: c */
    public String m20828c() {
        try {
            return C0926a.m20831b(this.f5235a, this.f5235a.getPackageName(), this.f5236b);
        } catch (Exception e) {
            C0972a.m20675e("NubiaOpenIDHelper", "get Ids-va error: " + e.getMessage());
            return "";
        }
    }
}

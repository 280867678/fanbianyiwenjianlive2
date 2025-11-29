package cn.jiguang.p120j;

import android.content.Context;
import cn.jiguang.common.app.entity.C1161b;
import cn.jiguang.common.app.helper.C1168b;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p119i.C1199a;
import cn.jiguang.p125o.AbstractC1225a;
import cn.jiguang.p125o.C1232d;
import com.huawei.hms.framework.common.ExceptionCode;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cn.jiguang.j.f */
/* loaded from: classes.dex */
public class C1210f extends AbstractC1225a {

    /* renamed from: a */
    private static C1210f f6195a;

    /* renamed from: b */
    private Context f6196b;

    /* renamed from: a */
    public static C1210f m19281a() {
        if (f6195a == null) {
            synchronized (C1210f.class) {
                if (f6195a == null) {
                    f6195a = new C1210f();
                }
            }
        }
        return f6195a;
    }

    /* renamed from: a */
    private JSONArray m19280a(List<C1161b> list) {
        JSONObject b;
        JSONArray jSONArray = new JSONArray();
        for (C1161b bVar : list) {
            if (!(bVar.f6024f == 0 || (b = bVar.m19661b(128)) == null)) {
                jSONArray.put(b);
            }
        }
        return jSONArray;
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected String mo18965a(Context context) {
        this.f6196b = context;
        return "JAppSdk";
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: b */
    protected boolean mo19214b() {
        return C1199a.m19304a().m19303a(ExceptionCode.CRASH_EXCEPTION);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: c */
    public void mo18962c(Context context, String str) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: d */
    public void mo18961d(Context context, String str) {
        if (C1199a.m19304a().m19303a(ExceptionCode.CRASH_EXCEPTION)) {
            C0972a.m20678b("JAppSdk", "doBusiness");
            try {
                List<C1161b> a = C1168b.m19626a(context, true, true);
                if (a != null && !a.isEmpty()) {
                    JSONArray a2 = m19280a(a);
                    if (!(a2 == null || a2.length() == 0)) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("data", a2);
                        C1232d.m19122a(context, jSONObject, "app_sdk");
                        C1232d.m19127a(context, (Object) jSONObject);
                        super.mo18961d(context, str);
                        return;
                    }
                    return;
                }
                C0972a.m20675e("JAppSdk", "there are no data to report");
            } catch (Throwable th) {
                C0972a.m20675e("JAppSdk", "package json exception:" + th.getMessage());
            }
        }
    }
}

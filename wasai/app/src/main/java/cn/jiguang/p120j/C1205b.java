package cn.jiguang.p120j;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.common.app.entity.C1161b;
import cn.jiguang.common.app.helper.C1168b;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p119i.C1199a;
import cn.jiguang.p125o.AbstractC1225a;
import cn.jiguang.p125o.C1232d;
import cn.jiguang.p136z.C1295c;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.j.b */
/* loaded from: classes.dex */
public class C1205b extends AbstractC1225a {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: c */
    private static volatile C1205b f6178c;

    /* renamed from: a */
    private Context f6179a;

    /* renamed from: b */
    private List<C1161b> f6180b;

    /* renamed from: a */
    public static C1205b m19291a() {
        if (f6178c == null) {
            synchronized (C1205b.class) {
                if (f6178c == null) {
                    f6178c = new C1205b();
                }
            }
        }
        return f6178c;
    }

    /* renamed from: a */
    private JSONArray m19290a(List<C1161b> list) {
        JSONArray jSONArray = new JSONArray();
        for (C1161b bVar : list) {
            JSONObject a = bVar.m19663a(128);
            if (a != null) {
                jSONArray.put(a);
            }
        }
        return jSONArray;
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected String mo18965a(Context context) {
        this.f6179a = context;
        return "JAppAll";
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: b */
    protected boolean mo19214b() {
        C0972a.m20678b("JAppAll", "for googlePlay:false");
        return C1199a.m19304a().m19303a(1100);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: c */
    public void mo18962c(Context context, String str) {
        if (C1199a.m19304a().m19303a(1100)) {
            this.f6180b = C1168b.m19626a(context, true, false);
            List<C1161b> list = this.f6180b;
            if (list == null || list.isEmpty()) {
                C0972a.m20675e("JAppAll", "collect failed, installedAppList is empty");
                return;
            }
            C0972a.m20678b("JAppAll", "collect success");
            super.mo18962c(context, str);
            String a = C1168b.m19621a(this.f6180b);
            if (!TextUtils.isEmpty(a)) {
                C0972a.m20678b("JAppAll", "save appList [" + a + "]");
                C1295c.m18806d(context, "bal.catch");
                C1295c.m18814a(context, "bal.catch", a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: d */
    public void mo18961d(Context context, String str) {
        ArrayList<JSONArray> a;
        if (C1199a.m19304a().m19303a(1100)) {
            try {
            } catch (JSONException e) {
                C0972a.m20675e("JAppAll", "package json exception:" + e.getMessage());
            }
            if (this.f6180b != null && !this.f6180b.isEmpty()) {
                JSONArray a2 = m19290a(this.f6180b);
                if (!(a2 == null || a2.length() == 0 || (a = C1168b.m19619a(a2)) == null || a.isEmpty())) {
                    int i = 0;
                    int i2 = C1168b.m19614c(context) ? 1 : 0;
                    int size = a.size();
                    while (i < size) {
                        JSONObject jSONObject = new JSONObject();
                        i++;
                        jSONObject.put("slice_index", i);
                        jSONObject.put("slice_count", size);
                        jSONObject.put("query_permission", i2);
                        jSONObject.put("data", a.get(i));
                        C1232d.m19122a(context, jSONObject, "app_list");
                        C1232d.m19127a(context, (Object) jSONObject);
                        super.mo18961d(context, str);
                    }
                    this.f6180b = null;
                    return;
                }
                return;
            }
            C0972a.m20675e("JAppAll", "there are no data to report");
        }
    }
}

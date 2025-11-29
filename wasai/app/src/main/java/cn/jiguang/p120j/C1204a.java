package cn.jiguang.p120j;

import android.annotation.SuppressLint;
import android.content.Context;
import cn.jiguang.common.app.entity.C1160a;
import cn.jiguang.common.app.helper.C1166a;
import cn.jiguang.common.app.helper.C1168b;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p119i.C1199a;
import cn.jiguang.p125o.AbstractC1225a;
import cn.jiguang.p125o.C1229b;
import cn.jiguang.p125o.C1232d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cn.jiguang.j.a */
/* loaded from: classes.dex */
public class C1204a extends AbstractC1225a {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: d */
    private static volatile C1204a f6174d;

    /* renamed from: a */
    private Context f6175a;

    /* renamed from: b */
    private AtomicBoolean f6176b = new AtomicBoolean(false);

    /* renamed from: c */
    private AtomicBoolean f6177c = new AtomicBoolean(true);

    /* renamed from: a */
    public static C1204a m19293a() {
        if (f6174d == null) {
            synchronized (C1204a.class) {
                if (f6174d == null) {
                    f6174d = new C1204a();
                }
            }
        }
        return f6174d;
    }

    /* renamed from: a */
    private JSONArray m19292a(List<C1160a> list) {
        JSONArray jSONArray = new JSONArray();
        for (C1160a aVar : list) {
            JSONObject b = aVar.m19666b(128);
            if (b != null) {
                jSONArray.put(b);
            }
        }
        return jSONArray;
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected String mo18965a(Context context) {
        this.f6175a = context;
        return "JAppActive";
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected boolean mo18986a(Context context, String str) {
        if (!this.f6177c.get()) {
            return C1229b.m19198a(context, str);
        }
        this.f6177c.set(false);
        return true;
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: b */
    protected boolean mo19214b() {
        C0972a.m20678b("JAppActive", "for googlePlay:false");
        return C1199a.m19304a().m19303a(1104);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: b */
    public boolean mo18993b(Context context, String str) {
        return !this.f6176b.get();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: c */
    public void mo18962c(Context context, String str) {
        if (C1199a.m19304a().m19303a(1104)) {
            C1166a.m19647a().m19645a(context);
            super.mo18962c(context, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: d */
    public void mo18961d(Context context, String str) {
        if (C1199a.m19304a().m19303a(1104)) {
            try {
                HashMap<String, C1160a> b = C1166a.m19647a().m19641b(context);
                if (b != null && !b.isEmpty()) {
                    JSONArray a = m19292a(new ArrayList(b.values()));
                    if (a.length() == 0) {
                        C0972a.m20675e("JAppActive", "there are no data to report");
                        return;
                    }
                    ArrayList<JSONArray> a2 = C1168b.m19619a(a);
                    if (a2 != null && !a2.isEmpty()) {
                        int i = 0;
                        int size = a2.size();
                        while (i < size) {
                            JSONObject jSONObject = new JSONObject();
                            i++;
                            jSONObject.put("slice_index", i);
                            jSONObject.put("slice_count", size);
                            jSONObject.put("data", a2.get(i));
                            C1232d.m19122a(context, jSONObject, "app_active");
                            C1232d.m19127a(context, (Object) jSONObject);
                            this.f6176b.set(true);
                            super.mo18961d(context, str);
                        }
                        C1166a.m19647a().m19639c(context);
                        return;
                    }
                    return;
                }
                C0972a.m20675e("JAppActive", "no collect active data to report");
            } catch (Throwable th) {
                C0972a.m20675e("JAppActive", "package json exception:" + th.getMessage());
            }
        }
    }
}

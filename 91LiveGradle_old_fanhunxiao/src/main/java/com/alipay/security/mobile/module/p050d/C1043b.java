package com.alipay.security.mobile.module.p050d;

import com.alipay.security.mobile.module.http.p051v2.AbstractC1054a;
import com.alipay.security.mobile.module.p046a.C1031b;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import org.json.JSONObject;

/* renamed from: com.alipay.security.mobile.module.d.b */
public final class C1043b {

    /* renamed from: a */
    private File f1144a = null;

    /* renamed from: b */
    private AbstractC1054a f1145b = null;

    public C1043b(String str, AbstractC1054a aVar) {
        this.f1144a = new File(str);
        this.f1145b = aVar;
    }

    /* renamed from: a */
    private static String m1557a(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", DatabaseFieldConfigLoader.FIELD_NAME_ID);
            jSONObject.put("error", str);
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: b */
    public synchronized void m1559b() {
        if (this.f1144a != null) {
            if (this.f1144a.exists() && this.f1144a.isDirectory() && this.f1144a.list().length != 0) {
                ArrayList arrayList = new ArrayList();
                for (String str : this.f1144a.list()) {
                    arrayList.add(str);
                }
                Collections.sort(arrayList);
                String str2 = (String) arrayList.get(arrayList.size() - 1);
                int size = arrayList.size();
                if (str2.equals(new SimpleDateFormat("yyyyMMdd").format(Calendar.getInstance().getTime()) + ".log")) {
                    if (arrayList.size() >= 2) {
                        str2 = (String) arrayList.get(arrayList.size() - 2);
                        size--;
                    } else {
                        return;
                    }
                }
                if (!this.f1145b.mo12811a(m1557a(C1031b.m1483a(this.f1144a.getAbsolutePath(), str2)))) {
                    size--;
                }
                for (int i = 0; i < size; i++) {
                    new File(this.f1144a, (String) arrayList.get(i)).delete();
                }
            }
        }
    }

    /* renamed from: a */
    public final void mo12802a() {
        new Thread(new RunnableC1044c(this)).start();
    }
}

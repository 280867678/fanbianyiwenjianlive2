package com.alipay.p066b.p067a.p068a.p073d;

import com.alipay.p066b.p067a.p068a.p069a.C2692b;
import com.alipay.p066b.p067a.p068a.p074e.p077c.AbstractC2715a;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import org.json.JSONObject;

/* renamed from: com.alipay.b.a.a.d.b */
/* loaded from: classes2.dex */
public final class C2704b {

    /* renamed from: a */
    private File f5293a;

    /* renamed from: b */
    private AbstractC2715a f5294b;

    public C2704b(String str, AbstractC2715a aVar) {
        this.f5293a = null;
        this.f5294b = null;
        this.f5293a = new File(str);
        this.f5294b = aVar;
    }

    /* renamed from: a */
    private static String m66909a(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "id");
            jSONObject.put("error", str);
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public synchronized void m66908b() {
        if (this.f5293a != null) {
            if (this.f5293a.exists() && this.f5293a.isDirectory() && this.f5293a.list().length != 0) {
                ArrayList arrayList = new ArrayList();
                for (String str : this.f5293a.list()) {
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
                if (!this.f5294b.mo66890a(m66909a(C2692b.m66985a(this.f5293a.getAbsolutePath(), str2)))) {
                    size--;
                }
                for (int i = 0; i < size; i++) {
                    new File(this.f5293a, (String) arrayList.get(i)).delete();
                }
            }
        }
    }

    /* renamed from: a */
    public final void m66911a() {
        new Thread(new RunnableC2705c(this)).start();
    }
}

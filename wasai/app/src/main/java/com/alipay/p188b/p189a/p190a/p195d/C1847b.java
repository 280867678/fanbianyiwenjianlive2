package com.alipay.p188b.p189a.p190a.p195d;

import com.alipay.p188b.p189a.p190a.p191a.C1835b;
import com.alipay.p188b.p189a.p190a.p196e.p198b.AbstractC1856a;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import org.json.JSONObject;

/* renamed from: com.alipay.b.a.a.d.b */
/* loaded from: classes.dex */
public final class C1847b {

    /* renamed from: a */
    private File f8115a;

    /* renamed from: b */
    private AbstractC1856a f8116b;

    public C1847b(String str, AbstractC1856a aVar) {
        this.f8115a = null;
        this.f8116b = null;
        this.f8115a = new File(str);
        this.f8116b = aVar;
    }

    /* renamed from: a */
    private static String m16521a(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "id");
            jSONObject.put("error", str);
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final synchronized void m16522a() {
        if (this.f8115a != null) {
            if (this.f8115a.exists() && this.f8115a.isDirectory() && this.f8115a.list().length != 0) {
                ArrayList arrayList = new ArrayList();
                for (String str : this.f8115a.list()) {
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
                if (!this.f8116b.mo16507a(m16521a(C1835b.m16600a(this.f8115a.getAbsolutePath(), str2)))) {
                    size--;
                }
                for (int i = 0; i < size; i++) {
                    new File(this.f8115a, (String) arrayList.get(i)).delete();
                }
            }
        }
    }
}

package com.alipay.security.mobile.module.p021d;

import com.alipay.security.mobile.module.http.p022v2.AbstractC1109a;
import com.alipay.security.mobile.module.p017a.C1085b;
import com.slzhibo.library.utils.DateUtils;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import org.json.JSONObject;

/* renamed from: com.alipay.security.mobile.module.d.b */
/* loaded from: classes.dex */
public final class C1097b {

    /* renamed from: a */
    private File f759a;

    /* renamed from: b */
    private AbstractC1109a f760b;

    public C1097b(String str, AbstractC1109a aVar) {
        this.f759a = null;
        this.f760b = null;
        this.f759a = new File(str);
        this.f760b = aVar;
    }

    /* renamed from: a */
    private static String m1923a(String str) {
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
    public synchronized void m1922b() {
        if (this.f759a != null) {
            if (this.f759a.exists() && this.f759a.isDirectory() && this.f759a.list().length != 0) {
                ArrayList arrayList = new ArrayList();
                for (String str : this.f759a.list()) {
                    arrayList.add(str);
                }
                Collections.sort(arrayList);
                String str2 = (String) arrayList.get(arrayList.size() - 1);
                int size = arrayList.size();
                if (str2.equals(new SimpleDateFormat(DateUtils.C_DATE_PATTON_DATE_CHINA_9).format(Calendar.getInstance().getTime()) + ".log")) {
                    if (arrayList.size() >= 2) {
                        str2 = (String) arrayList.get(arrayList.size() - 2);
                        size--;
                    } else {
                        return;
                    }
                }
                if (!this.f760b.mo1901a(m1923a(C1085b.m1999a(this.f759a.getAbsolutePath(), str2)))) {
                    size--;
                }
                for (int i = 0; i < size; i++) {
                    new File(this.f759a, (String) arrayList.get(i)).delete();
                }
            }
        }
    }

    /* renamed from: a */
    public final void m1925a() {
        new Thread(new RunnableC1098c(this)).start();
    }
}

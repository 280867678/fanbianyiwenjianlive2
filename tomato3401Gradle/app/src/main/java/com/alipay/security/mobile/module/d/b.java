package com.alipay.security.mobile.module.d;

import com.alipay.security.mobile.module.http.v2.a;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.tomatolive.library.utils.DateUtils;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private File f440a;

    /* renamed from: b  reason: collision with root package name */
    private a f441b;

    public b(String str, a aVar) {
        this.f440a = null;
        this.f441b = null;
        this.f440a = new File(str);
        this.f441b = aVar;
    }

    private static String a(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", DatabaseFieldConfigLoader.FIELD_NAME_ID);
            jSONObject.put("error", str);
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b() {
        if (this.f440a != null) {
            if (this.f440a.exists() && this.f440a.isDirectory() && this.f440a.list().length != 0) {
                ArrayList arrayList = new ArrayList();
                for (String str : this.f440a.list()) {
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
                if (!this.f441b.a(a(com.alipay.security.mobile.module.a.b.a(this.f440a.getAbsolutePath(), str2)))) {
                    size--;
                }
                for (int i = 0; i < size; i++) {
                    new File(this.f440a, (String) arrayList.get(i)).delete();
                }
            }
        }
    }

    public final void a() {
        new Thread(new c(this)).start();
    }
}

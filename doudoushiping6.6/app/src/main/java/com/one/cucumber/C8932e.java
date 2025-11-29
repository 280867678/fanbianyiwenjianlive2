package com.one.cucumber;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.DataCollectionBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.one.cucumber.e */
/* loaded from: classes3.dex */
public class C8932e {

    /* renamed from: a */
    private static final String f29454a = "Track-埋点";

    /* renamed from: b */
    private static CopyOnWriteArrayList<DataCollectionBean> f29455b;

    /* renamed from: c */
    private static volatile C8932e f29456c;

    /* renamed from: a */
    public static C8932e m41313a() {
        if (f29456c == null) {
            synchronized (C8932e.class) {
                if (f29456c == null) {
                    f29456c = new C8932e();
                }
            }
        }
        return f29456c;
    }

    private C8932e() {
        if (f29455b == null) {
            synchronized (ConcurrentHashMap.class) {
                if (f29455b == null) {
                    f29455b = new CopyOnWriteArrayList<>();
                }
            }
        }
    }

    /* renamed from: b */
    private void m41309b(String str, String str2, String str3) {
        DataCollectionBean dataCollectionBean = new DataCollectionBean();
        dataCollectionBean.setModule(str);
        dataCollectionBean.setSubModule(str2);
        dataCollectionBean.setContent(str3);
        int i = 0;
        while (true) {
            if (i >= f29455b.size()) {
                i = -1;
                break;
            } else if (TextUtils.equals(f29455b.get(i).key(), dataCollectionBean.key())) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            f29455b.get(i).addLogSum();
        } else {
            f29455b.add(dataCollectionBean);
        }
    }

    /* renamed from: a */
    public static void m41311a(String str, String str2, String... strArr) {
        if (strArr.length != 0) {
            for (String str3 : strArr) {
                if (TextUtils.isEmpty(str3) || str3.startsWith("useless-")) {
                    return;
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(C16737c.f52603s);
            sb.append(str2);
            sb.append(C16737c.f52603s);
            if (strArr.length == 1) {
                sb.append(strArr[0]);
            } else {
                for (int i = 0; i < strArr.length; i++) {
                    sb.append(strArr[i]);
                    if (i != strArr.length - 1) {
                        sb.append(C16737c.f52603s);
                    }
                }
            }
            m41313a().m41309b(str, str2, sb.toString());
            return;
        }
        throw new RuntimeException("content.length == 0，必须传第三个参数");
    }

    /* renamed from: a */
    public static void m41312a(String str, String str2, String str3) {
        DataCollectionBean dataCollectionBean = new DataCollectionBean();
        dataCollectionBean.setModule(str);
        dataCollectionBean.setSubModule(str2);
        dataCollectionBean.setContent(str3);
        dataCollectionBean.setLogSum(1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(dataCollectionBean);
        C8940b.m41303c(C8915i.f29234bx).m41250a("data", new Gson().toJson(arrayList)).m41244d();
    }

    /* renamed from: b */
    public static void m41310b() {
        CopyOnWriteArrayList<DataCollectionBean> copyOnWriteArrayList = f29455b;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            C8940b.m41303c(C8915i.f29234bx).m41250a("data", new Gson().toJson(f29455b)).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.e.1
                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                    C8932e.f29455b.clear();
                }
            });
        }
    }
}

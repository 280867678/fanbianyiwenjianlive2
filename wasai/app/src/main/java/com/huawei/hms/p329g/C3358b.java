package com.huawei.hms.p329g;

import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* renamed from: com.huawei.hms.g.b */
/* loaded from: classes.dex */
public class C3358b {

    /* renamed from: a */
    private List<C3376bq> f15851a;

    /* renamed from: b */
    private String f15852b;

    /* renamed from: c */
    private String f15853c;

    /* renamed from: d */
    private String f15854d;

    public C3358b(List<C3376bq> list, String str, String str2, String str3) {
        this.f15851a = list;
        this.f15852b = str;
        this.f15853c = str2;
        this.f15854d = str3;
    }

    /* renamed from: a */
    private void m8596a(List<C3376bq> list, String str, String str2) {
        if (!list.isEmpty()) {
            int size = (list.size() / 500) + 1;
            for (int i = 0; i < size; i++) {
                int i2 = i * 500;
                List<C3376bq> subList = list.subList(i2, Math.min(list.size(), i2 + 500));
                String replace = UUID.randomUUID().toString().replace("-", "");
                long currentTimeMillis = System.currentTimeMillis();
                long g = AbstractC3353ax.m8619g(str2, str) * JConstants.DAY;
                ArrayList arrayList = new ArrayList();
                for (C3376bq bqVar : subList) {
                    if (!C3407z.m8336a(bqVar.m8465c(), currentTimeMillis, g)) {
                        arrayList.add(bqVar);
                    }
                }
                if (arrayList.size() > 0) {
                    new C3380c(str2, str, this.f15854d, arrayList, replace).m8448a();
                } else {
                    C3385g.m8413c("DataOrganizeHandler", "No data to report handler");
                }
            }
        }
    }

    /* renamed from: a */
    public void m8597a() {
        if ("_default_config_tag".equals(this.f15853c)) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            for (C3376bq bqVar : this.f15851a) {
                String b = bqVar.m8467b();
                if (TextUtils.isEmpty(b) || "oper".equals(b)) {
                    arrayList4.add(bqVar);
                } else if ("maint".equals(b)) {
                    arrayList.add(bqVar);
                } else if ("preins".equals(b)) {
                    arrayList2.add(bqVar);
                } else if ("diffprivacy".equals(b)) {
                    arrayList3.add(bqVar);
                }
            }
            m8596a(arrayList4, "oper", "_default_config_tag");
            m8596a(arrayList, "maint", "_default_config_tag");
            m8596a(arrayList2, "preins", "_default_config_tag");
            m8596a(arrayList3, "diffprivacy", "_default_config_tag");
            return;
        }
        m8596a(this.f15851a, this.f15853c, this.f15852b);
    }
}

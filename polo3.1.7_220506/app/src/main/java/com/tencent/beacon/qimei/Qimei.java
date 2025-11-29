package com.tencent.beacon.qimei;

import android.text.TextUtils;
import java.util.Map;

/* loaded from: classes2.dex */
public final class Qimei {

    /* renamed from: a */
    public String f10189a;

    /* renamed from: b */
    public String f10190b;

    /* renamed from: c */
    public Map<String, String> f10191c;

    public Qimei() {
        this("", "", null);
    }

    /* renamed from: a */
    public void m12537a(String str) {
        this.f10190b = str;
    }

    /* renamed from: b */
    public void m12535b(String str) {
        this.f10189a = str;
    }

    public Map<String, String> getQimeiMap() {
        return this.f10191c;
    }

    public String getQimeiNew() {
        return this.f10190b;
    }

    public String getQimeiOld() {
        return this.f10189a;
    }

    public boolean isEmpty() {
        Map<String, String> map = this.f10191c;
        return map == null || map.isEmpty();
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("Qimei:");
        sb.append(this.f10189a);
        if (TextUtils.isEmpty(this.f10190b)) {
            str = "";
        } else {
            str = "\nQimei3:" + this.f10190b;
        }
        sb.append(str);
        return sb.toString();
    }

    public Qimei(String str) {
        this(str, "", null);
    }

    /* renamed from: a */
    public void m12536a(Map<String, String> map) {
        this.f10191c = map;
    }

    public Qimei(String str, String str2, Map<String, String> map) {
        this.f10189a = str == null ? "" : str;
        this.f10190b = str2 == null ? "" : str2;
        this.f10191c = map;
    }
}

package com.tencent.beacon.qimei;

import android.text.TextUtils;
import java.util.Map;

/* loaded from: classes2.dex */
public final class Qimei {

    /* renamed from: a  reason: collision with root package name */
    public String f6236a;

    /* renamed from: b  reason: collision with root package name */
    public String f6237b;

    /* renamed from: c  reason: collision with root package name */
    public Map<String, String> f6238c;

    public Qimei() {
        this("", "", null);
    }

    public void a(String str) {
        this.f6237b = str;
    }

    public void b(String str) {
        this.f6236a = str;
    }

    public Map<String, String> getQimeiMap() {
        return this.f6238c;
    }

    public String getQimeiNew() {
        return this.f6237b;
    }

    public String getQimeiOld() {
        return this.f6236a;
    }

    public boolean isEmpty() {
        Map<String, String> map = this.f6238c;
        return map == null || map.isEmpty();
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("Qimei:");
        sb.append(this.f6236a);
        if (TextUtils.isEmpty(this.f6237b)) {
            str = "";
        } else {
            str = "\nQimei3:" + this.f6237b;
        }
        sb.append(str);
        return sb.toString();
    }

    public Qimei(String str) {
        this(str, "", null);
    }

    public void a(Map<String, String> map) {
        this.f6238c = map;
    }

    public Qimei(String str, String str2, Map<String, String> map) {
        this.f6236a = str == null ? "" : str;
        this.f6237b = str2 == null ? "" : str2;
        this.f6238c = map;
    }
}

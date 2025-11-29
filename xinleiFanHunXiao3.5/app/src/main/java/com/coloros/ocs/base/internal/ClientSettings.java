package com.coloros.ocs.base.internal;

import com.coloros.ocs.base.common.Feature;
import java.util.List;

/* loaded from: classes7.dex */
public class ClientSettings {

    /* renamed from: a */
    private String f1000a;

    /* renamed from: b */
    private int f1001b;

    /* renamed from: c */
    private List<Feature> f1002c;

    public ClientSettings(String str, int i, List<Feature> list) {
        this.f1000a = str;
        this.f1001b = i;
        this.f1002c = list;
    }

    public String getPackageName() {
        return this.f1000a;
    }

    public int getVersionCode() {
        return this.f1001b;
    }

    public List<Feature> getList() {
        return this.f1002c;
    }
}

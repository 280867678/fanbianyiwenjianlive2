package com.one.cucumber.entity;

import com.contrarywind.p133b.AbstractC4103a;

/* loaded from: classes4.dex */
public class ProvinceBean implements AbstractC4103a {
    private String description;

    /* renamed from: id */
    private long f29542id;
    private String name;
    private String others;

    public ProvinceBean(long j, String str, String str2, String str3) {
        this.f29542id = j;
        this.name = str;
        this.description = str2;
        this.others = str3;
    }

    public long getId() {
        return this.f29542id;
    }

    public void setId(long j) {
        this.f29542id = j;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public String getOthers() {
        return this.others;
    }

    public void setOthers(String str) {
        this.others = str;
    }

    @Override // com.contrarywind.p133b.AbstractC4103a
    public String getPickerViewText() {
        return this.name;
    }
}

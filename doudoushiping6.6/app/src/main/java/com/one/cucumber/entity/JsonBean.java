package com.one.cucumber.entity;

import com.contrarywind.p133b.AbstractC4103a;
import java.util.List;

/* loaded from: classes4.dex */
public class JsonBean implements AbstractC4103a {
    private List<CityBean> city;
    private String name;

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public List<CityBean> getCityList() {
        return this.city;
    }

    public void setCityList(List<CityBean> list) {
        this.city = list;
    }

    @Override // com.contrarywind.p133b.AbstractC4103a
    public String getPickerViewText() {
        return this.name;
    }

    /* loaded from: classes4.dex */
    public static class CityBean {
        private List<String> area;
        private String name;

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public List<String> getArea() {
            return this.area;
        }

        public void setArea(List<String> list) {
            this.area = list;
        }
    }
}

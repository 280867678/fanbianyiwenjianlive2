package com.seven.movie.commonres.entity;

import java.util.List;

/* loaded from: classes10.dex */
public class AddressEntity {
    private List<CityEntity> city;
    private String name;

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public List<CityEntity> getCity() {
        return this.city;
    }

    public void setCity(List<CityEntity> list) {
        this.city = list;
    }
}

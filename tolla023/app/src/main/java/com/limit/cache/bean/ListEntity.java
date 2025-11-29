package com.limit.cache.bean;

import com.basics.frame.bean.Advertisment;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public class ListEntity<T> implements Serializable {
    Advertisment adv;
    List<T> list;
    String title;

    public Advertisment getAdv() {
        return this.adv;
    }

    public List<T> getList() {
        return this.list;
    }

    public String getTitle() {
        return this.title;
    }

    public void setAdv(Advertisment advertisment) {
        this.adv = advertisment;
    }

    public void setList(List<T> list) {
        this.list = list;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "ListEntity{adv=" + this.adv + ", list=" + this.list + '}';
    }
}

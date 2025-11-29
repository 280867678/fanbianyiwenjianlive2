package com.cxw.hv_m91porn.bean;

import java.util.List;

/* loaded from: classes7.dex */
public class BaseResult {
    public List<M91PornEntity> m91PornEntityList;
    public Integer totalPage;

    public List<M91PornEntity> getM91PornEntityList() {
        return this.m91PornEntityList;
    }

    public Integer getTotalPage() {
        return this.totalPage;
    }

    public void setM91PornEntityList(List<M91PornEntity> list) {
        this.m91PornEntityList = list;
    }

    public void setTotalPage(Integer num) {
        this.totalPage = num;
    }
}

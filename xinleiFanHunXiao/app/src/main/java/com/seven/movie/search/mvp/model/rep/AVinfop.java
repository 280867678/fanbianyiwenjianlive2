package com.seven.movie.search.mvp.model.rep;

import com.seven.movie.commonservice.content.bean.PVideoPage;
import java.util.List;

/* loaded from: classes3.dex */
public class AVinfop {
    private List<PVideoPage> list;
    private int total;
    private int type;

    public List<PVideoPage> getList() {
        return this.list;
    }

    public void setList(List<PVideoPage> list) {
        this.list = list;
    }

    public int getTotal() {
        return this.total;
    }

    public void setTotal(int i) {
        this.total = i;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }
}

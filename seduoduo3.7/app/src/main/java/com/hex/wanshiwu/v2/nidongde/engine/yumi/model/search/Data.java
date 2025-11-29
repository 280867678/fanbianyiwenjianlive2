package com.hex.wanshiwu.v2.nidongde.engine.yumi.model.search;

import java.util.List;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.yumi.model.search.Data */
/* loaded from: classes2.dex */
public class Data {
    public Object hotrows;
    public Object hotwords;
    public Pageinfo pageinfo;
    public List<Vodrow> vodrows;

    public Object getHotrows() {
        return this.hotrows;
    }

    public Object getHotwords() {
        return this.hotwords;
    }

    public Pageinfo getPageinfo() {
        return this.pageinfo;
    }

    public List<Vodrow> getVodrows() {
        return this.vodrows;
    }

    public void setHotrows(Object obj) {
        this.hotrows = obj;
    }

    public void setHotwords(Object obj) {
        this.hotwords = obj;
    }

    public void setPageinfo(Pageinfo pageinfo) {
        this.pageinfo = pageinfo;
    }

    public void setVodrows(List<Vodrow> list) {
        this.vodrows = list;
    }
}

package com.gg.ssp.ggs.entity;

import com.gg.ssp.net.x.n.db.annotation.Column;
import com.gg.ssp.net.x.n.db.annotation.Table;

@Table(name = "sspvideorecord", onCreated = "CREATE UNIQUE INDEX index_name ON sspvideorecord(crid)")
public class SspVideoRecord {
    @Column(name = "crid")
    public String crid;
    @Column(isId = true, name = "id")
    private int id;

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public String getCrid() {
        String str = this.crid;
        return str == null ? "" : str;
    }

    public void setCrid(String str) {
        this.crid = str;
    }
}

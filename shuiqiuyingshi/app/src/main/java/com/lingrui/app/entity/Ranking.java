package com.lingrui.app.entity;

/* loaded from: classes6.dex */
public class Ranking {
    private int id;
    private int more_req_type;
    private String more_text;
    private String name;
    private int sort;
    private int status;
    private int type_id;
    private String vod_ids;

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public int getMore_req_type() {
        return this.more_req_type;
    }

    public void setMore_req_type(int i) {
        this.more_req_type = i;
    }

    public String getMore_text() {
        return this.more_text;
    }

    public void setMore_text(String str) {
        this.more_text = str;
    }

    public int getType_id() {
        return this.type_id;
    }

    public void setType_id(int i) {
        this.type_id = i;
    }

    public String getVod_ids() {
        return this.vod_ids;
    }

    public void setVod_ids(String str) {
        this.vod_ids = str;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public int getSort() {
        return this.sort;
    }

    public void setSort(int i) {
        this.sort = i;
    }
}

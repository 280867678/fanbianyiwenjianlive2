package com.niming.weipa.model;

import java.util.List;

/* loaded from: classes2.dex */
public class InviteListModel {
    private int current_page;
    private List<DataBean> data;
    private String first_page_url;
    private int from;
    private int last_page;
    private String last_page_url;
    private String next_page_url;
    private String path;
    private int per_page;
    private String prev_page_url;

    /* renamed from: to */
    private int f29305to;
    private int total;

    public int getCurrent_page() {
        return this.current_page;
    }

    public void setCurrent_page(int i) {
        this.current_page = i;
    }

    public String getFirst_page_url() {
        return this.first_page_url;
    }

    public void setFirst_page_url(String str) {
        this.first_page_url = str;
    }

    public int getFrom() {
        return this.from;
    }

    public void setFrom(int i) {
        this.from = i;
    }

    public int getLast_page() {
        return this.last_page;
    }

    public void setLast_page(int i) {
        this.last_page = i;
    }

    public String getLast_page_url() {
        return this.last_page_url;
    }

    public void setLast_page_url(String str) {
        this.last_page_url = str;
    }

    public String getNext_page_url() {
        return this.next_page_url;
    }

    public void setNext_page_url(String str) {
        this.next_page_url = str;
    }

    public String getPath() {
        return this.path;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public int getPer_page() {
        return this.per_page;
    }

    public void setPer_page(int i) {
        this.per_page = i;
    }

    public String getPrev_page_url() {
        return this.prev_page_url;
    }

    public void setPrev_page_url(String str) {
        this.prev_page_url = str;
    }

    public int getTo() {
        return this.f29305to;
    }

    public void setTo(int i) {
        this.f29305to = i;
    }

    public int getTotal() {
        return this.total;
    }

    public void setTotal(int i) {
        this.total = i;
    }

    public List<DataBean> getData() {
        return this.data;
    }

    public void setData(List<DataBean> list) {
        this.data = list;
    }

    /* loaded from: classes2.dex */
    public static class DataBean {
        private String code;
        private String created_at;
        private String nick;

        public String getNick() {
            return this.nick;
        }

        public void setNick(String str) {
            this.nick = str;
        }

        public String getCode() {
            return this.code;
        }

        public void setCode(String str) {
            this.code = str;
        }

        public String getCreated_at() {
            return this.created_at;
        }

        public void setCreated_at(String str) {
            this.created_at = str;
        }
    }
}

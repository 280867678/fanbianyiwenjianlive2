package com.niming.weipa.p274ui.discovered.model;

import java.io.Serializable;
import java.util.List;

/* renamed from: com.niming.weipa.ui.discovered.model.DiscoverRecommendModel */
/* loaded from: classes2.dex */
public class DiscoverRecommendModel implements Serializable {
    private int current_page;
    private List<DataBean> data;
    private String first_page_url;
    private int from;
    private int last_page;
    private String last_page_url;
    private String next_page_url;
    private String path;
    private int per_page;
    private Object prev_page_url;

    /* renamed from: to */
    private int f27162to;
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

    public Object getPrev_page_url() {
        return this.prev_page_url;
    }

    public void setPrev_page_url(Object obj) {
        this.prev_page_url = obj;
    }

    public int getTo() {
        return this.f27162to;
    }

    public void setTo(int i) {
        this.f27162to = i;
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

    /* renamed from: com.niming.weipa.ui.discovered.model.DiscoverRecommendModel$DataBean */
    /* loaded from: classes2.dex */
    public static class DataBean implements Serializable {

        /* renamed from: id */
        private int f27163id;
        private int key_id;
        private String keys_cover;
        private String keys_title;
        private String updated_at;

        public int getId() {
            return this.f27163id;
        }

        public void setId(int i) {
            this.f27163id = i;
        }

        public int getKey_id() {
            return this.key_id;
        }

        public void setKey_id(int i) {
            this.key_id = i;
        }

        public String getKeys_title() {
            return this.keys_title;
        }

        public void setKeys_title(String str) {
            this.keys_title = str;
        }

        public String getKeys_cover() {
            return this.keys_cover;
        }

        public void setKeys_cover(String str) {
            this.keys_cover = str;
        }

        public String getUpdated_at() {
            return this.updated_at;
        }

        public void setUpdated_at(String str) {
            this.updated_at = str;
        }
    }
}

package com.niming.weipa.model;

import java.util.List;

/* loaded from: classes2.dex */
public class FeedBackModel {
    private int current_page;
    private List<DataBean> data;
    private String first_page_url;
    private int from;
    private int last_page;
    private String last_page_url;
    private Object next_page_url;
    private String path;
    private int per_page;
    private Object prev_page_url;

    /* renamed from: to */
    private Object f27031to;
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

    public Object getNext_page_url() {
        return this.next_page_url;
    }

    public void setNext_page_url(Object obj) {
        this.next_page_url = obj;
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

    public Object getTo() {
        return this.f27031to;
    }

    public void setTo(Object obj) {
        this.f27031to = obj;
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
        private String avatar;
        private String content;

        /* renamed from: id */
        private int f27032id;
        private String rid;
        private int status;
        private String time;
        private int type;
        private String uid;

        public String getAvatar() {
            return this.avatar;
        }

        public void setAvatar(String str) {
            this.avatar = str;
        }

        public int getId() {
            return this.f27032id;
        }

        public void setId(int i) {
            this.f27032id = i;
        }

        public String getUid() {
            return this.uid;
        }

        public void setUid(String str) {
            this.uid = str;
        }

        public String getContent() {
            return this.content;
        }

        public void setContent(String str) {
            this.content = str;
        }

        public int getType() {
            return this.type;
        }

        public void setType(int i) {
            this.type = i;
        }

        public int getStatus() {
            return this.status;
        }

        public void setStatus(int i) {
            this.status = i;
        }

        public String getRid() {
            return this.rid;
        }

        public void setRid(String str) {
            this.rid = str;
        }

        public String getTime() {
            return this.time;
        }

        public void setTime(String str) {
            this.time = str;
        }
    }
}

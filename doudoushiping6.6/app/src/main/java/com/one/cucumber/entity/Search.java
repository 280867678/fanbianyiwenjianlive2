package com.one.cucumber.entity;

import java.util.List;

/* loaded from: classes4.dex */
public class Search {
    private int srchType;
    private String srchWord;
    private List<TagIdBean> tagId;

    public int getSrchType() {
        return this.srchType;
    }

    public void setSrchType(int i) {
        this.srchType = i;
    }

    public String getSrchWord() {
        return this.srchWord;
    }

    public void setSrchWord(String str) {
        this.srchWord = str;
    }

    public List<TagIdBean> getTagId() {
        return this.tagId;
    }

    public void setTagId(List<TagIdBean> list) {
        this.tagId = list;
    }

    /* loaded from: classes4.dex */
    public static class TagIdBean {

        /* renamed from: id */
        private int f29544id;
        private String name;
        private int pid;

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public int getPid() {
            return this.pid;
        }

        public void setPid(int i) {
            this.pid = i;
        }

        public int getId() {
            return this.f29544id;
        }

        public void setId(int i) {
            this.f29544id = i;
        }

        public String toString() {
            return "TagIdBean{name='" + this.name + "', pid=" + this.pid + ", id=" + this.f29544id + '}';
        }
    }

    public String toString() {
        return "Search{srchType=" + this.srchType + ", srchWord='" + this.srchWord + "', tagId=" + this.tagId + '}';
    }
}

package com.niming.weipa.model;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class SearchIndexModel implements Serializable {
    private List<HotBean> hot;
    private List<KeywordBean> keyword;
    private List<TagBean> tag;

    public List<KeywordBean> getKeyword() {
        return this.keyword;
    }

    public void setKeyword(List<KeywordBean> list) {
        this.keyword = list;
    }

    public List<HotBean> getHot() {
        return this.hot;
    }

    public void setHot(List<HotBean> list) {
        this.hot = list;
    }

    public List<TagBean> getTag() {
        return this.tag;
    }

    public void setTag(List<TagBean> list) {
        this.tag = list;
    }

    /* loaded from: classes2.dex */
    public static class KeywordBean implements Serializable {
        private String keyword;

        public String getKeyword() {
            return this.keyword;
        }

        public void setKeyword(String str) {
            this.keyword = str;
        }
    }

    /* loaded from: classes2.dex */
    public static class HotBean implements Serializable {

        /* renamed from: id */
        private int f29322id;
        private int index;
        private int is_long;
        private String title;

        public int getIndex() {
            return this.index;
        }

        public void setIndex(int i) {
            this.index = i;
        }

        public int getId() {
            return this.f29322id;
        }

        public void setId(int i) {
            this.f29322id = i;
        }

        public String getTitle() {
            return this.title;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public int getIs_long() {
            return this.is_long;
        }

        public void setIs_long(int i) {
            this.is_long = i;
        }
    }

    /* loaded from: classes2.dex */
    public static class TagBean implements Serializable {

        /* renamed from: id */
        private int f29323id;
        private String title;

        public int getId() {
            return this.f29323id;
        }

        public void setId(int i) {
            this.f29323id = i;
        }

        public String getTitle() {
            return this.title;
        }

        public void setTitle(String str) {
            this.title = str;
        }
    }
}

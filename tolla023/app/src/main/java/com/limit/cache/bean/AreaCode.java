package com.limit.cache.bean;

import java.util.List;

/* loaded from: classes.dex */
public class AreaCode {
    private String index;
    private List<Area> list;

    /* loaded from: classes.dex */
    public static class Area {
        String code;
        String index;
        String title;

        public String getCode() {
            return this.code;
        }

        public String getIndex() {
            return this.index;
        }

        public String getTitle() {
            return this.title;
        }

        public void setCode(String str) {
            this.code = str;
        }

        public void setIndex(String str) {
            this.index = str;
        }

        public void setTitle(String str) {
            this.title = str;
        }
    }

    public String getIndex() {
        return this.index;
    }

    public List<Area> getList() {
        return this.list;
    }

    public void setIndex(String str) {
        this.index = str;
    }

    public void setList(List<Area> list) {
        this.list = list;
    }
}

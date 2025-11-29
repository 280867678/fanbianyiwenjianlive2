package com.one.tomato.entity;

import java.io.Serializable;

/* loaded from: classes.dex */
public class BaseModel implements Serializable {
    public int code;
    public String data;
    public String message;
    public Object obj;
    public Page page;
    public String result;
    public String url;

    /* loaded from: classes.dex */
    public static class Page {
        private boolean firstPage;
        private boolean lastPage;
        private Object list;
        private int newDataCount;
        private int pageNo;
        private int pageSize;
        private int startRow;
        private int totalCount;
        private int totalPage;

        public Object getList() {
            return this.list;
        }

        public int getNewDataCount() {
            return this.newDataCount;
        }

        public int getPageNo() {
            return this.pageNo;
        }

        public int getPageSize() {
            return this.pageSize;
        }

        public int getStartRow() {
            return this.startRow;
        }

        public int getTotalCount() {
            return this.totalCount;
        }

        public int getTotalPage() {
            return this.totalPage;
        }

        public boolean isFirstPage() {
            return this.firstPage;
        }

        public boolean isLastPage() {
            return this.lastPage;
        }

        public void setFirstPage(boolean z) {
            this.firstPage = z;
        }

        public void setLastPage(boolean z) {
            this.lastPage = z;
        }

        public void setList(Object obj) {
            this.list = obj;
        }

        public void setNewDataCount(int i) {
            this.newDataCount = i;
        }

        public void setPageNo(int i) {
            this.pageNo = i;
        }

        public void setPageSize(int i) {
            this.pageSize = i;
        }

        public void setStartRow(int i) {
            this.startRow = i;
        }

        public void setTotalCount(int i) {
            this.totalCount = i;
        }

        public void setTotalPage(int i) {
            this.totalPage = i;
        }
    }

    public BaseModel(int i, String str) {
        this.code = i;
        this.message = str;
    }

    public BaseModel() {
    }
}

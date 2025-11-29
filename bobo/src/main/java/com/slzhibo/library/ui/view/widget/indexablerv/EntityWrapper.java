package com.slzhibo.library.ui.view.widget.indexablerv;

public class EntityWrapper<T> {
    static final int TYPE_CONTENT = Integer.MAX_VALUE;
    static final int TYPE_FOOTER = 2;
    static final int TYPE_HEADER = 1;
    static final int TYPE_TITLE = 2147483646;
    private T data;
    private int headerFooterType;
    private String index;
    private String indexByField;
    private String indexTitle;
    private int itemType = Integer.MAX_VALUE;
    private int originalPosition = -1;
    private String pinyin;

    EntityWrapper() {
    }

    EntityWrapper(String str, int i) {
        this.index = str;
        this.indexTitle = str;
        this.pinyin = str;
        this.itemType = i;
    }

    public String getIndex() {
        return this.index;
    }

    /* access modifiers changed from: package-private */
    public void setIndex(String str) {
        this.index = str;
    }

    public String getIndexTitle() {
        return this.indexTitle;
    }

    /* access modifiers changed from: package-private */
    public void setIndexTitle(String str) {
        this.indexTitle = str;
    }

    public String getPinyin() {
        return this.pinyin;
    }

    /* access modifiers changed from: package-private */
    public void setPinyin(String str) {
        this.pinyin = str;
    }

    public String getIndexByField() {
        return this.indexByField;
    }

    /* access modifiers changed from: package-private */
    public void setIndexByField(String str) {
        this.indexByField = str;
    }

    public T getData() {
        return this.data;
    }

    /* access modifiers changed from: package-private */
    public void setData(T t) {
        this.data = t;
    }

    public int getOriginalPosition() {
        return this.originalPosition;
    }

    /* access modifiers changed from: package-private */
    public void setOriginalPosition(int i) {
        this.originalPosition = i;
    }

    /* access modifiers changed from: package-private */
    public int getItemType() {
        return this.itemType;
    }

    /* access modifiers changed from: package-private */
    public void setItemType(int i) {
        this.itemType = i;
    }

    /* access modifiers changed from: package-private */
    public int getHeaderFooterType() {
        return this.headerFooterType;
    }

    /* access modifiers changed from: package-private */
    public void setHeaderFooterType(int i) {
        this.headerFooterType = i;
    }

    public boolean isTitle() {
        return this.itemType == TYPE_TITLE;
    }

    public boolean isContent() {
        return this.itemType == Integer.MAX_VALUE;
    }

    public boolean isHeader() {
        return this.headerFooterType == 1;
    }

    public boolean isFooter() {
        return this.headerFooterType == 2;
    }
}

package com.niming.weipa.model;

/* loaded from: classes2.dex */
public class NoticeEvent {
    public static final int CURRENT_TAB = 1;
    public static final int FOCUS_TAB_INVISIBLE = 3;
    public static final int FOCUS_TAB_VISIBLE = 2;
    public static final int HOT_VIDEO_SCROLL_TO_PERSON_PAGE = 7;
    public static final int INDEX_ITEM_DOUBLE_CLICK = 4;
    public static final int LOAD_MORE_WATER_FULL = 5;
    public static final int LOAD_MORE_WATER_FULL_FINISH = 6;
    public static final int SEARCH_HOT_KEY = 8;
    private int code;
    private Object data;

    public NoticeEvent(int i) {
        this.code = i;
    }

    public NoticeEvent(int i, Object obj) {
        this.code = i;
        this.data = obj;
    }

    public int getCode() {
        return this.code;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public Object getData() {
        return this.data;
    }

    public void setData(Object obj) {
        this.data = obj;
    }

    public boolean isCode(int i) {
        return this.code == i;
    }
}

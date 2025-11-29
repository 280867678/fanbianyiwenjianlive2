package com.tomatolive.library.model.event;

/* loaded from: classes2.dex */
public class SearchEvent extends BaseEvent {
    public String keyword;

    public SearchEvent() {
    }

    public SearchEvent(String str) {
        this.keyword = str;
    }
}

package com.seven.movie.common.page;

/* loaded from: classes10.dex */
public final class PageConfig {
    public static final int PAGE_CONFIG_SIZE = 10;
    private int pageSize = 10;
    private boolean autoInitPageData = true;

    public PageConfig setPageSize(int i) {
        this.pageSize = i;
        return this;
    }

    public PageConfig setAutoInitPageData(boolean z) {
        this.autoInitPageData = z;
        return this;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public boolean isAutoInitPageData() {
        return this.autoInitPageData;
    }
}

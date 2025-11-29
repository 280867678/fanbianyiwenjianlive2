package com.seven.movie.common.page;

import com.seven.movie.commonservice.api.BasePageReq;

/* loaded from: classes9.dex */
public class PageEngine<P> implements Cloneable {
    private int currentDataCount;
    private int initCurrentPage;
    private BasePageReq<P> mPage;
    private PageConfig pageConfig;
    private PageEngine storePageEngine;
    private int totalCount;
    private int totalPage;

    public PageEngine() {
        this.initCurrentPage = 1;
        this.currentDataCount = 0;
        this.pageConfig = new PageConfig().setPageSize(10).setAutoInitPageData(true);
        this.mPage = new BasePageReq<>();
    }

    public PageEngine(int i) {
        this.initCurrentPage = 1;
        this.currentDataCount = 0;
        this.pageConfig = new PageConfig().setPageSize(i).setAutoInitPageData(true);
        this.mPage = new BasePageReq<>();
        this.mPage.setCurrentPage(i);
    }

    /* renamed from: com.seven.movie.common.page.PageEngine$1  reason: invalid class name */
    /* loaded from: classes9.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$seven$movie$common$page$PageAction = new int[PageAction.values().length];

        static {
            try {
                $SwitchMap$com$seven$movie$common$page$PageAction[PageAction.INIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$seven$movie$common$page$PageAction[PageAction.REFRESH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$seven$movie$common$page$PageAction[PageAction.LOAD_MORE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$seven$movie$common$page$PageAction[PageAction.LOAD_MORE_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public void doAction(PageAction pageAction) {
        int i = AnonymousClass1.$SwitchMap$com$seven$movie$common$page$PageAction[pageAction.ordinal()];
        if (i == 1) {
            this.mPage.reset(this.initCurrentPage);
        } else if (i == 2) {
            this.mPage.reset(this.initCurrentPage);
        } else if (i == 3) {
            this.mPage.next();
        } else if (i == 4) {
            this.mPage.previous();
        }
    }

    public void setmPage(BasePageReq<P> basePageReq) {
        this.mPage = basePageReq;
    }

    public BasePageReq<P> getmPage() {
        return this.mPage;
    }

    public void setParam(P p) {
        this.mPage.setData(p);
    }

    public void setDataSize(int i) {
        this.currentDataCount = i;
    }

    public boolean haveNextPage() {
        return isNextPage();
    }

    public void setCurrentPage(int i) {
        this.mPage.setCurrentPage(i);
    }

    public void setInitCurrentPage(int i) {
        this.initCurrentPage = i;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public void setTotalCount(int i) {
        this.totalCount = i;
    }

    public int getTotalPage() {
        return this.totalPage;
    }

    public void setTotalPage(int i) {
        this.totalPage = i;
    }

    public boolean isNextPage() {
        return this.currentDataCount >= this.mPage.getPageSize();
    }

    public void onSaveState() {
        try {
            this.storePageEngine = (PageEngine) clone();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public PageEngine onRestoreState() {
        return this.storePageEngine;
    }

    public PageEngine<P>.Builder newBuilder() {
        return new Builder();
    }

    /* loaded from: classes9.dex */
    public class Builder {
        private int pageSize = 10;
        private int defaultPage = 1;

        public Builder() {
        }

        public PageEngine<P>.Builder setPageSize(int i) {
            this.pageSize = i;
            return this;
        }

        public PageEngine<P>.Builder setDefaultPage(int i) {
            this.defaultPage = i;
            return this;
        }

        public PageEngine<P>.Builder builder() {
            PageEngine.this.pageConfig.setPageSize(this.pageSize);
            PageEngine.this.mPage.setPageSize(this.pageSize);
            PageEngine.this.setInitCurrentPage(this.defaultPage);
            return this;
        }
    }
}

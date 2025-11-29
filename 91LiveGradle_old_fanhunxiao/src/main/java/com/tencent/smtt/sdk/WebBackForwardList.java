package com.tencent.smtt.sdk;

import com.tencent.smtt.export.external.interfaces.IX5WebBackForwardList;

public class WebBackForwardList {

    /* renamed from: a */
    private IX5WebBackForwardList f2345a = null;

    /* renamed from: b */
    private android.webkit.WebBackForwardList f2346b = null;

    /* renamed from: a */
    static WebBackForwardList m2441a(android.webkit.WebBackForwardList webBackForwardList) {
        if (webBackForwardList == null) {
            return null;
        }
        WebBackForwardList webBackForwardList2 = new WebBackForwardList();
        webBackForwardList2.f2346b = webBackForwardList;
        return webBackForwardList2;
    }

    /* renamed from: a */
    static WebBackForwardList m2442a(IX5WebBackForwardList iX5WebBackForwardList) {
        if (iX5WebBackForwardList == null) {
            return null;
        }
        WebBackForwardList webBackForwardList = new WebBackForwardList();
        webBackForwardList.f2345a = iX5WebBackForwardList;
        return webBackForwardList;
    }

    public int getCurrentIndex() {
        IX5WebBackForwardList iX5WebBackForwardList = this.f2345a;
        return iX5WebBackForwardList != null ? iX5WebBackForwardList.getCurrentIndex() : this.f2346b.getCurrentIndex();
    }

    public WebHistoryItem getCurrentItem() {
        IX5WebBackForwardList iX5WebBackForwardList = this.f2345a;
        return iX5WebBackForwardList != null ? WebHistoryItem.m2444a(iX5WebBackForwardList.getCurrentItem()) : WebHistoryItem.m2443a(this.f2346b.getCurrentItem());
    }

    public WebHistoryItem getItemAtIndex(int i) {
        IX5WebBackForwardList iX5WebBackForwardList = this.f2345a;
        return iX5WebBackForwardList != null ? WebHistoryItem.m2444a(iX5WebBackForwardList.getItemAtIndex(i)) : WebHistoryItem.m2443a(this.f2346b.getItemAtIndex(i));
    }

    public int getSize() {
        IX5WebBackForwardList iX5WebBackForwardList = this.f2345a;
        return iX5WebBackForwardList != null ? iX5WebBackForwardList.getSize() : this.f2346b.getSize();
    }
}

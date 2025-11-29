package com.tencent.smtt.sdk;

import com.tencent.smtt.export.external.interfaces.IX5WebBackForwardList;

/* loaded from: classes4.dex */
public class WebBackForwardList {

    /* renamed from: a */
    public IX5WebBackForwardList f1565a = null;

    /* renamed from: b */
    public android.webkit.WebBackForwardList f1566b = null;

    /* renamed from: a */
    public static WebBackForwardList m774a(android.webkit.WebBackForwardList webBackForwardList) {
        if (webBackForwardList == null) {
            return null;
        }
        WebBackForwardList webBackForwardList2 = new WebBackForwardList();
        webBackForwardList2.f1566b = webBackForwardList;
        return webBackForwardList2;
    }

    /* renamed from: a */
    public static WebBackForwardList m773a(IX5WebBackForwardList iX5WebBackForwardList) {
        if (iX5WebBackForwardList == null) {
            return null;
        }
        WebBackForwardList webBackForwardList = new WebBackForwardList();
        webBackForwardList.f1565a = iX5WebBackForwardList;
        return webBackForwardList;
    }

    public int getCurrentIndex() {
        IX5WebBackForwardList iX5WebBackForwardList = this.f1565a;
        return iX5WebBackForwardList != null ? iX5WebBackForwardList.getCurrentIndex() : this.f1566b.getCurrentIndex();
    }

    public WebHistoryItem getCurrentItem() {
        IX5WebBackForwardList iX5WebBackForwardList = this.f1565a;
        return iX5WebBackForwardList != null ? WebHistoryItem.m771a(iX5WebBackForwardList.getCurrentItem()) : WebHistoryItem.m772a(this.f1566b.getCurrentItem());
    }

    public WebHistoryItem getItemAtIndex(int i) {
        IX5WebBackForwardList iX5WebBackForwardList = this.f1565a;
        return iX5WebBackForwardList != null ? WebHistoryItem.m771a(iX5WebBackForwardList.getItemAtIndex(i)) : WebHistoryItem.m772a(this.f1566b.getItemAtIndex(i));
    }

    public int getSize() {
        IX5WebBackForwardList iX5WebBackForwardList = this.f1565a;
        return iX5WebBackForwardList != null ? iX5WebBackForwardList.getSize() : this.f1566b.getSize();
    }
}

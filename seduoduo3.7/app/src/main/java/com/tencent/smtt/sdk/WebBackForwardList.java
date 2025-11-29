package com.tencent.smtt.sdk;

import com.tencent.smtt.export.external.interfaces.IX5WebBackForwardList;

/* loaded from: classes2.dex */
public class WebBackForwardList {

    /* renamed from: a */
    public IX5WebBackForwardList f33415a = null;

    /* renamed from: b */
    public android.webkit.WebBackForwardList f33416b = null;

    /* renamed from: a */
    public static WebBackForwardList m8084a(android.webkit.WebBackForwardList webBackForwardList) {
        if (webBackForwardList == null) {
            return null;
        }
        WebBackForwardList webBackForwardList2 = new WebBackForwardList();
        webBackForwardList2.f33416b = webBackForwardList;
        return webBackForwardList2;
    }

    /* renamed from: a */
    public static WebBackForwardList m8083a(IX5WebBackForwardList iX5WebBackForwardList) {
        if (iX5WebBackForwardList == null) {
            return null;
        }
        WebBackForwardList webBackForwardList = new WebBackForwardList();
        webBackForwardList.f33415a = iX5WebBackForwardList;
        return webBackForwardList;
    }

    public int getCurrentIndex() {
        IX5WebBackForwardList iX5WebBackForwardList = this.f33415a;
        return iX5WebBackForwardList != null ? iX5WebBackForwardList.getCurrentIndex() : this.f33416b.getCurrentIndex();
    }

    public WebHistoryItem getCurrentItem() {
        IX5WebBackForwardList iX5WebBackForwardList = this.f33415a;
        return iX5WebBackForwardList != null ? WebHistoryItem.m8081a(iX5WebBackForwardList.getCurrentItem()) : WebHistoryItem.m8082a(this.f33416b.getCurrentItem());
    }

    public WebHistoryItem getItemAtIndex(int i) {
        IX5WebBackForwardList iX5WebBackForwardList = this.f33415a;
        return iX5WebBackForwardList != null ? WebHistoryItem.m8081a(iX5WebBackForwardList.getItemAtIndex(i)) : WebHistoryItem.m8082a(this.f33416b.getItemAtIndex(i));
    }

    public int getSize() {
        IX5WebBackForwardList iX5WebBackForwardList = this.f33415a;
        return iX5WebBackForwardList != null ? iX5WebBackForwardList.getSize() : this.f33416b.getSize();
    }
}

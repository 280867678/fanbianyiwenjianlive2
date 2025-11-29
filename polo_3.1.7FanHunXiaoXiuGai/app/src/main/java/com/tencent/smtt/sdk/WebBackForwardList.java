package com.tencent.smtt.sdk;

import com.tencent.smtt.export.external.interfaces.IX5WebBackForwardList;

/* loaded from: classes2.dex */
public class WebBackForwardList {

    /* renamed from: a */
    public IX5WebBackForwardList f11000a = null;

    /* renamed from: b */
    public android.webkit.WebBackForwardList f11001b = null;

    /* renamed from: a */
    public static WebBackForwardList m11863a(android.webkit.WebBackForwardList webBackForwardList) {
        if (webBackForwardList == null) {
            return null;
        }
        WebBackForwardList webBackForwardList2 = new WebBackForwardList();
        webBackForwardList2.f11001b = webBackForwardList;
        return webBackForwardList2;
    }

    /* renamed from: a */
    public static WebBackForwardList m11862a(IX5WebBackForwardList iX5WebBackForwardList) {
        if (iX5WebBackForwardList == null) {
            return null;
        }
        WebBackForwardList webBackForwardList = new WebBackForwardList();
        webBackForwardList.f11000a = iX5WebBackForwardList;
        return webBackForwardList;
    }

    public int getCurrentIndex() {
        IX5WebBackForwardList iX5WebBackForwardList = this.f11000a;
        return iX5WebBackForwardList != null ? iX5WebBackForwardList.getCurrentIndex() : this.f11001b.getCurrentIndex();
    }

    public WebHistoryItem getCurrentItem() {
        IX5WebBackForwardList iX5WebBackForwardList = this.f11000a;
        return iX5WebBackForwardList != null ? WebHistoryItem.m11860a(iX5WebBackForwardList.getCurrentItem()) : WebHistoryItem.m11861a(this.f11001b.getCurrentItem());
    }

    public WebHistoryItem getItemAtIndex(int i) {
        IX5WebBackForwardList iX5WebBackForwardList = this.f11000a;
        return iX5WebBackForwardList != null ? WebHistoryItem.m11860a(iX5WebBackForwardList.getItemAtIndex(i)) : WebHistoryItem.m11861a(this.f11001b.getItemAtIndex(i));
    }

    public int getSize() {
        IX5WebBackForwardList iX5WebBackForwardList = this.f11000a;
        return iX5WebBackForwardList != null ? iX5WebBackForwardList.getSize() : this.f11001b.getSize();
    }
}

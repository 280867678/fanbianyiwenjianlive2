package com.tencent.smtt.sdk;

import com.tencent.smtt.export.external.interfaces.IX5WebBackForwardList;

/* loaded from: classes2.dex */
public class WebBackForwardList {

    /* renamed from: a  reason: collision with root package name */
    public IX5WebBackForwardList f6940a = null;

    /* renamed from: b  reason: collision with root package name */
    public android.webkit.WebBackForwardList f6941b = null;

    public static WebBackForwardList a(android.webkit.WebBackForwardList webBackForwardList) {
        if (webBackForwardList == null) {
            return null;
        }
        WebBackForwardList webBackForwardList2 = new WebBackForwardList();
        webBackForwardList2.f6941b = webBackForwardList;
        return webBackForwardList2;
    }

    public static WebBackForwardList a(IX5WebBackForwardList iX5WebBackForwardList) {
        if (iX5WebBackForwardList == null) {
            return null;
        }
        WebBackForwardList webBackForwardList = new WebBackForwardList();
        webBackForwardList.f6940a = iX5WebBackForwardList;
        return webBackForwardList;
    }

    public int getCurrentIndex() {
        IX5WebBackForwardList iX5WebBackForwardList = this.f6940a;
        return iX5WebBackForwardList != null ? iX5WebBackForwardList.getCurrentIndex() : this.f6941b.getCurrentIndex();
    }

    public WebHistoryItem getCurrentItem() {
        IX5WebBackForwardList iX5WebBackForwardList = this.f6940a;
        return iX5WebBackForwardList != null ? WebHistoryItem.a(iX5WebBackForwardList.getCurrentItem()) : WebHistoryItem.a(this.f6941b.getCurrentItem());
    }

    public WebHistoryItem getItemAtIndex(int i2) {
        IX5WebBackForwardList iX5WebBackForwardList = this.f6940a;
        return iX5WebBackForwardList != null ? WebHistoryItem.a(iX5WebBackForwardList.getItemAtIndex(i2)) : WebHistoryItem.a(this.f6941b.getItemAtIndex(i2));
    }

    public int getSize() {
        IX5WebBackForwardList iX5WebBackForwardList = this.f6940a;
        return iX5WebBackForwardList != null ? iX5WebBackForwardList.getSize() : this.f6941b.getSize();
    }
}

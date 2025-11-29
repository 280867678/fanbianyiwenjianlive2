package com.tencent.smtt.sdk;

import com.tencent.smtt.export.external.interfaces.IX5WebBackForwardList;

/* loaded from: classes9.dex */
public class WebBackForwardList {

    /* renamed from: a */
    private IX5WebBackForwardList f3595a = null;

    /* renamed from: b */
    private android.webkit.WebBackForwardList f3596b = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static WebBackForwardList m923a(android.webkit.WebBackForwardList webBackForwardList) {
        if (webBackForwardList == null) {
            return null;
        }
        WebBackForwardList webBackForwardList2 = new WebBackForwardList();
        webBackForwardList2.f3596b = webBackForwardList;
        return webBackForwardList2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static WebBackForwardList m922a(IX5WebBackForwardList iX5WebBackForwardList) {
        if (iX5WebBackForwardList == null) {
            return null;
        }
        WebBackForwardList webBackForwardList = new WebBackForwardList();
        webBackForwardList.f3595a = iX5WebBackForwardList;
        return webBackForwardList;
    }

    public int getCurrentIndex() {
        IX5WebBackForwardList iX5WebBackForwardList = this.f3595a;
        return iX5WebBackForwardList != null ? iX5WebBackForwardList.getCurrentIndex() : this.f3596b.getCurrentIndex();
    }

    public WebHistoryItem getCurrentItem() {
        IX5WebBackForwardList iX5WebBackForwardList = this.f3595a;
        return iX5WebBackForwardList != null ? WebHistoryItem.m920a(iX5WebBackForwardList.getCurrentItem()) : WebHistoryItem.m921a(this.f3596b.getCurrentItem());
    }

    public WebHistoryItem getItemAtIndex(int i) {
        IX5WebBackForwardList iX5WebBackForwardList = this.f3595a;
        return iX5WebBackForwardList != null ? WebHistoryItem.m920a(iX5WebBackForwardList.getItemAtIndex(i)) : WebHistoryItem.m921a(this.f3596b.getItemAtIndex(i));
    }

    public int getSize() {
        IX5WebBackForwardList iX5WebBackForwardList = this.f3595a;
        return iX5WebBackForwardList != null ? iX5WebBackForwardList.getSize() : this.f3596b.getSize();
    }
}

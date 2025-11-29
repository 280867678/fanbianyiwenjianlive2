package com.tencent.smtt.sdk;

import com.tencent.smtt.export.external.interfaces.IX5WebBackForwardList;

/* loaded from: classes3.dex */
public class WebBackForwardList {

    /* renamed from: a */
    private IX5WebBackForwardList f46052a = null;

    /* renamed from: b */
    private android.webkit.WebBackForwardList f46053b = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static WebBackForwardList m27124a(android.webkit.WebBackForwardList webBackForwardList) {
        if (webBackForwardList == null) {
            return null;
        }
        WebBackForwardList webBackForwardList2 = new WebBackForwardList();
        webBackForwardList2.f46053b = webBackForwardList;
        return webBackForwardList2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static WebBackForwardList m27123a(IX5WebBackForwardList iX5WebBackForwardList) {
        if (iX5WebBackForwardList == null) {
            return null;
        }
        WebBackForwardList webBackForwardList = new WebBackForwardList();
        webBackForwardList.f46052a = iX5WebBackForwardList;
        return webBackForwardList;
    }

    public int getCurrentIndex() {
        IX5WebBackForwardList iX5WebBackForwardList = this.f46052a;
        return iX5WebBackForwardList != null ? iX5WebBackForwardList.getCurrentIndex() : this.f46053b.getCurrentIndex();
    }

    public WebHistoryItem getCurrentItem() {
        IX5WebBackForwardList iX5WebBackForwardList = this.f46052a;
        return iX5WebBackForwardList != null ? WebHistoryItem.m27121a(iX5WebBackForwardList.getCurrentItem()) : WebHistoryItem.m27122a(this.f46053b.getCurrentItem());
    }

    public WebHistoryItem getItemAtIndex(int i) {
        IX5WebBackForwardList iX5WebBackForwardList = this.f46052a;
        return iX5WebBackForwardList != null ? WebHistoryItem.m27121a(iX5WebBackForwardList.getItemAtIndex(i)) : WebHistoryItem.m27122a(this.f46053b.getItemAtIndex(i));
    }

    public int getSize() {
        IX5WebBackForwardList iX5WebBackForwardList = this.f46052a;
        return iX5WebBackForwardList != null ? iX5WebBackForwardList.getSize() : this.f46053b.getSize();
    }
}

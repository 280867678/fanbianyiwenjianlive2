package com.tencent.smtt.sdk;

import android.graphics.Bitmap;
import com.tencent.smtt.export.external.interfaces.IX5WebHistoryItem;

public class WebHistoryItem {

    /* renamed from: a */
    private IX5WebHistoryItem f2347a = null;

    /* renamed from: b */
    private android.webkit.WebHistoryItem f2348b = null;

    private WebHistoryItem() {
    }

    /* renamed from: a */
    static WebHistoryItem m2443a(android.webkit.WebHistoryItem webHistoryItem) {
        if (webHistoryItem == null) {
            return null;
        }
        WebHistoryItem webHistoryItem2 = new WebHistoryItem();
        webHistoryItem2.f2348b = webHistoryItem;
        return webHistoryItem2;
    }

    /* renamed from: a */
    static WebHistoryItem m2444a(IX5WebHistoryItem iX5WebHistoryItem) {
        if (iX5WebHistoryItem == null) {
            return null;
        }
        WebHistoryItem webHistoryItem = new WebHistoryItem();
        webHistoryItem.f2347a = iX5WebHistoryItem;
        return webHistoryItem;
    }

    public Bitmap getFavicon() {
        IX5WebHistoryItem iX5WebHistoryItem = this.f2347a;
        return iX5WebHistoryItem != null ? iX5WebHistoryItem.getFavicon() : this.f2348b.getFavicon();
    }

    public String getOriginalUrl() {
        IX5WebHistoryItem iX5WebHistoryItem = this.f2347a;
        return iX5WebHistoryItem != null ? iX5WebHistoryItem.getOriginalUrl() : this.f2348b.getOriginalUrl();
    }

    public String getTitle() {
        IX5WebHistoryItem iX5WebHistoryItem = this.f2347a;
        return iX5WebHistoryItem != null ? iX5WebHistoryItem.getTitle() : this.f2348b.getTitle();
    }

    public String getUrl() {
        IX5WebHistoryItem iX5WebHistoryItem = this.f2347a;
        return iX5WebHistoryItem != null ? iX5WebHistoryItem.getUrl() : this.f2348b.getUrl();
    }
}

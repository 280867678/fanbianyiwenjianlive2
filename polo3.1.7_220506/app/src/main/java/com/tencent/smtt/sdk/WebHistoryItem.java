package com.tencent.smtt.sdk;

import android.graphics.Bitmap;
import com.tencent.smtt.export.external.interfaces.IX5WebHistoryItem;

/* loaded from: classes2.dex */
public class WebHistoryItem {

    /* renamed from: a */
    public IX5WebHistoryItem f11002a = null;

    /* renamed from: b */
    public android.webkit.WebHistoryItem f11003b = null;

    /* renamed from: a */
    public static WebHistoryItem m11861a(android.webkit.WebHistoryItem webHistoryItem) {
        if (webHistoryItem == null) {
            return null;
        }
        WebHistoryItem webHistoryItem2 = new WebHistoryItem();
        webHistoryItem2.f11003b = webHistoryItem;
        return webHistoryItem2;
    }

    /* renamed from: a */
    public static WebHistoryItem m11860a(IX5WebHistoryItem iX5WebHistoryItem) {
        if (iX5WebHistoryItem == null) {
            return null;
        }
        WebHistoryItem webHistoryItem = new WebHistoryItem();
        webHistoryItem.f11002a = iX5WebHistoryItem;
        return webHistoryItem;
    }

    public Bitmap getFavicon() {
        IX5WebHistoryItem iX5WebHistoryItem = this.f11002a;
        return iX5WebHistoryItem != null ? iX5WebHistoryItem.getFavicon() : this.f11003b.getFavicon();
    }

    public String getOriginalUrl() {
        IX5WebHistoryItem iX5WebHistoryItem = this.f11002a;
        return iX5WebHistoryItem != null ? iX5WebHistoryItem.getOriginalUrl() : this.f11003b.getOriginalUrl();
    }

    public String getTitle() {
        IX5WebHistoryItem iX5WebHistoryItem = this.f11002a;
        return iX5WebHistoryItem != null ? iX5WebHistoryItem.getTitle() : this.f11003b.getTitle();
    }

    public String getUrl() {
        IX5WebHistoryItem iX5WebHistoryItem = this.f11002a;
        return iX5WebHistoryItem != null ? iX5WebHistoryItem.getUrl() : this.f11003b.getUrl();
    }
}

package com.gg.ssp.ui.widget;

import android.content.Context;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import android.widget.LinearLayout;
import com.gg.ssp.R;
import com.gg.ssp.ggs.entity.SspEntity;
import com.gg.ssp.ui.widget.browse.ProgressBarWebView;
import com.gg.ssp.ui.widget.browse.q;
import com.gg.ssp.ui.widget.xpopup.b;
import com.gg.ssp.ui.widget.xpopup.b.a;
import com.gg.ssp.ui.widget.xpopup.d.d;
import com.gg.ssp.ui.widget.xpopup.impl.FullScreenPopupView;

public class SspWebView extends FullScreenPopupView implements q {
    private String j;
    private SspEntity.BidsBean k;

    public static void a(Context context, String str, SspEntity.BidsBean bidsBean) {
        new b(context).a(a.NoAnimation).a(true).a(new SspWebView(context, str, bidsBean)).d();
    }

    public SspWebView(@NonNull Context context, String str, SspEntity.BidsBean bidsBean) {
        super(context);
        this.j = str;
        this.k = bidsBean;
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.ui.widget.xpopup.core.BasePopupView, com.gg.ssp.ui.widget.xpopup.core.CenterPopupView
    public int getImplLayoutId() {
        return R.layout.ssp_fullpopup_webview;
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.ui.widget.xpopup.core.BasePopupView
    public void a() {
        super.a();
        if (d.a() > 0) {
            findViewById(R.id.ssp_popup_statusview).setLayoutParams(new LinearLayout.LayoutParams(1, d.a()));
        }
        ProgressBarWebView progressBarWebView = (ProgressBarWebView) findViewById(R.id.ssp_popup_webview);
        progressBarWebView.a(this.j);
        progressBarWebView.setDownloadListener(this);
    }

    @Override // com.gg.ssp.ui.widget.browse.q
    public void a(String str, String str2, String str3, long j2, String str4, String str5) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.endsWith(".apk") || str.endsWith(".APK")) {
            com.gg.ssp.net.a.a().a(getContext(), str, str2, this.k);
        }
    }
}

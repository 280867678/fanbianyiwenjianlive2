package com.tomatolive.library.p400ui.view.dialog;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.smtt.sdk.WebView;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.http.ApiRetrofit;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.function.HttpResultFunction;
import com.tomatolive.library.http.function.ServerResultFunction;
import com.tomatolive.library.model.PopularCardEntity;
import com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment;
import com.tomatolive.library.p400ui.view.widget.Html5WebView;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.live.SimpleRxObserver;
import io.reactivex.AbstractC17741af;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p471f.C17800b;

/* renamed from: com.tomatolive.library.ui.view.dialog.CommonRuleTipsDialog */
/* loaded from: classes5.dex */
public class CommonRuleTipsDialog extends BaseDialogFragment {
    public static final String CODE_KEY = "CODE_KEY";
    public static final String HEIGHT_SCALE = "HEIGHT_SCALE";
    public static final String IS_KNOW_KEY = "IS_KNOW_KEY";
    public static final String TITLE_KEY = "TITLE_KEY";
    private double heightScale = 0.23d;

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.75d;
    }

    public static CommonRuleTipsDialog newInstance(String str, String str2) {
        Bundle bundle = new Bundle();
        CommonRuleTipsDialog commonRuleTipsDialog = new CommonRuleTipsDialog();
        bundle.putString(CODE_KEY, str);
        bundle.putString(TITLE_KEY, str2);
        commonRuleTipsDialog.setArguments(bundle);
        return commonRuleTipsDialog;
    }

    public static CommonRuleTipsDialog newInstance(String str, String str2, boolean z, double d) {
        Bundle bundle = new Bundle();
        CommonRuleTipsDialog commonRuleTipsDialog = new CommonRuleTipsDialog();
        bundle.putString(CODE_KEY, str);
        bundle.putString(TITLE_KEY, str2);
        bundle.putBoolean(IS_KNOW_KEY, z);
        bundle.putDouble(HEIGHT_SCALE, d);
        commonRuleTipsDialog.setArguments(bundle);
        return commonRuleTipsDialog;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.heightScale = bundle.getDouble(HEIGHT_SCALE, 0.23d);
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return C14375R.C14379layout.fq_dialog_common_rule_tips;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        ImageView imageView = (ImageView) view.findViewById(C14375R.C14378id.iv_close);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(C14375R.C14378id.ll_know_bg);
        final Html5WebView html5WebView = (Html5WebView) view.findViewById(C14375R.C14378id.tv_content);
        boolean argumentsBoolean = getArgumentsBoolean(IS_KNOW_KEY, false);
        ((TextView) view.findViewById(C14375R.C14378id.tv_title)).setText(getArgumentsString(TITLE_KEY));
        imageView.setVisibility(argumentsBoolean ? 4 : 0);
        linearLayout.setVisibility(argumentsBoolean ? 0 : 8);
        html5WebView.setWebViewClient(new Html5WebViewClient());
        html5WebView.getSettings().setLoadWithOverviewMode(false);
        html5WebView.getSettings().setUseWideViewPort(false);
        html5WebView.setHorizontalScrollBarEnabled(false);
        html5WebView.setVerticalScrollBarEnabled(false);
        ApiRetrofit.getInstance().getApiService().getAppParamConfigService(new RequestParams().getCodeParams(getArgumentsString(CODE_KEY))).m15073u(new ServerResultFunction<PopularCardEntity>() { // from class: com.tomatolive.library.ui.view.dialog.CommonRuleTipsDialog.2
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15426a((AbstractC17741af) bindToLifecycle()).subscribe(new SimpleRxObserver<PopularCardEntity>() { // from class: com.tomatolive.library.ui.view.dialog.CommonRuleTipsDialog.1
            public void accept(PopularCardEntity popularCardEntity) {
                html5WebView.loadDataWithBaseURL(null, popularCardEntity.value, "text/html", "UTF-8", null);
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.-$$Lambda$CommonRuleTipsDialog$TLIrys7mdsoEOjgn0vu5_ey9lL0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CommonRuleTipsDialog.this.lambda$initView$0$CommonRuleTipsDialog(view2);
            }
        });
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.-$$Lambda$CommonRuleTipsDialog$vYqPpuKAwkqB1a13dJo3d91qpOk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CommonRuleTipsDialog.this.lambda$initView$1$CommonRuleTipsDialog(view2);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$CommonRuleTipsDialog(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$initView$1$CommonRuleTipsDialog(View view) {
        dismiss();
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment
    public double getHeightScale() {
        return this.heightScale;
    }

    /* renamed from: com.tomatolive.library.ui.view.dialog.CommonRuleTipsDialog$Html5WebViewClient */
    /* loaded from: classes5.dex */
    private class Html5WebViewClient extends Html5WebView.BaseWebViewClient {
        private Html5WebViewClient() {
        }

        @Override // com.tomatolive.library.p400ui.view.widget.Html5WebView.BaseWebViewClient, com.tencent.smtt.sdk.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.startsWith("http") && str.startsWith("https")) {
                AppUtils.onSysWebView(CommonRuleTipsDialog.this.mContext, str);
            }
            return true;
        }
    }
}

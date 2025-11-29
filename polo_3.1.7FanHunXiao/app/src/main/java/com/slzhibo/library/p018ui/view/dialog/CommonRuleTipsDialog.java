package com.slzhibo.library.p018ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.H5WebDataEntity;
import com.slzhibo.library.p018ui.view.dialog.CommonRuleTipsDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.p018ui.view.widget.Html5WebView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.tencent.smtt.sdk.WebView;
import p481f.p482a.ObservableTransformer;
import p481f.p482a.Observer;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;

/* renamed from: com.slzhibo.library.ui.view.dialog.CommonRuleTipsDialog */
/* loaded from: classes2.dex */
public class CommonRuleTipsDialog extends BaseDialogFragment {

    /* renamed from: b */
    public double f6647b = 0.23d;

    /* renamed from: com.slzhibo.library.ui.view.dialog.CommonRuleTipsDialog$a */
    /* loaded from: classes2.dex */
    public class C2435a extends SimpleRxObserver<H5WebDataEntity> {

        /* renamed from: b */
        public final /* synthetic */ Html5WebView f6648b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2435a(CommonRuleTipsDialog commonRuleTipsDialog, Context context, Html5WebView html5WebView) {
            super(context);
            this.f6648b = html5WebView;
        }

        /* renamed from: a */
        public void accept(H5WebDataEntity h5WebDataEntity) {
            if (h5WebDataEntity != null) {
                this.f6648b.m14372a(h5WebDataEntity.value);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.CommonRuleTipsDialog$b */
    /* loaded from: classes2.dex */
    public class C2436b extends ServerResultFunction<H5WebDataEntity> {
        public C2436b(CommonRuleTipsDialog commonRuleTipsDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.CommonRuleTipsDialog$c */
    /* loaded from: classes2.dex */
    public class C2437c extends Html5WebView.C2840b {
        public C2437c() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.Html5WebView.C2840b, com.tencent.smtt.sdk.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.startsWith("http") && str.startsWith("https")) {
                AppUtils.onSysWebView(CommonRuleTipsDialog.this.mContext, str);
            }
            return true;
        }

        public /* synthetic */ C2437c(CommonRuleTipsDialog commonRuleTipsDialog, C2435a aVar) {
            this();
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m15850b(View view) {
        dismiss();
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f6647b = bundle.getDouble("HEIGHT_SCALE", 0.23d);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public double getHeightScale() {
        return this.f6647b;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_common_rule_tips;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.75d;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R$id.tv_know);
        ImageView imageView = (ImageView) view.findViewById(R$id.iv_close);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R$id.ll_know_bg);
        Html5WebView html5WebView = (Html5WebView) view.findViewById(R$id.tv_content);
        boolean argumentsBoolean = getArgumentsBoolean("IS_KNOW_KEY", false);
        ((TextView) view.findViewById(R$id.tv_title)).setText(getArgumentsString("TITLE_KEY"));
        imageView.setVisibility(argumentsBoolean ? 4 : 0);
        linearLayout.setVisibility(argumentsBoolean ? 0 : 8);
        String argumentsString = getArgumentsString("KNOW_STR", null);
        if (!TextUtils.isEmpty(argumentsString)) {
            textView.setText(argumentsString);
        }
        html5WebView.setWebViewClient(new C2437c(this, null));
        html5WebView.getSettings().setLoadWithOverviewMode(false);
        html5WebView.getSettings().setUseWideViewPort(false);
        html5WebView.setHorizontalScrollBarEnabled(false);
        html5WebView.setVerticalScrollBarEnabled(false);
        ApiRetrofit.getInstance().getApiService().getAppParamConfigService(new RequestParams().getCodeParams(getArgumentsString("CODE_KEY"))).m484c(new C2436b(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2435a(this, this.mContext, html5WebView));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CommonRuleTipsDialog.this.m15855a(view2);
            }
        });
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CommonRuleTipsDialog.this.m15850b(view2);
            }
        });
    }

    /* renamed from: a */
    public static CommonRuleTipsDialog m15853a(String str, String str2) {
        Bundle bundle = new Bundle();
        CommonRuleTipsDialog commonRuleTipsDialog = new CommonRuleTipsDialog();
        bundle.putString("CODE_KEY", str);
        bundle.putString("TITLE_KEY", str2);
        commonRuleTipsDialog.setArguments(bundle);
        return commonRuleTipsDialog;
    }

    /* renamed from: a */
    public static CommonRuleTipsDialog m15852a(String str, String str2, boolean z, double d) {
        return m15851a(str, str2, z, null, d);
    }

    /* renamed from: a */
    public static CommonRuleTipsDialog m15851a(String str, String str2, boolean z, String str3, double d) {
        Bundle bundle = new Bundle();
        CommonRuleTipsDialog commonRuleTipsDialog = new CommonRuleTipsDialog();
        bundle.putString("CODE_KEY", str);
        bundle.putString("TITLE_KEY", str2);
        bundle.putString("KNOW_STR", str3);
        bundle.putBoolean("IS_KNOW_KEY", z);
        bundle.putDouble("HEIGHT_SCALE", d);
        commonRuleTipsDialog.setArguments(bundle);
        return commonRuleTipsDialog;
    }

    /* renamed from: a */
    public /* synthetic */ void m15855a(View view) {
        dismiss();
    }
}

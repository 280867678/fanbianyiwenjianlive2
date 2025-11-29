package com.seven.movie.pay.mvp.p097ui.activity;

import android.view.View;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.github.piasy.biv.view.BigImageView;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.user.bean.PaymentTypep;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.WalletWithdrawTipsContract;
import com.seven.movie.pay.mvp.presenter.WalletWithdrawTipsPresenter;
import com.seven.movie.pay.p096di.component.DaggerWalletWithdrawTipsComponent;
import com.seven.movie.pay.p096di.module.WalletWithdrawTipsModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

@Route(path = RouterHub.PAY_WITHDRAW_TIPS)
@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\bH\u0014J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, m231d2 = {"Lcom/seven/movie/pay/mvp/ui/activity/WalletWithdrawTipsActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/pay/mvp/presenter/WalletWithdrawTipsPresenter;", "Lcom/seven/movie/pay/mvp/contract/WalletWithdrawTipsContract$View;", "()V", "getLayoutId", "", "initTitleBarView", "", "initWidget", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_pay_hlwRelease"}, m230k = 1, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.pay.mvp.ui.activity.WalletWithdrawTipsActivity */
/* loaded from: classes3.dex */
public final class WalletWithdrawTipsActivity extends HLWBaseActivity<WalletWithdrawTipsPresenter> implements WalletWithdrawTipsContract.View {
    private HashMap _$_findViewCache;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerWalletWithdrawTipsComponent.builder().appComponent(appComponent).walletWithdrawTipsModule(new WalletWithdrawTipsModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("USDT充值教程");
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5080R.C5087layout.activity_walletwithdrawtips;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        HImageConfig hImageConfig = new HImageConfig(this);
        ArrayList arrayList = new ArrayList();
        arrayList.add((BigImageView) _$_findCachedViewById(C5080R.C5085id.iv_bg_tips1));
        arrayList.add((BigImageView) _$_findCachedViewById(C5080R.C5085id.iv_bg_tips2));
        arrayList.add((BigImageView) _$_findCachedViewById(C5080R.C5085id.iv_bg_tips3));
        arrayList.add((BigImageView) _$_findCachedViewById(C5080R.C5085id.iv_bg_tips4));
        List<String> usdtListData = PaymentTypep.getUsdtListData();
        int size = usdtListData.size();
        for (int i = 0; i < size; i++) {
            hImageConfig.loadLargeImg((BigImageView) arrayList.get(i), usdtListData.get(i));
        }
        hImageConfig.loadLargeImg((SubsamplingScaleImageView) _$_findCachedViewById(C5080R.C5085id.iv_bg_view), C5080R.mipmap.rchg_usdt_step_top);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "https://www.ouyi.icu";
        TextStyleUtils.setSelectStyleText(this, getResources().getString(C5080R.string.withdraw_usdt_tips1), (String) objectRef.element, C5080R.C5083color.color_system1, (TextView) _$_findCachedViewById(C5080R.C5085id.tv_help1), new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.activity.WalletWithdrawTipsActivity$initWidget$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WebViewUtils.startNoParamsWebViewActivity(WalletWithdrawTipsActivity.this, (String) objectRef.element, "");
            }
        }, true);
        TextStyleUtils.setSelectStyleText(this, getResources().getString(C5080R.string.withdraw_usdt_tips2), "USDT 币种", C5080R.C5083color.color_system1, (TextView) _$_findCachedViewById(C5080R.C5085id.tv_help2), null, false);
        TextStyleUtils.setSelectStyleText(this, getResources().getString(C5080R.string.withdraw_usdt_tips3), "TRC20", C5080R.C5083color.color_system1, (TextView) _$_findCachedViewById(C5080R.C5085id.tv_help3), null, false);
        TextStyleUtils.setSelectStyleText(this, getResources().getString(C5080R.string.withdraw_usdt_tips4), "USDT-TRC20", C5080R.C5083color.color_system1, (TextView) _$_findCachedViewById(C5080R.C5085id.tv_help4), null, false);
        TextStyleUtils.setSelectStyleText(this, "＊可联系客服咨询视频教程", "视频", C5080R.C5083color.color_red, (TextView) _$_findCachedViewById(C5080R.C5085id.tv_help), null, true);
    }
}

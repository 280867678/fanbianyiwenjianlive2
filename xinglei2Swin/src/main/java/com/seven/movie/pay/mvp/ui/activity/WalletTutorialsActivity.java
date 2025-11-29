package com.seven.movie.pay.mvp.ui.activity;

import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.github.piasy.biv.view.BigImageView;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonservice.pay.bean.rep.BindBankAlipayInfop;
import com.seven.movie.pay.R;
import com.seven.movie.pay.di.component.DaggerWalletTutorialsComponent;
import com.seven.movie.pay.di.module.WalletTutorialsModule;
import com.seven.movie.pay.mvp.contract.WalletTutorialsContract.View;
import com.seven.movie.pay.mvp.presenter.WalletTutorialsPresenter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\bH\u0014J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Lcom/seven/movie/pay/mvp/ui/activity/WalletTutorialsActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/pay/mvp/presenter/WalletTutorialsPresenter;", "Lcom/seven/movie/pay/mvp/contract/WalletTutorialsContract$View;", "()V", "getLayoutId", "", "initTitleBarView", "", "initWidget", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/pay/WalletTutorialsActivity")
public final class WalletTutorialsActivity extends HLWBaseActivity<WalletTutorialsPresenter> implements View {
    private HashMap _$_findViewCache;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public android.view.View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        android.view.View view = (android.view.View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerWalletTutorialsComponent.builder().appComponent(appComponent).walletTutorialsModule(new WalletTutorialsModule(this)).build().inject(this);
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("创建钱包教程");
    }

    protected int getLayoutId() {
        return R.layout.activity_wallettutorials;
    }

    protected void initWidget() {
        super.initWidget();
        HImageConfig hImageConfig = new HImageConfig(this);
        ArrayList arrayList = new ArrayList();
        arrayList.add((BigImageView) _$_findCachedViewById(R.id.iv_bg_help1));
        arrayList.add((BigImageView) _$_findCachedViewById(R.id.iv_bg_help2));
        arrayList.add((BigImageView) _$_findCachedViewById(R.id.iv_bg_help3));
        List usdtListData = BindBankAlipayInfop.getUsdtListData();
        int size = usdtListData.size();
        for (int i = 0; i < size; i++) {
            hImageConfig.loadLargeImg((BigImageView) arrayList.get(i), (String) usdtListData.get(i));
        }
        hImageConfig.loadLargeImg((SubsamplingScaleImageView) _$_findCachedViewById(R.id.iv_bg_view), R.mipmap.wd_usdt_step_top);
        ObjectRef objectRef = new ObjectRef();
        objectRef.element = "https://www.ouyi.icu";
        TextStyleUtils.setSelectStyleText(this, getResources().getString(R.string.withdraw_usdt_help1), (String) objectRef.element, R.color.color_system1, (TextView) _$_findCachedViewById(R.id.tv_help1), new WalletTutorialsActivity$initWidget$1(this, objectRef), false);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_help3);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_help3");
        textView.setText("");
        ((TextView) _$_findCachedViewById(R.id.tv_help3)).append("提供自己的收币钱包地址，用于接收外部给你转账：首先点击【资产】—【充值】— 选择【USDT 币种】— 统一选择【");
        ((TextView) _$_findCachedViewById(R.id.tv_help3)).append(TextStyleUtils.specifyColorStyle(this, "TRC20", R.color.color_system1));
        ((TextView) _$_findCachedViewById(R.id.tv_help3)).append("】— 复制地址");
    }
}

package com.seven.movie.pay.mvp.p097ui.fragment;

import android.os.Bundle;
import android.text.ClipboardManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.OnlineRechargeContract;
import com.seven.movie.pay.mvp.presenter.OnlineRechargePresenter;
import com.seven.movie.pay.p096di.component.DaggerOnlineRechargeComponent;

/* renamed from: com.seven.movie.pay.mvp.ui.fragment.OnlineRechargeFragment */
/* loaded from: classes3.dex */
public class OnlineRechargeFragment extends HLWBasePageFragment<OnlineRechargePresenter> implements OnlineRechargeContract.View {
    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static OnlineRechargeFragment newInstance() {
        OnlineRechargeFragment onlineRechargeFragment = new OnlineRechargeFragment();
        onlineRechargeFragment.setArguments(new Bundle());
        return onlineRechargeFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerOnlineRechargeComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C5080R.C5087layout.fragment_online_recharge, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }

    @Override // com.seven.movie.pay.mvp.contract.OnlineRechargeContract.View
    public void copyOrderId(String str) {
        ((ClipboardManager) getActivity().getSystemService("clipboard")).setText(str);
        showMessage("订单号已复制");
    }
}

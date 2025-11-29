package com.seven.movie.pay.mvp.ui.fragment;

import android.os.Bundle;
import android.text.ClipboardManager;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.pay.R;
import com.seven.movie.pay.di.component.DaggerOnlineRechargeComponent;
import com.seven.movie.pay.mvp.contract.OnlineRechargeContract.View;
import com.seven.movie.pay.mvp.presenter.OnlineRechargePresenter;

public class OnlineRechargeFragment extends HLWBasePageFragment<OnlineRechargePresenter> implements View {
    public void setData(@Nullable Object obj) {
    }

    public static OnlineRechargeFragment newInstance() {
        Fragment onlineRechargeFragment = new OnlineRechargeFragment();
        onlineRechargeFragment.setArguments(new Bundle());
        return onlineRechargeFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerOnlineRechargeComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public android.view.View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_online_recharge, viewGroup, false);
    }

    public void initWidget() {
        super.initWidget();
    }

    public void copyOrderId(String str) {
        ((ClipboardManager) getActivity().getSystemService("clipboard")).setText(str);
        showMessage("订单号已复制");
    }
}

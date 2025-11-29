package com.one.tomato.p083ui.recharge;

import android.support.p002v4.app.FragmentTransaction;
import android.view.View;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseFragment;
import com.one.tomato.p083ui.recharge.RechargeFragment;
import com.one.tomato.utils.ImmersionBarUtil;
import com.totfq.liverr.R;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.ui.recharge.RechargeTabFragment */
/* compiled from: RechargeTabFragment.kt */
public final class RechargeTabFragment extends MvpBaseFragment<IBaseView, MvpBasePresenter<IBaseView>> {
    private HashMap _$_findViewCache;

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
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
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public int createLayoutID() {
        return R.layout.fragment_tab_recharge;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void inintData() {
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment, android.support.p002v4.app.Fragment, com.trello.rxlifecycle2.components.support.RxFragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void initView() {
        ImmersionBarUtil.init(this);
        View view = getView();
        ImmersionBarUtil.setFragmentTitleBar(this, view != null ? view.findViewById(R.id.title_status_bar) : null);
        ((TextView) _$_findCachedViewById(R$id.tv_feedback)).setOnClickListener(new RechargeTabFragment$initView$1(this));
        FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
        Intrinsics.checkExpressionValueIsNotNull(beginTransaction, "childFragmentManager.beginTransaction()");
        RechargeFragment.Companion companion = RechargeFragment.Companion;
        beginTransaction.add(R.id.framelayout, companion.getInstance(companion.getBUSINESS_TYPE_TAB()));
        beginTransaction.commitAllowingStateLoss();
        ((TextView) _$_findCachedViewById(R$id.tv_feedback)).setOnClickListener(new RechargeTabFragment$initView$2(this));
    }
}

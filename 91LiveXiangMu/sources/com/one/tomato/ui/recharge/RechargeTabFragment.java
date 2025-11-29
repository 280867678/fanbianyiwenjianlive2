package com.one.tomato.ui.recharge;

import android.content.Context;
import android.support.v4.app.FragmentTransaction;
import android.view.View;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseFragment;
import com.one.tomato.mvp.ui.feedback.view.FeedbackRechargeIssuesActivity;
import com.one.tomato.ui.recharge.RechargeFragment;
import com.one.tomato.utils.ImmersionBarUtil;
import com.totfq.liverr.R;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RechargeTabFragment.kt */
/* loaded from: classes3.dex */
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

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void initView() {
        ImmersionBarUtil.init(this);
        View view = getView();
        ImmersionBarUtil.setFragmentTitleBar(this, view != null ? view.findViewById(R.id.title_status_bar) : null);
        ((TextView) _$_findCachedViewById(R$id.tv_feedback)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.ui.recharge.RechargeTabFragment$initView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                Context mContext;
                FeedbackRechargeIssuesActivity.Companion companion = FeedbackRechargeIssuesActivity.Companion;
                mContext = RechargeTabFragment.this.getMContext();
                if (mContext != null) {
                    companion.startActivity(mContext, 1);
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
        });
        FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
        Intrinsics.checkExpressionValueIsNotNull(beginTransaction, "childFragmentManager.beginTransaction()");
        RechargeFragment.Companion companion = RechargeFragment.Companion;
        beginTransaction.add(R.id.framelayout, companion.getInstance(companion.getBUSINESS_TYPE_TAB()));
        beginTransaction.commitAllowingStateLoss();
        ((TextView) _$_findCachedViewById(R$id.tv_feedback)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.ui.recharge.RechargeTabFragment$initView$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                Context mContext;
                FeedbackRechargeIssuesActivity.Companion companion2 = FeedbackRechargeIssuesActivity.Companion;
                mContext = RechargeTabFragment.this.getMContext();
                if (mContext != null) {
                    companion2.startActivity(mContext, 1);
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
        });
    }
}

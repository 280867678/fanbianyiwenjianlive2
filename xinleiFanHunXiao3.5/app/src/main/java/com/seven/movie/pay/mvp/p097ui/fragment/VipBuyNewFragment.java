package com.seven.movie.pay.mvp.p097ui.fragment;

import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.pay.C5080R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Route(path = RouterHub.PAY_VIP_NEW_FRAGMENT)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m104d2 = {"Lcom/seven/movie/pay/mvp/ui/fragment/VipBuyNewFragment;", "Lcom/seven/movie/pay/mvp/ui/fragment/SVipBuyFragment;", "()V", "initWidget", "", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.pay.mvp.ui.fragment.VipBuyNewFragment */
/* loaded from: classes2.dex */
public final class VipBuyNewFragment extends SVipBuyFragment {
    private HashMap _$_findViewCache;

    @Override // com.seven.movie.pay.mvp.p097ui.fragment.SVipBuyFragment
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.seven.movie.pay.mvp.p097ui.fragment.SVipBuyFragment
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

    @Override // com.seven.movie.pay.mvp.p097ui.fragment.SVipBuyFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.seven.movie.pay.mvp.p097ui.fragment.SVipBuyFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        ((NestedScrollView) _$_findCachedViewById(C5080R.C5085id.nv_scroll)).setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.seven.movie.pay.mvp.ui.fragment.VipBuyNewFragment$initWidget$1
            @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
            public final void onScrollChange(NestedScrollView v, int i, int i2, int i3, int i4) {
                Intrinsics.checkNotNullExpressionValue(v, "v");
                if (v.getScrollY() > 0) {
                    ((StatusBar) VipBuyNewFragment.this._$_findCachedViewById(C5080R.C5085id.sb_title)).setBackgroundResource(C5080R.C5084drawable.tv_vip_new_bg);
                    return;
                }
                FragmentActivity activity = VipBuyNewFragment.this.getActivity();
                Intrinsics.checkNotNull(activity);
                ((StatusBar) VipBuyNewFragment.this._$_findCachedViewById(C5080R.C5085id.sb_title)).setBackgroundColor(ContextCompat.getColor(activity, C5080R.C5083color.transparent));
            }
        });
    }
}

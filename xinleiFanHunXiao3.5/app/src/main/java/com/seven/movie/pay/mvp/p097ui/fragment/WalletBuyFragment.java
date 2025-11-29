package com.seven.movie.pay.mvp.p097ui.fragment;

import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.commonsdk.core.RouterHub;
import java.util.HashMap;
import kotlin.Metadata;

@Route(path = RouterHub.PAY_WALLET_FRAGMENT)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m104d2 = {"Lcom/seven/movie/pay/mvp/ui/fragment/WalletBuyFragment;", "Lcom/seven/movie/pay/mvp/ui/fragment/SVipBuyFragment;", "()V", "getType", "", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.pay.mvp.ui.fragment.WalletBuyFragment */
/* loaded from: classes2.dex */
public final class WalletBuyFragment extends SVipBuyFragment {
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

    @Override // com.seven.movie.pay.mvp.p097ui.fragment.SVipBuyFragment, com.seven.movie.pay.mvp.contract.SVipBuyContract.View
    public int getType() {
        return 4;
    }

    @Override // com.seven.movie.pay.mvp.p097ui.fragment.SVipBuyFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}

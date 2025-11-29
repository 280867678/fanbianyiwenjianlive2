package com.seven.movie.pay.mvp.ui.fragment;

import android.view.View;
import androidx.core.widget.NestedScrollView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.pay.R;
import java.util.HashMap;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/seven/movie/pay/mvp/ui/fragment/VipBuyNewFragment;", "Lcom/seven/movie/pay/mvp/ui/fragment/SVipBuyFragment;", "()V", "initWidget", "", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/pay/VipBuyNewFragment")
public final class VipBuyNewFragment extends SVipBuyFragment {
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
        if (view == null) {
            view = getView();
            if (view == null) {
                return null;
            }
            view = view.findViewById(i);
            this._$_findViewCache.put(Integer.valueOf(i), view);
        }
        return view;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public void initWidget() {
        super.initWidget();
        ((NestedScrollView) _$_findCachedViewById(R.id.nv_scroll)).setOnScrollChangeListener(new VipBuyNewFragment$initWidget$1(this));
    }
}

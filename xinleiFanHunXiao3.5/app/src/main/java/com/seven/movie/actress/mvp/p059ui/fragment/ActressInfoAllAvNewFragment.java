package com.seven.movie.actress.mvp.p059ui.fragment;

import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.commonsdk.core.RouterHub;
import java.util.HashMap;
import kotlin.Metadata;

@Route(path = RouterHub.ACTRESS_CLASSIFY_ALL_DETAIL_ACTIVITY)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m104d2 = {"Lcom/seven/movie/actress/mvp/ui/fragment/ActressInfoAllAvNewFragment;", "Lcom/seven/movie/actress/mvp/ui/fragment/ActressInfoNewFragment;", "()V", "module_actress_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.actress.mvp.ui.fragment.ActressInfoAllAvNewFragment */
/* loaded from: classes8.dex */
public final class ActressInfoAllAvNewFragment extends ActressInfoNewFragment {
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
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}

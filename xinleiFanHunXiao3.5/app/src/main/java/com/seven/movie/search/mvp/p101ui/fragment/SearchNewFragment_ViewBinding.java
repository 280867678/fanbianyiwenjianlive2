package com.seven.movie.search.mvp.p101ui.fragment;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.search.C5441R;

/* renamed from: com.seven.movie.search.mvp.ui.fragment.SearchNewFragment_ViewBinding */
/* loaded from: classes3.dex */
public class SearchNewFragment_ViewBinding implements Unbinder {
    private SearchNewFragment target;
    private View view7f0b0128;
    private View view7f0b012b;
    private View view7f0b013a;
    private View view7f0b037a;

    @UiThread
    public SearchNewFragment_ViewBinding(final SearchNewFragment searchNewFragment, View view) {
        this.target = searchNewFragment;
        searchNewFragment.mEtSearch = (EditText) Utils.findRequiredViewAsType(view, C5441R.C5446id.et_search, "field 'mEtSearch'", EditText.class);
        View findRequiredView = Utils.findRequiredView(view, C5441R.C5446id.iv_cancel, "field 'ivCancel' and method 'onClick'");
        searchNewFragment.ivCancel = (ImageView) Utils.castView(findRequiredView, C5441R.C5446id.iv_cancel, "field 'ivCancel'", ImageView.class);
        this.view7f0b012b = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.search.mvp.ui.fragment.SearchNewFragment_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                searchNewFragment.onClick(view2);
            }
        });
        View findRequiredView2 = Utils.findRequiredView(view, C5441R.C5446id.iv_img_search, "field 'ivImgSearch' and method 'onClick'");
        searchNewFragment.ivImgSearch = (ImageView) Utils.castView(findRequiredView2, C5441R.C5446id.iv_img_search, "field 'ivImgSearch'", ImageView.class);
        this.view7f0b013a = findRequiredView2;
        findRequiredView2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.search.mvp.ui.fragment.SearchNewFragment_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                searchNewFragment.onClick(view2);
            }
        });
        View findRequiredView3 = Utils.findRequiredView(view, C5441R.C5446id.tv_search, "field 'tvSearch' and method 'onClick'");
        searchNewFragment.tvSearch = (TextView) Utils.castView(findRequiredView3, C5441R.C5446id.tv_search, "field 'tvSearch'", TextView.class);
        this.view7f0b037a = findRequiredView3;
        findRequiredView3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.search.mvp.ui.fragment.SearchNewFragment_ViewBinding.3
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                searchNewFragment.onClick(view2);
            }
        });
        searchNewFragment.llFragment = (LinearLayout) Utils.findRequiredViewAsType(view, C5441R.C5446id.ll_fragment, "field 'llFragment'", LinearLayout.class);
        searchNewFragment.rvList = (RecyclerView) Utils.findRequiredViewAsType(view, C5441R.C5446id.rv_list, "field 'rvList'", RecyclerView.class);
        View findRequiredView4 = Utils.findRequiredView(view, C5441R.C5446id.iv_back, "method 'onClick'");
        this.view7f0b0128 = findRequiredView4;
        findRequiredView4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.search.mvp.ui.fragment.SearchNewFragment_ViewBinding.4
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                searchNewFragment.onClick(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        SearchNewFragment searchNewFragment = this.target;
        if (searchNewFragment != null) {
            this.target = null;
            searchNewFragment.mEtSearch = null;
            searchNewFragment.ivCancel = null;
            searchNewFragment.ivImgSearch = null;
            searchNewFragment.tvSearch = null;
            searchNewFragment.llFragment = null;
            searchNewFragment.rvList = null;
            this.view7f0b012b.setOnClickListener(null);
            this.view7f0b012b = null;
            this.view7f0b013a.setOnClickListener(null);
            this.view7f0b013a = null;
            this.view7f0b037a.setOnClickListener(null);
            this.view7f0b037a = null;
            this.view7f0b0128.setOnClickListener(null);
            this.view7f0b0128 = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

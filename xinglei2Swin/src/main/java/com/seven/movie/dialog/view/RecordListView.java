package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.XPopupUtils;
import com.seven.movie.dialog.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\b\u0010\u0007\u001a\u00020\u0006H\u0014J\b\u0010\b\u001a\u00020\tH\u0014J\u0006\u0010\n\u001a\u00020\t¨\u0006\u000b"}, d2 = {"Lcom/seven/movie/dialog/view/RecordListView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getImplLayoutId", "", "getMaxWidth", "init", "", "initView", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class RecordListView extends CenterPopupView {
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public RecordListView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
    }

    protected int getImplLayoutId() {
        return R.layout.m_record_list_view;
    }

    protected void init() {
        super.init();
        initView();
    }

    public final void initView() {
        ((TextView) _$_findCachedViewById(R.id.tv_recharge_record)).setOnClickListener(new RecordListView$initView$1(this));
        ((TextView) _$_findCachedViewById(R.id.tv_recharge_order)).setOnClickListener(new RecordListView$initView$2(this));
        ((FrameLayout) _$_findCachedViewById(R.id.fl_layout)).setOnClickListener(new RecordListView$initView$3(this));
    }

    protected int getMaxWidth() {
        return XPopupUtils.getWindowWidth(getContext());
    }
}

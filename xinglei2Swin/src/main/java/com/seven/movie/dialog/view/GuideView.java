package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup.LayoutParams;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.jess.arms.utils.DeviceUtils;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.XPopupUtils;
import com.seven.movie.dialog.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\b\u0010\n\u001a\u00020\u0005H\u0014J\b\u0010\u000b\u001a\u00020\u0005H\u0014J\b\u0010\f\u001a\u00020\rH\u0014J\u0006\u0010\u000e\u001a\u00020\rR\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/seven/movie/dialog/view/GuideView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "viewY", "", "(Landroid/content/Context;I)V", "(Landroid/content/Context;)V", "onNewClickListener", "Landroid/view/View$OnClickListener;", "getImplLayoutId", "getMaxWidth", "init", "", "initView", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class GuideView extends CenterPopupView {
    private HashMap _$_findViewCache;
    private OnClickListener onNewClickListener;
    private int viewY;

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

    public GuideView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
    }

    public GuideView(@NotNull Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        this(context);
        this.viewY = i;
    }

    protected int getImplLayoutId() {
        return R.layout.view_guide;
    }

    protected void init() {
        super.init();
        initView();
    }

    public final void initView() {
        int windowHeight = (XPopupUtils.getWindowHeight(getContext()) - this.viewY) - ((int) DeviceUtils.dpToPixel(getContext(), 66.0f));
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_setting);
        String str = "ll_setting";
        Intrinsics.checkNotNullExpressionValue(linearLayout, str);
        LayoutParams layoutParams = linearLayout.getLayoutParams();
        String str2 = "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams";
        if (layoutParams != null) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.setMargins(0, windowHeight, 0, 0);
            LinearLayout linearLayout2 = (LinearLayout) _$_findCachedViewById(R.id.ll_setting);
            Intrinsics.checkNotNullExpressionValue(linearLayout2, str);
            linearLayout2.setLayoutParams(layoutParams2);
            linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_guide);
            str = "ll_guide";
            Intrinsics.checkNotNullExpressionValue(linearLayout, str);
            layoutParams = linearLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                layoutParams2.setMargins(0, windowHeight - ((int) DeviceUtils.dpToPixel(getContext(), 120.0f)), 0, 0);
                LinearLayout linearLayout3 = (LinearLayout) _$_findCachedViewById(R.id.ll_guide);
                Intrinsics.checkNotNullExpressionValue(linearLayout3, str);
                linearLayout3.setLayoutParams(layoutParams2);
                ((RelativeLayout) _$_findCachedViewById(R.id.rl_layout)).setOnClickListener(new GuideView$initView$1(this));
                return;
            }
            throw new NullPointerException(str2);
        }
        throw new NullPointerException(str2);
    }

    protected int getMaxWidth() {
        return XPopupUtils.getWindowWidth(getContext());
    }
}

package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.jess.arms.utils.DeviceUtils;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.XPopupUtils;
import com.seven.movie.dialog.C4417R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\b\u0010\n\u001a\u00020\u0005H\u0014J\b\u0010\u000b\u001a\u00020\u0005H\u0014J\b\u0010\f\u001a\u00020\rH\u0014J\u0006\u0010\u000e\u001a\u00020\rR\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m104d2 = {"Lcom/seven/movie/dialog/view/GuideView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "viewY", "", "(Landroid/content/Context;I)V", "(Landroid/content/Context;)V", "onNewClickListener", "Landroid/view/View$OnClickListener;", "getImplLayoutId", "getMaxWidth", "init", "", "initView", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class GuideView extends CenterPopupView {
    private HashMap _$_findViewCache;
    private View.OnClickListener onNewClickListener;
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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuideView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuideView(@NotNull Context context, int i) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.viewY = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.view_guide;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        initView();
    }

    public final void initView() {
        int windowHeight = (XPopupUtils.getWindowHeight(getContext()) - this.viewY) - ((int) DeviceUtils.dpToPixel(getContext(), 66.0f));
        LinearLayout ll_setting = (LinearLayout) _$_findCachedViewById(C4417R.C4422id.ll_setting);
        Intrinsics.checkNotNullExpressionValue(ll_setting, "ll_setting");
        ViewGroup.LayoutParams layoutParams = ll_setting.getLayoutParams();
        if (layoutParams != null) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.setMargins(0, windowHeight, 0, 0);
            LinearLayout ll_setting2 = (LinearLayout) _$_findCachedViewById(C4417R.C4422id.ll_setting);
            Intrinsics.checkNotNullExpressionValue(ll_setting2, "ll_setting");
            ll_setting2.setLayoutParams(layoutParams2);
            LinearLayout ll_guide = (LinearLayout) _$_findCachedViewById(C4417R.C4422id.ll_guide);
            Intrinsics.checkNotNullExpressionValue(ll_guide, "ll_guide");
            ViewGroup.LayoutParams layoutParams3 = ll_guide.getLayoutParams();
            if (layoutParams3 != null) {
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
                layoutParams4.setMargins(0, windowHeight - ((int) DeviceUtils.dpToPixel(getContext(), 120.0f)), 0, 0);
                LinearLayout ll_guide2 = (LinearLayout) _$_findCachedViewById(C4417R.C4422id.ll_guide);
                Intrinsics.checkNotNullExpressionValue(ll_guide2, "ll_guide");
                ll_guide2.setLayoutParams(layoutParams4);
                ((RelativeLayout) _$_findCachedViewById(C4417R.C4422id.rl_layout)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.GuideView$initView$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        View.OnClickListener onClickListener;
                        onClickListener = GuideView.this.onNewClickListener;
                        if (onClickListener != null) {
                            onClickListener.onClick(view);
                        }
                        GuideView.this.dismiss();
                    }
                });
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return XPopupUtils.getWindowWidth(getContext());
    }
}

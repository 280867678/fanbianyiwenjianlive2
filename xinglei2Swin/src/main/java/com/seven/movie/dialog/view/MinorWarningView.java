package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.TextView;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.dialog.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\nH\u0014J\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0006R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/seven/movie/dialog/view/MinorWarningView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "mOnClickListener", "Landroid/view/View$OnClickListener;", "getImplLayoutId", "", "init", "", "initView", "setHOnClickListener", "onClickListener", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class MinorWarningView extends CenterPopupView {
    private HashMap _$_findViewCache;
    private OnClickListener mOnClickListener;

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

    public MinorWarningView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
    }

    protected int getImplLayoutId() {
        return R.layout.m_minor_warning;
    }

    protected void init() {
        super.init();
        initView();
    }

    public final void initView() {
        Context context = getContext();
        Context context2 = getContext();
        String str = "context";
        Intrinsics.checkNotNullExpressionValue(context2, str);
        String str2 = "18";
        CharSequence vipStyleText = TextStyleUtils.setVipStyleText(context, context2.getResources().getString(R.string.minor_warning_tips_en), str2, R.color.red);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_tips_en);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_tips_en");
        textView.setText(vipStyleText);
        context = getContext();
        context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, str);
        vipStyleText = TextStyleUtils.setVipStyleText(context, context2.getResources().getString(R.string.minor_warning_tips_jp), str2, R.color.red);
        textView = (TextView) _$_findCachedViewById(R.id.tv_tips_jp);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_tips_jp");
        textView.setText(vipStyleText);
        ((TextView) _$_findCachedViewById(R.id.tv_full_18)).setOnClickListener(new MinorWarningView$initView$1(this));
        ((TextView) _$_findCachedViewById(R.id.tv_under_18)).setOnClickListener(new MinorWarningView$initView$2(this));
    }

    public final void setHOnClickListener(@NotNull OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.mOnClickListener = onClickListener;
    }
}

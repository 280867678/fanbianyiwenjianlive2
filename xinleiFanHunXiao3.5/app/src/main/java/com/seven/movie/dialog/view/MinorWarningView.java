package com.seven.movie.dialog.view;

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.widget.TextView;
import com.jess.arms.integration.AppManager;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.dialog.C4417R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\nH\u0014J\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0006R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m104d2 = {"Lcom/seven/movie/dialog/view/MinorWarningView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "mOnClickListener", "Landroid/view/View$OnClickListener;", "getImplLayoutId", "", "init", "", "initView", "setHOnClickListener", "onClickListener", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class MinorWarningView extends CenterPopupView {
    private HashMap _$_findViewCache;
    private View.OnClickListener mOnClickListener;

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
    public MinorWarningView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_minor_warning;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        initView();
    }

    public final void initView() {
        Context context = getContext();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        SpannableString vipStyleText = TextStyleUtils.setVipStyleText(context, context2.getResources().getString(C4417R.string.minor_warning_tips_en), "18", C4417R.C4420color.red);
        TextView tv_tips_en = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_tips_en);
        Intrinsics.checkNotNullExpressionValue(tv_tips_en, "tv_tips_en");
        tv_tips_en.setText(vipStyleText);
        Context context3 = getContext();
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "context");
        SpannableString vipStyleText2 = TextStyleUtils.setVipStyleText(context3, context4.getResources().getString(C4417R.string.minor_warning_tips_jp), "18", C4417R.C4420color.red);
        TextView tv_tips_jp = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_tips_jp);
        Intrinsics.checkNotNullExpressionValue(tv_tips_jp, "tv_tips_jp");
        tv_tips_jp.setText(vipStyleText2);
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tv_full_18)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.MinorWarningView$initView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                View.OnClickListener onClickListener;
                MinorWarningView.this.dismiss();
                onClickListener = MinorWarningView.this.mOnClickListener;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
            }
        });
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tv_under_18)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.MinorWarningView$initView$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MinorWarningView.this.dismiss();
                AppManager.getAppManager().appExit();
            }
        });
    }

    public final void setHOnClickListener(@NotNull View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.mOnClickListener = onClickListener;
    }
}

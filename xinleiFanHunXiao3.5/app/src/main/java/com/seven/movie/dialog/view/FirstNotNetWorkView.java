package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonservice.net.transfer.ServiceTransfer;
import com.seven.movie.dialog.C4417R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\u000eH\u0014J\u0006\u0010\u000f\u001a\u00020\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0010"}, m104d2 = {"Lcom/seven/movie/dialog/view/FirstNotNetWorkView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "mOnClickListener", "Landroid/view/View$OnClickListener;", "getMOnClickListener", "()Landroid/view/View$OnClickListener;", "setMOnClickListener", "(Landroid/view/View$OnClickListener;)V", "getImplLayoutId", "", "init", "", "initView", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class FirstNotNetWorkView extends CenterPopupView {
    private HashMap _$_findViewCache;
    @Nullable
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
    public FirstNotNetWorkView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Nullable
    public final View.OnClickListener getMOnClickListener() {
        return this.mOnClickListener;
    }

    public final void setMOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.mOnClickListener = onClickListener;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_first_not_network_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        initView();
    }

    public final void initView() {
        TextStyleUtils.setSelectStyleText(getContext(), "2、请在官网中点击联系客服反馈", "官网中", C4417R.C4420color.text_blue, (TextView) _$_findCachedViewById(C4417R.C4422id.tv_website), new View.OnClickListener() { // from class: com.seven.movie.dialog.view.FirstNotNetWorkView$initView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Context context = FirstNotNetWorkView.this.getContext();
                ServiceTransfer instance = ServiceTransfer.getInstance();
                Intrinsics.checkNotNullExpressionValue(instance, "ServiceTransfer.getInstance()");
                WebViewUtils.startNoParamsWebViewActivity(context, instance.getDownloadDomain(), "链接地址错误");
            }
        });
        TextStyleUtils.setSelectStyleText(getContext(), "3、加入交流群反馈问题", "交流群", C4417R.C4420color.text_blue, (TextView) _$_findCachedViewById(C4417R.C4422id.tv_pt), FirstNotNetWorkView$initView$2.INSTANCE);
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tv_reset)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.FirstNotNetWorkView$initView$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FirstNotNetWorkView.this.dismiss();
                View.OnClickListener mOnClickListener = FirstNotNetWorkView.this.getMOnClickListener();
                if (mOnClickListener != null) {
                    mOnClickListener.onClick(view);
                }
            }
        });
    }
}

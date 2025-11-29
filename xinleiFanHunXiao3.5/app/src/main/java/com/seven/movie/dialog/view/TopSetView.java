package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.lxj.xpopup.core.AttachPopupView;
import com.seven.movie.commonservice.dialog.service.TopSetListener;
import com.seven.movie.dialog.C4417R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0014J\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u000b\u001a\u00020\nH\u0014J\u000e\u0010\f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0006R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, m104d2 = {"Lcom/seven/movie/dialog/view/TopSetView;", "Lcom/lxj/xpopup/core/AttachPopupView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "topSetListener", "Lcom/seven/movie/commonservice/dialog/service/TopSetListener;", "getImplLayoutId", "", "initView", "", "onCreate", "setTopSetListener", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class TopSetView extends AttachPopupView {
    private HashMap _$_findViewCache;
    private TopSetListener topSetListener;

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
    public TopSetView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_top_set_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        initView();
    }

    public final void setTopSetListener(@NotNull TopSetListener topSetListener) {
        Intrinsics.checkNotNullParameter(topSetListener, "topSetListener");
        this.topSetListener = topSetListener;
    }

    public final void initView() {
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tv_delete)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.TopSetView$initView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TopSetListener topSetListener;
                TopSetView.this.dismiss();
                topSetListener = TopSetView.this.topSetListener;
                if (topSetListener != null) {
                    topSetListener.onDelete();
                }
            }
        });
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tv_set_top)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.TopSetView$initView$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TopSetListener topSetListener;
                TopSetView.this.dismiss();
                topSetListener = TopSetView.this.topSetListener;
                if (topSetListener != null) {
                    topSetListener.onSetTop();
                }
            }
        });
        ((FrameLayout) _$_findCachedViewById(C4417R.C4422id.fl_layout)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.TopSetView$initView$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TopSetView.this.dismiss();
            }
        });
    }
}

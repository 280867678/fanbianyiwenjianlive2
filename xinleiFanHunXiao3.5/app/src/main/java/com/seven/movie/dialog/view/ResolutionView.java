package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.jess.arms.utils.ArmsUtils;
import com.lxj.easyadapter.EasyAdapter;
import com.lxj.easyadapter.ViewHolder;
import com.lxj.xpopup.impl.BottomListPopupView;
import com.lxj.xpopup.interfaces.OnSelectListener;
import com.seven.movie.dialog.C4417R;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u001a\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eH\u0014J\b\u0010\u000f\u001a\u00020\nH\u0014J \u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m104d2 = {"Lcom/seven/movie/dialog/view/ResolutionView;", "Lcom/lxj/xpopup/impl/BottomListPopupView;", "context", "Landroid/content/Context;", "showImageSelect", "", "showTitle", "(Landroid/content/Context;ZZ)V", "(Landroid/content/Context;)V", "bindItemView", "", "holder", "Lcom/lxj/easyadapter/ViewHolder;", "position", "", "init", "itemClick", "adapter", "Lcom/lxj/easyadapter/EasyAdapter;", "", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class ResolutionView extends BottomListPopupView {
    private HashMap _$_findViewCache;
    private boolean showImageSelect;
    private boolean showTitle;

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
    public ResolutionView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.showImageSelect = true;
        this.showTitle = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        bindLayout(C4417R.C4424layout.m_resolution);
        bindItemLayout(C4417R.C4424layout.m_bottom_item);
        super.init();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ResolutionView(@NotNull Context context, boolean z, boolean z2) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.showImageSelect = z;
        this.showTitle = z2;
    }

    public /* synthetic */ ResolutionView(Context context, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? true : z, (i & 4) != 0 ? true : z2);
    }

    @Override // com.lxj.xpopup.impl.BottomListPopupView
    protected void bindItemView(@Nullable ViewHolder viewHolder, int i) {
        ImageView imageView = null;
        TextView textView = viewHolder != null ? (TextView) viewHolder.getView(C4417R.C4422id.tv_text) : null;
        if (viewHolder != null) {
            imageView = (ImageView) viewHolder.getView(C4417R.C4422id.check_view);
        }
        int i2 = 4;
        if (this.checkedPosition == i) {
            if (textView != null) {
                textView.setTextColor(ArmsUtils.getColor(getContext(), C4417R.C4420color.theme));
            }
            if (imageView != null) {
                if (this.showImageSelect) {
                    i2 = 0;
                }
                imageView.setVisibility(i2);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setTextColor(ArmsUtils.getColor(getContext(), C4417R.C4420color.text_title));
        }
        if (imageView != null) {
            imageView.setVisibility(4);
        }
    }

    @Override // com.lxj.xpopup.impl.BottomListPopupView
    protected void itemClick(int i, @Nullable EasyAdapter<String> easyAdapter) {
        String str;
        List<String> data;
        if (this.checkedPosition != i) {
            OnSelectListener onSelectListener = this.selectListener;
            if (onSelectListener != null) {
                if (easyAdapter == null || (data = easyAdapter.getData()) == null || (str = data.get(i)) == null) {
                    str = "";
                }
                onSelectListener.onSelect(i, str);
            }
            dismiss();
        }
    }
}

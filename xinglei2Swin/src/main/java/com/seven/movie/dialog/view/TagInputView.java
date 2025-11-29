package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.lxj.xpopup.core.BottomPopupView;
import com.seven.movie.commonres.widget.HEditText;
import com.seven.movie.commonservice.dialog.service.TagInputListener;
import com.seven.movie.dialog.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\u000eH\u0014J\b\u0010\u000f\u001a\u00020\u000eH\u0002R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/seven/movie/dialog/view/TagInputView;", "Lcom/lxj/xpopup/core/BottomPopupView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "mTagInputListener", "Lcom/seven/movie/commonservice/dialog/service/TagInputListener;", "getMTagInputListener", "()Lcom/seven/movie/commonservice/dialog/service/TagInputListener;", "setMTagInputListener", "(Lcom/seven/movie/commonservice/dialog/service/TagInputListener;)V", "getImplLayoutId", "", "init", "", "initView", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class TagInputView extends BottomPopupView {
    private HashMap _$_findViewCache;
    @Nullable
    private TagInputListener mTagInputListener;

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

    public TagInputView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
    }

    @Nullable
    public final TagInputListener getMTagInputListener() {
        return this.mTagInputListener;
    }

    public final void setMTagInputListener(@Nullable TagInputListener tagInputListener) {
        this.mTagInputListener = tagInputListener;
    }

    protected int getImplLayoutId() {
        return R.layout.m_input_tag_view;
    }

    protected void init() {
        super.init();
        initView();
    }

    private final void initView() {
        ((HEditText) _$_findCachedViewById(R.id.editComment)).addTextChangedListener(new TagInputView$initView$1(this));
        ((TextView) _$_findCachedViewById(R.id.tvSend)).setOnClickListener(new TagInputView$initView$2(this));
    }
}

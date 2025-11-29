package com.seven.movie.dialog.view;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import com.common.use.delayclick.HOnClickListener;
import com.lxj.xpopup.core.BottomPopupView;
import com.seven.movie.commonres.widget.HEditText;
import com.seven.movie.commonservice.dialog.service.TagInputListener;
import com.seven.movie.dialog.C4417R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\u000eH\u0014J\b\u0010\u000f\u001a\u00020\u000eH\u0002R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0010"}, m104d2 = {"Lcom/seven/movie/dialog/view/TagInputView;", "Lcom/lxj/xpopup/core/BottomPopupView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "mTagInputListener", "Lcom/seven/movie/commonservice/dialog/service/TagInputListener;", "getMTagInputListener", "()Lcom/seven/movie/commonservice/dialog/service/TagInputListener;", "setMTagInputListener", "(Lcom/seven/movie/commonservice/dialog/service/TagInputListener;)V", "getImplLayoutId", "", "init", "", "initView", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TagInputView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Nullable
    public final TagInputListener getMTagInputListener() {
        return this.mTagInputListener;
    }

    public final void setMTagInputListener(@Nullable TagInputListener tagInputListener) {
        this.mTagInputListener = tagInputListener;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_input_tag_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        initView();
    }

    private final void initView() {
        ((HEditText) _$_findCachedViewById(C4417R.C4422id.editComment)).addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.dialog.view.TagInputView$initView$1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                TextView tvSend = (TextView) TagInputView.this._$_findCachedViewById(C4417R.C4422id.tvSend);
                Intrinsics.checkNotNullExpressionValue(tvSend, "tvSend");
                boolean z = true;
                tvSend.setSelected(String.valueOf(editable).length() > 0);
                TextView tvSend2 = (TextView) TagInputView.this._$_findCachedViewById(C4417R.C4422id.tvSend);
                Intrinsics.checkNotNullExpressionValue(tvSend2, "tvSend");
                if (String.valueOf(editable).length() <= 0) {
                    z = false;
                }
                tvSend2.setEnabled(z);
            }
        });
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tvSend)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.dialog.view.TagInputView$initView$2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                TagInputListener mTagInputListener = TagInputView.this.getMTagInputListener();
                if (mTagInputListener != null) {
                    HEditText editComment = (HEditText) TagInputView.this._$_findCachedViewById(C4417R.C4422id.editComment);
                    Intrinsics.checkNotNullExpressionValue(editComment, "editComment");
                    mTagInputListener.getInputData(editComment.getText().toString());
                }
                TagInputView.this.dismiss();
            }
        });
    }
}

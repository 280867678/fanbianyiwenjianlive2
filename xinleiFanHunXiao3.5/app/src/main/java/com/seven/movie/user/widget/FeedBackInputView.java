package com.seven.movie.user.widget;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.widget.FeedBackInputView;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u001dB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\u0006\u0010\u001b\u001a\u00020\u001aJ\u000e\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, m104d2 = {"Lcom/seven/movie/user/widget/FeedBackInputView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "inputListener", "Lcom/seven/movie/user/widget/FeedBackInputView$EditInputListener;", "getInputListener", "()Lcom/seven/movie/user/widget/FeedBackInputView$EditInputListener;", "setInputListener", "(Lcom/seven/movie/user/widget/FeedBackInputView$EditInputListener;)V", "view", "Landroid/view/View;", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "canVerticalScroll", "", "editText", "Landroid/widget/EditText;", "getEtUserFeedBackText", "", "initEditView", "", "initView", "setmInputListener", "EditInputListener", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class FeedBackInputView extends LinearLayout {
    private HashMap _$_findViewCache;
    @Nullable
    private EditInputListener inputListener;
    @NotNull
    public View view;

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/user/widget/FeedBackInputView$EditInputListener;", "", "inputNum", "", "num", "", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes6.dex */
    public interface EditInputListener {
        void inputNum(int i);
    }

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
    public FeedBackInputView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    public /* synthetic */ FeedBackInputView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @NotNull
    public final View getView() {
        View view = this.view;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
        }
        return view;
    }

    public final void setView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.view = view;
    }

    @Nullable
    public final EditInputListener getInputListener() {
        return this.inputListener;
    }

    public final void setInputListener(@Nullable EditInputListener editInputListener) {
        this.inputListener = editInputListener;
    }

    public final void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(C5753R.C5760layout.widget_feed_back_input_view, (ViewGroup) null, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "LayoutInflater.from(cont…ck_input_view,null,false)");
        this.view = inflate;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        View view = this.view;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
        }
        view.setLayoutParams(layoutParams);
        View view2 = this.view;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
        }
        addView(view2);
        initEditView();
    }

    private final void initEditView() {
        ((EditText) _$_findCachedViewById(C5753R.C5758id.et_user_feed_back)).addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.user.widget.FeedBackInputView$initEditView$1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@NotNull CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@NotNull CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@NotNull Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
                TextView tv_user_size = (TextView) FeedBackInputView.this._$_findCachedViewById(C5753R.C5758id.tv_user_size);
                Intrinsics.checkNotNullExpressionValue(tv_user_size, "tv_user_size");
                tv_user_size.setText(String.valueOf(s.length()) + "/200");
                FeedBackInputView.EditInputListener inputListener = FeedBackInputView.this.getInputListener();
                if (inputListener != null) {
                    inputListener.inputNum(s.toString().length());
                }
            }
        });
        ((EditText) _$_findCachedViewById(C5753R.C5758id.et_user_feed_back)).setOnTouchListener(new View.OnTouchListener() { // from class: com.seven.movie.user.widget.FeedBackInputView$initEditView$2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(@Nullable View view, @Nullable MotionEvent motionEvent) {
                boolean canVerticalScroll;
                if (view != null) {
                    int id = view.getId();
                    int i = C5753R.C5758id.et_user_feed_back;
                    if (id == i) {
                        FeedBackInputView feedBackInputView = FeedBackInputView.this;
                        EditText et_user_feed_back = (EditText) feedBackInputView._$_findCachedViewById(i);
                        Intrinsics.checkNotNullExpressionValue(et_user_feed_back, "et_user_feed_back");
                        canVerticalScroll = feedBackInputView.canVerticalScroll(et_user_feed_back);
                        if (canVerticalScroll) {
                            view.getParent().requestDisallowInterceptTouchEvent(true);
                            if (motionEvent != null && motionEvent.getAction() == 1) {
                                view.getParent().requestDisallowInterceptTouchEvent(false);
                            }
                        }
                    }
                }
                return false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean canVerticalScroll(EditText editText) {
        return editText.canScrollVertically(-1) || editText.canScrollVertically(1);
    }

    @Nullable
    public final String getEtUserFeedBackText() {
        EditText et_user_feed_back = (EditText) _$_findCachedViewById(C5753R.C5758id.et_user_feed_back);
        Intrinsics.checkNotNullExpressionValue(et_user_feed_back, "et_user_feed_back");
        String obj = et_user_feed_back.getText().toString();
        int length = obj.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = Intrinsics.compare((int) obj.charAt(!z ? i : length), 32) <= 0;
            if (!z) {
                if (!z2) {
                    z = true;
                } else {
                    i++;
                }
            } else if (!z2) {
                break;
            } else {
                length--;
            }
        }
        return obj.subSequence(i, length + 1).toString();
    }

    public final void setmInputListener(@NotNull EditInputListener inputListener) {
        Intrinsics.checkNotNullParameter(inputListener, "inputListener");
        this.inputListener = inputListener;
    }
}

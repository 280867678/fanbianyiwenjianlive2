package com.seven.movie.commonres.widget;

import android.content.Context;
import android.text.TextUtils;
import android.transition.TransitionManager;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import com.common.use.util.KeyboardUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.R$drawable;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$mipmap;
import com.seven.movie.commonres.utils.EditTextFilterUtils;
import com.seven.movie.commonservice.search.service.SearchListener;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\nJ\u000e\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\rJ\u000e\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\rR\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/seven/movie/commonres/widget/SearchBtnView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "searchListener", "Lcom/seven/movie/commonservice/search/service/SearchListener;", "initListener", "", "initView", "isActionSearch", "", "actionId", "", "setBounds", "resId", "size", "", "setEditTextInputSpace", "setListener", "setSearchText", "text", "", "setSoftInput", "isFocusable", "showRLSearchText", "show", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SearchBtnView extends LinearLayout {
    private HashMap _$_findViewCache;
    private SearchListener searchListener;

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

    public SearchBtnView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet);
        initView();
    }

    public /* synthetic */ SearchBtnView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public final void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(R$layout.widget_search_btn_view, null, false);
        LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        Intrinsics.checkNotNullExpressionValue(inflate, "view");
        inflate.setLayoutParams(layoutParams);
        addView(inflate);
        showRLSearchText(false);
        initListener();
    }

    public final void initListener() {
        setEditTextInputSpace();
        ((RelativeLayout) _$_findCachedViewById(R$id.rl_edt_search)).setOnClickListener(new SearchBtnView$initListener$1(this));
        ((EditText) _$_findCachedViewById(R$id.edt_search)).setOnClickListener(new SearchBtnView$initListener$2(this));
        ((EditText) _$_findCachedViewById(R$id.edt_search)).setOnEditorActionListener(new SearchBtnView$initListener$3(this));
        ((ImageView) _$_findCachedViewById(R$id.iv_close)).setOnClickListener(new SearchBtnView$initListener$4(this));
    }

    public final boolean isActionSearch(int i) {
        if (i != 3) {
            return false;
        }
        EditText editText = (EditText) _$_findCachedViewById(R$id.edt_search);
        Intrinsics.checkNotNullExpressionValue(editText, "edt_search");
        i = editText.getText().toString();
        if (!TextUtils.isEmpty(i)) {
            setSoftInput(false);
            SearchListener searchListener = this.searchListener;
            if (searchListener != null) {
                searchListener.searchText(i);
            }
        }
        return true;
    }

    public final void setSearchText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "text");
        if (TextUtils.isEmpty(str)) {
            ((EditText) _$_findCachedViewById(R$id.edt_search)).setText("");
            showRLSearchText(null);
            return;
        }
        ((EditText) _$_findCachedViewById(R$id.edt_search)).setText(str);
        showRLSearchText(true);
    }

    public final void showRLSearchText(boolean z) {
        TransitionManager.beginDelayedTransition((RelativeLayout) _$_findCachedViewById(R$id.rl_edt_search));
        setSoftInput(z);
        EditText editText = (EditText) _$_findCachedViewById(R$id.edt_search);
        String str = "edt_search";
        Intrinsics.checkNotNullExpressionValue(editText, str);
        editText.setFocusable(z);
        editText = (EditText) _$_findCachedViewById(R$id.edt_search);
        Intrinsics.checkNotNullExpressionValue(editText, str);
        editText.setFocusableInTouchMode(z);
        LayoutParams layoutParams;
        if (z) {
            layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13, -1);
            editText = (EditText) _$_findCachedViewById(R$id.edt_search);
            Intrinsics.checkNotNullExpressionValue(editText, str);
            editText.setLayoutParams(layoutParams);
        } else {
            layoutParams = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams.addRule(13, -1);
            editText = (EditText) _$_findCachedViewById(R$id.edt_search);
            Intrinsics.checkNotNullExpressionValue(editText, str);
            editText.setLayoutParams(layoutParams);
        }
        ImageView imageView = (ImageView) _$_findCachedViewById(R$id.iv_close);
        Intrinsics.checkNotNullExpressionValue(imageView, "iv_close");
        imageView.setVisibility(z ? 0 : 8);
        if (z) {
            EditText editText2 = (EditText) _$_findCachedViewById(R$id.edt_search);
            Intrinsics.checkNotNullExpressionValue(editText2, str);
            editText2.setHint("请输入作品片名");
            setBounds(R$mipmap.common_nav_search_black, 20.0f);
            ((EditText) _$_findCachedViewById(R$id.edt_search)).requestFocus();
            ((RelativeLayout) _$_findCachedViewById(R$id.rl_edt_search)).setBackgroundResource(R$drawable.tv_search_enable_bg);
            return;
        }
        editText2 = (EditText) _$_findCachedViewById(R$id.edt_search);
        Intrinsics.checkNotNullExpressionValue(editText2, str);
        editText2.setHint("搜索作品片名");
        setBounds(R$mipmap.common_nav_search_gray, 16.0f);
        ((EditText) _$_findCachedViewById(R$id.edt_search)).clearFocus();
        ((RelativeLayout) _$_findCachedViewById(R$id.rl_edt_search)).setBackgroundResource(R$drawable.tv_search_bg);
    }

    public final void setEditTextInputSpace() {
        EditTextFilterUtils editTextFilterUtils = EditTextFilterUtils.INSTANCE;
        EditText editText = (EditText) _$_findCachedViewById(R$id.edt_search);
        Intrinsics.checkNotNullExpressionValue(editText, "edt_search");
        editTextFilterUtils.setEditTextInputSpace(editText);
    }

    public final void setBounds(int i, float f) {
        i = ContextCompat.getDrawable(getContext(), i);
        if (i != 0) {
            i.setBounds(0, 0, (int) DeviceUtils.dpToPixel(getContext(), f), (int) DeviceUtils.dpToPixel(getContext(), f));
        }
        EditText editText = (EditText) _$_findCachedViewById(R$id.edt_search);
        Intrinsics.checkNotNullExpressionValue(editText, "edt_search");
        editText.setCompoundDrawablePadding((int) DeviceUtils.dpToPixel(getContext(), 4.0f));
        ((EditText) _$_findCachedViewById(R$id.edt_search)).setCompoundDrawables(i, null, null, null);
    }

    public final void setListener(@NotNull SearchListener searchListener) {
        Intrinsics.checkNotNullParameter(searchListener, "searchListener");
        this.searchListener = searchListener;
    }

    public final void setSoftInput(boolean z) {
        if (z) {
            KeyboardUtils.showSoftInput((EditText) _$_findCachedViewById(R$id.edt_search));
        } else {
            KeyboardUtils.hideSoftInput((EditText) _$_findCachedViewById(R$id.edt_search));
        }
    }
}

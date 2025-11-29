package com.seven.movie.commonres.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.transition.TransitionManager;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.common.use.util.KeyboardUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.utils.EditTextFilterUtils;
import com.seven.movie.commonservice.search.service.SearchListener;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\nJ\u000e\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\rJ\u000e\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\rR\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m104d2 = {"Lcom/seven/movie/commonres/widget/SearchBtnView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "searchListener", "Lcom/seven/movie/commonservice/search/service/SearchListener;", "initListener", "", "initView", "isActionSearch", "", "actionId", "", "setBounds", "resId", "size", "", "setEditTextInputSpace", "setListener", "setSearchText", "text", "", "setSoftInput", "isFocusable", "showRLSearchText", "show", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchBtnView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    public /* synthetic */ SearchBtnView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final void initView() {
        View view = LayoutInflater.from(getContext()).inflate(C4053R.C4060layout.widget_search_btn_view, (ViewGroup) null, false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        Intrinsics.checkNotNullExpressionValue(view, "view");
        view.setLayoutParams(layoutParams);
        addView(view);
        showRLSearchText(false);
        initListener();
    }

    public final void initListener() {
        setEditTextInputSpace();
        ((RelativeLayout) _$_findCachedViewById(C4053R.C4058id.rl_edt_search)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.SearchBtnView$initListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchBtnView.this.showRLSearchText(true);
            }
        });
        ((EditText) _$_findCachedViewById(C4053R.C4058id.edt_search)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.SearchBtnView$initListener$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchBtnView.this.showRLSearchText(true);
            }
        });
        ((EditText) _$_findCachedViewById(C4053R.C4058id.edt_search)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.seven.movie.commonres.widget.SearchBtnView$initListener$3
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return SearchBtnView.this.isActionSearch(i);
            }
        });
        ((ImageView) _$_findCachedViewById(C4053R.C4058id.iv_close)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.SearchBtnView$initListener$4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchListener searchListener;
                SearchBtnView.this.setSearchText("");
                SearchBtnView.this.setSoftInput(false);
                searchListener = SearchBtnView.this.searchListener;
                if (searchListener != null) {
                    searchListener.searchEmpty();
                }
            }
        });
    }

    public final boolean isActionSearch(int i) {
        if (i != 3) {
            return false;
        }
        EditText edt_search = (EditText) _$_findCachedViewById(C4053R.C4058id.edt_search);
        Intrinsics.checkNotNullExpressionValue(edt_search, "edt_search");
        String obj = edt_search.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            return true;
        }
        setSoftInput(false);
        SearchListener searchListener = this.searchListener;
        if (searchListener == null) {
            return true;
        }
        searchListener.searchText(obj);
        return true;
    }

    public final void setSearchText(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (!TextUtils.isEmpty(text)) {
            ((EditText) _$_findCachedViewById(C4053R.C4058id.edt_search)).setText(text);
            showRLSearchText(true);
            return;
        }
        ((EditText) _$_findCachedViewById(C4053R.C4058id.edt_search)).setText("");
        showRLSearchText(false);
    }

    public final void showRLSearchText(boolean z) {
        TransitionManager.beginDelayedTransition((RelativeLayout) _$_findCachedViewById(C4053R.C4058id.rl_edt_search));
        setSoftInput(z);
        EditText edt_search = (EditText) _$_findCachedViewById(C4053R.C4058id.edt_search);
        Intrinsics.checkNotNullExpressionValue(edt_search, "edt_search");
        edt_search.setFocusable(z);
        EditText edt_search2 = (EditText) _$_findCachedViewById(C4053R.C4058id.edt_search);
        Intrinsics.checkNotNullExpressionValue(edt_search2, "edt_search");
        edt_search2.setFocusableInTouchMode(z);
        if (z) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13, -1);
            EditText edt_search3 = (EditText) _$_findCachedViewById(C4053R.C4058id.edt_search);
            Intrinsics.checkNotNullExpressionValue(edt_search3, "edt_search");
            edt_search3.setLayoutParams(layoutParams);
        } else {
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams2.addRule(13, -1);
            EditText edt_search4 = (EditText) _$_findCachedViewById(C4053R.C4058id.edt_search);
            Intrinsics.checkNotNullExpressionValue(edt_search4, "edt_search");
            edt_search4.setLayoutParams(layoutParams2);
        }
        ImageView iv_close = (ImageView) _$_findCachedViewById(C4053R.C4058id.iv_close);
        Intrinsics.checkNotNullExpressionValue(iv_close, "iv_close");
        iv_close.setVisibility(z ? 0 : 8);
        if (z) {
            EditText edt_search5 = (EditText) _$_findCachedViewById(C4053R.C4058id.edt_search);
            Intrinsics.checkNotNullExpressionValue(edt_search5, "edt_search");
            edt_search5.setHint("请输入作品片名");
            setBounds(C4053R.mipmap.common_nav_search_black, 20.0f);
            ((EditText) _$_findCachedViewById(C4053R.C4058id.edt_search)).requestFocus();
            ((RelativeLayout) _$_findCachedViewById(C4053R.C4058id.rl_edt_search)).setBackgroundResource(C4053R.C4057drawable.tv_search_enable_bg);
            return;
        }
        EditText edt_search6 = (EditText) _$_findCachedViewById(C4053R.C4058id.edt_search);
        Intrinsics.checkNotNullExpressionValue(edt_search6, "edt_search");
        edt_search6.setHint("搜索作品片名");
        setBounds(C4053R.mipmap.common_nav_search_gray, 16.0f);
        ((EditText) _$_findCachedViewById(C4053R.C4058id.edt_search)).clearFocus();
        ((RelativeLayout) _$_findCachedViewById(C4053R.C4058id.rl_edt_search)).setBackgroundResource(C4053R.C4057drawable.tv_search_bg);
    }

    public final void setEditTextInputSpace() {
        EditTextFilterUtils editTextFilterUtils = EditTextFilterUtils.INSTANCE;
        EditText edt_search = (EditText) _$_findCachedViewById(C4053R.C4058id.edt_search);
        Intrinsics.checkNotNullExpressionValue(edt_search, "edt_search");
        editTextFilterUtils.setEditTextInputSpace(edt_search);
    }

    public final void setBounds(int i, float f) {
        Drawable drawable = ContextCompat.getDrawable(getContext(), i);
        if (drawable != null) {
            drawable.setBounds(0, 0, (int) DeviceUtils.dpToPixel(getContext(), f), (int) DeviceUtils.dpToPixel(getContext(), f));
        }
        EditText edt_search = (EditText) _$_findCachedViewById(C4053R.C4058id.edt_search);
        Intrinsics.checkNotNullExpressionValue(edt_search, "edt_search");
        edt_search.setCompoundDrawablePadding((int) DeviceUtils.dpToPixel(getContext(), 4.0f));
        ((EditText) _$_findCachedViewById(C4053R.C4058id.edt_search)).setCompoundDrawables(drawable, null, null, null);
    }

    public final void setListener(@NotNull SearchListener searchListener) {
        Intrinsics.checkNotNullParameter(searchListener, "searchListener");
        this.searchListener = searchListener;
    }

    public final void setSoftInput(boolean z) {
        if (z) {
            KeyboardUtils.showSoftInput((EditText) _$_findCachedViewById(C4053R.C4058id.edt_search));
        } else {
            KeyboardUtils.hideSoftInput((EditText) _$_findCachedViewById(C4053R.C4058id.edt_search));
        }
    }
}

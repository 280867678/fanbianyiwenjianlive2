package com.seven.movie.user.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.adapter.CreationListAdapter;
import com.seven.movie.user.mvp.model.entity.rep.MakeMoneyp;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0002J\u0006\u0010\r\u001a\u00020\fJ\u0014\u0010\u000e\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m104d2 = {"Lcom/seven/movie/user/widget/CreationListView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "creationListAdapter", "Lcom/seven/movie/user/mvp/adapter/CreationListAdapter;", "linearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "initRecyclerview", "", "initView", "setData", "listData", "", "Lcom/seven/movie/user/mvp/model/entity/rep/MakeMoneyp;", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class CreationListView extends LinearLayout {
    private HashMap _$_findViewCache;
    private CreationListAdapter creationListAdapter;
    private LinearLayoutManager linearLayoutManager;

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

    public /* synthetic */ CreationListView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreationListView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
        TextView tv_title = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_title);
        Intrinsics.checkNotNullExpressionValue(tv_title, "tv_title");
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = sessionManager.getSessionBrand();
        tv_title.setText(Intrinsics.stringPlus(sessionBrand != null ? sessionBrand.getName() : null, "出品"));
    }

    public final void initView() {
        View view = LayoutInflater.from(getContext()).inflate(C5753R.C5760layout.view_creation_list, (ViewGroup) null, false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        Intrinsics.checkNotNullExpressionValue(view, "view");
        view.setLayoutParams(layoutParams);
        addView(view);
        initRecyclerview();
    }

    private final void initRecyclerview() {
        this.linearLayoutManager = new LinearLayoutManager(getContext());
        RecyclerView rv_list = (RecyclerView) _$_findCachedViewById(C5753R.C5758id.rv_list);
        Intrinsics.checkNotNullExpressionValue(rv_list, "rv_list");
        LinearLayoutManager linearLayoutManager = this.linearLayoutManager;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearLayoutManager");
        }
        rv_list.setLayoutManager(linearLayoutManager);
        this.creationListAdapter = new CreationListAdapter();
        RecyclerView rv_list2 = (RecyclerView) _$_findCachedViewById(C5753R.C5758id.rv_list);
        Intrinsics.checkNotNullExpressionValue(rv_list2, "rv_list");
        CreationListAdapter creationListAdapter = this.creationListAdapter;
        if (creationListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creationListAdapter");
        }
        rv_list2.setAdapter(creationListAdapter);
    }

    public final void setData(@NotNull List<? extends MakeMoneyp> listData) {
        Intrinsics.checkNotNullParameter(listData, "listData");
        CreationListAdapter creationListAdapter = this.creationListAdapter;
        if (creationListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creationListAdapter");
        }
        creationListAdapter.setNewData(listData);
    }
}

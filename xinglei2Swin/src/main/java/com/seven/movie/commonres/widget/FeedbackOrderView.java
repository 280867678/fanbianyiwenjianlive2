package com.seven.movie.commonres.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.adapter.FeedbackOrderAdapter;
import com.seven.movie.commonservice.user.bean.FeedBackHistoryPageInfo;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001(B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u001e\u001a\u00020\u001fJ\u0006\u0010 \u001a\u00020\u001fJ\u000e\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020#J\u0014\u0010$\u001a\u00020\u001f2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&R\u001b\u0010\u0007\u001a\u00020\b8FX\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0001X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006)"}, d2 = {"Lcom/seven/movie/commonres/widget/FeedbackOrderView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "feedbackOrderAdapter", "Lcom/seven/movie/commonres/adapter/FeedbackOrderAdapter;", "getFeedbackOrderAdapter", "()Lcom/seven/movie/commonres/adapter/FeedbackOrderAdapter;", "feedbackOrderAdapter$delegate", "Lkotlin/Lazy;", "ll_more", "getLl_more", "()Landroid/widget/LinearLayout;", "setLl_more", "(Landroid/widget/LinearLayout;)V", "onFeedBackOrderItemOnClick", "Lcom/seven/movie/commonres/widget/FeedbackOrderView$OnFeedBackOrderItemOnClick;", "getOnFeedBackOrderItemOnClick", "()Lcom/seven/movie/commonres/widget/FeedbackOrderView$OnFeedBackOrderItemOnClick;", "setOnFeedBackOrderItemOnClick", "(Lcom/seven/movie/commonres/widget/FeedbackOrderView$OnFeedBackOrderItemOnClick;)V", "rv_feedback_list", "Landroidx/recyclerview/widget/RecyclerView;", "getRv_feedback_list", "()Landroidx/recyclerview/widget/RecyclerView;", "setRv_feedback_list", "(Landroidx/recyclerview/widget/RecyclerView;)V", "initRecyclerView", "", "initView", "removeRedPointData", "position", "", "setData", "datas", "", "Lcom/seven/movie/commonservice/user/bean/FeedBackHistoryPageInfo;", "OnFeedBackOrderItemOnClick", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class FeedbackOrderView extends LinearLayout {
    private HashMap _$_findViewCache;
    @NotNull
    private final Lazy feedbackOrderAdapter$delegate;
    @Nullable
    private LinearLayout ll_more;
    @Nullable
    private OnFeedBackOrderItemOnClick onFeedBackOrderItemOnClick;
    @Nullable
    private RecyclerView rv_feedback_list;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\t"}, d2 = {"Lcom/seven/movie/commonres/widget/FeedbackOrderView$OnFeedBackOrderItemOnClick;", "", "startChatOrder", "", "workCode", "", "position", "", "startHistoryOrder", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public interface OnFeedBackOrderItemOnClick {
        void startChatOrder(@NotNull String str, int i);

        void startHistoryOrder();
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    @NotNull
    public final FeedbackOrderAdapter getFeedbackOrderAdapter() {
        return (FeedbackOrderAdapter) this.feedbackOrderAdapter$delegate.getValue();
    }

    public FeedbackOrderView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet);
        this.feedbackOrderAdapter$delegate = LazyKt.lazy(FeedbackOrderView$feedbackOrderAdapter$2.INSTANCE);
        initView();
    }

    public /* synthetic */ FeedbackOrderView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    @Nullable
    public final RecyclerView getRv_feedback_list() {
        return this.rv_feedback_list;
    }

    public final void setRv_feedback_list(@Nullable RecyclerView recyclerView) {
        this.rv_feedback_list = recyclerView;
    }

    @Nullable
    public final LinearLayout getLl_more() {
        return this.ll_more;
    }

    public final void setLl_more(@Nullable LinearLayout linearLayout) {
        this.ll_more = linearLayout;
    }

    @Nullable
    public final OnFeedBackOrderItemOnClick getOnFeedBackOrderItemOnClick() {
        return this.onFeedBackOrderItemOnClick;
    }

    public final void setOnFeedBackOrderItemOnClick(@Nullable OnFeedBackOrderItemOnClick onFeedBackOrderItemOnClick) {
        this.onFeedBackOrderItemOnClick = onFeedBackOrderItemOnClick;
    }

    public final void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(R$layout.widget_feed_back_order, null, false);
        LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        Intrinsics.checkNotNullExpressionValue(inflate, "view");
        inflate.setLayoutParams(layoutParams);
        addView(inflate);
        this.rv_feedback_list = (RecyclerView) inflate.findViewById(R$id.rv_feedback_list);
        this.ll_more = (LinearLayout) inflate.findViewById(R$id.ll_more);
        initRecyclerView();
        LinearLayout linearLayout = this.ll_more;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new FeedbackOrderView$initView$1(this));
        }
    }

    public final void initRecyclerView() {
        LayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        RecyclerView recyclerView = this.rv_feedback_list;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        RecyclerView recyclerView2 = this.rv_feedback_list;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(getFeedbackOrderAdapter());
        }
        getFeedbackOrderAdapter().setOnItemClickListener(new FeedbackOrderView$initRecyclerView$1(this));
    }

    public final void setData(@NotNull List<FeedBackHistoryPageInfo> list) {
        Intrinsics.checkNotNullParameter(list, "datas");
        getFeedbackOrderAdapter().setNewData(list);
    }

    public final void removeRedPointData(int i) {
        if (getFeedbackOrderAdapter().getData().size() != 0 && getFeedbackOrderAdapter().getData().size() >= i + 1) {
            ((FeedBackHistoryPageInfo) getFeedbackOrderAdapter().getData().get(i)).setNewMes(0);
            getFeedbackOrderAdapter().notifyItemChanged(i);
        }
    }
}

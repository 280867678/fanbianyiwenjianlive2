package com.seven.movie.commonres.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.adapter.FeedbackOrderAdapter;
import com.seven.movie.commonres.widget.FeedbackOrderView;
import com.seven.movie.commonservice.user.bean.FeedBackHistoryPageInfo;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001(B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u001e\u001a\u00020\u001fJ\u0006\u0010 \u001a\u00020\u001fJ\u000e\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020#J\u0014\u0010$\u001a\u00020\u001f2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&R\u001b\u0010\u0007\u001a\u00020\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006)"}, m104d2 = {"Lcom/seven/movie/commonres/widget/FeedbackOrderView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "feedbackOrderAdapter", "Lcom/seven/movie/commonres/adapter/FeedbackOrderAdapter;", "getFeedbackOrderAdapter", "()Lcom/seven/movie/commonres/adapter/FeedbackOrderAdapter;", "feedbackOrderAdapter$delegate", "Lkotlin/Lazy;", "ll_more", "getLl_more", "()Landroid/widget/LinearLayout;", "setLl_more", "(Landroid/widget/LinearLayout;)V", "onFeedBackOrderItemOnClick", "Lcom/seven/movie/commonres/widget/FeedbackOrderView$OnFeedBackOrderItemOnClick;", "getOnFeedBackOrderItemOnClick", "()Lcom/seven/movie/commonres/widget/FeedbackOrderView$OnFeedBackOrderItemOnClick;", "setOnFeedBackOrderItemOnClick", "(Lcom/seven/movie/commonres/widget/FeedbackOrderView$OnFeedBackOrderItemOnClick;)V", "rv_feedback_list", "Landroidx/recyclerview/widget/RecyclerView;", "getRv_feedback_list", "()Landroidx/recyclerview/widget/RecyclerView;", "setRv_feedback_list", "(Landroidx/recyclerview/widget/RecyclerView;)V", "initRecyclerView", "", "initView", "removeRedPointData", "position", "", "setData", "datas", "", "Lcom/seven/movie/commonservice/user/bean/FeedBackHistoryPageInfo;", "OnFeedBackOrderItemOnClick", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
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

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/commonres/widget/FeedbackOrderView$OnFeedBackOrderItemOnClick;", "", "startChatOrder", "", "workCode", "", "position", "", "startHistoryOrder", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes10.dex */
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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @NotNull
    public final FeedbackOrderAdapter getFeedbackOrderAdapter() {
        return (FeedbackOrderAdapter) this.feedbackOrderAdapter$delegate.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackOrderView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(context, "context");
        lazy = LazyKt__LazyJVMKt.lazy(FeedbackOrderView$feedbackOrderAdapter$2.INSTANCE);
        this.feedbackOrderAdapter$delegate = lazy;
        initView();
    }

    public /* synthetic */ FeedbackOrderView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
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
        View view = LayoutInflater.from(getContext()).inflate(C4053R.C4060layout.widget_feed_back_order, (ViewGroup) null, false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        Intrinsics.checkNotNullExpressionValue(view, "view");
        view.setLayoutParams(layoutParams);
        addView(view);
        this.rv_feedback_list = (RecyclerView) view.findViewById(C4053R.C4058id.rv_feedback_list);
        this.ll_more = (LinearLayout) view.findViewById(C4053R.C4058id.ll_more);
        initRecyclerView();
        LinearLayout linearLayout = this.ll_more;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.FeedbackOrderView$initView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    FeedbackOrderView.OnFeedBackOrderItemOnClick onFeedBackOrderItemOnClick = FeedbackOrderView.this.getOnFeedBackOrderItemOnClick();
                    if (onFeedBackOrderItemOnClick != null) {
                        onFeedBackOrderItemOnClick.startHistoryOrder();
                    }
                }
            });
        }
    }

    public final void initRecyclerView() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        RecyclerView recyclerView = this.rv_feedback_list;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        RecyclerView recyclerView2 = this.rv_feedback_list;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(getFeedbackOrderAdapter());
        }
        getFeedbackOrderAdapter().setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.commonres.widget.FeedbackOrderView$initRecyclerView$1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                String workCode = FeedbackOrderView.this.getFeedbackOrderAdapter().getData().get(i).getWorkCode();
                FeedbackOrderView.OnFeedBackOrderItemOnClick onFeedBackOrderItemOnClick = FeedbackOrderView.this.getOnFeedBackOrderItemOnClick();
                if (onFeedBackOrderItemOnClick != null) {
                    if (workCode == null) {
                        workCode = "";
                    }
                    onFeedBackOrderItemOnClick.startChatOrder(workCode, i);
                }
            }
        });
    }

    public final void setData(@NotNull List<FeedBackHistoryPageInfo> datas) {
        Intrinsics.checkNotNullParameter(datas, "datas");
        getFeedbackOrderAdapter().setNewData(datas);
    }

    public final void removeRedPointData(int i) {
        if (getFeedbackOrderAdapter().getData().size() != 0 && getFeedbackOrderAdapter().getData().size() >= i + 1) {
            getFeedbackOrderAdapter().getData().get(i).setNewMes(0);
            getFeedbackOrderAdapter().notifyItemChanged(i);
        }
    }
}

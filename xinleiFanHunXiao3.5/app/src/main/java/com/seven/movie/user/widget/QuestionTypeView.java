package com.seven.movie.user.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.widget.C1065j;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.seven.movie.commonservice.user.bean.QaCfTypeList;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.adapter.QuestionTypeAdapter;
import com.seven.movie.user.mvp.model.listener.CheckListener;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u001f\u001a\u0004\u0018\u00010 J\b\u0010!\u001a\u0004\u0018\u00010\"J\u0006\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020$J\u0016\u0010&\u001a\u00020$2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010(J\u000e\u0010)\u001a\u00020$2\u0006\u0010*\u001a\u00020 J\u000e\u0010+\u001a\u00020$2\u0006\u0010,\u001a\u00020 J\u000e\u0010-\u001a\u00020$2\u0006\u0010.\u001a\u00020/J\u000e\u00100\u001a\u00020$2\u0006\u0010.\u001a\u00020/R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u00061"}, m104d2 = {"Lcom/seven/movie/user/widget/QuestionTypeView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "checkListener", "Lcom/seven/movie/user/mvp/model/listener/CheckListener;", "getCheckListener", "()Lcom/seven/movie/user/mvp/model/listener/CheckListener;", "setCheckListener", "(Lcom/seven/movie/user/mvp/model/listener/CheckListener;)V", "layoutManager", "Landroidx/recyclerview/widget/GridLayoutManager;", "getLayoutManager", "()Landroidx/recyclerview/widget/GridLayoutManager;", "setLayoutManager", "(Landroidx/recyclerview/widget/GridLayoutManager;)V", "questionTypeAdapter", "Lcom/seven/movie/user/mvp/adapter/QuestionTypeAdapter;", "getQuestionTypeAdapter", "()Lcom/seven/movie/user/mvp/adapter/QuestionTypeAdapter;", "questionTypeAdapter$delegate", "Lkotlin/Lazy;", "view", "Landroid/view/View;", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "getOrderId", "", "getSelectText", "Lcom/seven/movie/commonservice/user/bean/QaCfTypeList;", "initRecyclerView", "", "initView", "setData", "datas", "", "setOrderId", "id", C1065j.f695d, "title", "showQuestion", "show", "", "showQuestionTypeOrder", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class QuestionTypeView extends LinearLayout {
    private HashMap _$_findViewCache;
    @Nullable
    private CheckListener checkListener;
    @Nullable
    private GridLayoutManager layoutManager;
    private final Lazy questionTypeAdapter$delegate;
    @NotNull
    public View view;

    /* JADX INFO: Access modifiers changed from: private */
    public final QuestionTypeAdapter getQuestionTypeAdapter() {
        return (QuestionTypeAdapter) this.questionTypeAdapter$delegate.getValue();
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
    public QuestionTypeView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(context, "context");
        lazy = LazyKt__LazyJVMKt.lazy(QuestionTypeView$questionTypeAdapter$2.INSTANCE);
        this.questionTypeAdapter$delegate = lazy;
        initView();
    }

    public /* synthetic */ QuestionTypeView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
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
    public final GridLayoutManager getLayoutManager() {
        return this.layoutManager;
    }

    public final void setLayoutManager(@Nullable GridLayoutManager gridLayoutManager) {
        this.layoutManager = gridLayoutManager;
    }

    @Nullable
    public final CheckListener getCheckListener() {
        return this.checkListener;
    }

    public final void setCheckListener(@Nullable CheckListener checkListener) {
        this.checkListener = checkListener;
    }

    public final void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(C5753R.C5760layout.widget_question_type_view, (ViewGroup) null, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "LayoutInflater.from(cont…ion_type_view,null,false)");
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
        initRecyclerView();
        ((LinearLayout) _$_findCachedViewById(C5753R.C5758id.ll_question_type_order)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.widget.QuestionTypeView$initView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                CheckListener checkListener = QuestionTypeView.this.getCheckListener();
                if (checkListener != null) {
                    checkListener.orderInfo();
                }
            }
        });
    }

    public final void setTitle(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        TextView tv_question_title = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_question_title);
        Intrinsics.checkNotNullExpressionValue(tv_question_title, "tv_question_title");
        tv_question_title.setText(title);
    }

    public final void showQuestion(boolean z) {
        FrameLayout tv_question_tips = (FrameLayout) _$_findCachedViewById(C5753R.C5758id.tv_question_tips);
        Intrinsics.checkNotNullExpressionValue(tv_question_tips, "tv_question_tips");
        tv_question_tips.setVisibility(z ? 0 : 8);
    }

    public final void showQuestionTypeOrder(boolean z) {
        LinearLayout ll_question_type_order = (LinearLayout) _$_findCachedViewById(C5753R.C5758id.ll_question_type_order);
        Intrinsics.checkNotNullExpressionValue(ll_question_type_order, "ll_question_type_order");
        int i = 0;
        ll_question_type_order.setVisibility(z ? 0 : 8);
        View view_line = _$_findCachedViewById(C5753R.C5758id.view_line);
        Intrinsics.checkNotNullExpressionValue(view_line, "view_line");
        if (!z) {
            i = 8;
        }
        view_line.setVisibility(i);
    }

    public final void setOrderId(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        TextView tv_order_name = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_order_name);
        Intrinsics.checkNotNullExpressionValue(tv_order_name, "tv_order_name");
        tv_order_name.setText(id);
    }

    @Nullable
    public final String getOrderId() {
        TextView tv_order_name = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_order_name);
        Intrinsics.checkNotNullExpressionValue(tv_order_name, "tv_order_name");
        return tv_order_name.getText().toString();
    }

    public final void initRecyclerView() {
        this.layoutManager = new GridLayoutManager(getContext(), 2);
        RecyclerView rv_question_type = (RecyclerView) _$_findCachedViewById(C5753R.C5758id.rv_question_type);
        Intrinsics.checkNotNullExpressionValue(rv_question_type, "rv_question_type");
        rv_question_type.setLayoutManager(this.layoutManager);
        RecyclerView rv_question_type2 = (RecyclerView) _$_findCachedViewById(C5753R.C5758id.rv_question_type);
        Intrinsics.checkNotNullExpressionValue(rv_question_type2, "rv_question_type");
        rv_question_type2.setAdapter(getQuestionTypeAdapter());
        getQuestionTypeAdapter().setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.user.widget.QuestionTypeView$initRecyclerView$1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                QuestionTypeAdapter questionTypeAdapter;
                QuestionTypeAdapter questionTypeAdapter2;
                QuestionTypeAdapter questionTypeAdapter3;
                questionTypeAdapter = QuestionTypeView.this.getQuestionTypeAdapter();
                questionTypeAdapter.selectData(i);
                questionTypeAdapter2 = QuestionTypeView.this.getQuestionTypeAdapter();
                questionTypeAdapter2.notifyDataSetChanged();
                CheckListener checkListener = QuestionTypeView.this.getCheckListener();
                if (checkListener != null) {
                    questionTypeAdapter3 = QuestionTypeView.this.getQuestionTypeAdapter();
                    QaCfTypeList qaCfTypeList = questionTypeAdapter3.getData().get(i);
                    Intrinsics.checkNotNullExpressionValue(qaCfTypeList, "questionTypeAdapter.data[position]");
                    checkListener.checkData(i, qaCfTypeList);
                }
            }
        });
    }

    @Nullable
    public final QaCfTypeList getSelectText() {
        List<QaCfTypeList> data = getQuestionTypeAdapter().getData();
        Intrinsics.checkNotNullExpressionValue(data, "questionTypeAdapter.data");
        for (QaCfTypeList qaCfTypeList : data) {
            if (qaCfTypeList.getSelect()) {
                return qaCfTypeList;
            }
        }
        return null;
    }

    public final void setData(@Nullable List<QaCfTypeList> list) {
        getQuestionTypeAdapter().setNewData(list);
    }
}

package com.seven.movie.user.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.seven.movie.commonservice.user.bean.QaCfTypeList;
import com.seven.movie.commonservice.user.bean.QuestionQAp;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.model.entity.data.QATypeHelper;
import com.seven.movie.user.mvp.model.entity.data.QuestionQAHelper;
import com.seven.movie.user.mvp.model.listener.CheckListener;
import com.seven.movie.user.mvp.model.listener.RefreshSubmitListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010$\u001a\u00020\u0013J\b\u0010%\u001a\u00020&H\u0002J\u0006\u0010'\u001a\u00020&J\u000e\u0010(\u001a\u00020&2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010)\u001a\u00020&2\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010*\u001a\u00020&J\u0006\u0010+\u001a\u00020\bJ\u000e\u0010,\u001a\u00020&2\u0006\u0010\u0018\u001a\u00020\u0019J\u0014\u0010-\u001a\u00020&2\f\u0010.\u001a\b\u0012\u0004\u0012\u0002000/J\u0014\u00101\u001a\u00020&2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\r0/R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u00062"}, m104d2 = {"Lcom/seven/movie/user/widget/FeedBackMovie;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "isSelectBtn", "", "()Z", "setSelectBtn", "(Z)V", "mQaCfTypeList", "Lcom/seven/movie/commonservice/user/bean/QaCfTypeList;", "getMQaCfTypeList", "()Lcom/seven/movie/commonservice/user/bean/QaCfTypeList;", "setMQaCfTypeList", "(Lcom/seven/movie/commonservice/user/bean/QaCfTypeList;)V", "status", "", "getStatus", "()I", "setStatus", "(I)V", "submitListener", "Lcom/seven/movie/user/mvp/model/listener/RefreshSubmitListener;", "getSubmitListener", "()Lcom/seven/movie/user/mvp/model/listener/RefreshSubmitListener;", "setSubmitListener", "(Lcom/seven/movie/user/mvp/model/listener/RefreshSubmitListener;)V", "view", "Landroid/view/View;", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "getQaCfId", "initCheckListener", "", "initData", "initQuestionData", "initQuestionDataStatus", "initView", "isSubmit", "refreshSubmit", "setData", "data", "", "Lcom/seven/movie/commonservice/user/bean/QuestionQAp;", "setQuestionData", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class FeedBackMovie extends LinearLayout {
    private HashMap _$_findViewCache;
    private boolean isSelectBtn;
    @Nullable
    private QaCfTypeList mQaCfTypeList;
    private int status;
    @Nullable
    private RefreshSubmitListener submitListener;
    @NotNull
    public View view;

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
    public FeedBackMovie(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    public /* synthetic */ FeedBackMovie(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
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

    public final int getStatus() {
        return this.status;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final boolean isSelectBtn() {
        return this.isSelectBtn;
    }

    public final void setSelectBtn(boolean z) {
        this.isSelectBtn = z;
    }

    @Nullable
    public final QaCfTypeList getMQaCfTypeList() {
        return this.mQaCfTypeList;
    }

    public final void setMQaCfTypeList(@Nullable QaCfTypeList qaCfTypeList) {
        this.mQaCfTypeList = qaCfTypeList;
    }

    @Nullable
    public final RefreshSubmitListener getSubmitListener() {
        return this.submitListener;
    }

    public final void setSubmitListener(@Nullable RefreshSubmitListener refreshSubmitListener) {
        this.submitListener = refreshSubmitListener;
    }

    public final void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(C5753R.C5760layout.widget_feed_back_movie_view, (ViewGroup) null, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "LayoutInflater.from(cont…ck_movie_view,null,false)");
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
        initData();
        initCheckListener();
    }

    public final void initData() {
        ((QuestionTypeView) _$_findCachedViewById(C5753R.C5758id.qtv_view)).showQuestion(true);
        ((QuestionTypeView) _$_findCachedViewById(C5753R.C5758id.qtv_view)).showQuestionTypeOrder(false);
        ((QuestionTypeView) _$_findCachedViewById(C5753R.C5758id.qtv_view)).setTitle("请选择问题分类：");
    }

    private final void initCheckListener() {
        ((QuestionTypeView) _$_findCachedViewById(C5753R.C5758id.qtv_view)).setCheckListener(new CheckListener() { // from class: com.seven.movie.user.widget.FeedBackMovie$initCheckListener$1
            @Override // com.seven.movie.user.mvp.model.listener.CheckListener
            public void orderInfo() {
            }

            @Override // com.seven.movie.user.mvp.model.listener.CheckListener
            public void checkData(int i, @NotNull QaCfTypeList qaCfTypeList) {
                Intrinsics.checkNotNullParameter(qaCfTypeList, "qaCfTypeList");
                FeedBackMovie.this.setMQaCfTypeList(qaCfTypeList);
                FeedBackMovie.this.setSelectBtn(true);
                RefreshSubmitListener submitListener = FeedBackMovie.this.getSubmitListener();
                if (submitListener != null) {
                    submitListener.refreshSubmit();
                }
            }
        });
    }

    public final void setQuestionData(@NotNull List<QaCfTypeList> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ((QuestionTypeView) _$_findCachedViewById(C5753R.C5758id.qtv_view)).setData(data);
    }

    public final void setData(@NotNull List<? extends QuestionQAp> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ((QuestionView) _$_findCachedViewById(C5753R.C5758id.qv_view)).setData(data);
    }

    public final void initQuestionData(int i) {
        List<QaCfTypeList> qaCfTypeList = QATypeHelper.INSTANCE.getQaCfTypeList(i);
        if (qaCfTypeList == null) {
            qaCfTypeList = new ArrayList<>();
        }
        setQuestionData(qaCfTypeList);
    }

    public final void initQuestionDataStatus(int i) {
        QuestionQAp questionQAp;
        this.status = i;
        if (i == 2) {
            QuestionQAHelper questionQAHelper = QuestionQAHelper.INSTANCE;
            questionQAp = questionQAHelper.getMovieQA(questionQAHelper.getQUESTION_UPLOAD());
        } else if (i == 3) {
            QuestionQAHelper questionQAHelper2 = QuestionQAHelper.INSTANCE;
            questionQAp = questionQAHelper2.getMovieQA(questionQAHelper2.getQUESTION_PROMOTION());
        } else if (i == 5) {
            QuestionQAHelper questionQAHelper3 = QuestionQAHelper.INSTANCE;
            questionQAp = questionQAHelper3.getMovieQA(questionQAHelper3.getQUESTION_WITHDRAW());
        } else if (i == 7) {
            QuestionQAHelper questionQAHelper4 = QuestionQAHelper.INSTANCE;
            questionQAp = questionQAHelper4.getMovieQA(questionQAHelper4.getQUESTION_MOVIE());
        } else if (i != 8) {
            questionQAp = null;
        } else {
            QuestionQAHelper questionQAHelper5 = QuestionQAHelper.INSTANCE;
            questionQAp = questionQAHelper5.getMovieQA(questionQAHelper5.getQUESTION_LIVE());
        }
        if (questionQAp != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(questionQAp);
            setData(arrayList);
        }
    }

    public final boolean isSubmit() {
        return this.isSelectBtn;
    }

    public final int getQaCfId() {
        QaCfTypeList qaCfTypeList = this.mQaCfTypeList;
        if (qaCfTypeList != null) {
            return qaCfTypeList.getId();
        }
        return 0;
    }

    public final void refreshSubmit(@NotNull RefreshSubmitListener submitListener) {
        Intrinsics.checkNotNullParameter(submitListener, "submitListener");
        this.submitListener = submitListener;
    }
}

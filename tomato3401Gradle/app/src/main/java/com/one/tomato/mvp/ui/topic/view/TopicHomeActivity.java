package com.one.tomato.mvp.ui.topic.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import com.broccoli.bh.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.R$id;
import com.one.tomato.entity.BaseResponse;
import com.one.tomato.entity.TopicHomeBean;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.ui.topic.adapter.TopicHomeAdapter;
import com.one.tomato.mvp.ui.topic.view.TopicDetailActivity;
import com.one.tomato.utils.RxUtils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TopicHomeActivity.kt */
/* loaded from: classes3.dex */
public final class TopicHomeActivity extends MvpBaseRecyclerViewActivity<IBaseView, MvpBasePresenter<IBaseView>, TopicHomeAdapter, TopicHomeBean> {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;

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

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public int createLayoutView() {
        return R.layout.activity_topic_home;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void onEmptyRefresh(View view, int i) {
        Intrinsics.checkParameterIsNotNull(view, "view");
    }

    /* compiled from: TopicHomeActivity.kt */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startAct(Context context) {
            Intent intent = new Intent(context, TopicHomeActivity.class);
            if (context != null) {
                context.startActivity(intent);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public TopicHomeAdapter createAdapter() {
        return new TopicHomeAdapter(getMContext(), getRecyclerView());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void refresh() {
        setPageNo(1);
        requestData();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void loadMore() {
        requestData();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        SmartRefreshLayout refreshLayout = getRefreshLayout();
        if (refreshLayout != null) {
            refreshLayout.autoRefresh(100);
        }
        TopicHomeAdapter adapter = getAdapter();
        if (adapter != null) {
            adapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.tomato.mvp.ui.topic.view.TopicHomeActivity$initData$1

                /* compiled from: TopicHomeActivity.kt */
                /* renamed from: com.one.tomato.mvp.ui.topic.view.TopicHomeActivity$initData$1$1  reason: invalid class name */
                /* loaded from: classes3.dex */
                static final class AnonymousClass1<T> implements Consumer<BaseResponse<Object>> {
                    public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

                    AnonymousClass1() {
                    }

                    public final void accept(BaseResponse<Object> baseResponse) {
                    }
                }

                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                    Context mContext;
                    Object item = baseQuickAdapter != null ? baseQuickAdapter.getItem(i) : null;
                    if (item != null) {
                        TopicHomeBean topicHomeBean = (TopicHomeBean) item;
                        TopicDetailActivity.Companion companion = TopicDetailActivity.Companion;
                        mContext = TopicHomeActivity.this.getMContext();
                        companion.startAct(mContext, topicHomeBean);
                        ApiImplService.Companion.getApiImplService().reportTopic(topicHomeBean.getTopicId()).compose(RxUtils.schedulersTransformer()).subscribe(AnonymousClass1.INSTANCE);
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.one.tomato.entity.TopicHomeBean");
                }
            });
        }
        ImageView imageView = (ImageView) _$_findCachedViewById(R$id.image_back);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.topic.view.TopicHomeActivity$initData$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TopicHomeActivity.this.onBackPressed();
                }
            });
        }
    }

    private final void requestData() {
        ApiImplService.Companion.getApiImplService().requestHotTopic(getPageNo(), getPageSize()).compose(RxUtils.bindToLifecycler((RxAppCompatActivity) this)).compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<ArrayList<TopicHomeBean>>() { // from class: com.one.tomato.mvp.ui.topic.view.TopicHomeActivity$requestData$1
            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
            }

            public void onResult(ArrayList<TopicHomeBean> arrayList) {
                int state;
                TopicHomeActivity topicHomeActivity = TopicHomeActivity.this;
                state = topicHomeActivity.getState();
                topicHomeActivity.updateData(state, arrayList);
            }
        });
    }
}

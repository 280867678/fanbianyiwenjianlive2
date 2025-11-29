package com.one.tomato.mvp.ui.topic.view;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.support.design.widget.AppBarLayout;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.broccoli.bh.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.luck.picture.lib.PictureSelector;
import com.luck.picture.lib.entity.LocalMedia;
import com.one.tomato.R$id;
import com.one.tomato.dialog.PublishPostDialog;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.entity.PublishInfo;
import com.one.tomato.entity.TopicHomeBean;
import com.one.tomato.entity.VideoCommentList;
import com.one.tomato.entity.db.UserInfo;
import com.one.tomato.mvp.base.bus.RxBus;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.ui.topic.TopicPublishUtils;
import com.one.tomato.mvp.ui.topic.adapter.TopicDetailCommentAdapter;
import com.one.tomato.mvp.ui.topic.view.TopicReplyCommentFragment;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.RxUtils;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.tomatolive.library.http.RequestParams;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TopicDetailActivity.kt */
/* loaded from: classes3.dex */
public final class TopicDetailActivity extends MvpBaseRecyclerViewActivity<IBaseView, MvpBasePresenter<IBaseView>, TopicDetailCommentAdapter, VideoCommentList> {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private PublishPostDialog publishPostDialog;
    private Disposable subscribe;
    private TopicHomeBean topicHomeBean;
    private int sort = 2;
    private int tempId = 100;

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
        return R.layout.activity_topic_detail;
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

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public TopicDetailCommentAdapter createAdapter() {
        return new TopicDetailCommentAdapter(getMContext(), getRecyclerView());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void refresh() {
        setPageNo(1);
        requestComment();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void loadMore() {
        requestComment();
    }

    /* compiled from: TopicDetailActivity.kt */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startAct(Context context, TopicHomeBean topicHomeBean) {
            Intent intent = new Intent(context, TopicDetailActivity.class);
            intent.putExtra(AopConstants.APP_PROPERTIES_KEY, topicHomeBean);
            if (context != null) {
                context.startActivity(intent);
            }
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        String topicDesc;
        String str;
        Intent intent = getIntent();
        Integer num = null;
        this.topicHomeBean = intent != null ? (TopicHomeBean) intent.getParcelableExtra(AopConstants.APP_PROPERTIES_KEY) : null;
        Context mContext = getMContext();
        ImageView imageView = (ImageView) _$_findCachedViewById(R$id.image_topic_cover);
        TopicHomeBean topicHomeBean = this.topicHomeBean;
        ImageLoaderUtil.loadRecyclerThumbImage(mContext, imageView, new ImageBean(topicHomeBean != null ? topicHomeBean.getTopicCoverUrl() : null));
        TextView textView = (TextView) _$_findCachedViewById(R$id.text_topic_title);
        String str2 = "";
        if (textView != null) {
            TopicHomeBean topicHomeBean2 = this.topicHomeBean;
            if (topicHomeBean2 == null || (str = topicHomeBean2.getTopicDesc()) == null) {
                str = str2;
            }
            textView.setText(str);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R$id.tool_text_topic_title);
        if (textView2 != null) {
            TopicHomeBean topicHomeBean3 = this.topicHomeBean;
            if (!(topicHomeBean3 == null || (topicDesc = topicHomeBean3.getTopicDesc()) == null)) {
                str2 = topicDesc;
            }
            textView2.setText(str2);
        }
        TextView textView3 = (TextView) _$_findCachedViewById(R$id.text_topic_reply_num);
        if (textView3 != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(AppUtil.getString(R.string.video_comment_reply));
            TopicHomeBean topicHomeBean4 = this.topicHomeBean;
            if (topicHomeBean4 != null) {
                num = Integer.valueOf(topicHomeBean4.getCommentTimes());
            }
            sb.append(num);
            textView3.setText(sb.toString());
        }
        TextView textView4 = (TextView) _$_findCachedViewById(R$id.text_reply_hot_new);
        if (textView4 != null) {
            textView4.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.topic.view.TopicDetailActivity$initData$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i;
                    SmartRefreshLayout refreshLayout;
                    Context mContext2;
                    Context mContext3;
                    i = TopicDetailActivity.this.sort;
                    if (i == 1) {
                        TopicDetailActivity.this.sort = 2;
                        mContext3 = TopicDetailActivity.this.getMContext();
                        if (mContext3 != null) {
                            Drawable drawable = mContext3.getResources().getDrawable(R.drawable.post_sort_hot);
                            ((TextView) TopicDetailActivity.this._$_findCachedViewById(R$id.text_reply_hot_new)).setText(R.string.post_comment_hot);
                            ((TextView) TopicDetailActivity.this._$_findCachedViewById(R$id.text_reply_hot_new)).setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
                        } else {
                            Intrinsics.throwNpe();
                            throw null;
                        }
                    } else {
                        TopicDetailActivity.this.sort = 1;
                        mContext2 = TopicDetailActivity.this.getMContext();
                        if (mContext2 != null) {
                            Drawable drawable2 = mContext2.getResources().getDrawable(R.drawable.post_sort_last);
                            ((TextView) TopicDetailActivity.this._$_findCachedViewById(R$id.text_reply_hot_new)).setText(R.string.post_comment_last);
                            ((TextView) TopicDetailActivity.this._$_findCachedViewById(R$id.text_reply_hot_new)).setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable2, (Drawable) null);
                        } else {
                            Intrinsics.throwNpe();
                            throw null;
                        }
                    }
                    refreshLayout = TopicDetailActivity.this.getRefreshLayout();
                    if (refreshLayout != null) {
                        refreshLayout.autoRefresh();
                    }
                }
            });
        }
        Button button = (Button) _$_findCachedViewById(R$id.button_join_topic);
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.topic.view.TopicDetailActivity$initData$2

                /* compiled from: TopicDetailActivity.kt */
                /* renamed from: com.one.tomato.mvp.ui.topic.view.TopicDetailActivity$initData$2$1  reason: invalid class name */
                /* loaded from: classes3.dex */
                static final class AnonymousClass1 extends Lambda implements Function1<PublishInfo, Unit> {
                    AnonymousClass1() {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(PublishInfo publishInfo) {
                        invoke2(publishInfo);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2(PublishInfo publishInfo) {
                        PublishPostDialog publishPostDialog;
                        TopicPublishActivity.Companion.startActivity(TopicDetailActivity.this, publishInfo);
                        publishPostDialog = TopicDetailActivity.this.publishPostDialog;
                        if (publishPostDialog != null) {
                            publishPostDialog.dismiss();
                        }
                    }
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Context mContext2;
                    PublishPostDialog publishPostDialog;
                    int i;
                    PublishPostDialog publishPostDialog2;
                    PublishPostDialog publishPostDialog3;
                    PublishPostDialog publishPostDialog4;
                    TopicHomeBean topicHomeBean5;
                    TopicHomeBean topicHomeBean6;
                    String str3;
                    int i2;
                    TopicDetailActivity topicDetailActivity = TopicDetailActivity.this;
                    mContext2 = topicDetailActivity.getMContext();
                    if (mContext2 != null) {
                        topicDetailActivity.publishPostDialog = new PublishPostDialog(mContext2);
                        publishPostDialog = TopicDetailActivity.this.publishPostDialog;
                        if (publishPostDialog != null) {
                            publishPostDialog.setOwnerActivity(TopicDetailActivity.this);
                        }
                        TopicDetailActivity topicDetailActivity2 = TopicDetailActivity.this;
                        i = topicDetailActivity2.tempId;
                        topicDetailActivity2.tempId = i - 1;
                        publishPostDialog2 = TopicDetailActivity.this.publishPostDialog;
                        if (publishPostDialog2 != null) {
                            topicHomeBean5 = TopicDetailActivity.this.topicHomeBean;
                            int topicId = topicHomeBean5 != null ? topicHomeBean5.getTopicId() : 0;
                            topicHomeBean6 = TopicDetailActivity.this.topicHomeBean;
                            if (topicHomeBean6 == null || (str3 = topicHomeBean6.getTopicName()) == null) {
                                str3 = "";
                            }
                            i2 = TopicDetailActivity.this.tempId;
                            publishPostDialog2.setTopicId(topicId, str3, i2);
                        }
                        publishPostDialog3 = TopicDetailActivity.this.publishPostDialog;
                        if (publishPostDialog3 != null) {
                            publishPostDialog3.setCallBackChooseType(new AnonymousClass1());
                        }
                        publishPostDialog4 = TopicDetailActivity.this.publishPostDialog;
                        if (publishPostDialog4 != null) {
                            publishPostDialog4.show();
                            return;
                        }
                        return;
                    }
                    Intrinsics.throwNpe();
                    throw null;
                }
            });
        }
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R$id.ll_comment_nodata);
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.topic.view.TopicDetailActivity$initData$3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SmartRefreshLayout refreshLayout;
                    refreshLayout = TopicDetailActivity.this.getRefreshLayout();
                    if (refreshLayout != null) {
                        refreshLayout.autoRefresh();
                    }
                }
            });
        }
        TopicDetailCommentAdapter adapter = getAdapter();
        if (adapter != null) {
            adapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.tomato.mvp.ui.topic.view.TopicDetailActivity$initData$4
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                    TopicHomeBean topicHomeBean5;
                    Object item = baseQuickAdapter.getItem(i);
                    if (item != null) {
                        VideoCommentList videoCommentList = (VideoCommentList) item;
                        if (videoCommentList.getSendStatus() == 0) {
                            TopicReplyCommentFragment.Companion companion = TopicReplyCommentFragment.Companion;
                            topicHomeBean5 = TopicDetailActivity.this.topicHomeBean;
                            companion.getInstance(topicHomeBean5 != null ? topicHomeBean5.getTopicId() : 0, videoCommentList).show(TopicDetailActivity.this.getSupportFragmentManager(), "topicFragment");
                            return;
                        }
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.one.tomato.entity.VideoCommentList");
                }
            });
        }
        ((AppBarLayout) _$_findCachedViewById(R$id.appbar_layout)).addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: com.one.tomato.mvp.ui.topic.view.TopicDetailActivity$initData$5
            @Override // android.support.design.widget.AppBarLayout.OnOffsetChangedListener, android.support.design.widget.AppBarLayout.BaseOnOffsetChangedListener
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                Intrinsics.checkExpressionValueIsNotNull(appBarLayout, "appBarLayout");
                if (i == (-appBarLayout.getTotalScrollRange())) {
                    ((ImageView) TopicDetailActivity.this._$_findCachedViewById(R$id.image_back)).setImageResource(R.drawable.icon_back_black);
                    TextView textView5 = (TextView) TopicDetailActivity.this._$_findCachedViewById(R$id.tool_text_topic_title);
                    if (textView5 != null) {
                        textView5.setVisibility(0);
                        return;
                    }
                    return;
                }
                ImageView imageView2 = (ImageView) TopicDetailActivity.this._$_findCachedViewById(R$id.image_back);
                if (imageView2 != null) {
                    imageView2.setImageResource(R.drawable.icon_back_white);
                }
                TextView textView6 = (TextView) TopicDetailActivity.this._$_findCachedViewById(R$id.tool_text_topic_title);
                if (textView6 != null) {
                    textView6.setVisibility(8);
                }
            }
        });
        ImageView imageView2 = (ImageView) _$_findCachedViewById(R$id.image_back);
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.topic.view.TopicDetailActivity$initData$6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TopicDetailActivity.this.onBackPressed();
                }
            });
        }
        addRxBus();
        SmartRefreshLayout refreshLayout = getRefreshLayout();
        if (refreshLayout != null) {
            refreshLayout.autoRefresh();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        PublishPostDialog publishPostDialog;
        super.onActivityResult(i, i2, intent);
        if (i == 188) {
            ArrayList<LocalMedia> arrayList = new ArrayList<>();
            arrayList.addAll(PictureSelector.obtainMultipleResult(intent));
            if (arrayList.size() > 0 && (publishPostDialog = this.publishPostDialog) != null) {
                publishPostDialog.setSelectData(arrayList);
            }
        } else if (i == 100) {
            setPublishData(TopicPublishUtils.INSTANCE.getPublishInfo());
        }
    }

    private final void addRxBus() {
        this.subscribe = RxBus.getDefault().toObservable(PublishInfo.class).compose(RxUtils.bindToLifecycler((RxAppCompatActivity) this)).subscribe(new Consumer<PublishInfo>() { // from class: com.one.tomato.mvp.ui.topic.view.TopicDetailActivity$addRxBus$1
            /* JADX WARN: Code restructure failed: missing block: B:3:0x0002, code lost:
                r0 = r4.this$0.getRecyclerView();
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void accept(final PublishInfo publishInfo) {
                RecyclerView recyclerView;
                if (publishInfo != null && recyclerView != null) {
                    recyclerView.postDelayed(new Runnable() { // from class: com.one.tomato.mvp.ui.topic.view.TopicDetailActivity$addRxBus$1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            TopicDetailActivity.this.setPublishData(publishInfo);
                        }
                    }, 2000L);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPublishData(PublishInfo publishInfo) {
        List<VideoCommentList> data;
        if (publishInfo != null) {
            VideoCommentList videoCommentList = new VideoCommentList();
            videoCommentList.setContent(publishInfo.getTitle());
            videoCommentList.setArticleId(publishInfo.getTopicId());
            videoCommentList.setLocal(true);
            videoCommentList.setId(publishInfo.getTopicCommentId());
            if (publishInfo.getPostType() == 1) {
                StringBuilder sb = new StringBuilder();
                ArrayList<LocalMedia> selectList = publishInfo.getSelectList();
                Intrinsics.checkExpressionValueIsNotNull(selectList, "publishInfo.selectList");
                for (LocalMedia it2 : selectList) {
                    Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                    sb.append(it2.getPath());
                    sb.append(";");
                }
                videoCommentList.setSecImageUrl(sb.toString());
            } else if (publishInfo.getPostType() == 2) {
                String videoCover = publishInfo.getVideoCover();
                if (videoCover == null) {
                    videoCover = "11";
                }
                videoCommentList.setSecVideoCover(videoCover);
            }
            if (publishInfo.getPublishTopicFlag() == 2) {
                videoCommentList.setCommentTime("刚刚");
            }
            videoCommentList.setSendStatus(publishInfo.getPublishTopicFlag());
            UserInfo userInfo = DBUtil.getUserInfo();
            Intrinsics.checkExpressionValueIsNotNull(userInfo, "DBUtil.getUserInfo()");
            videoCommentList.setName(userInfo.getName());
            UserInfo userInfo2 = DBUtil.getUserInfo();
            Intrinsics.checkExpressionValueIsNotNull(userInfo2, "DBUtil.getUserInfo()");
            videoCommentList.setAvatar(userInfo2.getAvatar());
            UserInfo userInfo3 = DBUtil.getUserInfo();
            Intrinsics.checkExpressionValueIsNotNull(userInfo3, "DBUtil.getUserInfo()");
            videoCommentList.setVipType(userInfo3.getVipType());
            TopicDetailCommentAdapter adapter = getAdapter();
            if (adapter == null || (data = adapter.getData()) == null || data.size() != 0) {
                TopicDetailCommentAdapter adapter2 = getAdapter();
                List<VideoCommentList> data2 = adapter2 != null ? adapter2.getData() : null;
                if (data2 != null) {
                    int i = 0;
                    for (Object obj : data2) {
                        i++;
                        if (i >= 0) {
                            VideoCommentList it3 = (VideoCommentList) obj;
                            Intrinsics.checkExpressionValueIsNotNull(it3, "it");
                            if (it3.getId() == publishInfo.getTopicCommentId()) {
                                TopicDetailCommentAdapter adapter3 = getAdapter();
                                if (adapter3 != null) {
                                    adapter3.setData(i, videoCommentList);
                                    return;
                                }
                                return;
                            }
                        } else {
                            CollectionsKt.throwIndexOverflow();
                            throw null;
                        }
                    }
                }
                TopicDetailCommentAdapter adapter4 = getAdapter();
                if (adapter4 != null) {
                    adapter4.addData(0, (int) videoCommentList);
                }
            } else {
                TopicDetailCommentAdapter adapter5 = getAdapter();
                if (adapter5 != null) {
                    adapter5.addData((TopicDetailCommentAdapter) videoCommentList);
                }
            }
            AppUtil.recyclerViewScroll(getRecyclerView(), 0, 0, 200);
        }
    }

    private final void requestComment() {
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R$id.ll_comment_nodata);
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        SmartRefreshLayout refreshLayout = getRefreshLayout();
        if (refreshLayout != null) {
            refreshLayout.setVisibility(0);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("memberId", Integer.valueOf(DBUtil.getMemberId()));
        TopicHomeBean topicHomeBean = this.topicHomeBean;
        linkedHashMap.put("articleId", topicHomeBean != null ? Integer.valueOf(topicHomeBean.getTopicId()) : null);
        linkedHashMap.put("pageNo", Integer.valueOf(getPageNo()));
        linkedHashMap.put(RequestParams.PAGE_SIZE, Integer.valueOf(getPageSize()));
        linkedHashMap.put("sort", Integer.valueOf(this.sort));
        ApiImplService.Companion.getApiImplService().requestTopicCommentList(linkedHashMap).compose(RxUtils.schedulersTransformer()).compose(RxUtils.bindToLifecycler((RxAppCompatActivity) this)).subscribe(new ApiDisposableObserver<ArrayList<VideoCommentList>>() { // from class: com.one.tomato.mvp.ui.topic.view.TopicDetailActivity$requestComment$1
            public void onResult(ArrayList<VideoCommentList> arrayList) {
                int state;
                int state2;
                SmartRefreshLayout refreshLayout2;
                TopicDetailCommentAdapter adapter;
                TopicDetailCommentAdapter adapter2;
                TopicDetailCommentAdapter adapter3;
                SmartRefreshLayout refreshLayout3;
                List<VideoCommentList> data;
                state = TopicDetailActivity.this.getState();
                if (state == TopicDetailActivity.this.getGET_LIST_REFRESH()) {
                    if (arrayList == null || arrayList.isEmpty()) {
                        refreshLayout2 = TopicDetailActivity.this.getRefreshLayout();
                        if (refreshLayout2 != null) {
                            refreshLayout2.finishRefresh();
                        }
                        adapter = TopicDetailActivity.this.getAdapter();
                        if (!(adapter == null || (data = adapter.getData()) == null)) {
                            data.clear();
                        }
                        adapter2 = TopicDetailActivity.this.getAdapter();
                        if (adapter2 != null) {
                            adapter2.notifyDataSetChanged();
                        }
                        adapter3 = TopicDetailActivity.this.getAdapter();
                        if (adapter3 != null) {
                            adapter3.setEnableLoadMore(false);
                        }
                        LinearLayout linearLayout2 = (LinearLayout) TopicDetailActivity.this._$_findCachedViewById(R$id.ll_comment_nodata);
                        if (linearLayout2 != null) {
                            linearLayout2.setVisibility(0);
                        }
                        refreshLayout3 = TopicDetailActivity.this.getRefreshLayout();
                        if (refreshLayout3 != null) {
                            refreshLayout3.setVisibility(8);
                        }
                        TopicDetailActivity.this.setPageNo(1);
                        return;
                    }
                }
                TopicDetailActivity topicDetailActivity = TopicDetailActivity.this;
                state2 = topicDetailActivity.getState();
                topicDetailActivity.updateData(state2, arrayList);
            }

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
                int state;
                TopicDetailActivity topicDetailActivity = TopicDetailActivity.this;
                state = topicDetailActivity.getState();
                topicDetailActivity.updateData(state, null);
            }
        });
    }

    @Override // android.app.Activity
    public void finish() {
        Disposable disposable;
        super.finish();
        TopicPublishUtils.INSTANCE.setPublishInfo(null);
        Disposable disposable2 = this.subscribe;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.subscribe) != null) {
            disposable.dispose();
        }
    }
}

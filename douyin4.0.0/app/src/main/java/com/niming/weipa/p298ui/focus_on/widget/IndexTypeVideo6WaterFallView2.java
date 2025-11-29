package com.niming.weipa.p298ui.focus_on.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.base.BaseView;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.EventUtils;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.LoadWaterDataBus;
import com.niming.weipa.model.NoticeEvent;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.p298ui.profile.widget.VideoRecyclerView;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;

/* compiled from: IndexTypeVideo6WaterFallView2.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0015\u001a\u00020\rH\u0014J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0017H\u0002J\b\u0010\u0019\u001a\u00020\u0017H\u0014J\u0010\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\u0006\u0010\u001d\u001a\u00020\u0017J0\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\b\u0010$\u001a\u00020\u0017H\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006%"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/IndexTypeVideo6WaterFallView2;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/RecommendModel;", "context", "Landroid/content/Context;", "isVipTab", "", "(Landroid/content/Context;Z)V", "absHttpCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getAbsHttpCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "currentPage", "", "getCurrentPage", "()I", "setCurrentPage", "(I)V", "()Z", "setVipTab", "(Z)V", "getViewRes", "initRecyclerView", "", "initRefreshLayout", "initView", "onLoadMoreEvent", NotificationCompat.f4165ai, "Lcom/niming/weipa/model/NoticeEvent;", "setWaterFullLoadFinishEvent", "tabChange", "protocol", "", "module_id", "page", "page_size", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo6WaterFallView2 */
/* loaded from: classes2.dex */
public final class IndexTypeVideo6WaterFallView2 extends BaseView<RecommendModel> {

    /* renamed from: a */
    private int f30399a = 1;
    @NotNull

    /* renamed from: b */
    private final AbsHttpCallback f30400b = new C5720a();

    /* renamed from: c */
    private boolean f30401c;

    /* renamed from: d */
    private HashMap f30402d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo6WaterFallView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo6WaterFallView2$c */
    /* loaded from: classes2.dex */
    public static final class C5722c implements OnRefreshListener {

        /* renamed from: a */
        public static final C5722c f30405a = new C5722c();

        C5722c() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo6WaterFallView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo6WaterFallView2$d */
    /* loaded from: classes2.dex */
    public static final class C5723d implements AbstractC6691b {

        /* renamed from: a */
        public static final C5723d f30406a = new C5723d();

        C5723d() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
        }
    }

    /* renamed from: a */
    public View m9547a(int i) {
        if (this.f30402d == null) {
            this.f30402d = new HashMap();
        }
        View view = (View) this.f30402d.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30402d.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: c */
    public void m9541c() {
        HashMap hashMap = this.f30402d;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_index_type_recommend;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IndexTypeVideo6WaterFallView2(@NotNull Context context, boolean z) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f30401c = z;
    }

    /* renamed from: b */
    public final boolean m9542b() {
        return this.f30401c;
    }

    public final void setVipTab(boolean z) {
        this.f30401c = z;
    }

    public final int getCurrentPage() {
        return this.f30399a;
    }

    public final void setCurrentPage(int i) {
        this.f30399a = i;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        EventUtils.m12182a(this);
        m9540d();
        m9539e();
    }

    /* renamed from: d */
    private final void m9540d() {
        ((XRefreshLayout) m9547a(C5205R.C5207id.refreshLayout)).mo5865N(false);
        ((XRefreshLayout) m9547a(C5205R.C5207id.refreshLayout)).mo5864O(false);
        ((XRefreshLayout) m9547a(C5205R.C5207id.refreshLayout)).mo5849b(C5722c.f30405a);
        ((XRefreshLayout) m9547a(C5205R.C5207id.refreshLayout)).mo5851b(C5723d.f30406a);
    }

    /* compiled from: IndexTypeVideo6WaterFallView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¨\u0006\t"}, m3940d2 = {"com/niming/weipa/ui/focus_on/widget/IndexTypeVideo6WaterFallView2$initRecyclerView$1", "Lcom/niming/weipa/ui/profile/widget/VideoRecyclerView$OnItemClickListener;", "onItemClickListener", "", "position", "", "datas", "", "Lcom/niming/weipa/model/VideoInfo2;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo6WaterFallView2$b */
    /* loaded from: classes2.dex */
    public static final class C5721b implements VideoRecyclerView.AbstractC6149a {
        C5721b() {
        }

        @Override // com.niming.weipa.p298ui.profile.widget.VideoRecyclerView.AbstractC6149a
        /* renamed from: a */
        public void mo7294a(int i, @NotNull List<? extends VideoInfo2> datas) {
            Intrinsics.checkParameterIsNotNull(datas, "datas");
            VideoInfo2 videoInfo2 = (VideoInfo2) datas.get(i);
            if (videoInfo2.getIs_long() == 1) {
                VideoDetailActivity.C5539a aVar = VideoDetailActivity.f29995c;
                Context context = IndexTypeVideo6WaterFallView2.this.context;
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                VideoDetailActivity.C5539a.m10228a(aVar, context, videoInfo2, 0, 4, null);
                return;
            }
            ActivityJumpUtil bVar = ActivityJumpUtil.f32629a;
            Context context2 = IndexTypeVideo6WaterFallView2.this.context;
            Intrinsics.checkExpressionValueIsNotNull(context2, "context");
            ActivityJumpUtil.m6605a(bVar, context2, (ArrayList) datas, i, false, 8, null);
        }
    }

    /* renamed from: e */
    private final void m9539e() {
        ((VideoRecyclerView) m9547a(C5205R.C5207id.recyclerView)).setOnItemClickListener1(new C5721b());
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        if (((RecommendModel) data).getVideo_6_data() != null) {
            T data2 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            if (((RecommendModel) data2).getVideo_6_data().size() != 0) {
                T data3 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data3, "data");
                if (TextUtils.isEmpty(((RecommendModel) data3).getTitle())) {
                    TextView tvModelTitle = (TextView) m9547a(C5205R.C5207id.tvModelTitle);
                    Intrinsics.checkExpressionValueIsNotNull(tvModelTitle, "tvModelTitle");
                    tvModelTitle.setVisibility(8);
                } else {
                    TextView tvModelTitle2 = (TextView) m9547a(C5205R.C5207id.tvModelTitle);
                    Intrinsics.checkExpressionValueIsNotNull(tvModelTitle2, "tvModelTitle");
                    tvModelTitle2.setVisibility(0);
                    TextView tvModelTitle3 = (TextView) m9547a(C5205R.C5207id.tvModelTitle);
                    Intrinsics.checkExpressionValueIsNotNull(tvModelTitle3, "tvModelTitle");
                    T data4 = this.data;
                    Intrinsics.checkExpressionValueIsNotNull(data4, "data");
                    tvModelTitle3.setText(((RecommendModel) data4).getTitle());
                }
                T data5 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data5, "data");
                if (((RecommendModel) data5).isReplaceData()) {
                    T data6 = this.data;
                    Intrinsics.checkExpressionValueIsNotNull(data6, "data");
                    List<VideoInfo2> video_6_data = ((RecommendModel) data6).getVideo_6_data();
                    Intrinsics.checkExpressionValueIsNotNull(video_6_data, "data.video_6_data");
                    ((VideoRecyclerView) m9547a(C5205R.C5207id.recyclerView)).m7916b(video_6_data);
                    return;
                }
                T data7 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data7, "data");
                List<VideoInfo2> video_6_data2 = ((RecommendModel) data7).getVideo_6_data();
                Intrinsics.checkExpressionValueIsNotNull(video_6_data2, "data.video_6_data");
                ((VideoRecyclerView) m9547a(C5205R.C5207id.recyclerView)).m7918a(video_6_data2);
                return;
            }
        }
        ConstraintLayout rootContainer3 = (ConstraintLayout) m9547a(C5205R.C5207id.rootContainer3);
        Intrinsics.checkExpressionValueIsNotNull(rootContainer3, "rootContainer3");
        rootContainer3.setVisibility(8);
    }

    /* renamed from: a */
    private final void m9543a(String str, int i, int i2, int i3, boolean z) {
        if (z) {
            HttpHelper2.m11293a().m11250b(str, i, i2, i3, this.f30400b);
        } else {
            HttpHelper2.m11293a().m11273a(str, i, i2, i3, this.f30400b);
        }
    }

    /* compiled from: IndexTypeVideo6WaterFallView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/widget/IndexTypeVideo6WaterFallView2$absHttpCallback$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo6WaterFallView2$a */
    /* loaded from: classes2.dex */
    public static final class C5720a extends AbsHttpCallback {
        C5720a() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<? extends VideoInfo2> parseArray = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
                if (parseArray.size() > 0) {
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    ((VideoRecyclerView) IndexTypeVideo6WaterFallView2.this.m9547a(C5205R.C5207id.recyclerView)).m7918a(parseArray);
                    return;
                }
                IndexTypeVideo6WaterFallView2 indexTypeVideo6WaterFallView2 = IndexTypeVideo6WaterFallView2.this;
                indexTypeVideo6WaterFallView2.setCurrentPage(indexTypeVideo6WaterFallView2.getCurrentPage() - 1);
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            IndexTypeVideo6WaterFallView2.this.m9548a();
        }
    }

    @NotNull
    public final AbsHttpCallback getAbsHttpCallback() {
        return this.f30400b;
    }

    /* renamed from: a */
    public final void m9548a() {
        EventUtils.m12180c(new NoticeEvent(6));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m9546a(@NotNull NoticeEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (event.isCode(5)) {
            Object data = event.getData();
            if (data != null) {
                LoadWaterDataBus loadWaterDataBus = (LoadWaterDataBus) data;
                if (loadWaterDataBus.isNeedInitPageIndex()) {
                    this.f30399a = 1;
                } else {
                    this.f30399a++;
                }
                T data2 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data2, "data");
                String protocol = ((RecommendModel) data2).getProtocol();
                Intrinsics.checkExpressionValueIsNotNull(protocol, "data.protocol");
                T data3 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data3, "data");
                m9543a(protocol, ((RecommendModel) data3).getId(), this.f30399a, 20, loadWaterDataBus.isVip());
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.LoadWaterDataBus");
        }
    }
}

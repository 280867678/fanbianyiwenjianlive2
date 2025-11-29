package com.niming.weipa.ui.focus_on.widget;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.b.g;
import com.niming.framework.base.BaseView;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.model.LoadWaterDataBus;
import com.niming.weipa.model.NoticeEvent;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.ui.profile.widget.VideoRecyclerView;
import com.scwang.smartrefresh.layout.b.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;

/* compiled from: IndexTypeVideo6WaterFallView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0015\u001a\u00020\rH\u0014J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0017H\u0002J\b\u0010\u0019\u001a\u00020\u0017H\u0014J\u0010\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\u0006\u0010\u001d\u001a\u00020\u0017J0\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\b\u0010$\u001a\u00020\u0017H\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006%"}, d2 = {"Lcom/niming/weipa/ui/focus_on/widget/IndexTypeVideo6WaterFallView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/RecommendModel;", "context", "Landroid/content/Context;", "isVipTab", "", "(Landroid/content/Context;Z)V", "absHttpCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getAbsHttpCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "currentPage", "", "getCurrentPage", "()I", "setCurrentPage", "(I)V", "()Z", "setVipTab", "(Z)V", "getViewRes", "initRecyclerView", "", "initRefreshLayout", "initView", "onLoadMoreEvent", NotificationCompat.i0, "Lcom/niming/weipa/model/NoticeEvent;", "setWaterFullLoadFinishEvent", "tabChange", "protocol", "", "module_id", "page", "page_size", "update", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class IndexTypeVideo6WaterFallView extends BaseView<RecommendModel> {
    private int o0 = 1;
    @NotNull
    private final com.niming.weipa.e.a p0 = new a();
    private boolean q0;
    private HashMap r0;

    /* compiled from: IndexTypeVideo6WaterFallView.kt */
    /* loaded from: classes2.dex */
    public static final class a extends com.niming.weipa.e.a {
        a() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            IndexTypeVideo6WaterFallView.this.c();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List parseArray = g.a(result.getData(), VideoInfo2.class);
                if (parseArray.size() > 0) {
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    VideoRecyclerView.a((VideoRecyclerView) IndexTypeVideo6WaterFallView.this.a(R.id.recyclerView), parseArray, false, 2, null);
                    return;
                }
                IndexTypeVideo6WaterFallView indexTypeVideo6WaterFallView = IndexTypeVideo6WaterFallView.this;
                indexTypeVideo6WaterFallView.setCurrentPage(indexTypeVideo6WaterFallView.getCurrentPage() - 1);
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: IndexTypeVideo6WaterFallView.kt */
    /* loaded from: classes2.dex */
    public static final class b implements VideoRecyclerView.a {
        b() {
        }

        @Override // com.niming.weipa.ui.profile.widget.VideoRecyclerView.a
        public void a(int i, @NotNull List<? extends VideoInfo2> datas) {
            Intrinsics.checkParameterIsNotNull(datas, "datas");
            VideoInfo2 videoInfo2 = (VideoInfo2) datas.get(i);
            if (videoInfo2.getIs_long() == 1) {
                VideoDetailActivity.a aVar = VideoDetailActivity.C0;
                Context context = ((BaseView) IndexTypeVideo6WaterFallView.this).context;
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                VideoDetailActivity.a.a(aVar, context, videoInfo2, 0, 4, null);
                return;
            }
            com.niming.weipa.utils.b bVar = com.niming.weipa.utils.b.f9284a;
            Context context2 = ((BaseView) IndexTypeVideo6WaterFallView.this).context;
            Intrinsics.checkExpressionValueIsNotNull(context2, "context");
            com.niming.weipa.utils.b.a(bVar, context2, (ArrayList) datas, i, false, 8, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo6WaterFallView.kt */
    /* loaded from: classes2.dex */
    public static final class c implements com.scwang.smartrefresh.layout.c.d {
        public static final c o0 = new c();

        c() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo6WaterFallView.kt */
    /* loaded from: classes2.dex */
    public static final class d implements com.scwang.smartrefresh.layout.c.b {
        public static final d o0 = new d();

        d() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
        }
    }

    /* compiled from: IndexTypeVideo6WaterFallView.kt */
    /* loaded from: classes2.dex */
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Context context = ((BaseView) IndexTypeVideo6WaterFallView.this).context;
            if (context != null) {
                Activity activity = (Activity) context;
                RecommendModel data = IndexTypeVideo6WaterFallView.b(IndexTypeVideo6WaterFallView.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                String more_link = data.getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                com.niming.weipa.utils.b.a(activity, more_link, false, false, "", 12, (Object) null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* compiled from: IndexTypeVideo6WaterFallView.kt */
    /* loaded from: classes2.dex */
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Context context = ((BaseView) IndexTypeVideo6WaterFallView.this).context;
            if (context != null) {
                Activity activity = (Activity) context;
                RecommendModel data = IndexTypeVideo6WaterFallView.b(IndexTypeVideo6WaterFallView.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                String more_link = data.getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                com.niming.weipa.utils.b.a(activity, more_link, false, false, "", 12, (Object) null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IndexTypeVideo6WaterFallView(@NotNull Context context, boolean z) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.q0 = z;
    }

    public static final /* synthetic */ RecommendModel b(IndexTypeVideo6WaterFallView indexTypeVideo6WaterFallView) {
        return (RecommendModel) indexTypeVideo6WaterFallView.data;
    }

    private final void d() {
        ((VideoRecyclerView) a(R.id.recyclerView)).setOnItemClickListener1(new b());
    }

    private final void e() {
        ((XRefreshLayout) a(R.id.refreshLayout)).s(false);
        ((XRefreshLayout) a(R.id.refreshLayout)).h(false);
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.d) c.o0);
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.b) d.o0);
    }

    public View a(int i) {
        if (this.r0 == null) {
            this.r0 = new HashMap();
        }
        View view = (View) this.r0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.r0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.r0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public final void c() {
        com.niming.framework.b.d.b(new NoticeEvent(6));
    }

    @NotNull
    public final com.niming.weipa.e.a getAbsHttpCallback() {
        return this.p0;
    }

    public final int getCurrentPage() {
        return this.o0;
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.item_view_index_type_recommend;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        com.niming.framework.b.d.a(this);
        e();
        d();
        ((TextView) a(R.id.tvMore)).setOnClickListener(new e());
        ((ImageView) a(R.id.ivArrowMore)).setOnClickListener(new f());
    }

    public final void setCurrentPage(int i) {
        this.o0 = i;
    }

    public final void setVipTab(boolean z) {
        this.q0 = z;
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
                    TextView tvModelTitle = (TextView) a(R.id.tvModelTitle);
                    Intrinsics.checkExpressionValueIsNotNull(tvModelTitle, "tvModelTitle");
                    tvModelTitle.setVisibility(8);
                } else {
                    TextView tvModelTitle2 = (TextView) a(R.id.tvModelTitle);
                    Intrinsics.checkExpressionValueIsNotNull(tvModelTitle2, "tvModelTitle");
                    tvModelTitle2.setVisibility(0);
                    TextView tvModelTitle3 = (TextView) a(R.id.tvModelTitle);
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
                    VideoRecyclerView.b((VideoRecyclerView) a(R.id.recyclerView), video_6_data, false, 2, null);
                    return;
                }
                T data7 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data7, "data");
                List<VideoInfo2> video_6_data2 = ((RecommendModel) data7).getVideo_6_data();
                Intrinsics.checkExpressionValueIsNotNull(video_6_data2, "data.video_6_data");
                VideoRecyclerView.a((VideoRecyclerView) a(R.id.recyclerView), video_6_data2, false, 2, null);
                return;
            }
        }
        ConstraintLayout rootContainer3 = (ConstraintLayout) a(R.id.rootContainer3);
        Intrinsics.checkExpressionValueIsNotNull(rootContainer3, "rootContainer3");
        rootContainer3.setVisibility(8);
    }

    public final boolean b() {
        return this.q0;
    }

    private final void a(String str, int i, int i2, int i3, boolean z) {
        if (z) {
            com.niming.weipa.e.c.b().b(str, i, i2, i3, this.p0);
        } else {
            com.niming.weipa.e.c.b().a(str, i, i2, i3, this.p0);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void a(@NotNull NoticeEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (event.isCode(5)) {
            Object data = event.getData();
            if (data != null) {
                LoadWaterDataBus loadWaterDataBus = (LoadWaterDataBus) data;
                if (loadWaterDataBus.isNeedInitPageIndex()) {
                    this.o0 = 1;
                } else {
                    this.o0++;
                }
                T data2 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data2, "data");
                String protocol = ((RecommendModel) data2).getProtocol();
                Intrinsics.checkExpressionValueIsNotNull(protocol, "data.protocol");
                T data3 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data3, "data");
                a(protocol, ((RecommendModel) data3).getId(), this.o0, 20, loadWaterDataBus.isVip());
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.LoadWaterDataBus");
        }
    }
}

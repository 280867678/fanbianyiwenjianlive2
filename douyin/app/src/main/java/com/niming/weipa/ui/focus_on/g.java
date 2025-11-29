package com.niming.weipa.ui.focus_on;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.z0;
import com.niming.baseadapter.a;
import com.niming.framework.net.Result;
import com.niming.weipa.R;
import com.niming.weipa.model.SearchIndexModel;
import com.niming.weipa.model.SearchIndexTagVideo;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.ui.focus_on.adapter.f;
import com.niming.weipa.utils.i;
import com.niming.weipa.utils.j;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FindHotSearchFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 /2\u00020\u0001:\u0001/B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u001b\u001a\u00020\u001c2\u0016\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u001f0\u001ej\b\u0012\u0004\u0012\u00020\u001f` H\u0002J\b\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\u001cH\u0002J\u0012\u0010$\u001a\u00020\u001c2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u0012\u0010'\u001a\u00020\u001c2\b\u0010(\u001a\u0004\u0018\u00010&H\u0016J\u0018\u0010)\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+H\u0016J\u0012\u0010\u000f\u001a\u00020\u001c2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\u0010\u0010-\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020\"H\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u00060"}, d2 = {"Lcom/niming/weipa/ui/focus_on/FindHotSearchFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/FindHotSearchAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/FindHotSearchAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/FindHotSearchAdapter;)V", "hotBeanString", "", "getHotBeanString", "()Ljava/lang/String;", "setHotBeanString", "(Ljava/lang/String;)V", "searchIndexTagVideo", "Lcom/niming/weipa/model/SearchIndexTagVideo;", "getSearchIndexTagVideo", "()Lcom/niming/weipa/model/SearchIndexTagVideo;", "setSearchIndexTagVideo", "(Lcom/niming/weipa/model/SearchIndexTagVideo;)V", "tagBean", "Lcom/niming/weipa/model/SearchIndexModel$TagBean;", "getTagBean", "()Lcom/niming/weipa/model/SearchIndexModel$TagBean;", "setTagBean", "(Lcom/niming/weipa/model/SearchIndexModel$TagBean;)V", "filterData", "", "data", "Ljava/util/ArrayList;", "Lcom/niming/weipa/model/SearchIndexModel$HotBean;", "Lkotlin/collections/ArrayList;", "getViewRes", "", "initRecylverView", "initView", "view", "Landroid/view/View;", "onClick", "v", "onVisibleToUserChanged", "isVisibleToUser", "", "invokeInResumeOrPause", "videoInfo", "video_id", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class g extends com.niming.weipa.base.a {
    public static final a G0 = new a(null);
    @Nullable
    private f B0;
    @Nullable
    private SearchIndexModel.TagBean C0;
    @Nullable
    private String D0 = "";
    @Nullable
    private SearchIndexTagVideo E0;
    private HashMap F0;

    /* compiled from: FindHotSearchFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public static /* synthetic */ g a(a aVar, SearchIndexModel.TagBean tagBean, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                str = "";
            }
            return aVar.a(tagBean, str);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final g a(@NotNull SearchIndexModel.TagBean tagBean, @NotNull String hotBeanString) {
            Intrinsics.checkParameterIsNotNull(tagBean, "tagBean");
            Intrinsics.checkParameterIsNotNull(hotBeanString, "hotBeanString");
            Bundle bundle = new Bundle();
            g gVar = new g();
            if (!TextUtils.isEmpty(hotBeanString)) {
                bundle.putString("hotBeanString", hotBeanString);
            }
            bundle.putSerializable("tagBean", tagBean);
            gVar.setArguments(bundle);
            return gVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FindHotSearchFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b implements a.b {
        b() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            f u;
            List<SearchIndexModel.HotBean> data;
            SearchIndexModel.HotBean hotBean;
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a() && (u = g.this.u()) != null && (data = u.getData()) != null && (hotBean = data.get(i)) != null) {
                g.this.b(hotBean.getId());
            }
        }
    }

    /* compiled from: FindHotSearchFragment.kt */
    /* loaded from: classes2.dex */
    static final class c extends Lambda implements Function1<TextView, Unit> {
        c() {
            super(1);
        }

        public final void a(TextView textView) {
            String more_link;
            SearchIndexTagVideo w;
            String position;
            SearchIndexTagVideo w2 = g.this.w();
            if (w2 != null && (more_link = w2.getMore_link()) != null && (w = g.this.w()) != null && (position = w.getPosition()) != null) {
                Activity activity = ((com.niming.framework.base.a) g.this).q0;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                com.niming.weipa.utils.b.a(activity, more_link, false, false, position, 12, (Object) null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: FindHotSearchFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends com.niming.weipa.e.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SearchIndexModel.TagBean f8631b;

        d(SearchIndexModel.TagBean tagBean) {
            this.f8631b = tagBean;
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                SearchIndexTagVideo parseArray = (SearchIndexTagVideo) com.niming.framework.b.g.b(result.getData(), SearchIndexTagVideo.class);
                g.this.a(parseArray);
                g gVar = g.this;
                Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                List<SearchIndexModel.HotBean> video_list = parseArray.getVideo_list();
                if (video_list != null) {
                    gVar.a((ArrayList<SearchIndexModel.HotBean>) video_list);
                    f u = g.this.u();
                    if (u != null) {
                        u.replaceAll(parseArray.getVideo_list());
                    }
                    TextView textView = (TextView) g.this.a(R.id.tvMore);
                    if (textView != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("更多");
                        SearchIndexModel.TagBean tagBean = this.f8631b;
                        sb.append(tagBean != null ? tagBean.getTitle() : null);
                        textView.setText(sb.toString());
                    }
                    TextView textView2 = (TextView) g.this.a(R.id.tvMore);
                    if (textView2 != null) {
                        textView2.setVisibility(0);
                        return;
                    }
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.niming.weipa.model.SearchIndexModel.HotBean> /* = java.util.ArrayList<com.niming.weipa.model.SearchIndexModel.HotBean> */");
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: FindHotSearchFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends com.niming.weipa.e.a {
        e() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            g.this.h();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            VideoDetails videoDetails = (VideoDetails) com.niming.framework.b.g.b(result.getData(), VideoDetails.class);
            VideoInfo2 videoInfo2 = new VideoInfo2();
            Intrinsics.checkExpressionValueIsNotNull(videoDetails, "videoDetails");
            videoInfo2.setMu(videoDetails.getMu());
            videoInfo2.setId(videoDetails.getId());
            videoInfo2.setTitle(videoDetails.getTitle());
            videoInfo2.setCover(videoDetails.getCover());
            videoInfo2.setStatus(videoDetails.getStatus());
            videoInfo2.setCoins(videoDetails.getCoins());
            if (TextUtils.isEmpty(videoDetails.getMu())) {
                videoInfo2.setSmu(videoDetails.getSmu());
            } else {
                videoInfo2.setSmu(videoDetails.getMu());
            }
            videoInfo2.setCategory(videoDetails.getCategory());
            videoInfo2.setLike(videoDetails.getLike());
            videoInfo2.setComment(videoDetails.getComment());
            videoInfo2.setIs_free(videoDetails.getIs_free());
            videoInfo2.setFrom(videoDetails.getFrom());
            videoInfo2.setIs_long(videoDetails.getIs_long() ? 1 : 0);
            videoInfo2.setUser(videoDetails.getUser());
            videoInfo2.setDuration(videoDetails.getDuration() / 1000);
            videoInfo2.setHot(videoDetails.getHot());
            videoInfo2.setPlay(videoDetails.getPlay());
            if (videoDetails.getIs_long()) {
                VideoDetailActivity.a aVar = VideoDetailActivity.C0;
                Activity activity = ((com.niming.framework.base.a) g.this).q0;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                VideoDetailActivity.a.a(aVar, activity, videoInfo2, 0, 4, null);
                return;
            }
            com.niming.weipa.utils.b bVar = com.niming.weipa.utils.b.f9284a;
            Activity activity2 = ((com.niming.framework.base.a) g.this).q0;
            Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
            bVar.a((Context) activity2, j.a(videoInfo2), 0, false);
        }
    }

    private final void y() {
        Activity activity = this.q0;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.B0 = new f(activity);
        RecyclerView recyclerView = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(this.B0);
        RecyclerView recyclerView2 = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new GridLayoutManager(this.q0, 2));
        com.niming.weipa.widget.f fVar = new com.niming.weipa.widget.f(z0.a(20.0f));
        fVar.b(false);
        fVar.d(false);
        ((RecyclerView) a(R.id.recyclerView)).addItemDecoration(fVar);
        f fVar2 = this.B0;
        if (fVar2 != null) {
            fVar2.setOnItemClickListener(new b());
        }
    }

    public View a(int i) {
        if (this.F0 == null) {
            this.F0 = new HashMap();
        }
        View view = (View) this.F0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.F0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final void b(@Nullable String str) {
        this.D0 = str;
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.fragment_find_hot_search;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        t();
    }

    public void t() {
        HashMap hashMap = this.F0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Nullable
    public final f u() {
        return this.B0;
    }

    @Nullable
    public final String v() {
        return this.D0;
    }

    @Nullable
    public final SearchIndexTagVideo w() {
        return this.E0;
    }

    @Nullable
    public final SearchIndexModel.TagBean x() {
        return this.C0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(int i) {
        k();
        com.niming.weipa.e.c.b().G(i, new e());
    }

    private final void b(SearchIndexModel.TagBean tagBean) {
        if (tagBean != null) {
            com.niming.weipa.e.c.b().x(tagBean.getId(), new d(tagBean));
        }
    }

    public final void a(@Nullable f fVar) {
        this.B0 = fVar;
    }

    public final void a(@Nullable SearchIndexModel.TagBean tagBean) {
        this.C0 = tagBean;
    }

    public final void a(@Nullable SearchIndexTagVideo searchIndexTagVideo) {
        this.E0 = searchIndexTagVideo;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@Nullable View view) {
        super.a(view);
        Bundle arguments = getArguments();
        Serializable serializable = null;
        this.D0 = arguments != null ? arguments.getString("hotBeanString") : null;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            serializable = arguments2.getSerializable("tagBean");
        }
        if (serializable != null) {
            this.C0 = (SearchIndexModel.TagBean) serializable;
        }
        y();
        String str = this.D0;
        if (str != null) {
            List a2 = com.niming.framework.b.g.a(str, SearchIndexModel.HotBean.class);
            if (a2 != null) {
                a((ArrayList) a2);
                f fVar = this.B0;
                if (fVar != null) {
                    fVar.replaceAll(a2);
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.niming.weipa.model.SearchIndexModel.HotBean> /* = java.util.ArrayList<com.niming.weipa.model.SearchIndexModel.HotBean> */");
            }
        } else {
            SearchIndexModel.TagBean tagBean = this.C0;
            if (tagBean != null) {
                b(tagBean);
            }
        }
        i.a((TextView) a(R.id.tvMore), 0L, new c(), 1, null);
    }

    @Override // com.niming.framework.base.a, com.niming.framework.base.d.b
    public void a(boolean z, boolean z2) {
        super.a(z, z2);
        if (!z) {
            c.f.a.b k = c.f.a.b.k();
            Intrinsics.checkExpressionValueIsNotNull(k, "OkGo.getInstance()");
            c.f.a.b.a(k.i(), "videoInfo");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ArrayList<SearchIndexModel.HotBean> arrayList) {
        int i = 1;
        for (SearchIndexModel.HotBean hotBean : arrayList) {
            hotBean.setIndex(i);
            i++;
        }
    }
}

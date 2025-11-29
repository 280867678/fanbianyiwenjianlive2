package com.niming.weipa.p298ui.focus_on;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.C5132b;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.SearchIndexModel;
import com.niming.weipa.model.SearchIndexTagVideo;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.p298ui.focus_on.adapter.FindHotSearchAdapter;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.wechat.gogogo_0423.R;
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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 /2\u00020\u0001:\u0001/B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u001b\u001a\u00020\u001c2\u0016\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u001f0\u001ej\b\u0012\u0004\u0012\u00020\u001f` H\u0002J\b\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\u001cH\u0002J\u0012\u0010$\u001a\u00020\u001c2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u0012\u0010'\u001a\u00020\u001c2\b\u0010(\u001a\u0004\u0018\u00010&H\u0016J\u0018\u0010)\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+H\u0016J\u0012\u0010\u000f\u001a\u00020\u001c2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\u0010\u0010-\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020\"H\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u00060"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/FindHotSearchFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/FindHotSearchAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/FindHotSearchAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/FindHotSearchAdapter;)V", "hotBeanString", "", "getHotBeanString", "()Ljava/lang/String;", "setHotBeanString", "(Ljava/lang/String;)V", "searchIndexTagVideo", "Lcom/niming/weipa/model/SearchIndexTagVideo;", "getSearchIndexTagVideo", "()Lcom/niming/weipa/model/SearchIndexTagVideo;", "setSearchIndexTagVideo", "(Lcom/niming/weipa/model/SearchIndexTagVideo;)V", "tagBean", "Lcom/niming/weipa/model/SearchIndexModel$TagBean;", "getTagBean", "()Lcom/niming/weipa/model/SearchIndexModel$TagBean;", "setTagBean", "(Lcom/niming/weipa/model/SearchIndexModel$TagBean;)V", "filterData", "", "data", "Ljava/util/ArrayList;", "Lcom/niming/weipa/model/SearchIndexModel$HotBean;", "Lkotlin/collections/ArrayList;", "getViewRes", "", "initRecylverView", "initView", "view", "Landroid/view/View;", "onClick", "v", "onVisibleToUserChanged", "isVisibleToUser", "", "invokeInResumeOrPause", "videoInfo", "video_id", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.g  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class FindHotSearchFragment extends AbstractC5212a {

    /* renamed from: j */
    public static final C5613a f30198j = new C5613a(null);
    @Nullable

    /* renamed from: k */
    private FindHotSearchAdapter f30199k;
    @Nullable

    /* renamed from: l */
    private SearchIndexModel.TagBean f30200l;
    @Nullable

    /* renamed from: m */
    private String f30201m = "";
    @Nullable

    /* renamed from: n */
    private SearchIndexTagVideo f30202n;

    /* renamed from: o */
    private HashMap f30203o;

    /* renamed from: a */
    public View m9938a(int i) {
        if (this.f30203o == null) {
            this.f30203o = new HashMap();
        }
        View view = (View) this.f30203o.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30203o.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_find_hot_search;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m9922v();
    }

    /* renamed from: v */
    public void m9922v() {
        HashMap hashMap = this.f30203o;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* compiled from: FindHotSearchFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.g$c */
    /* loaded from: classes2.dex */
    static final class C5615c extends Lambda implements Function1<TextView, Unit> {
        C5615c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m9918a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9918a(TextView textView) {
            String more_link;
            SearchIndexTagVideo u = FindHotSearchFragment.this.m9923u();
            if (u != null && (more_link = u.getMore_link()) != null) {
                Activity activity = FindHotSearchFragment.this.f28719c;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                ActivityJumpUtil.m6610a(activity, more_link, false, false, 12, null);
            }
        }
    }

    /* renamed from: a */
    public final void m9935a(@Nullable FindHotSearchAdapter fVar) {
        this.f30199k = fVar;
    }

    @Nullable
    /* renamed from: r */
    public final FindHotSearchAdapter m9926r() {
        return this.f30199k;
    }

    /* renamed from: a */
    public final void m9937a(@Nullable SearchIndexModel.TagBean tagBean) {
        this.f30200l = tagBean;
    }

    @Nullable
    /* renamed from: s */
    public final SearchIndexModel.TagBean m9925s() {
        return this.f30200l;
    }

    /* renamed from: b */
    public final void m9927b(@Nullable String str) {
        this.f30201m = str;
    }

    @Nullable
    /* renamed from: t */
    public final String m9924t() {
        return this.f30201m;
    }

    /* renamed from: a */
    public final void m9936a(@Nullable SearchIndexTagVideo searchIndexTagVideo) {
        this.f30202n = searchIndexTagVideo;
    }

    @Nullable
    /* renamed from: u */
    public final SearchIndexTagVideo m9923u() {
        return this.f30202n;
    }

    /* compiled from: FindHotSearchFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b¨\u0006\t"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/FindHotSearchFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/FindHotSearchFragment;", "tagBean", "Lcom/niming/weipa/model/SearchIndexModel$TagBean;", "hotBeanString", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.g$a */
    /* loaded from: classes2.dex */
    public static final class C5613a {
        private C5613a() {
        }

        public /* synthetic */ C5613a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public static /* synthetic */ FindHotSearchFragment m9919a(C5613a aVar, SearchIndexModel.TagBean tagBean, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                str = "";
            }
            return aVar.m9920a(tagBean, str);
        }

        @NotNull
        /* renamed from: a */
        public final FindHotSearchFragment m9920a(@NotNull SearchIndexModel.TagBean tagBean, @NotNull String hotBeanString) {
            Intrinsics.checkParameterIsNotNull(tagBean, "tagBean");
            Intrinsics.checkParameterIsNotNull(hotBeanString, "hotBeanString");
            Bundle bundle = new Bundle();
            FindHotSearchFragment gVar = new FindHotSearchFragment();
            if (!TextUtils.isEmpty(hotBeanString)) {
                bundle.putString("hotBeanString", hotBeanString);
            }
            bundle.putSerializable("tagBean", tagBean);
            gVar.setArguments(bundle);
            return gVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@Nullable View view) {
        super.mo6934a(view);
        Bundle arguments = getArguments();
        Serializable serializable = null;
        this.f30201m = arguments != null ? arguments.getString("hotBeanString") : null;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            serializable = arguments2.getSerializable("tagBean");
        }
        if (serializable != null) {
            this.f30200l = (SearchIndexModel.TagBean) serializable;
        }
        m9921w();
        String str = this.f30201m;
        if (str != null) {
            List b = JSONUtil.m12168b(str, SearchIndexModel.HotBean.class);
            if (b != null) {
                m9930a((ArrayList) b);
                FindHotSearchAdapter fVar = this.f30199k;
                if (fVar != null) {
                    fVar.replaceAll(b);
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.niming.weipa.model.SearchIndexModel.HotBean> /* = java.util.ArrayList<com.niming.weipa.model.SearchIndexModel.HotBean> */");
            }
        } else {
            SearchIndexModel.TagBean tagBean = this.f30200l;
            if (tagBean != null) {
                m9928b(tagBean);
            }
        }
        C6545i.m6557a((TextView) m9938a(C5205R.C5207id.tvMore), 0L, new C5615c(), 1, null);
    }

    @Override // com.niming.framework.base.BaseFragment, com.niming.framework.base.FragmentUserVisibleController.AbstractC5145b
    /* renamed from: a */
    public void mo8941a(boolean z, boolean z2) {
        super.mo8941a(z, z2);
        if (!z) {
            OkGo a = OkGo.m12789a();
            Intrinsics.checkExpressionValueIsNotNull(a, "OkGo.getInstance()");
            OkGo.m12779a(a.m12773d(), "videoInfo");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m9930a(ArrayList<SearchIndexModel.HotBean> arrayList) {
        int i = 1;
        for (SearchIndexModel.HotBean hotBean : arrayList) {
            hotBean.setIndex(i);
            i++;
        }
    }

    /* renamed from: w */
    private final void m9921w() {
        Activity activity = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.f30199k = new FindHotSearchAdapter(activity);
        RecyclerView recyclerView = (RecyclerView) m9938a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(this.f30199k);
        RecyclerView recyclerView2 = (RecyclerView) m9938a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new GridLayoutManager(this.f28719c, 2));
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(20.0f));
        fVar.m6066a(false);
        fVar.m6065b(false);
        ((RecyclerView) m9938a(C5205R.C5207id.recyclerView)).addItemDecoration(fVar);
        FindHotSearchAdapter fVar2 = this.f30199k;
        if (fVar2 != null) {
            fVar2.setOnItemClickListener(new C5614b());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FindHotSearchFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.g$b */
    /* loaded from: classes2.dex */
    public static final class C5614b implements BaseAdapter.AbstractC5107a {
        C5614b() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            FindHotSearchAdapter r;
            List<SearchIndexModel.HotBean> data;
            SearchIndexModel.HotBean hotBean;
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c() && (r = FindHotSearchFragment.this.m9926r()) != null && (data = r.getData()) != null && (hotBean = data.get(i)) != null) {
                FindHotSearchFragment.this.m9929b(hotBean.getId());
            }
        }
    }

    /* compiled from: FindHotSearchFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/FindHotSearchFragment$videoInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.g$e */
    /* loaded from: classes2.dex */
    public static final class C5617e extends AbsHttpCallback {
        C5617e() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            FindHotSearchFragment.this.m12120c();
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            VideoDetails videoDetails = (VideoDetails) JSONUtil.m12169a(result.getData(), VideoDetails.class);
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
                VideoDetailActivity.C5539a aVar = VideoDetailActivity.f29995c;
                Activity activity = FindHotSearchFragment.this.f28719c;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                VideoDetailActivity.C5539a.m10228a(aVar, activity, videoInfo2, 0, 4, null);
                return;
            }
            ActivityJumpUtil bVar = ActivityJumpUtil.f32629a;
            Activity activity2 = FindHotSearchFragment.this.f28719c;
            Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
            bVar.m6606a((Context) activity2, CommonExt.m6539a(videoInfo2), 0, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m9929b(int i) {
        m12121b();
        HttpHelper2.m11293a().m11195i(i, new C5617e());
    }

    /* compiled from: FindHotSearchFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"com/niming/weipa/ui/focus_on/FindHotSearchFragment$searchIndexTagVideo$1$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.g$d */
    /* loaded from: classes2.dex */
    public static final class C5616d extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ SearchIndexModel.TagBean f30206b;

        C5616d(SearchIndexModel.TagBean tagBean) {
            this.f30206b = tagBean;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                SearchIndexTagVideo parseArray = (SearchIndexTagVideo) JSONUtil.m12169a(result.getData(), SearchIndexTagVideo.class);
                FindHotSearchFragment.this.m9936a(parseArray);
                FindHotSearchFragment gVar = FindHotSearchFragment.this;
                Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                List<SearchIndexModel.HotBean> video_list = parseArray.getVideo_list();
                if (video_list != null) {
                    gVar.m9930a((ArrayList<SearchIndexModel.HotBean>) video_list);
                    FindHotSearchAdapter r = FindHotSearchFragment.this.m9926r();
                    if (r != null) {
                        r.replaceAll(parseArray.getVideo_list());
                    }
                    TextView textView = (TextView) FindHotSearchFragment.this.m9938a(C5205R.C5207id.tvMore);
                    if (textView != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("更多");
                        SearchIndexModel.TagBean tagBean = this.f30206b;
                        sb.append(tagBean != null ? tagBean.getTitle() : null);
                        textView.setText(sb.toString());
                    }
                    TextView textView2 = (TextView) FindHotSearchFragment.this.m9938a(C5205R.C5207id.tvMore);
                    if (textView2 != null) {
                        textView2.setVisibility(0);
                        return;
                    }
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.niming.weipa.model.SearchIndexModel.HotBean> /* = java.util.ArrayList<com.niming.weipa.model.SearchIndexModel.HotBean> */");
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: b */
    private final void m9928b(SearchIndexModel.TagBean tagBean) {
        if (tagBean != null) {
            HttpHelper2.m11293a().m11175o(tagBean.getId(), new C5616d(tagBean));
        }
    }
}

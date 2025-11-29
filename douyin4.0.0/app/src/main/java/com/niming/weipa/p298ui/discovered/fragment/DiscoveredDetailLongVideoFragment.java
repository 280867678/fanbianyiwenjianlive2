package com.niming.weipa.p298ui.discovered.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.C5132b;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.p298ui.profile.profile_home.BaseLongVideoFragment;
import com.niming.weipa.p298ui.search.adapter.CommonLongVideoAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.wechat.gogogo_0423.R;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiscoveredDetailLongVideoFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0014J\b\u0010\u0011\u001a\u00020\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0012H\u0014J \u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0014R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u001b"}, m3940d2 = {"Lcom/niming/weipa/ui/discovered/fragment/DiscoveredDetailLongVideoFragment;", "Lcom/niming/weipa/ui/profile/profile_home/BaseLongVideoFragment;", "()V", "absHttpCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getAbsHttpCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "setAbsHttpCallback", "(Lcom/niming/weipa/net/AbsHttpCallback;)V", "isHot", "", "()Z", "setHot", "(Z)V", "createAdapter", "Lcom/niming/baseadapter/BaseEmptyAdapter;", "Lcom/niming/weipa/model/VideoInfo2;", "getVideoInfo", "", "init", "initRecyclerView", "onVideoItemClick", "position", "", Progress.TAG, "id", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.discovered.b.c  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class DiscoveredDetailLongVideoFragment extends BaseLongVideoFragment {

    /* renamed from: j */
    public static final C5334a f29485j = new C5334a(null);

    /* renamed from: m */
    private boolean f29486m;
    @NotNull

    /* renamed from: n */
    private AbsHttpCallback f29487n = new C5335b();

    /* renamed from: o */
    private HashMap f29488o;

    /* renamed from: a */
    public View m10927a(int i) {
        if (this.f29488o == null) {
            this.f29488o = new HashMap();
        }
        View view = (View) this.f29488o.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f29488o.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m10919w();
    }

    /* renamed from: w */
    public void m10919w() {
        HashMap hashMap = this.f29488o;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: O_ */
    public final boolean m10928O_() {
        return this.f29486m;
    }

    /* renamed from: c */
    public final void m10921c(boolean z) {
        this.f29486m = z;
    }

    /* compiled from: DiscoveredDetailLongVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, m3940d2 = {"Lcom/niming/weipa/ui/discovered/fragment/DiscoveredDetailLongVideoFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/discovered/fragment/DiscoveredDetailLongVideoFragment;", "targetId", "", "isHot", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.b.c$a */
    /* loaded from: classes2.dex */
    public static final class C5334a {
        private C5334a() {
        }

        public /* synthetic */ C5334a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final DiscoveredDetailLongVideoFragment m10918a(@Nullable String str, boolean z) {
            Bundle bundle = new Bundle();
            DiscoveredDetailLongVideoFragment cVar = new DiscoveredDetailLongVideoFragment();
            bundle.putString("targetId", str);
            bundle.putBoolean("isHot", z);
            cVar.setArguments(bundle);
            return cVar;
        }
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseLongVideoFragment, com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo7810h() {
        super.mo7810h();
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            if (arguments == null) {
                Intrinsics.throwNpe();
            }
            this.f29486m = arguments.getBoolean("isHot");
        }
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: a */
    protected void mo7227a(int i, int i2, int i3) {
        VideoDetailActivity.C5539a aVar = VideoDetailActivity.f29995c;
        Context context = getContext();
        if (context == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(context, "context!!");
        BaseEmptyAdapter adapter = this.f31412k;
        Intrinsics.checkExpressionValueIsNotNull(adapter, "adapter");
        Object obj = adapter.getData().get(i);
        if (obj != null) {
            VideoDetailActivity.C5539a.m10228a(aVar, context, (VideoInfo2) obj, 0, 4, null);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.VideoInfo2");
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: s */
    protected void mo7385s() {
        if (this.f29486m) {
            HttpHelper2 a = HttpHelper2.m11293a();
            int i = this.f29122h;
            String targetId = this.f31413l;
            Intrinsics.checkExpressionValueIsNotNull(targetId, "targetId");
            a.m11222e(i, Integer.parseInt(targetId), this.f29487n);
            return;
        }
        HttpHelper2 a2 = HttpHelper2.m11293a();
        int i2 = this.f29122h;
        String targetId2 = this.f31413l;
        Intrinsics.checkExpressionValueIsNotNull(targetId2, "targetId");
        a2.m11231d(i2, Integer.parseInt(targetId2), this.f29487n);
    }

    /* compiled from: DiscoveredDetailLongVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/discovered/fragment/DiscoveredDetailLongVideoFragment$absHttpCallback$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.b.c$b */
    /* loaded from: classes2.dex */
    public static final class C5335b extends AbsHttpCallback {
        C5335b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
                if (b == null) {
                    return;
                }
                if (DiscoveredDetailLongVideoFragment.this.f29122h == 1) {
                    DiscoveredDetailLongVideoFragment.this.f31412k.replaceAll(b);
                } else {
                    DiscoveredDetailLongVideoFragment.this.f31412k.addAll(b);
                    if (ObjectUtils.m30709a((Collection) b)) {
                        DiscoveredDetailLongVideoFragment cVar = DiscoveredDetailLongVideoFragment.this;
                        cVar.f29122h--;
                    }
                }
            }
            DiscoveredDetailLongVideoFragment.this.setStatusComplete();
            if (DiscoveredDetailLongVideoFragment.this.refreshLayout != null) {
                DiscoveredDetailLongVideoFragment.this.refreshLayout.mo5826q();
                DiscoveredDetailLongVideoFragment.this.refreshLayout.mo5828p();
            }
        }
    }

    /* renamed from: a */
    public final void m10926a(@NotNull AbsHttpCallback aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f29487n = aVar;
    }

    @NotNull
    /* renamed from: t */
    public final AbsHttpCallback m10920t() {
        return this.f29487n;
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseLongVideoFragment
    @NotNull
    /* renamed from: u */
    protected BaseEmptyAdapter<VideoInfo2> mo7226u() {
        Activity activity = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        return new CommonLongVideoAdapter(activity);
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: v */
    protected void mo7225v() {
        this.f31412k = mo7226u();
        this.f31412k.setOnItemClickListener(new C5336c());
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(10.0f));
        fVar.m6066a(false);
        fVar.m6065b(false);
        this.recyclerView.setPadding(SizeUtils.m30309a(10.0f), SizeUtils.m30309a(0.0f), SizeUtils.m30309a(10.0f), SizeUtils.m30309a(10.0f));
        this.recyclerView.setBackgroundColor(getResources().getColor(R.color.color_18_19_37));
        this.recyclerView.addItemDecoration(fVar);
        RecyclerView recyclerView = this.recyclerView;
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView2 = this.recyclerView;
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setAdapter(this.f31412k);
    }

    /* compiled from: DiscoveredDetailLongVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.b.c$c */
    /* loaded from: classes2.dex */
    static final class C5336c implements BaseAdapter.AbstractC5107a {
        C5336c() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (b.m12190c()) {
                DiscoveredDetailLongVideoFragment.this.mo7227a(i, i2, i3);
            }
        }
    }
}

package com.niming.weipa.p298ui.focus_on;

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

/* compiled from: MoreLongVideoFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0014J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\u0007H\u0014J \u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0014¨\u0006\u000f"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/MoreLongVideoFragment;", "Lcom/niming/weipa/ui/profile/profile_home/BaseLongVideoFragment;", "()V", "createAdapter", "Lcom/niming/baseadapter/BaseEmptyAdapter;", "Lcom/niming/weipa/model/VideoInfo2;", "getVideoInfo", "", "initRecyclerView", "onVideoItemClick", "position", "", Progress.TAG, "id", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.u  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class MoreLongVideoFragment extends BaseLongVideoFragment {

    /* renamed from: j */
    public static final C5661a f30290j = new C5661a(null);

    /* renamed from: m */
    private HashMap f30291m;

    /* renamed from: a */
    public View m9736a(int i) {
        if (this.f30291m == null) {
            this.f30291m = new HashMap();
        }
        View view = (View) this.f30291m.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30291m.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m9731t();
    }

    /* renamed from: t */
    public void m9731t() {
        HashMap hashMap = this.f30291m;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* compiled from: MoreLongVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/MoreLongVideoFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/MoreLongVideoFragment;", "targetId", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.u$a */
    /* loaded from: classes2.dex */
    public static final class C5661a {
        private C5661a() {
        }

        public /* synthetic */ C5661a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final MoreLongVideoFragment m9730a(@NotNull String targetId) {
            Intrinsics.checkParameterIsNotNull(targetId, "targetId");
            Bundle bundle = new Bundle();
            bundle.putString("targetId", targetId);
            MoreLongVideoFragment uVar = new MoreLongVideoFragment();
            uVar.setArguments(bundle);
            return uVar;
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

    /* compiled from: MoreLongVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/MoreLongVideoFragment$getVideoInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.u$b */
    /* loaded from: classes2.dex */
    public static final class C5662b extends AbsHttpCallback {
        C5662b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
                if (b == null) {
                    return;
                }
                if (MoreLongVideoFragment.this.f29122h == 1) {
                    MoreLongVideoFragment.this.f31412k.replaceAll(b);
                } else {
                    MoreLongVideoFragment.this.f31412k.addAll(b);
                    if (ObjectUtils.m30709a((Collection) b)) {
                        MoreLongVideoFragment uVar = MoreLongVideoFragment.this;
                        uVar.f29122h--;
                    }
                }
            }
            MoreLongVideoFragment.this.setStatusComplete();
            if (MoreLongVideoFragment.this.refreshLayout != null) {
                MoreLongVideoFragment.this.refreshLayout.mo5826q();
                MoreLongVideoFragment.this.refreshLayout.mo5828p();
            }
        }
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: s */
    protected void mo7385s() {
        HttpHelper2 a = HttpHelper2.m11293a();
        int i = this.f29122h;
        String targetId = this.f31413l;
        Intrinsics.checkExpressionValueIsNotNull(targetId, "targetId");
        a.m11215f(i, Integer.parseInt(targetId), new C5662b());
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
        this.f31412k.setOnItemClickListener(new C5663c());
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

    /* compiled from: MoreLongVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.u$c */
    /* loaded from: classes2.dex */
    static final class C5663c implements BaseAdapter.AbstractC5107a {
        C5663c() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (b.m12190c()) {
                MoreLongVideoFragment.this.mo7227a(i, i2, i3);
            }
        }
    }
}

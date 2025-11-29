package com.niming.weipa.p274ui.focus_on;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1496j;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.p274ui.profile.profile_home.BaseLongVideoFragment;
import com.niming.weipa.p274ui.search.adapter.CommonLongVideoAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MoreTAVideoFragment.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0014J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\u0007H\u0014J \u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0014¨\u0006\u000f"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/MoreTAVideoFragment;", "Lcom/niming/weipa/ui/profile/profile_home/BaseLongVideoFragment;", "()V", "createAdapter", "Lcom/niming/baseadapter/BaseEmptyAdapter;", "Lcom/niming/weipa/model/VideoInfo2;", "getVideoInfo", "", "initRecyclerView", "onVideoItemClick", "position", "", Progress.TAG, "id", "Companion", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.k  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class MoreTAVideoFragment extends BaseLongVideoFragment {

    /* renamed from: j */
    public static final C5043a f27598j = new C5043a(null);

    /* renamed from: m */
    private HashMap f27599m;

    /* renamed from: a */
    public View m8193a(int i) {
        if (this.f27599m == null) {
            this.f27599m = new HashMap();
        }
        View view = (View) this.f27599m.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f27599m.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.base.AbstractC4808a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m8188v();
    }

    /* renamed from: v */
    public void m8188v() {
        HashMap hashMap = this.f27599m;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* compiled from: MoreTAVideoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/MoreTAVideoFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/MoreTAVideoFragment;", "targetId", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.k$a */
    /* loaded from: classes2.dex */
    public static final class C5043a {
        private C5043a() {
        }

        public /* synthetic */ C5043a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final MoreTAVideoFragment m8187a(@NotNull String targetId) {
            Intrinsics.checkParameterIsNotNull(targetId, "targetId");
            Bundle bundle = new Bundle();
            bundle.putString("targetId", targetId);
            MoreTAVideoFragment kVar = new MoreTAVideoFragment();
            kVar.setArguments(bundle);
            return kVar;
        }
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: a */
    protected void mo6939a(int i, int i2, int i3) {
        VideoDetailActivity.C5001a aVar = VideoDetailActivity.f27502c;
        Context context = getContext();
        if (context == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(context, "context!!");
        BaseEmptyAdapter adapter = this.f28298k;
        Intrinsics.checkExpressionValueIsNotNull(adapter, "adapter");
        Object obj = adapter.getData().get(i);
        if (obj != null) {
            aVar.m8349a(context, (VideoInfo2) obj);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.VideoInfo2");
    }

    /* compiled from: MoreTAVideoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/focus_on/MoreTAVideoFragment$getVideoInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.k$b */
    /* loaded from: classes2.dex */
    public static final class C5044b extends AbsHttpCallback {
        C5044b() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m9778b(result.getDataStr("data"), VideoInfo2.class);
                if (b == null) {
                    return;
                }
                if (MoreTAVideoFragment.this.f26886h == 1) {
                    MoreTAVideoFragment.this.f28298k.replaceAll(b);
                } else {
                    MoreTAVideoFragment.this.f28298k.addAll(b);
                    if (ObjectUtils.m27083a((Collection) b)) {
                        MoreTAVideoFragment kVar = MoreTAVideoFragment.this;
                        kVar.f26886h--;
                    }
                }
            }
            MoreTAVideoFragment.this.setStatusComplete();
            if (MoreTAVideoFragment.this.refreshLayout != null) {
                MoreTAVideoFragment.this.refreshLayout.mo5905q();
                MoreTAVideoFragment.this.refreshLayout.mo5907p();
            }
        }
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: s */
    protected void mo7047s() {
        HttpHelper2.m8877a().m8858b(this.f26886h, this.f28299l, new C5044b());
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseLongVideoFragment
    @NotNull
    /* renamed from: t */
    protected BaseEmptyAdapter<VideoInfo2> mo6938t() {
        Activity activity = this.f26512c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        return new CommonLongVideoAdapter(activity);
    }

    /* compiled from: MoreTAVideoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3936d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.k$c */
    /* loaded from: classes2.dex */
    static final class C5045c implements BaseAdapter.AbstractC4722a {
        C5045c() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC4722a
        /* renamed from: a */
        public final void mo6642a(int i, int i2, int i3) {
            MoreTAVideoFragment.this.mo6939a(i, i2, i3);
        }
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: u */
    protected void mo6937u() {
        this.f28298k = mo6938t();
        this.f28298k.setOnItemClickListener(new C5045c());
        SpaceViewItemLine cVar = new SpaceViewItemLine(ConvertUtils.m26054a(10.0f));
        cVar.m6141a(false);
        cVar.m6140b(false);
        this.recyclerView.setPadding(SizeUtils.m26797a(10.0f), SizeUtils.m26797a(0.0f), SizeUtils.m26797a(10.0f), SizeUtils.m26797a(10.0f));
        this.recyclerView.m32970a(cVar);
        RecyclerView recyclerView = this.recyclerView;
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView2 = this.recyclerView;
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setAdapter(this.f28298k);
    }
}

package com.niming.weipa.p298ui.profile;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseBinderAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.LoufenModel;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.p298ui.focus_on.BaseWaiWeiFragment;
import com.niming.weipa.p298ui.focus_on.widget.FenLouXiYuViewBinder;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileLikeLouFengFragment2.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\nH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000f"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/ProfileLikeLouFengFragment2;", "Lcom/niming/weipa/ui/focus_on/BaseWaiWeiFragment;", "()V", "absHttpCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getAbsHttpCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "setAbsHttpCallback", "(Lcom/niming/weipa/net/AbsHttpCallback;)V", "getVideoInfo", "", "initRecyclerView", "initRefreshLayout", "loadData", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.i  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public class ProfileLikeLouFengFragment2 extends BaseWaiWeiFragment {

    /* renamed from: k */
    public static final C6067a f31370k = new C6067a(null);
    @NotNull

    /* renamed from: j */
    private AbsHttpCallback f31371j = new C6068b();

    /* renamed from: l */
    private HashMap f31372l;

    @Override // com.niming.weipa.p298ui.focus_on.BaseWaiWeiFragment
    /* renamed from: A */
    public void mo8099A() {
        HashMap hashMap = this.f31372l;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.weipa.p298ui.focus_on.BaseWaiWeiFragment
    /* renamed from: c */
    public View mo8096c(int i) {
        if (this.f31372l == null) {
            this.f31372l = new HashMap();
        }
        View view = (View) this.f31372l.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f31372l.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.p298ui.focus_on.BaseWaiWeiFragment, com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        mo8099A();
    }

    /* compiled from: ProfileLikeLouFengFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/ProfileLikeLouFengFragment2$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/profile/ProfileLikeLouFengFragment2;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.i$a */
    /* loaded from: classes2.dex */
    public static final class C6067a {
        private C6067a() {
        }

        public /* synthetic */ C6067a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ProfileLikeLouFengFragment2 m8242a() {
            Bundle bundle = new Bundle();
            ProfileLikeLouFengFragment2 iVar = new ProfileLikeLouFengFragment2();
            iVar.setArguments(bundle);
            return iVar;
        }
    }

    @Override // com.niming.weipa.p298ui.focus_on.BaseWaiWeiFragment
    /* renamed from: y */
    public void mo8093y() {
        RecyclerView recyclerView = (RecyclerView) mo8096c(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(m9962r());
        RecyclerView recyclerView2 = (RecyclerView) mo8096c(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.f28719c));
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(12.0f));
        fVar.m6065b(true);
        ((RecyclerView) mo8096c(C5205R.C5207id.recyclerView)).addItemDecoration(fVar);
        m9962r().m27167a(LoufenModel.class, new FenLouXiYuViewBinder(), (DiffUtil.AbstractC1018e) null);
    }

    /* compiled from: ProfileLikeLouFengFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.i$c */
    /* loaded from: classes2.dex */
    static final class C6069c implements AbstractC6691b {
        C6069c() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ProfileLikeLouFengFragment2.this.f29122h++;
            ProfileLikeLouFengFragment2.this.mo8094x();
        }
    }

    @Override // com.niming.weipa.p298ui.focus_on.BaseWaiWeiFragment
    /* renamed from: z */
    public void mo8243z() {
        ((XRefreshLayout) mo8096c(C5205R.C5207id.refreshLayout)).mo5851b(new C6069c());
        ((XRefreshLayout) mo8096c(C5205R.C5207id.refreshLayout)).mo5849b(new C6070d());
    }

    /* compiled from: ProfileLikeLouFengFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.i$d */
    /* loaded from: classes2.dex */
    static final class C6070d implements OnRefreshListener {
        C6070d() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ProfileLikeLouFengFragment2.this.f29122h = 1;
            ProfileLikeLouFengFragment2.this.mo8094x();
        }
    }

    @Override // com.niming.weipa.p298ui.focus_on.BaseWaiWeiFragment
    /* renamed from: x */
    public void mo8094x() {
        mo8250B();
    }

    /* renamed from: B */
    public void mo8250B() {
        HttpHelper2.m11293a().m11304F(this.f29122h, this.f31371j);
    }

    /* compiled from: ProfileLikeLouFengFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/profile/ProfileLikeLouFengFragment2$absHttpCallback$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.i$b */
    /* loaded from: classes2.dex */
    public static final class C6068b extends AbsHttpCallback {
        C6068b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            boolean z = false;
            if (result.isOk()) {
                List parseArray = JSONUtil.m12168b(result.getDataStr("data"), LoufenModel.class);
                XRefreshLayout xRefreshLayout = (XRefreshLayout) ProfileLikeLouFengFragment2.this.mo8096c(C5205R.C5207id.refreshLayout);
                if (parseArray.size() >= 15) {
                    z = true;
                }
                xRefreshLayout.mo5865N(z);
                if (parseArray.size() != 0) {
                    if (ProfileLikeLouFengFragment2.this.f29122h == 1) {
                        ProfileLikeLouFengFragment2.this.m9962r().m27247b().clear();
                    }
                    BaseBinderAdapter r = ProfileLikeLouFengFragment2.this.m9962r();
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    r.mo27079b((Collection) parseArray);
                } else if (ProfileLikeLouFengFragment2.this.f29122h == 1) {
                    ProfileLikeLouFengFragment2.this.m9962r().m27247b().clear();
                    CommonVideoEmptyItemView commonVideoEmptyItemView = new CommonVideoEmptyItemView(ProfileLikeLouFengFragment2.this.f28719c);
                    commonVideoEmptyItemView.setData("空空乳液～");
                    ProfileLikeLouFengFragment2.this.m9962r().m27199h(commonVideoEmptyItemView);
                } else {
                    ProfileLikeLouFengFragment2 iVar = ProfileLikeLouFengFragment2.this;
                    iVar.f29122h--;
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
            ProfileLikeLouFengFragment2.this.setStatusComplete();
            ((XRefreshLayout) ProfileLikeLouFengFragment2.this.mo8096c(C5205R.C5207id.refreshLayout)).mo5826q();
            ((XRefreshLayout) ProfileLikeLouFengFragment2.this.mo8096c(C5205R.C5207id.refreshLayout)).mo5828p();
        }
    }

    @NotNull
    /* renamed from: C */
    public final AbsHttpCallback m8249C() {
        return this.f31371j;
    }

    /* renamed from: a */
    public final void m8248a(@NotNull AbsHttpCallback aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f31371j = aVar;
    }
}

package com.niming.weipa.p274ui.profile;

import android.os.Bundle;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.alipay.sdk.util.C1496j;
import com.blankj.utilcode.util.ObjectUtils;
import com.lzy.okgo.model.Progress;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.model.PhotosListModel;
import com.niming.weipa.model.ProfileAdapterChangeEvent;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.profile.p281a.PrivatePhotoAdapter;
import com.niming.weipa.p274ui.profile.profile_home.BasePrivatePhotoFragment;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileBuyPrivatePhotoFragment.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J \u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0014¨\u0006\u000e"}, m3936d2 = {"Lcom/niming/weipa/ui/profile/ProfileBuyPrivatePhotoFragment;", "Lcom/niming/weipa/ui/profile/profile_home/BasePrivatePhotoFragment;", "()V", "getVideoInfo", "", "onProfileAdapterChangeEvent", NotificationCompat.f2834ag, "Lcom/niming/weipa/model/ProfileAdapterChangeEvent;", "onVideoItemClick", "position", "", Progress.TAG, "id", "Companion", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.d  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class ProfileBuyPrivatePhotoFragment extends BasePrivatePhotoFragment {

    /* renamed from: j */
    public static final C5225a f28265j = new C5225a(null);

    /* renamed from: k */
    private HashMap f28266k;

    @Override // com.niming.weipa.p274ui.profile.profile_home.BasePrivatePhotoFragment
    /* renamed from: a */
    public View mo7297a(int i) {
        if (this.f28266k == null) {
            this.f28266k = new HashMap();
        }
        View view = (View) this.f28266k.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f28266k.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BasePrivatePhotoFragment, com.niming.weipa.base.AbstractC4808a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        mo7283t();
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BasePrivatePhotoFragment
    /* renamed from: t */
    public void mo7283t() {
        HashMap hashMap = this.f28266k;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* compiled from: ProfileBuyPrivatePhotoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/profile/ProfileBuyPrivatePhotoFragment$getVideoInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.d$b */
    /* loaded from: classes2.dex */
    public static final class C5226b extends AbsHttpCallback {
        C5226b() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m9778b(result.getDataStr("data"), PhotosListModel.class);
                if (b == null) {
                    return;
                }
                if (ProfileBuyPrivatePhotoFragment.this.f26886h == 1) {
                    PrivatePhotoAdapter x = ProfileBuyPrivatePhotoFragment.this.m7279x();
                    if (x != null) {
                        x.replaceAll(b);
                    }
                } else {
                    PrivatePhotoAdapter x2 = ProfileBuyPrivatePhotoFragment.this.m7279x();
                    if (x2 != null) {
                        x2.addAll(b);
                    }
                    if (ObjectUtils.m27083a((Collection) b)) {
                        ProfileBuyPrivatePhotoFragment dVar = ProfileBuyPrivatePhotoFragment.this;
                        dVar.f26886h--;
                    }
                }
            }
            ProfileBuyPrivatePhotoFragment.this.setStatusComplete();
            if (ProfileBuyPrivatePhotoFragment.this.m7280w() != null) {
                XRefreshLayout w = ProfileBuyPrivatePhotoFragment.this.m7280w();
                if (w != null) {
                    w.mo5905q();
                }
                XRefreshLayout w2 = ProfileBuyPrivatePhotoFragment.this.m7280w();
                if (w2 != null) {
                    w2.mo5907p();
                }
            }
        }
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BasePrivatePhotoFragment
    /* renamed from: s */
    protected void mo7284s() {
        HttpHelper2.m8877a().m8796t(this.f26886h, new C5226b());
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BasePrivatePhotoFragment
    /* renamed from: a */
    protected void mo7296a(int i, int i2, int i3) {
        PrivatePhotoAdapter x = m7279x();
        if (x != null) {
            PhotosListModel photosListModel = x.getData().get(i);
            Intrinsics.checkExpressionValueIsNotNull(photosListModel, "photosListModel");
            m7286b(photosListModel.getId());
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.profile.adapter.PrivatePhotoAdapter");
    }

    /* compiled from: ProfileBuyPrivatePhotoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3936d2 = {"Lcom/niming/weipa/ui/profile/ProfileBuyPrivatePhotoFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/profile/ProfileBuyPrivatePhotoFragment;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.d$a */
    /* loaded from: classes2.dex */
    public static final class C5225a {
        private C5225a() {
        }

        public /* synthetic */ C5225a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ProfileBuyPrivatePhotoFragment m7416a() {
            Bundle bundle = new Bundle();
            ProfileBuyPrivatePhotoFragment dVar = new ProfileBuyPrivatePhotoFragment();
            dVar.setArguments(bundle);
            return dVar;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m7421a(@NotNull ProfileAdapterChangeEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (event.getIndex() == 2 && !event.getLike().booleanValue()) {
            mo7284s();
        }
    }
}

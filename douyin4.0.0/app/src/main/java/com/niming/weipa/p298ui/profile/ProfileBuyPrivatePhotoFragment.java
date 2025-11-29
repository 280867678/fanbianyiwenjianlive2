package com.niming.weipa.p298ui.profile;

import android.os.Bundle;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.ObjectUtils;
import com.lzy.okgo.model.Progress;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.model.PhotosListModel;
import com.niming.weipa.model.ProfileAdapterChangeEvent;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.profile.adapter.PrivatePhotoAdapter;
import com.niming.weipa.p298ui.profile.profile_home.BasePrivatePhotoFragment;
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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J \u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0014¨\u0006\u000e"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/ProfileBuyPrivatePhotoFragment;", "Lcom/niming/weipa/ui/profile/profile_home/BasePrivatePhotoFragment;", "()V", "getVideoInfo", "", "onProfileAdapterChangeEvent", NotificationCompat.f4165ai, "Lcom/niming/weipa/model/ProfileAdapterChangeEvent;", "onVideoItemClick", "position", "", Progress.TAG, "id", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.e  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class ProfileBuyPrivatePhotoFragment extends BasePrivatePhotoFragment {

    /* renamed from: j */
    public static final C6059a f31358j = new C6059a(null);

    /* renamed from: k */
    private HashMap f31359k;

    @Override // com.niming.weipa.p298ui.profile.profile_home.BasePrivatePhotoFragment
    /* renamed from: a */
    public View mo8136a(int i) {
        if (this.f31359k == null) {
            this.f31359k = new HashMap();
        }
        View view = (View) this.f31359k.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f31359k.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BasePrivatePhotoFragment, com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        mo8122s();
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BasePrivatePhotoFragment
    /* renamed from: s */
    public void mo8122s() {
        HashMap hashMap = this.f31359k;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* compiled from: ProfileBuyPrivatePhotoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/profile/ProfileBuyPrivatePhotoFragment$getVideoInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.e$b */
    /* loaded from: classes2.dex */
    public static final class C6060b extends AbsHttpCallback {
        C6060b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getDataStr("data"), PhotosListModel.class);
                if (b == null) {
                    return;
                }
                if (ProfileBuyPrivatePhotoFragment.this.f29122h == 1) {
                    PrivatePhotoAdapter w = ProfileBuyPrivatePhotoFragment.this.m8118w();
                    if (w != null) {
                        w.replaceAll(b);
                    }
                } else {
                    PrivatePhotoAdapter w2 = ProfileBuyPrivatePhotoFragment.this.m8118w();
                    if (w2 != null) {
                        w2.addAll(b);
                    }
                    if (ObjectUtils.m30709a((Collection) b)) {
                        ProfileBuyPrivatePhotoFragment eVar = ProfileBuyPrivatePhotoFragment.this;
                        eVar.f29122h--;
                    }
                }
            }
            ProfileBuyPrivatePhotoFragment.this.setStatusComplete();
            if (ProfileBuyPrivatePhotoFragment.this.m8119v() != null) {
                XRefreshLayout v = ProfileBuyPrivatePhotoFragment.this.m8119v();
                if (v != null) {
                    v.mo5826q();
                }
                XRefreshLayout v2 = ProfileBuyPrivatePhotoFragment.this.m8119v();
                if (v2 != null) {
                    v2.mo5828p();
                }
            }
        }
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BasePrivatePhotoFragment
    /* renamed from: r */
    protected void mo8123r() {
        HttpHelper2.m11293a().m11306E(this.f29122h, new C6060b());
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BasePrivatePhotoFragment
    /* renamed from: a */
    protected void mo8135a(int i, int i2, int i3) {
        PrivatePhotoAdapter w = m8118w();
        if (w != null) {
            PhotosListModel photosListModel = w.getData().get(i);
            Intrinsics.checkExpressionValueIsNotNull(photosListModel, "photosListModel");
            m8125b(photosListModel.getId());
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.profile.adapter.PrivatePhotoAdapter");
    }

    /* compiled from: ProfileBuyPrivatePhotoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/ProfileBuyPrivatePhotoFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/profile/ProfileBuyPrivatePhotoFragment;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.e$a */
    /* loaded from: classes2.dex */
    public static final class C6059a {
        private C6059a() {
        }

        public /* synthetic */ C6059a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ProfileBuyPrivatePhotoFragment m8280a() {
            Bundle bundle = new Bundle();
            ProfileBuyPrivatePhotoFragment eVar = new ProfileBuyPrivatePhotoFragment();
            eVar.setArguments(bundle);
            return eVar;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m8285a(@NotNull ProfileAdapterChangeEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (event.getIndex() == 2 && !event.getLike().booleanValue()) {
            mo8123r();
        }
    }
}

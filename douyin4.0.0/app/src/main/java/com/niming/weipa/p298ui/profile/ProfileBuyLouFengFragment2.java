package com.niming.weipa.p298ui.profile;

import android.os.Bundle;
import android.view.View;
import com.niming.weipa.p296d.HttpHelper2;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileBuyLouFengFragment2.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0006"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/ProfileBuyLouFengFragment2;", "Lcom/niming/weipa/ui/profile/ProfileLikeLouFengFragment2;", "()V", "getVideoInfo", "", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.d  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class ProfileBuyLouFengFragment2 extends ProfileLikeLouFengFragment2 {

    /* renamed from: j */
    public static final C6058a f31356j = new C6058a(null);

    /* renamed from: l */
    private HashMap f31357l;

    @Override // com.niming.weipa.p298ui.profile.ProfileLikeLouFengFragment2, com.niming.weipa.p298ui.focus_on.BaseWaiWeiFragment
    /* renamed from: A */
    public void mo8099A() {
        HashMap hashMap = this.f31357l;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.weipa.p298ui.profile.ProfileLikeLouFengFragment2, com.niming.weipa.p298ui.focus_on.BaseWaiWeiFragment
    /* renamed from: c */
    public View mo8096c(int i) {
        if (this.f31357l == null) {
            this.f31357l = new HashMap();
        }
        View view = (View) this.f31357l.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f31357l.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.p298ui.profile.ProfileLikeLouFengFragment2, com.niming.weipa.p298ui.focus_on.BaseWaiWeiFragment, com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        mo8099A();
    }

    /* compiled from: ProfileBuyLouFengFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/ProfileBuyLouFengFragment2$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/profile/ProfileBuyLouFengFragment2;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.d$a */
    /* loaded from: classes2.dex */
    public static final class C6058a {
        private C6058a() {
        }

        public /* synthetic */ C6058a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ProfileBuyLouFengFragment2 m8286a() {
            Bundle bundle = new Bundle();
            ProfileBuyLouFengFragment2 dVar = new ProfileBuyLouFengFragment2();
            dVar.setArguments(bundle);
            return dVar;
        }
    }

    @Override // com.niming.weipa.p298ui.profile.ProfileLikeLouFengFragment2
    /* renamed from: B */
    public void mo8250B() {
        HttpHelper2.m11293a().m11303G(this.f29122h, m8249C());
    }
}

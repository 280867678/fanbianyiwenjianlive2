package com.niming.weipa.p298ui.profile;

import android.os.Bundle;
import android.view.View;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p298ui.discovered.fragment.BaseCustomLabFragment;
import com.niming.weipa.utils.CommonExt;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileLikeOrUnLockFragment2.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/ProfileLikeOrUnLockFragment2;", "Lcom/niming/weipa/ui/discovered/fragment/BaseCustomLabFragment;", "()V", "isLike", "", "()Z", "setLike", "(Z)V", "initBundle", "", "initFragment", "initTabTitle", "", "", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.k  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class ProfileLikeOrUnLockFragment2 extends BaseCustomLabFragment {

    /* renamed from: j */
    public static final C6080a f31388j = new C6080a(null);

    /* renamed from: k */
    private boolean f31389k = true;

    /* renamed from: l */
    private HashMap f31390l;

    @Override // com.niming.weipa.p298ui.discovered.fragment.BaseCustomLabFragment
    /* renamed from: a */
    public View mo8221a(int i) {
        if (this.f31390l == null) {
            this.f31390l = new HashMap();
        }
        View view = (View) this.f31390l.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f31390l.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.p298ui.discovered.fragment.BaseCustomLabFragment, com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        mo8216v();
    }

    @Override // com.niming.weipa.p298ui.discovered.fragment.BaseCustomLabFragment
    /* renamed from: v */
    public void mo8216v() {
        HashMap hashMap = this.f31390l;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* compiled from: ProfileLikeOrUnLockFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/ProfileLikeOrUnLockFragment2$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/profile/ProfileLikeOrUnLockFragment2;", "isLike", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.k$a */
    /* loaded from: classes2.dex */
    public static final class C6080a {
        private C6080a() {
        }

        public /* synthetic */ C6080a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ProfileLikeOrUnLockFragment2 m8214a(boolean z) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("isLike", z);
            ProfileLikeOrUnLockFragment2 kVar = new ProfileLikeOrUnLockFragment2();
            kVar.setArguments(bundle);
            return kVar;
        }
    }

    /* renamed from: c */
    public final void m8220c(boolean z) {
        this.f31389k = z;
    }

    /* renamed from: w */
    public final boolean m8215w() {
        return this.f31389k;
    }

    @Override // com.niming.weipa.p298ui.discovered.fragment.BaseCustomLabFragment
    /* renamed from: s */
    public void mo8219s() {
        if (this.f31389k) {
            m10933r().add(ProfileLikeShortVideoFragment.m8201t());
            m10933r().add(ProfileLikeLongVideoFragment.m8251t());
            m10933r().add(ProfileLabelFragment.f31362j.m8258a(true));
            m10933r().add(ProfileLikeLouFengFragment2.f31370k.m8242a());
            m10933r().add(ProfileLikePrivatePhotoFragment.f31391j.m8208a());
            return;
        }
        m10933r().add(ProfileBuyShortVideoFragment.m8273t());
        m10933r().add(ProfileBuyLongVideoFragment.m8295t());
        m10933r().add(ProfileBuyLouFengFragment2.f31356j.m8286a());
        m10933r().add(ProfileBuyPrivatePhotoFragment.f31358j.m8280a());
    }

    @Override // com.niming.weipa.p298ui.discovered.fragment.BaseCustomLabFragment
    /* renamed from: t */
    public void mo8218t() {
        Bundle arguments = getArguments();
        boolean z = true;
        if (arguments != null) {
            z = arguments.getBoolean("isLike", true);
        }
        this.f31389k = z;
    }

    @Override // com.niming.weipa.p298ui.discovered.fragment.BaseCustomLabFragment
    @NotNull
    /* renamed from: u */
    public List<String> mo8217u() {
        if (this.f31389k) {
            String str = "";
            String str2 = "";
            String str3 = "";
            String str4 = "";
            String str5 = "";
            UserInfo2 userInfo2 = m11487m();
            Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
            if (userInfo2.getLike_short_count() != 0) {
                StringBuilder sb = new StringBuilder();
                sb.append('(');
                UserInfo2 userInfo22 = m11487m();
                Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
                sb.append(userInfo22.getLike_short_count());
                sb.append(')');
                str = sb.toString();
            }
            UserInfo2 userInfo23 = m11487m();
            Intrinsics.checkExpressionValueIsNotNull(userInfo23, "userInfo2");
            if (userInfo23.getLike_long_count() != 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append('(');
                UserInfo2 userInfo24 = m11487m();
                Intrinsics.checkExpressionValueIsNotNull(userInfo24, "userInfo2");
                sb2.append(userInfo24.getLike_long_count());
                sb2.append(')');
                str2 = sb2.toString();
            }
            UserInfo2 userInfo25 = m11487m();
            Intrinsics.checkExpressionValueIsNotNull(userInfo25, "userInfo2");
            if (userInfo25.getLike_tag_count() != 0) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append('(');
                UserInfo2 userInfo26 = m11487m();
                Intrinsics.checkExpressionValueIsNotNull(userInfo26, "userInfo2");
                sb3.append(userInfo26.getLike_tag_count());
                sb3.append(')');
                str3 = sb3.toString();
            }
            UserInfo2 userInfo27 = m11487m();
            Intrinsics.checkExpressionValueIsNotNull(userInfo27, "userInfo2");
            if (userInfo27.getLike_floor_count() != 0) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append('(');
                UserInfo2 userInfo28 = m11487m();
                Intrinsics.checkExpressionValueIsNotNull(userInfo28, "userInfo2");
                sb4.append(userInfo28.getLike_floor_count());
                sb4.append(')');
                str4 = sb4.toString();
            }
            UserInfo2 userInfo29 = m11487m();
            Intrinsics.checkExpressionValueIsNotNull(userInfo29, "userInfo2");
            if (userInfo29.getLike_image_count() != 0) {
                StringBuilder sb5 = new StringBuilder();
                sb5.append('(');
                UserInfo2 userInfo210 = m11487m();
                Intrinsics.checkExpressionValueIsNotNull(userInfo210, "userInfo2");
                sb5.append(userInfo210.getLike_image_count());
                sb5.append(')');
                str5 = sb5.toString();
            }
            return CommonExt.m6539a("小视频" + str, "影片" + str2, "标签" + str3, "约啪" + str4, "私照" + str5);
        }
        String str6 = "";
        String str7 = "";
        String str8 = "";
        String str9 = "";
        UserInfo2 userInfo211 = m11487m();
        Intrinsics.checkExpressionValueIsNotNull(userInfo211, "userInfo2");
        if (userInfo211.getBuy_short_count() != 0) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append('(');
            UserInfo2 userInfo212 = m11487m();
            Intrinsics.checkExpressionValueIsNotNull(userInfo212, "userInfo2");
            sb6.append(userInfo212.getBuy_short_count());
            sb6.append(')');
            str6 = sb6.toString();
        }
        UserInfo2 userInfo213 = m11487m();
        Intrinsics.checkExpressionValueIsNotNull(userInfo213, "userInfo2");
        if (userInfo213.getBuy_long_count() != 0) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append('(');
            UserInfo2 userInfo214 = m11487m();
            Intrinsics.checkExpressionValueIsNotNull(userInfo214, "userInfo2");
            sb7.append(userInfo214.getBuy_long_count());
            sb7.append(')');
            str7 = sb7.toString();
        }
        UserInfo2 userInfo215 = m11487m();
        Intrinsics.checkExpressionValueIsNotNull(userInfo215, "userInfo2");
        if (userInfo215.getBuy_floor_count() != 0) {
            StringBuilder sb8 = new StringBuilder();
            sb8.append('(');
            UserInfo2 userInfo216 = m11487m();
            Intrinsics.checkExpressionValueIsNotNull(userInfo216, "userInfo2");
            sb8.append(userInfo216.getBuy_floor_count());
            sb8.append(')');
            str8 = sb8.toString();
        }
        UserInfo2 userInfo217 = m11487m();
        Intrinsics.checkExpressionValueIsNotNull(userInfo217, "userInfo2");
        if (userInfo217.getBuy_image_count() != 0) {
            StringBuilder sb9 = new StringBuilder();
            sb9.append('(');
            UserInfo2 userInfo218 = m11487m();
            Intrinsics.checkExpressionValueIsNotNull(userInfo218, "userInfo2");
            sb9.append(userInfo218.getBuy_image_count());
            sb9.append(')');
            str9 = sb9.toString();
        }
        return CommonExt.m6539a("小视频" + str6, "影片" + str7, "约啪" + str8, "私照" + str9);
    }
}

package com.niming.weipa.ui.profile;

import android.os.Bundle;
import android.view.View;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.utils.j;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileLikeOrUnLockFragment2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/niming/weipa/ui/profile/ProfileLikeOrUnLockFragment2;", "Lcom/niming/weipa/ui/discovered/fragment/BaseCustomLabFragment;", "()V", "isLike", "", "()Z", "setLike", "(Z)V", "initBundle", "", "initFragment", "initTabTitle", "", "", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class k extends com.niming.weipa.ui.discovered.b.a {
    public static final a G0 = new a(null);
    private boolean E0 = true;
    private HashMap F0;

    /* compiled from: ProfileLikeOrUnLockFragment2.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final k a(boolean z) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("isLike", z);
            k kVar = new k();
            kVar.setArguments(bundle);
            return kVar;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // com.niming.weipa.ui.discovered.b.a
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

    public final void c(boolean z) {
        this.E0 = z;
    }

    @Override // com.niming.weipa.ui.discovered.b.a, com.niming.weipa.base.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        t();
    }

    @Override // com.niming.weipa.ui.discovered.b.a
    public void t() {
        HashMap hashMap = this.F0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.weipa.ui.discovered.b.a
    public void v() {
        Bundle arguments = getArguments();
        boolean z = true;
        if (arguments != null) {
            z = arguments.getBoolean("isLike", true);
        }
        this.E0 = z;
    }

    @Override // com.niming.weipa.ui.discovered.b.a
    public void w() {
        if (this.E0) {
            u().add(m.x());
            u().add(h.z());
            u().add(g.E0.a(true));
            u().add(i.K0.a());
            u().add(l.H0.a());
            return;
        }
        u().add(f.x());
        u().add(b.z());
        u().add(d.M0.a());
        u().add(e.H0.a());
    }

    @Override // com.niming.weipa.ui.discovered.b.a
    @NotNull
    public List<String> x() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8 = "";
        if (this.E0) {
            UserInfo2 userInfo2 = n();
            Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
            if (userInfo2.getLike_short_count() != 0) {
                StringBuilder sb = new StringBuilder();
                sb.append('(');
                UserInfo2 userInfo22 = n();
                Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
                sb.append(userInfo22.getLike_short_count());
                sb.append(')');
                str4 = sb.toString();
            } else {
                str4 = str8;
            }
            UserInfo2 userInfo23 = n();
            Intrinsics.checkExpressionValueIsNotNull(userInfo23, "userInfo2");
            if (userInfo23.getLike_long_count() != 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append('(');
                UserInfo2 userInfo24 = n();
                Intrinsics.checkExpressionValueIsNotNull(userInfo24, "userInfo2");
                sb2.append(userInfo24.getLike_long_count());
                sb2.append(')');
                str5 = sb2.toString();
            } else {
                str5 = str8;
            }
            UserInfo2 userInfo25 = n();
            Intrinsics.checkExpressionValueIsNotNull(userInfo25, "userInfo2");
            if (userInfo25.getLike_tag_count() != 0) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append('(');
                UserInfo2 userInfo26 = n();
                Intrinsics.checkExpressionValueIsNotNull(userInfo26, "userInfo2");
                sb3.append(userInfo26.getLike_tag_count());
                sb3.append(')');
                str6 = sb3.toString();
            } else {
                str6 = str8;
            }
            UserInfo2 userInfo27 = n();
            Intrinsics.checkExpressionValueIsNotNull(userInfo27, "userInfo2");
            if (userInfo27.getLike_floor_count() != 0) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append('(');
                UserInfo2 userInfo28 = n();
                Intrinsics.checkExpressionValueIsNotNull(userInfo28, "userInfo2");
                sb4.append(userInfo28.getLike_floor_count());
                sb4.append(')');
                str7 = sb4.toString();
            } else {
                str7 = str8;
            }
            UserInfo2 userInfo29 = n();
            Intrinsics.checkExpressionValueIsNotNull(userInfo29, "userInfo2");
            if (userInfo29.getLike_image_count() != 0) {
                StringBuilder sb5 = new StringBuilder();
                sb5.append('(');
                UserInfo2 userInfo210 = n();
                Intrinsics.checkExpressionValueIsNotNull(userInfo210, "userInfo2");
                sb5.append(userInfo210.getLike_image_count());
                sb5.append(')');
                str8 = sb5.toString();
            }
            return j.a("小视频" + str4, "影片" + str5, "标签" + str6, "约啪" + str7, "私照" + str8);
        }
        UserInfo2 userInfo211 = n();
        Intrinsics.checkExpressionValueIsNotNull(userInfo211, "userInfo2");
        if (userInfo211.getBuy_short_count() != 0) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append('(');
            UserInfo2 userInfo212 = n();
            Intrinsics.checkExpressionValueIsNotNull(userInfo212, "userInfo2");
            sb6.append(userInfo212.getBuy_short_count());
            sb6.append(')');
            str = sb6.toString();
        } else {
            str = str8;
        }
        UserInfo2 userInfo213 = n();
        Intrinsics.checkExpressionValueIsNotNull(userInfo213, "userInfo2");
        if (userInfo213.getBuy_long_count() != 0) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append('(');
            UserInfo2 userInfo214 = n();
            Intrinsics.checkExpressionValueIsNotNull(userInfo214, "userInfo2");
            sb7.append(userInfo214.getBuy_long_count());
            sb7.append(')');
            str2 = sb7.toString();
        } else {
            str2 = str8;
        }
        UserInfo2 userInfo215 = n();
        Intrinsics.checkExpressionValueIsNotNull(userInfo215, "userInfo2");
        if (userInfo215.getBuy_floor_count() != 0) {
            StringBuilder sb8 = new StringBuilder();
            sb8.append('(');
            UserInfo2 userInfo216 = n();
            Intrinsics.checkExpressionValueIsNotNull(userInfo216, "userInfo2");
            sb8.append(userInfo216.getBuy_floor_count());
            sb8.append(')');
            str3 = sb8.toString();
        } else {
            str3 = str8;
        }
        UserInfo2 userInfo217 = n();
        Intrinsics.checkExpressionValueIsNotNull(userInfo217, "userInfo2");
        if (userInfo217.getBuy_image_count() != 0) {
            StringBuilder sb9 = new StringBuilder();
            sb9.append('(');
            UserInfo2 userInfo218 = n();
            Intrinsics.checkExpressionValueIsNotNull(userInfo218, "userInfo2");
            sb9.append(userInfo218.getBuy_image_count());
            sb9.append(')');
            str8 = sb9.toString();
        }
        return j.a("小视频" + str, "影片" + str2, "约啪" + str3, "私照" + str8);
    }

    public final boolean y() {
        return this.E0;
    }
}

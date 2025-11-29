package com.hex.wanshiwu.v2.nidongde.loufeng;

import android.content.Context;
import android.content.Intent;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.videolist.NiDongDeListActivity;
import com.lody.virtual.server.p371pm.VUserManagerService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LouFengActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.loufeng.LouFengActivity */
/* loaded from: classes2.dex */
public final class LouFengActivity extends SingleFragmentActivity<LouFengFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public String f30414t;

    /* renamed from: u */
    public String f30415u;

    /* compiled from: LouFengActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.loufeng.LouFengActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final Intent m12652a(@NotNull Context context, @NotNull String title, @NotNull String id) {
            Intrinsics.m3923c(context, "context");
            Intrinsics.m3923c(title, "title");
            Intrinsics.m3923c(id, "id");
            Intent intent = new Intent(context, LouFengActivity.class);
            intent.putExtra(NiDongDeListActivity.TITLE, title);
            intent.putExtra(VUserManagerService.ATTR_ID, id);
            return intent;
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent newIntent(@NotNull Context context, @NotNull String str, @NotNull String str2) {
        return Companion.m12652a(context, str, str2);
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        super.mo9243l();
        String stringExtra = getIntent().getStringExtra(NiDongDeListActivity.TITLE);
        Intrinsics.m3934a((Object) stringExtra);
        this.f30414t = stringExtra;
        String stringExtra2 = getIntent().getStringExtra(VUserManagerService.ATTR_ID);
        Intrinsics.m3934a((Object) stringExtra2);
        this.f30415u = stringExtra2;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public LouFengFragment createFragment() {
        LouFengFragment.Companion companion = LouFengFragment.f30416da;
        String str = this.f30414t;
        if (str != null) {
            String str2 = this.f30415u;
            if (str2 != null) {
                return companion.m12643a(str, str2);
            }
            Intrinsics.m3918f(VUserManagerService.ATTR_ID);
            throw null;
        }
        Intrinsics.m3918f(NiDongDeListActivity.TITLE);
        throw null;
    }
}

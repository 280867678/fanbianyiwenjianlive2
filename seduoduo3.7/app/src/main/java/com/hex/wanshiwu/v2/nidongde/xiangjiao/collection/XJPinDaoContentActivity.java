package com.hex.wanshiwu.v2.nidongde.xiangjiao.collection;

import android.content.Context;
import android.content.Intent;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: XJPinDaoContentActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.collection.XJPinDaoContentActivity */
/* loaded from: classes2.dex */
public final class XJPinDaoContentActivity extends SingleFragmentActivity<XJPinDaoContentFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull

    /* renamed from: t */
    public String f31741t = "";

    /* compiled from: XJPinDaoContentActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.collection.XJPinDaoContentActivity$Companion */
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
        public final Intent m10317a(@NotNull Context context, @NotNull String spid) {
            Intrinsics.m3923c(context, "context");
            Intrinsics.m3923c(spid, "spid");
            Intent intent = new Intent(context, XJPinDaoContentActivity.class);
            intent.putExtra("XJ_PIN_DAO_ID_KEY", spid);
            return intent;
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent newIntent(@NotNull Context context, @NotNull String str) {
        return Companion.m10317a(context, str);
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        super.mo9243l();
        String stringExtra = getIntent().getStringExtra("XJ_PIN_DAO_ID_KEY");
        Intrinsics.m3934a((Object) stringExtra);
        this.f31741t = stringExtra;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public XJPinDaoContentFragment createFragment() {
        return XJPinDaoContentFragment.f31742fa.m10307a(this.f31741t);
    }
}

package com.hex.wanshiwu.v2.share;

import android.content.Context;
import android.content.Intent;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShareActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.share.ShareActivity */
/* loaded from: classes2.dex */
public final class ShareActivity extends SingleFragmentActivity<ShareFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* compiled from: ShareActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.share.ShareActivity$Companion */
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
        public final Intent m8969a(@NotNull Context context) {
            Intrinsics.m3923c(context, "context");
            return new Intent(context, ShareActivity.class);
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent newIntent(@NotNull Context context) {
        return Companion.m8969a(context);
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public ShareFragment createFragment() {
        return ShareFragment.f32272da.m8950a();
    }
}

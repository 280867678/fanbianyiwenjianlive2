package com.hex.wanshiwu.v2.nidongde.cartoon.chapter;

import android.content.Context;
import android.content.Intent;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.videolist.NiDongDeListActivity;
import com.lody.virtual.server.p371pm.VUserManagerService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CartoonChapterActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.cartoon.chapter.CartoonChapterActivity */
/* loaded from: classes2.dex */
public final class CartoonChapterActivity extends SingleFragmentActivity<CartoonChapterFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public String f29523t;

    /* renamed from: u */
    public String f29524u;

    /* compiled from: CartoonChapterActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.cartoon.chapter.CartoonChapterActivity$Companion */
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
        public final Intent m13961a(@NotNull Context context, @NotNull String title, @NotNull String id) {
            Intrinsics.m3923c(context, "context");
            Intrinsics.m3923c(title, "title");
            Intrinsics.m3923c(id, "id");
            Intent intent = new Intent(context, CartoonChapterActivity.class);
            intent.putExtra(VUserManagerService.ATTR_ID, id);
            intent.putExtra(NiDongDeListActivity.TITLE, title);
            return intent;
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent newIntent(@NotNull Context context, @NotNull String str, @NotNull String str2) {
        return Companion.m13961a(context, str, str2);
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        super.mo9243l();
        String stringExtra = getIntent().getStringExtra(VUserManagerService.ATTR_ID);
        Intrinsics.m3934a((Object) stringExtra);
        this.f29523t = stringExtra;
        String stringExtra2 = getIntent().getStringExtra(NiDongDeListActivity.TITLE);
        Intrinsics.m3934a((Object) stringExtra2);
        this.f29524u = stringExtra2;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public CartoonChapterFragment createFragment() {
        CartoonChapterFragment.Companion companion = CartoonChapterFragment.f29525da;
        String str = this.f29523t;
        if (str != null) {
            String str2 = this.f29524u;
            if (str2 != null) {
                return companion.m13952a(str, str2);
            }
            Intrinsics.m3918f(NiDongDeListActivity.TITLE);
            throw null;
        }
        Intrinsics.m3918f(VUserManagerService.ATTR_ID);
        throw null;
    }
}

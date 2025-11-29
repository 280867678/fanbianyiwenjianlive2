package com.hex.wanshiwu.v2.nidongde.maomi.collection;

import android.content.Context;
import android.content.Intent;
import com.hex.wanshiwu.v2.core.component.AbsBottomNavigationWithToolBarActivity;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.videolist.NiDongDeListActivity;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MMCollectionDetailActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.maomi.collection.MMCollectionDetailActivity */
/* loaded from: classes2.dex */
public final class MMCollectionDetailActivity extends SingleFragmentActivity<MMCollectionContentFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public String f30988t;

    /* renamed from: u */
    public String f30989u;

    /* compiled from: MMCollectionDetailActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.maomi.collection.MMCollectionDetailActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m11936a(@NotNull Context context, @NotNull String collectionId, @NotNull String title) {
            Intrinsics.m3923c(context, "context");
            Intrinsics.m3923c(collectionId, "collectionId");
            Intrinsics.m3923c(title, "title");
            Intent intent = new Intent(context, MMCollectionDetailActivity.class);
            intent.putExtra("key_mm_collection_id", collectionId);
            intent.putExtra(AbsBottomNavigationWithToolBarActivity.KEY_TOOLBAR_TITLE, title);
            return intent;
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        super.mo9243l();
        String stringExtra = getIntent().getStringExtra("key_mm_collection_id");
        Intrinsics.m3934a((Object) stringExtra);
        this.f30988t = stringExtra;
        String stringExtra2 = getIntent().getStringExtra(AbsBottomNavigationWithToolBarActivity.KEY_TOOLBAR_TITLE);
        Intrinsics.m3934a((Object) stringExtra2);
        this.f30989u = stringExtra2;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public MMCollectionContentFragment createFragment() {
        MMCollectionContentFragment.Companion companion = MMCollectionContentFragment.f30981fa;
        String str = this.f30988t;
        if (str != null) {
            String str2 = this.f30989u;
            if (str2 != null) {
                return companion.m11942a(str, str2);
            }
            Intrinsics.m3918f(NiDongDeListActivity.TITLE);
            throw null;
        }
        Intrinsics.m3918f("collectionId");
        throw null;
    }
}

package com.hex.wanshiwu.v2.nidongde.image;

import android.content.Context;
import android.content.Intent;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.videolist.NiDongDeListActivity;
import com.lody.virtual.server.p371pm.VUserManagerService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImageListActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.image.ImageListActivity */
/* loaded from: classes2.dex */
public final class ImageListActivity extends SingleFragmentActivity<ImageListFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public String f29979t;

    /* renamed from: u */
    public String f29980u;

    /* renamed from: v */
    public String f29981v;

    /* compiled from: ImageListActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.image.ImageListActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public static /* synthetic */ Intent m13290a(Companion companion, Context context, String str, String str2, String str3, int i, Object obj) {
            if ((i & 8) != 0) {
                str3 = "";
            }
            return companion.m13291a(context, str, str2, str3);
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final Intent m13291a(@NotNull Context context, @NotNull String title, @NotNull String id, @NotNull String contents) {
            Intrinsics.m3923c(context, "context");
            Intrinsics.m3923c(title, "title");
            Intrinsics.m3923c(id, "id");
            Intrinsics.m3923c(contents, "contents");
            Intent intent = new Intent(context, ImageListActivity.class);
            intent.putExtra(VUserManagerService.ATTR_ID, id);
            intent.putExtra(NiDongDeListActivity.TITLE, title);
            intent.putExtra("image_contents", contents);
            return intent;
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent newIntent(@NotNull Context context, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        return Companion.m13291a(context, str, str2, str3);
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        super.mo9243l();
        String stringExtra = getIntent().getStringExtra(VUserManagerService.ATTR_ID);
        Intrinsics.m3934a((Object) stringExtra);
        this.f29979t = stringExtra;
        String stringExtra2 = getIntent().getStringExtra(NiDongDeListActivity.TITLE);
        Intrinsics.m3934a((Object) stringExtra2);
        this.f29980u = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("image_contents");
        Intrinsics.m3934a((Object) stringExtra3);
        this.f29981v = stringExtra3;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public ImageListFragment createFragment() {
        ImageListFragment.Companion companion = ImageListFragment.f29983da;
        String str = this.f29979t;
        if (str != null) {
            String str2 = this.f29980u;
            if (str2 != null) {
                String str3 = this.f29981v;
                if (str3 != null) {
                    return companion.m13280a(str, str2, str3);
                }
                Intrinsics.m3918f("contents");
                throw null;
            }
            Intrinsics.m3918f(NiDongDeListActivity.TITLE);
            throw null;
        }
        Intrinsics.m3918f(VUserManagerService.ATTR_ID);
        throw null;
    }
}

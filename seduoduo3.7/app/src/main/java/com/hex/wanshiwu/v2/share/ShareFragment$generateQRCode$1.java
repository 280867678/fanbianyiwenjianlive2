package com.hex.wanshiwu.v2.share;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.github.sumimakito.awesomeqr.RenderResult;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ShareFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.share.ShareFragment$generateQRCode$1 */
/* loaded from: classes2.dex */
public final class ShareFragment$generateQRCode$1 extends Lambda implements Function1<RenderResult, Unit> {
    public final /* synthetic */ ShareFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareFragment$generateQRCode$1(ShareFragment shareFragment) {
        super(1);
        this.this$0 = shareFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo238a(RenderResult renderResult) {
        m8952a(renderResult);
        return Unit.f40224a;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void m8952a(@NotNull RenderResult result) {
        Bitmap bitmap;
        Intrinsics.m3923c(result, "result");
        if (result.m31322a() != null) {
            this.this$0.f32273ea = result.m31322a();
            View R = this.this$0.m38794R();
            View findViewById = R == null ? null : R.findViewById(C5413R.C5417id.uiQRCode);
            bitmap = this.this$0.f32273ea;
            ((ImageView) findViewById).setImageBitmap(bitmap);
        }
    }
}

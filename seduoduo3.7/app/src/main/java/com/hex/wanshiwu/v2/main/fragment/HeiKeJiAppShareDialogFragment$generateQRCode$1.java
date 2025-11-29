package com.hex.wanshiwu.v2.main.fragment;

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
/* compiled from: HeiKeJiAppShareDialogFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.main.fragment.HeiKeJiAppShareDialogFragment$generateQRCode$1 */
/* loaded from: classes2.dex */
public final class HeiKeJiAppShareDialogFragment$generateQRCode$1 extends Lambda implements Function1<RenderResult, Unit> {
    public final /* synthetic */ HeiKeJiAppShareDialogFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeiKeJiAppShareDialogFragment$generateQRCode$1(HeiKeJiAppShareDialogFragment heiKeJiAppShareDialogFragment) {
        super(1);
        this.this$0 = heiKeJiAppShareDialogFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo238a(RenderResult renderResult) {
        m14463a(renderResult);
        return Unit.f40224a;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void m14463a(@NotNull RenderResult result) {
        Intrinsics.m3923c(result, "result");
        if (result.m31322a() != null) {
            this.this$0.f29226ua = result.m31322a();
            View R = this.this$0.m38794R();
            View findViewById = R == null ? null : R.findViewById(C5413R.C5417id.qr_code);
            final HeiKeJiAppShareDialogFragment heiKeJiAppShareDialogFragment = this.this$0;
            ((ImageView) findViewById).post(new Runnable() { // from class: c.c.a.g.b.a.d
                @Override // java.lang.Runnable
                public final void run() {
                    HeiKeJiAppShareDialogFragment$generateQRCode$1.m14462a(HeiKeJiAppShareDialogFragment.this);
                }
            });
        }
    }

    /* renamed from: a */
    public static final void m14462a(HeiKeJiAppShareDialogFragment this$0) {
        Bitmap bitmap;
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        View findViewById = R == null ? null : R.findViewById(C5413R.C5417id.qr_code);
        bitmap = this$0.f29226ua;
        ((ImageView) findViewById).setImageBitmap(bitmap);
    }
}

package com.hex.wanshiwu.v2.share;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShareFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.share.ShareFragment$generateQRCode$2 */
/* loaded from: classes2.dex */
final class ShareFragment$generateQRCode$2 extends Lambda implements Function1<Exception, Unit> {

    /* renamed from: b */
    public static final ShareFragment$generateQRCode$2 f32276b = new ShareFragment$generateQRCode$2();

    public ShareFragment$generateQRCode$2() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo238a(Exception exc) {
        m8951a(exc);
        return Unit.f40224a;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void m8951a(@NotNull Exception exception) {
        Intrinsics.m3923c(exception, "exception");
        exception.printStackTrace();
    }
}

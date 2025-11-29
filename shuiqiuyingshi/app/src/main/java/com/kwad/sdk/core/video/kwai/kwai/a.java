package com.kwad.sdk.core.video.kwai.kwai;

import android.content.Context;
import com.kwad.sdk.core.report.i;
import java.util.List;

/* loaded from: classes6.dex */
public final class a extends com.kwad.sdk.core.report.b<c, b> {

    /* renamed from: a  reason: collision with root package name */
    private static a f3451a = new a();

    /* renamed from: b  reason: collision with root package name */
    private static volatile boolean f3452b = false;

    private a() {
    }

    public static void a(final String str, final String str2) {
        f3451a.a(new i<c>() { // from class: com.kwad.sdk.core.video.kwai.kwai.a.1
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.report.i
            /* renamed from: b */
            public c a() {
                return new c(str, str2);
            }
        });
    }

    private static b b(List<c> list) {
        return new b(list);
    }

    public static a d() {
        return f3451a;
    }

    @Override // com.kwad.sdk.core.report.b
    public final /* synthetic */ b a(List<c> list) {
        return b(list);
    }

    @Override // com.kwad.sdk.core.report.b
    public final void a(Context context, int i) {
        if (!f3452b) {
            super.a(context, i);
            f3452b = true;
        }
    }
}

package com.kwad.sdk.core.download.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import com.kwad.sdk.api.core.ICompletedRemoteView;
import com.kwad.sdk.api.core.RemoteViewBuilder;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private ICompletedRemoteView f3239a;

    private b(ICompletedRemoteView iCompletedRemoteView) {
        this.f3239a = iCompletedRemoteView;
    }

    public static b a(Context context) {
        return new b(RemoteViewBuilder.createCompletedView(context));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final RemoteViews a() {
        ICompletedRemoteView iCompletedRemoteView = this.f3239a;
        if (iCompletedRemoteView != null) {
            return iCompletedRemoteView.build();
        }
        return null;
    }

    public final void a(Bitmap bitmap) {
        ICompletedRemoteView iCompletedRemoteView = this.f3239a;
        if (iCompletedRemoteView != null) {
            iCompletedRemoteView.setIcon(bitmap);
        }
    }

    public final void a(String str) {
        ICompletedRemoteView iCompletedRemoteView = this.f3239a;
        if (iCompletedRemoteView != null) {
            iCompletedRemoteView.setName(str);
        }
    }

    public final void b(String str) {
        ICompletedRemoteView iCompletedRemoteView = this.f3239a;
        if (iCompletedRemoteView != null) {
            iCompletedRemoteView.setStatus(str);
        }
    }

    public final void c(String str) {
        ICompletedRemoteView iCompletedRemoteView = this.f3239a;
        if (iCompletedRemoteView != null) {
            iCompletedRemoteView.setSize(str);
        }
    }

    public final void d(String str) {
        ICompletedRemoteView iCompletedRemoteView = this.f3239a;
        if (iCompletedRemoteView != null) {
            iCompletedRemoteView.setInstallText(str);
        }
    }
}

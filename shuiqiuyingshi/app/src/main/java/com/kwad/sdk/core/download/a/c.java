package com.kwad.sdk.core.download.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import com.kwad.sdk.api.core.IProgressRemoteView;
import com.kwad.sdk.api.core.RemoteViewBuilder;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.kwai.d;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private IProgressRemoteView f3240a;

    private c(IProgressRemoteView iProgressRemoteView) {
        this.f3240a = iProgressRemoteView;
    }

    public static c a(Context context, int i, boolean z) {
        c cVar;
        try {
            cVar = ((d) ServiceProvider.a(d.class)).f() >= 3031000 ? new c(RemoteViewBuilder.createProgressView(context, i, z)) : new c(RemoteViewBuilder.createProgressView(context));
        } catch (Throwable th) {
            com.kwad.sdk.core.d.b.b(th);
            cVar = null;
        }
        if (cVar == null) {
            try {
                return new c(RemoteViewBuilder.createProgressView(context));
            } catch (Throwable th2) {
                com.kwad.sdk.core.d.b.b(th2);
                return cVar;
            }
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final RemoteViews a() {
        IProgressRemoteView iProgressRemoteView = this.f3240a;
        if (iProgressRemoteView != null) {
            return iProgressRemoteView.build();
        }
        return null;
    }

    public final void a(int i, int i2, boolean z) {
        IProgressRemoteView iProgressRemoteView = this.f3240a;
        if (iProgressRemoteView != null) {
            iProgressRemoteView.setProgress(100, i2, false);
        }
    }

    public final void a(Bitmap bitmap) {
        IProgressRemoteView iProgressRemoteView = this.f3240a;
        if (iProgressRemoteView != null) {
            iProgressRemoteView.setIcon(bitmap);
        }
    }

    public final void a(String str) {
        IProgressRemoteView iProgressRemoteView = this.f3240a;
        if (iProgressRemoteView != null) {
            iProgressRemoteView.setName(str);
        }
    }

    public final void a(boolean z) {
        try {
            IProgressRemoteView iProgressRemoteView = this.f3240a;
            if (iProgressRemoteView == null) {
                return;
            }
            iProgressRemoteView.setControlBtnPaused(z);
        } catch (Throwable th) {
            com.kwad.sdk.core.d.b.b(th);
        }
    }

    public final void b(String str) {
        IProgressRemoteView iProgressRemoteView = this.f3240a;
        if (iProgressRemoteView != null) {
            iProgressRemoteView.setStatus(str);
        }
    }

    public final void c(String str) {
        IProgressRemoteView iProgressRemoteView = this.f3240a;
        if (iProgressRemoteView != null) {
            iProgressRemoteView.setSize(str);
        }
    }

    public final void d(String str) {
        IProgressRemoteView iProgressRemoteView = this.f3240a;
        if (iProgressRemoteView != null) {
            iProgressRemoteView.setPercentNum(str);
        }
    }
}

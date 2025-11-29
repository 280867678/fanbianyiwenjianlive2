package com.seven.movie.splash.mvp.presenter.startuptask;

import android.content.DialogInterface;
import android.content.DialogInterface.OnClickListener;
import com.seven.movie.splash.mvp.presenter.startuptask.CheckPermissionTask.AnonymousClass1;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$CheckPermissionTask$1$xZh3hGmA6BmxdLXfmvmlZLH7KSI implements OnClickListener {
    private final /* synthetic */ AnonymousClass1 f$0;

    public /* synthetic */ -$$Lambda$CheckPermissionTask$1$xZh3hGmA6BmxdLXfmvmlZLH7KSI(AnonymousClass1 anonymousClass1) {
        this.f$0 = anonymousClass1;
    }

    public final void onClick(DialogInterface dialogInterface, int i) {
        this.f$0.lambda$onRequestPermissionFailure$0$CheckPermissionTask$1(dialogInterface, i);
    }
}

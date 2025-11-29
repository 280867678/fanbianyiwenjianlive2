package com.seven.movie.splash.mvp.presenter.startuptask;

import android.content.DialogInterface;
import android.content.DialogInterface.OnClickListener;
import com.seven.movie.splash.mvp.presenter.startuptask.CheckPhoneTask.AnonymousClass1;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$CheckPhoneTask$1$573O53rnaerumBfKrZ67R1GsuAc implements OnClickListener {
    private final /* synthetic */ AnonymousClass1 f$0;

    public /* synthetic */ -$$Lambda$CheckPhoneTask$1$573O53rnaerumBfKrZ67R1GsuAc(AnonymousClass1 anonymousClass1) {
        this.f$0 = anonymousClass1;
    }

    public final void onClick(DialogInterface dialogInterface, int i) {
        this.f$0.lambda$onRequestPermissionFailure$0$CheckPhoneTask$1(dialogInterface, i);
    }
}

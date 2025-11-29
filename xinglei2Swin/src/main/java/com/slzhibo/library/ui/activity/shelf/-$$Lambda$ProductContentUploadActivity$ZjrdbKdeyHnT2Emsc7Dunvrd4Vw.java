package com.slzhibo.library.ui.activity.shelf;

import android.net.Uri;
import com.slzhibo.library.model.HJProductContentEntity;
import io.reactivex.functions.Consumer;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$ProductContentUploadActivity$ZjrdbKdeyHnT2Emsc7Dunvrd4Vw implements Consumer {
    private final /* synthetic */ ProductContentUploadActivity f$0;
    private final /* synthetic */ Uri f$1;

    public /* synthetic */ -$$Lambda$ProductContentUploadActivity$ZjrdbKdeyHnT2Emsc7Dunvrd4Vw(ProductContentUploadActivity productContentUploadActivity, Uri uri) {
        this.f$0 = productContentUploadActivity;
        this.f$1 = uri;
    }

    public final void accept(Object obj) {
        this.f$0.lambda$onActivityResult$2$ProductContentUploadActivity(this.f$1, (HJProductContentEntity) obj);
    }
}

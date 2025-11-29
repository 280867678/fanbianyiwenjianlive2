package com.slzhibo.library.ui.presenter;

import com.slzhibo.library.model.UploadFileEntity;
import io.reactivex.functions.Function;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$ReportLivePresenter$EgeTUqVmWL0hg71pNkVKswyT74A implements Function {
    private final /* synthetic */ ReportLivePresenter f$0;
    private final /* synthetic */ String f$1;
    private final /* synthetic */ String f$2;
    private final /* synthetic */ String f$3;
    private final /* synthetic */ String f$4;

    public /* synthetic */ -$$Lambda$ReportLivePresenter$EgeTUqVmWL0hg71pNkVKswyT74A(ReportLivePresenter reportLivePresenter, String str, String str2, String str3, String str4) {
        this.f$0 = reportLivePresenter;
        this.f$1 = str;
        this.f$2 = str2;
        this.f$3 = str3;
        this.f$4 = str4;
    }

    public final Object apply(Object obj) {
        return this.f$0.lambda$submitReport$0$ReportLivePresenter(this.f$1, this.f$2, this.f$3, this.f$4, (UploadFileEntity) obj);
    }
}

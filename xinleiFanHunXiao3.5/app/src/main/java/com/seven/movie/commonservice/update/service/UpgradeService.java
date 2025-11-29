package com.seven.movie.commonservice.update.service;

import android.app.Activity;
import android.content.Context;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.BizService;
import com.seven.movie.commonservice.dialog.service.NormalListener;

/* loaded from: classes10.dex */
public interface UpgradeService extends BizService {
    void checkInternalLibrary(BizCallback<Boolean> bizCallback);

    void openUpgradeOfficeWebsite(Activity activity);

    void upgradeRes(BizCallback<String> bizCallback);

    void upgradeView(boolean z, NormalListener normalListener);

    void upgradeViewForErrorInfo(Context context, NormalListener normalListener);
}

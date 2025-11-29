package com.seven.movie.commonservice.update.service;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.seven.movie.commonservice.common.BizService;
import com.seven.movie.commonservice.dialog.service.NormalListener;
import com.seven.movie.commonservice.systemsetting.bean.ChannelErrorInfo;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;

/* loaded from: classes10.dex */
public interface UpdateService extends BizService {
    boolean isUpdate(String str, String str2);

    void openUpgradeOfficeWebsite(Activity activity);

    void setProgress(int i);

    void upgradeView(Context context, ChannelErrorInfo channelErrorInfo, NormalListener normalListener);

    void upgradeView(Context context, ChannelInfop channelInfop, View.OnClickListener onClickListener);

    void upgradeView(Context context, ChannelInfop channelInfop, NormalListener normalListener);
}

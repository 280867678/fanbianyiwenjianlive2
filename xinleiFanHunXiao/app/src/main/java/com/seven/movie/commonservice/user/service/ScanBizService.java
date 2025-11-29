package com.seven.movie.commonservice.user.service;

import android.app.Activity;
import com.seven.movie.commonservice.common.BizService;
import com.seven.movie.commonservice.user.listener.LoadDialogListener;

/* loaded from: classes10.dex */
public interface ScanBizService extends BizService {
    void identifyInfo(String str, boolean z, Activity activity, LoadDialogListener loadDialogListener);
}

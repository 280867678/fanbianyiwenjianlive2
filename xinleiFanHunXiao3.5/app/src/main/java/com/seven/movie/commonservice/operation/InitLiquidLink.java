package com.seven.movie.commonservice.operation;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import com.common.use.util.ArrayUtils;
import com.p054pm.liquidlink.LiquidLink;
import com.seven.movie.commonservice.net.transfer.ServiceTransfer;
import java.util.List;

/* loaded from: classes10.dex */
public class InitLiquidLink {
    public void init(Context context) {
        initLiquidLink(context);
    }

    private void initLiquidLink(Context context) {
        if (isMainProcess(context)) {
            LiquidLink.initDcc(context, ServiceTransfer.getInstance().appKey());
            LiquidLink.setDebug(true);
        }
    }

    private boolean isMainProcess(Context context) {
        int myPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (ArrayUtils.isEmpty(runningAppProcesses)) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == myPid) {
                return context.getApplicationInfo().packageName.equals(runningAppProcessInfo.processName);
            }
        }
        return false;
    }
}

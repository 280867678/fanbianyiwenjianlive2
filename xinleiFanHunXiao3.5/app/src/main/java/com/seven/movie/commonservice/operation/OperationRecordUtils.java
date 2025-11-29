package com.seven.movie.commonservice.operation;

import com.common.use.util.StringUtils;
import com.p054pm.liquidlink.LiquidLink;
import com.seven.movie.commonservice.cache.session.SessionManager;

/* loaded from: classes10.dex */
public class OperationRecordUtils {
    private static final int EFFECT_POINT_DEFAULT = 1;
    private static final String EFFECT_POINT_RECORD_ONCE = "effect_point_record_once";
    private static OperationRecordUtils instance;

    private OperationRecordUtils() {
    }

    public static OperationRecordUtils getInstance() {
        if (instance == null) {
            instance = new OperationRecordUtils();
        }
        return instance;
    }

    public void record(String str) {
        if (!StringUtils.isEmpty(str)) {
            if (str.equals(RecordConstant.EFFECT_ID_SU_S)) {
                reportRegister();
            } else {
                LiquidLink.reportEffectPoint(str, 1L);
            }
        }
    }

    public void recordOnce(String str) {
        if (!StringUtils.isEmpty(str)) {
            String str2 = "effect_point_record_once_" + str;
            if (!StringUtils.isNotEmpty(SessionManager.getDefault().getApiCache(str2))) {
                record(str);
                SessionManager.getDefault().putApiCache(str2, "1");
            }
        }
    }

    public void reportRegister() {
        LiquidLink.reportRegister();
    }
}

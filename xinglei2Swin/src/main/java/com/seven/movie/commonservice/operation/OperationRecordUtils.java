package com.seven.movie.commonservice.operation;

import com.common.use.util.StringUtils;
import com.pm.liquidlink.LiquidLink;
import com.seven.movie.commonservice.cache.session.SessionManager;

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
                LiquidLink.reportEffectPoint(str, 1);
            }
        }
    }

    public void recordOnce(String str) {
        if (!StringUtils.isEmpty(str)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("effect_point_record_once_");
            stringBuilder.append(str);
            String stringBuilder2 = stringBuilder.toString();
            if (!StringUtils.isNotEmpty(SessionManager.getDefault().getApiCache(stringBuilder2))) {
                record(str);
                SessionManager.getDefault().putApiCache(stringBuilder2, "1");
            }
        }
    }

    public void reportRegister() {
        LiquidLink.reportRegister();
    }
}

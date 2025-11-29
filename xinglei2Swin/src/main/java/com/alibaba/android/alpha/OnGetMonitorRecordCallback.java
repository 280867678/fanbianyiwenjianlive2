package com.alibaba.android.alpha;

import java.util.Map;

public interface OnGetMonitorRecordCallback {
    void onGetProjectExecuteTime(long j);

    void onGetTaskExecuteRecord(Map<String, Long> map);
}

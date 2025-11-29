package com.amazonaws.services.p054s3.internal;

import java.util.Date;

/* renamed from: com.amazonaws.services.s3.internal.ObjectExpirationResult */
public interface ObjectExpirationResult {
    void setExpirationTime(Date date);

    void setExpirationTimeRuleId(String str);
}

package com.amazonaws.services.p054s3.internal;

import java.util.Date;

/* renamed from: com.amazonaws.services.s3.internal.ObjectRestoreResult */
public interface ObjectRestoreResult {
    void setOngoingRestore(boolean z);

    void setRestoreExpirationTime(Date date);
}

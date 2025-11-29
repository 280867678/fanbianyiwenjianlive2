package com.amazonaws.services.s3.internal;

import java.util.Date;

/* loaded from: classes.dex */
public interface ObjectRestoreResult {
    void setOngoingRestore(boolean z);

    void setRestoreExpirationTime(Date date);
}

package com.amazonaws.mobileconnectors.s3.transferutility;

import com.tomatolive.library.utils.DateUtils;
import java.io.Serializable;

/* loaded from: classes.dex */
public class TransferUtilityOptions implements Serializable {
    private static final long serialVersionUID = 1;
    @Deprecated
    private long transferServiceCheckTimeInterval = getDefaultCheckTimeInterval();
    private int transferThreadPoolSize = getDefaultThreadPoolSize();

    @Deprecated
    static long getDefaultCheckTimeInterval() {
        return DateUtils.ONE_MINUTE_MILLIONS;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getDefaultThreadPoolSize() {
        return (Runtime.getRuntime().availableProcessors() + 1) * 2;
    }

    @Deprecated
    public long getTransferServiceCheckTimeInterval() {
        return this.transferServiceCheckTimeInterval;
    }

    public int getTransferThreadPoolSize() {
        return this.transferThreadPoolSize;
    }

    @Deprecated
    public void setTransferServiceCheckTimeInterval(long j) {
    }

    public void setTransferThreadPoolSize(int i) {
        if (i < 0) {
            this.transferThreadPoolSize = getDefaultThreadPoolSize();
        } else {
            this.transferThreadPoolSize = i;
        }
    }
}

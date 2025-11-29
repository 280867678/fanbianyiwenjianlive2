package tencent.p712w6;

import java.io.IOException;

/* renamed from: tencent.w6.l */
/* loaded from: classes.dex */
public final class DataSourceException extends IOException {
    public final int reason;

    public DataSourceException(int i) {
        this.reason = i;
    }
}

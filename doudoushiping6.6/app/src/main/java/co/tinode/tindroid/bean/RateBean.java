package co.tinode.tindroid.bean;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class RateBean implements Serializable {
    public String rate;
    public long sourceId;
    public long targetId;

    public String getRate() {
        return this.rate;
    }

    public long getSourceId() {
        return this.sourceId;
    }

    public long getTargetId() {
        return this.targetId;
    }

    public void setRate(String str) {
        this.rate = str;
    }

    public void setSourceId(long j) {
        this.sourceId = j;
    }

    public void setTargetId(long j) {
        this.targetId = j;
    }
}

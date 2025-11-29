package com.tencent.cos.xml.model.tag.eventstreaming;

/* loaded from: classes2.dex */
public class RequestProgress {
    public Boolean enabled;

    public RequestProgress(Boolean bool) {
        this.enabled = bool;
    }

    public Boolean getEnabled() {
        return this.enabled;
    }

    public void setEnabled(Boolean bool) {
        this.enabled = bool;
    }

    public RequestProgress withEnabled(Boolean bool) {
        setEnabled(bool);
        return this;
    }
}

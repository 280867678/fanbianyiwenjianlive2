package com.one.cucumber.entity.event;

import com.one.cucumber.entity.notification.FansBean;

/* loaded from: classes4.dex */
public class RefreshUploadVideosEvent {
    public FansBean fansBean;
    public int position;

    public RefreshUploadVideosEvent(FansBean fansBean, int i) {
        this.position = i;
        this.fansBean = fansBean;
    }
}

package com.one.tomato.mvp.ui.topic;

import com.one.tomato.entity.PublishInfo;

/* compiled from: TopicPublishUtils.kt */
/* loaded from: classes3.dex */
public final class TopicPublishUtils {
    public static final TopicPublishUtils INSTANCE = new TopicPublishUtils();
    private static PublishInfo publishInfo;

    private TopicPublishUtils() {
    }

    public final void setPublishInfo(PublishInfo publishInfo2) {
        publishInfo = publishInfo2;
    }

    public final PublishInfo getPublishInfo() {
        return publishInfo;
    }
}

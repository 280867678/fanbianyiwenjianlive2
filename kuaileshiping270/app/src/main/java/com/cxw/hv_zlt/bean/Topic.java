package com.cxw.hv_zlt.bean;

import com.cxw.hv_zlt.bean.HotRankEntity;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes6.dex */
public final class Topic {
    public final List<HotRankEntity.Topic> topic;

    public Topic(List<HotRankEntity.Topic> list) {
        C1907tw.OooO0o0(list, "topic");
        this.topic = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Topic copy$default(Topic topic, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = topic.topic;
        }
        return topic.copy(list);
    }

    public final List<HotRankEntity.Topic> component1() {
        return this.topic;
    }

    public final Topic copy(List<HotRankEntity.Topic> list) {
        C1907tw.OooO0o0(list, "topic");
        return new Topic(list);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof Topic) && C1907tw.OooO00o(this.topic, ((Topic) obj).topic);
        }
        return true;
    }

    public final List<HotRankEntity.Topic> getTopic() {
        return this.topic;
    }

    public int hashCode() {
        List<HotRankEntity.Topic> list = this.topic;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "Topic(topic=" + this.topic + ")";
    }
}

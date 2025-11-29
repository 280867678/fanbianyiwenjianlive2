package com.tencent.imsdk;

import java.util.List;

/* loaded from: classes.dex */
public interface TIMRefreshListener {
    void onRefresh();

    void onRefreshConversation(List<TIMConversation> list);
}

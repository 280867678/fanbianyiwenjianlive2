package com.one.tomato.mvp.ui.mine.impl;

import com.one.tomato.entity.PostList;
import com.one.tomato.mvp.base.view.IBaseView;
import java.util.ArrayList;

/* compiled from: IMinePostPublish.kt */
/* loaded from: classes3.dex */
public interface IMinePostPublish$IMinePublishView extends IBaseView {
    void handlerPostList(ArrayList<PostList> arrayList);

    void handlerRemoveItem();
}

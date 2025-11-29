package com.one.tomato.mvp.ui.papa.impl;

import com.one.tomato.entity.PostList;
import com.one.tomato.entity.db.PostHotMessageBean;
import com.one.tomato.mvp.base.view.IBaseView;
import java.util.ArrayList;

/* compiled from: IPaPaContact.kt */
/* loaded from: classes3.dex */
public interface IPaPaContact$IPaPaView extends IBaseView {
    void handlerHotMessageData(ArrayList<PostHotMessageBean> arrayList);

    void handlerPostListData(ArrayList<PostList> arrayList);
}

package com.one.tomato.mvp.ui.papa.impl;

import com.one.tomato.entity.PostList;
import com.one.tomato.entity.VideoPay;
import com.one.tomato.entity.db.Tag;
import com.one.tomato.mvp.base.view.IBaseView;
import java.util.ArrayList;

/* compiled from: IPaPaPlayContact.kt */
/* loaded from: classes3.dex */
public interface IPaPaPlayContact$IPaPaPlayView extends IBaseView {
    void handlerAddTagError(int i);

    void handlerAddTagSuccess(Tag tag, int i);

    void handlerCollect(int i);

    void handlerDownCheck(VideoPay videoPay, boolean z);

    void handlerFoucs(int i);

    void handlerPostListData(ArrayList<PostList> arrayList);
}

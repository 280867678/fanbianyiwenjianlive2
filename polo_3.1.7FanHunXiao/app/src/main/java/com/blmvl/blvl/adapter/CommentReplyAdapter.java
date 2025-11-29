package com.blmvl.blvl.adapter;

import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.list.BaseListViewAdapter;
import p067e.p103c.p104a.p107e.VideoCommentReplyVHDelegate;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* loaded from: classes.dex */
public class CommentReplyAdapter extends BaseListViewAdapter {

    /* renamed from: a */
    public VideoBean f1019a;

    public CommentReplyAdapter(VideoBean videoBean) {
        this.f1019a = videoBean;
    }

    @Override // com.comod.baselib.list.BaseListViewAdapter
    public VHDelegateImpl createVHDelegate(int i) {
        return new VideoCommentReplyVHDelegate(this, this.f1019a);
    }
}

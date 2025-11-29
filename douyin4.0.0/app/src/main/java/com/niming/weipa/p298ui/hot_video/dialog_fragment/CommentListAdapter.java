package com.niming.weipa.p298ui.hot_video.dialog_fragment;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.weipa.model.Comment;

/* renamed from: com.niming.weipa.ui.hot_video.dialog_fragment.a */
/* loaded from: classes2.dex */
public class CommentListAdapter extends BaseEmptyAdapter<Comment> {
    public CommentListAdapter(Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: a */
    protected View mo6830a(Context context, int i, ViewGroup viewGroup) {
        return new CommentItemView(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: b */
    protected View mo6827b(Context context, int i, ViewGroup viewGroup) {
        return new CommentEmptyItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, Comment comment) {
        if (view instanceof CommentEmptyItemView) {
            ((CommentEmptyItemView) view).setData("还没有人评论哦");
        } else if (view instanceof CommentItemView) {
            ((CommentItemView) view).setData(comment);
        }
    }
}

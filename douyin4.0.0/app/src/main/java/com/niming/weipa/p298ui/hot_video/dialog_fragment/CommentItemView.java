package com.niming.weipa.p298ui.hot_video.dialog_fragment;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.Comment;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.hot_video.dialog_fragment.CommentItemView */
/* loaded from: classes2.dex */
public class CommentItemView extends BaseView<Comment> {

    /* renamed from: a */
    private TextView f30776a;

    /* renamed from: b */
    private TextView f30777b;

    /* renamed from: c */
    private ImageView f30778c;

    /* renamed from: d */
    private TextView f30779d;

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_comment;
    }

    public CommentItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f30778c = (ImageView) findViewById(R.id.iv_user_avatar);
        this.f30777b = (TextView) findViewById(R.id.tv_user_name);
        this.f30779d = (TextView) findViewById(R.id.tv_time);
        this.f30776a = (TextView) findViewById(R.id.tv_content);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f30776a.setText(((Comment) this.data).getContent());
        this.f30777b.setText(TextUtils.isEmpty(((Comment) this.data).getNikename()) ? this.context.getString(R.string.anonymous_user) : ((Comment) this.data).getNikename());
        this.f30779d.setText(((Comment) this.data).getCreatedAt());
        ImageLoaderUtils.m11512a(this.context.getApplicationContext(), ((Comment) this.data).getCoverPath(), this.f30778c, ((Comment) this.data).getUserId());
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
    }
}

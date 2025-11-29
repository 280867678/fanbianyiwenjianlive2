package com.niming.weipa.p274ui.hot_video.dialog_fragment;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.Comment;
import com.niming.weipa.p270b.ImageLoaderUtils;

/* renamed from: com.niming.weipa.ui.hot_video.dialog_fragment.CommentItemView */
/* loaded from: classes2.dex */
public class CommentItemView extends BaseView<Comment> {

    /* renamed from: a */
    private TextView f27807a;

    /* renamed from: b */
    private TextView f27808b;

    /* renamed from: c */
    private ImageView f27809c;

    /* renamed from: d */
    private TextView f27810d;

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_comment;
    }

    public CommentItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f27809c = (ImageView) findViewById(R.id.iv_user_avatar);
        this.f27808b = (TextView) findViewById(R.id.tv_user_name);
        this.f27810d = (TextView) findViewById(R.id.tv_time);
        this.f27807a = (TextView) findViewById(R.id.tv_content);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f27807a.setText(((Comment) this.data).getContent());
        this.f27808b.setText(TextUtils.isEmpty(((Comment) this.data).getNikename()) ? this.context.getString(R.string.anonymous_user) : ((Comment) this.data).getNikename());
        this.f27810d.setText(((Comment) this.data).getCreatedAt());
        ImageLoaderUtils.m9155a(this.context.getApplicationContext(), ((Comment) this.data).getCoverPath(), this.f27809c, ((Comment) this.data).getUserId());
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
    }
}

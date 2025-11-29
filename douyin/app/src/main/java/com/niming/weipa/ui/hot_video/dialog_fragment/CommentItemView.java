package com.niming.weipa.ui.hot_video.dialog_fragment;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.c.a;
import com.niming.weipa.model.Comment;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class CommentItemView extends BaseView<Comment> {
    private TextView o0;
    private TextView p0;
    private ImageView q0;
    private TextView r0;

    public CommentItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_comment;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.q0 = (ImageView) findViewById(R.id.iv_user_avatar);
        this.p0 = (TextView) findViewById(R.id.tv_user_name);
        this.r0 = (TextView) findViewById(R.id.tv_time);
        this.o0 = (TextView) findViewById(R.id.tv_content);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.o0.setText(((Comment) this.data).getContent());
        this.p0.setText(TextUtils.isEmpty(((Comment) this.data).getNikename()) ? this.context.getString(R.string.anonymous_user) : ((Comment) this.data).getNikename());
        this.r0.setText(((Comment) this.data).getCreatedAt());
        a.a(this.context.getApplicationContext(), ((Comment) this.data).getCoverPath(), this.q0, ((Comment) this.data).getUserId());
    }
}

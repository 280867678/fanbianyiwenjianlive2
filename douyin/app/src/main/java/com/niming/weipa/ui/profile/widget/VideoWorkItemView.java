package com.niming.weipa.ui.profile.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.PostWork;
import com.wechat.zeroone_twenty_five_0125.R;
import java.text.DecimalFormat;

/* loaded from: classes2.dex */
public class VideoWorkItemView extends BaseView<PostWork> {
    private DecimalFormat o0;
    private TextView p0;
    private RelativeLayout q0;
    private ImageView r0;
    private ImageView s0;
    private ImageView t0;
    private ImageView u0;
    private TextView v0;
    a w0;

    /* loaded from: classes2.dex */
    public interface a {
        void a(PostWork postWork);
    }

    public VideoWorkItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_post_work_video;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.u0 = (ImageView) findViewById(R.id.iv_cover);
        this.v0 = (TextView) findViewById(R.id.tv_like_num);
        this.t0 = (ImageView) findViewById(R.id.iv_like);
        this.p0 = (TextView) findViewById(R.id.tv_progress);
        this.q0 = (RelativeLayout) findViewById(R.id.rl_shadow);
        this.r0 = (ImageView) findViewById(R.id.iv_delete);
        this.s0 = (ImageView) findViewById(R.id.iv_status);
        setOnClickListener(this);
        this.o0 = new DecimalFormat("0%");
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar = this.w0;
        if (aVar != null) {
            aVar.a((PostWork) this.data);
        }
    }

    public void setVideoWorkItemViewListener(a aVar) {
        this.w0 = aVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        com.niming.weipa.c.a.b(this.context.getApplicationContext(), ((PostWork) this.data).getLocalCover(), this.u0);
        if (((PostWork) this.data).getStatus() == -2) {
            this.r0.setVisibility(4);
            this.s0.setVisibility(4);
            this.v0.setVisibility(4);
            this.t0.setVisibility(4);
            this.q0.setVisibility(0);
            this.p0.setText("草稿箱");
        } else if (((PostWork) this.data).getStatus() == -1) {
            this.r0.setVisibility(4);
            this.s0.setVisibility(4);
            this.v0.setVisibility(4);
            this.t0.setVisibility(4);
            this.q0.setVisibility(0);
            this.p0.setText("准备上传中");
        } else if (((PostWork) this.data).getStatus() == 3) {
            this.r0.setVisibility(4);
            this.s0.setVisibility(4);
            this.v0.setVisibility(4);
            this.t0.setVisibility(4);
            this.q0.setVisibility(0);
            this.p0.setText("上传失败");
        } else if (((PostWork) this.data).getStatus() == 2) {
            this.r0.setVisibility(4);
            this.s0.setVisibility(4);
            this.v0.setVisibility(4);
            this.t0.setVisibility(4);
            this.q0.setVisibility(0);
            this.p0.setText("上传成功");
        } else if (((PostWork) this.data).getStatus() == 1) {
            this.r0.setVisibility(4);
            this.s0.setVisibility(4);
            this.v0.setVisibility(4);
            this.t0.setVisibility(4);
            this.q0.setVisibility(0);
            if (((PostWork) this.data).getVideoProgress() < 100) {
                TextView textView = this.p0;
                textView.setText("上传视频\n" + ((PostWork) this.data).getVideoProgress() + "%");
                return;
            }
            TextView textView2 = this.p0;
            textView2.setText("上传封面\n" + ((PostWork) this.data).getCoverProgress() + "%");
        }
    }
}

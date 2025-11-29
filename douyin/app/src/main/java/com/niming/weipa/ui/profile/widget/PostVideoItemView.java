package com.niming.weipa.ui.profile.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.utils.j;
import com.wechat.zeroone_twenty_five_0125.R;
import java.text.DecimalFormat;

/* loaded from: classes2.dex */
public class PostVideoItemView extends BaseView<VideoInfo2> {
    private DecimalFormat o0;
    private RelativeLayout p0;
    private ImageView q0;
    private ImageView r0;
    private ImageView s0;
    public ImageView t0;
    private TextView u0;
    b v0;

    /* loaded from: classes2.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PostVideoItemView postVideoItemView = PostVideoItemView.this;
            if (postVideoItemView.v0 != null && postVideoItemView.a()) {
                PostVideoItemView postVideoItemView2 = PostVideoItemView.this;
                postVideoItemView2.v0.b((VideoInfo2) ((BaseView) postVideoItemView2).data);
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(VideoInfo2 videoInfo2);

        void b(VideoInfo2 videoInfo2);
    }

    public PostVideoItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_post_work_video;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.t0 = (ImageView) findViewById(R.id.iv_cover);
        this.u0 = (TextView) findViewById(R.id.tv_like_num);
        this.s0 = (ImageView) findViewById(R.id.iv_like);
        this.p0 = (RelativeLayout) findViewById(R.id.rl_shadow);
        this.q0 = (ImageView) findViewById(R.id.iv_delete);
        this.r0 = (ImageView) findViewById(R.id.iv_status);
        this.q0.setOnClickListener(new a());
        setOnClickListener(this);
        this.o0 = new DecimalFormat("0%");
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        b bVar = this.v0;
        if (bVar != null) {
            bVar.a((VideoInfo2) this.data);
        }
    }

    public void setPostVideoItemViewListener(b bVar) {
        this.v0 = bVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        com.niming.weipa.c.a.b(this.context.getApplicationContext(), ((VideoInfo2) this.data).getCover(), this.t0);
        this.r0.setVisibility(4);
        this.p0.setVisibility(8);
        int i = 0;
        this.u0.setVisibility(0);
        this.s0.setVisibility(0);
        TextView textView = this.u0;
        StringBuilder sb = new StringBuilder();
        if (((VideoInfo2) this.data).getLike() >= 0) {
            i = ((VideoInfo2) this.data).getLike();
        }
        sb.append(i);
        sb.append("");
        textView.setText(NumericFormatUtils.a(sb.toString()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a() {
        return ((VideoInfo2) this.data).getUser().getCode().equals(j.b().getCode());
    }
}

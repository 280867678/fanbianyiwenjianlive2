package com.niming.weipa.p274ui.profile.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.PostWork;
import com.niming.weipa.p270b.ImageLoaderUtils;
import java.text.DecimalFormat;

/* renamed from: com.niming.weipa.ui.profile.widget.VideoWorkItemView */
/* loaded from: classes2.dex */
public class VideoWorkItemView extends BaseView<PostWork> {

    /* renamed from: a */
    AbstractC5283a f28467a;

    /* renamed from: b */
    private DecimalFormat f28468b;

    /* renamed from: c */
    private TextView f28469c;

    /* renamed from: d */
    private RelativeLayout f28470d;

    /* renamed from: e */
    private ImageView f28471e;

    /* renamed from: f */
    private ImageView f28472f;

    /* renamed from: g */
    private ImageView f28473g;

    /* renamed from: h */
    private ImageView f28474h;

    /* renamed from: i */
    private TextView f28475i;

    /* renamed from: com.niming.weipa.ui.profile.widget.VideoWorkItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5283a {
        /* renamed from: a */
        void m7142a(PostWork postWork);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_post_work_video;
    }

    public VideoWorkItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f28474h = (ImageView) findViewById(R.id.iv_cover);
        this.f28475i = (TextView) findViewById(R.id.tv_like_num);
        this.f28473g = (ImageView) findViewById(R.id.iv_like);
        this.f28469c = (TextView) findViewById(R.id.tv_progress);
        this.f28470d = (RelativeLayout) findViewById(R.id.rl_shadow);
        this.f28471e = (ImageView) findViewById(R.id.iv_delete);
        this.f28472f = (ImageView) findViewById(R.id.iv_status);
        setOnClickListener(this);
        this.f28468b = new DecimalFormat("0%");
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        ImageLoaderUtils.m9148c(this.context.getApplicationContext(), ((PostWork) this.data).getLocalCover(), this.f28474h);
        if (((PostWork) this.data).getStatus() == -2) {
            this.f28471e.setVisibility(4);
            this.f28472f.setVisibility(4);
            this.f28475i.setVisibility(4);
            this.f28473g.setVisibility(4);
            this.f28470d.setVisibility(0);
            this.f28469c.setText("草稿箱");
        } else if (((PostWork) this.data).getStatus() == -1) {
            this.f28471e.setVisibility(4);
            this.f28472f.setVisibility(4);
            this.f28475i.setVisibility(4);
            this.f28473g.setVisibility(4);
            this.f28470d.setVisibility(0);
            this.f28469c.setText("准备上传中");
        } else if (((PostWork) this.data).getStatus() == 3) {
            this.f28471e.setVisibility(4);
            this.f28472f.setVisibility(4);
            this.f28475i.setVisibility(4);
            this.f28473g.setVisibility(4);
            this.f28470d.setVisibility(0);
            this.f28469c.setText("上传失败");
        } else if (((PostWork) this.data).getStatus() == 2) {
            this.f28471e.setVisibility(4);
            this.f28472f.setVisibility(4);
            this.f28475i.setVisibility(4);
            this.f28473g.setVisibility(4);
            this.f28470d.setVisibility(0);
            this.f28469c.setText("上传成功");
        } else if (((PostWork) this.data).getStatus() == 1) {
            this.f28471e.setVisibility(4);
            this.f28472f.setVisibility(4);
            this.f28475i.setVisibility(4);
            this.f28473g.setVisibility(4);
            this.f28470d.setVisibility(0);
            if (((PostWork) this.data).getVideoProgress() < 100) {
                TextView textView = this.f28469c;
                textView.setText("上传视频\n" + ((PostWork) this.data).getVideoProgress() + "%");
                return;
            }
            TextView textView2 = this.f28469c;
            textView2.setText("上传封面\n" + ((PostWork) this.data).getCoverProgress() + "%");
        }
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC5283a aVar = this.f28467a;
        if (aVar != null) {
            aVar.m7142a((PostWork) this.data);
        }
    }

    public void setVideoWorkItemViewListener(AbstractC5283a aVar) {
        this.f28467a = aVar;
    }
}

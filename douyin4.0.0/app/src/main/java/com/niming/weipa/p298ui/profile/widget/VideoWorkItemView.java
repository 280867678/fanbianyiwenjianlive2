package com.niming.weipa.p298ui.profile.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.PostWork;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.wechat.gogogo_0423.R;
import java.text.DecimalFormat;

/* renamed from: com.niming.weipa.ui.profile.widget.VideoWorkItemView */
/* loaded from: classes2.dex */
public class VideoWorkItemView extends BaseView<PostWork> {

    /* renamed from: a */
    AbstractC6151a f31607a;

    /* renamed from: b */
    private DecimalFormat f31608b;

    /* renamed from: c */
    private TextView f31609c;

    /* renamed from: d */
    private RelativeLayout f31610d;

    /* renamed from: e */
    private ImageView f31611e;

    /* renamed from: f */
    private ImageView f31612f;

    /* renamed from: g */
    private ImageView f31613g;

    /* renamed from: h */
    private ImageView f31614h;

    /* renamed from: i */
    private TextView f31615i;

    /* renamed from: com.niming.weipa.ui.profile.widget.VideoWorkItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6151a {
        /* renamed from: a */
        void m7914a(PostWork postWork);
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
        this.f31614h = (ImageView) findViewById(R.id.iv_cover);
        this.f31615i = (TextView) findViewById(R.id.tv_like_num);
        this.f31613g = (ImageView) findViewById(R.id.iv_like);
        this.f31609c = (TextView) findViewById(R.id.tv_progress);
        this.f31610d = (RelativeLayout) findViewById(R.id.rl_shadow);
        this.f31611e = (ImageView) findViewById(R.id.iv_delete);
        this.f31612f = (ImageView) findViewById(R.id.iv_status);
        setOnClickListener(this);
        this.f31608b = new DecimalFormat("0%");
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        ImageLoaderUtils.m11504c(this.context.getApplicationContext(), ((PostWork) this.data).getLocalCover(), this.f31614h);
        if (((PostWork) this.data).getStatus() == -2) {
            this.f31611e.setVisibility(4);
            this.f31612f.setVisibility(4);
            this.f31615i.setVisibility(4);
            this.f31613g.setVisibility(4);
            this.f31610d.setVisibility(0);
            this.f31609c.setText("草稿箱");
        } else if (((PostWork) this.data).getStatus() == -1) {
            this.f31611e.setVisibility(4);
            this.f31612f.setVisibility(4);
            this.f31615i.setVisibility(4);
            this.f31613g.setVisibility(4);
            this.f31610d.setVisibility(0);
            this.f31609c.setText("准备上传中");
        } else if (((PostWork) this.data).getStatus() == 3) {
            this.f31611e.setVisibility(4);
            this.f31612f.setVisibility(4);
            this.f31615i.setVisibility(4);
            this.f31613g.setVisibility(4);
            this.f31610d.setVisibility(0);
            this.f31609c.setText("上传失败");
        } else if (((PostWork) this.data).getStatus() == 2) {
            this.f31611e.setVisibility(4);
            this.f31612f.setVisibility(4);
            this.f31615i.setVisibility(4);
            this.f31613g.setVisibility(4);
            this.f31610d.setVisibility(0);
            this.f31609c.setText("上传成功");
        } else if (((PostWork) this.data).getStatus() == 1) {
            this.f31611e.setVisibility(4);
            this.f31612f.setVisibility(4);
            this.f31615i.setVisibility(4);
            this.f31613g.setVisibility(4);
            this.f31610d.setVisibility(0);
            if (((PostWork) this.data).getVideoProgress() < 100) {
                TextView textView = this.f31609c;
                textView.setText("上传视频\n" + ((PostWork) this.data).getVideoProgress() + "%");
                return;
            }
            TextView textView2 = this.f31609c;
            textView2.setText("上传封面\n" + ((PostWork) this.data).getCoverProgress() + "%");
        }
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC6151a aVar = this.f31607a;
        if (aVar != null) {
            aVar.m7914a((PostWork) this.data);
        }
    }

    public void setVideoWorkItemViewListener(AbstractC6151a aVar) {
        this.f31607a = aVar;
    }
}

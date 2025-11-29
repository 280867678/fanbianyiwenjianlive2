package com.niming.weipa.p274ui.profile.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.NumericFormatUtils;
import java.text.DecimalFormat;

/* renamed from: com.niming.weipa.ui.profile.widget.PostVideoItemView */
/* loaded from: classes2.dex */
public class PostVideoItemView extends BaseView<VideoInfo2> {

    /* renamed from: a */
    public ImageView f28434a;

    /* renamed from: b */
    AbstractC5281a f28435b;

    /* renamed from: c */
    private DecimalFormat f28436c;

    /* renamed from: d */
    private RelativeLayout f28437d;

    /* renamed from: e */
    private ImageView f28438e;

    /* renamed from: f */
    private ImageView f28439f;

    /* renamed from: g */
    private ImageView f28440g;

    /* renamed from: h */
    private TextView f28441h;

    /* renamed from: com.niming.weipa.ui.profile.widget.PostVideoItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5281a {
        /* renamed from: a */
        void mo7155a(VideoInfo2 videoInfo2);

        /* renamed from: b */
        void mo7154b(VideoInfo2 videoInfo2);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_post_work_video;
    }

    public PostVideoItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f28434a = (ImageView) findViewById(R.id.iv_cover);
        this.f28441h = (TextView) findViewById(R.id.tv_like_num);
        this.f28440g = (ImageView) findViewById(R.id.iv_like);
        this.f28437d = (RelativeLayout) findViewById(R.id.rl_shadow);
        this.f28438e = (ImageView) findViewById(R.id.iv_delete);
        this.f28439f = (ImageView) findViewById(R.id.iv_status);
        this.f28438e.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.profile.widget.PostVideoItemView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (PostVideoItemView.this.f28435b != null && PostVideoItemView.this.m7158a()) {
                    PostVideoItemView.this.f28435b.mo7154b((VideoInfo2) PostVideoItemView.this.data);
                }
            }
        });
        setOnClickListener(this);
        this.f28436c = new DecimalFormat("0%");
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        ImageLoaderUtils.m9148c(this.context.getApplicationContext(), ((VideoInfo2) this.data).getCover(), this.f28434a);
        this.f28439f.setVisibility(4);
        this.f28437d.setVisibility(8);
        int i = 0;
        this.f28441h.setVisibility(0);
        this.f28440g.setVisibility(0);
        TextView textView = this.f28441h;
        StringBuilder sb = new StringBuilder();
        if (((VideoInfo2) this.data).getLike() >= 0) {
            i = ((VideoInfo2) this.data).getLike();
        }
        sb.append(i);
        sb.append("");
        textView.setText(NumericFormatUtils.m6498a(sb.toString()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m7158a() {
        return ((VideoInfo2) this.data).getUser().getCode().equals(CommonExt.m6452b().getCode());
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC5281a aVar = this.f28435b;
        if (aVar != null) {
            aVar.mo7155a((VideoInfo2) this.data);
        }
    }

    public void setPostVideoItemViewListener(AbstractC5281a aVar) {
        this.f28435b = aVar;
    }
}

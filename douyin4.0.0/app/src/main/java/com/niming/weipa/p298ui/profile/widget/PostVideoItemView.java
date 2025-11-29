package com.niming.weipa.p298ui.profile.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.NumericFormatUtils;
import com.wechat.gogogo_0423.R;
import java.text.DecimalFormat;

/* renamed from: com.niming.weipa.ui.profile.widget.PostVideoItemView */
/* loaded from: classes2.dex */
public class PostVideoItemView extends BaseView<VideoInfo2> {

    /* renamed from: a */
    public ImageView f31561a;

    /* renamed from: b */
    AbstractC6146a f31562b;

    /* renamed from: c */
    private DecimalFormat f31563c;

    /* renamed from: d */
    private RelativeLayout f31564d;

    /* renamed from: e */
    private ImageView f31565e;

    /* renamed from: f */
    private ImageView f31566f;

    /* renamed from: g */
    private ImageView f31567g;

    /* renamed from: h */
    private TextView f31568h;

    /* renamed from: com.niming.weipa.ui.profile.widget.PostVideoItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6146a {
        /* renamed from: a */
        void mo7943a(VideoInfo2 videoInfo2);

        /* renamed from: b */
        void mo7942b(VideoInfo2 videoInfo2);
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
        this.f31561a = (ImageView) findViewById(R.id.iv_cover);
        this.f31568h = (TextView) findViewById(R.id.tv_like_num);
        this.f31567g = (ImageView) findViewById(R.id.iv_like);
        this.f31564d = (RelativeLayout) findViewById(R.id.rl_shadow);
        this.f31565e = (ImageView) findViewById(R.id.iv_delete);
        this.f31566f = (ImageView) findViewById(R.id.iv_status);
        this.f31565e.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.profile.widget.PostVideoItemView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (PostVideoItemView.this.f31562b != null && PostVideoItemView.this.m7946a()) {
                    PostVideoItemView.this.f31562b.mo7942b((VideoInfo2) PostVideoItemView.this.data);
                }
            }
        });
        setOnClickListener(this);
        this.f31563c = new DecimalFormat("0%");
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        ImageLoaderUtils.m11504c(this.context.getApplicationContext(), ((VideoInfo2) this.data).getCover(), this.f31561a);
        this.f31566f.setVisibility(4);
        this.f31564d.setVisibility(8);
        int i = 0;
        this.f31568h.setVisibility(0);
        this.f31567g.setVisibility(0);
        TextView textView = this.f31568h;
        StringBuilder sb = new StringBuilder();
        if (((VideoInfo2) this.data).getLike() >= 0) {
            i = ((VideoInfo2) this.data).getLike();
        }
        sb.append(i);
        sb.append("");
        textView.setText(NumericFormatUtils.m6673a(sb.toString()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m7946a() {
        return ((VideoInfo2) this.data).getUser().getCode().equals(CommonExt.m6550a().getCode());
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC6146a aVar = this.f31562b;
        if (aVar != null) {
            aVar.mo7943a((VideoInfo2) this.data);
        }
    }

    public void setPostVideoItemViewListener(AbstractC6146a aVar) {
        this.f31562b = aVar;
    }
}

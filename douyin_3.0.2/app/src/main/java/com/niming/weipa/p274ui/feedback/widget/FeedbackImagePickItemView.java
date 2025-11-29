package com.niming.weipa.p274ui.feedback.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseView;
import com.niming.weipa.p270b.ImageLoaderUtils;

/* renamed from: com.niming.weipa.ui.feedback.widget.FeedbackImagePickItemView */
/* loaded from: classes2.dex */
public class FeedbackImagePickItemView extends BaseView<BaseMedia> {

    /* renamed from: a */
    public static final int f27329a = 1;

    /* renamed from: b */
    public static final int f27330b = 2;

    /* renamed from: c */
    AbstractC4947a f27331c;

    /* renamed from: d */
    private int f27332d;

    /* renamed from: e */
    private ImageView f27333e;

    /* renamed from: f */
    private ImageView f27334f;

    /* renamed from: com.niming.weipa.ui.feedback.widget.FeedbackImagePickItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4947a {
        /* renamed from: a */
        void mo8541a(BaseMedia baseMedia);

        /* renamed from: b */
        void mo8540b(BaseMedia baseMedia);

        /* renamed from: c */
        void mo8539c(BaseMedia baseMedia);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_feedback_image_pick;
    }

    public void setType(int i) {
        this.f27332d = i;
    }

    public FeedbackImagePickItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f27333e = (ImageView) findViewById(R.id.iv_image);
        this.f27334f = (ImageView) findViewById(R.id.iv_delete);
        this.f27334f.setOnClickListener(this);
        this.f27333e.setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        if (this.f27332d == 2) {
            this.f27333e.setImageDrawable(ContextCompat.m35941a(this.context, (int) R.drawable.icon_pick_image_add));
            this.f27334f.setVisibility(8);
            return;
        }
        this.f27334f.setVisibility(0);
        ImageLoaderUtils.m9148c(this.context.getApplicationContext(), ((BaseMedia) this.data).m27944d(), this.f27333e);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC4947a aVar;
        int id = view.getId();
        if (id == R.id.iv_delete) {
            AbstractC4947a aVar2 = this.f27331c;
            if (aVar2 != null) {
                aVar2.mo8539c((BaseMedia) this.data);
            }
        } else if (id != R.id.iv_image || (aVar = this.f27331c) == null) {
        } else {
            if (this.f27332d == 2) {
                aVar.mo8541a((BaseMedia) this.data);
            } else {
                aVar.mo8540b((BaseMedia) this.data);
            }
        }
    }

    public void setFeedbackImagePickItemViewListener(AbstractC4947a aVar) {
        this.f27331c = aVar;
    }
}

package com.niming.weipa.p298ui.record_video.widget;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import com.niming.framework.base.BaseAdapterView;
import com.niming.weipa.model.SelectedCoverModel;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.record_video.widget.ImageCoverItemView */
/* loaded from: classes2.dex */
public class ImageCoverItemView extends BaseAdapterView<SelectedCoverModel> {

    /* renamed from: a */
    AbstractC6277a f31885a;

    /* renamed from: b */
    private ImageView f31886b;

    /* renamed from: c */
    private View f31887c;

    /* renamed from: com.niming.weipa.ui.record_video.widget.ImageCoverItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6277a {
        /* renamed from: a */
        void mo7484a(SelectedCoverModel selectedCoverModel);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_image_cover;
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public ImageCoverItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f31886b = (ImageView) findViewById(R.id.iv_cover);
        this.f31887c = findViewById(R.id.v_shadow);
        setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.record_video.widget.ImageCoverItemView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Log.d("ImageCoverItemView", "data.getPath() = " + ((SelectedCoverModel) ImageCoverItemView.this.data).getPath());
                for (int i = 0; i < ImageCoverItemView.this.adapter.getData().size(); i++) {
                    String path = ((SelectedCoverModel) ImageCoverItemView.this.adapter.getData().get(i)).getPath();
                    boolean equals = ((SelectedCoverModel) ImageCoverItemView.this.data).getPath().equals(path);
                    Log.d("ImageCoverItemView", "item  = " + path + "  " + i + equals);
                    ((SelectedCoverModel) ImageCoverItemView.this.adapter.getData().get(i)).setSelected(equals);
                }
                if (ImageCoverItemView.this.f31885a != null) {
                    ImageCoverItemView.this.f31885a.mo7484a((SelectedCoverModel) ImageCoverItemView.this.data);
                }
            }
        });
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f31887c.setSelected(((SelectedCoverModel) this.data).isSelected());
        ImageLoaderUtils.m11507b(this.context.getApplicationContext(), ((SelectedCoverModel) this.data).getPath(), this.f31886b);
    }

    public void setListener(AbstractC6277a aVar) {
        this.f31885a = aVar;
    }
}

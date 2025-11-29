package com.niming.weipa.ui.record_video.widget;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import com.niming.framework.base.BaseAdapterView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.SelectedCoverModel;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class ImageCoverItemView extends BaseAdapterView<SelectedCoverModel> {
    private ImageView o0;
    private View p0;
    b q0;

    /* loaded from: classes2.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Log.d("ImageCoverItemView", "data.getPath() = " + ((SelectedCoverModel) ((BaseView) ImageCoverItemView.this).data).getPath());
            for (int i = 0; i < ((BaseAdapterView) ImageCoverItemView.this).adapter.getData().size(); i++) {
                String path = ((SelectedCoverModel) ((BaseAdapterView) ImageCoverItemView.this).adapter.getData().get(i)).getPath();
                boolean equals = ((SelectedCoverModel) ((BaseView) ImageCoverItemView.this).data).getPath().equals(path);
                Log.d("ImageCoverItemView", "item  = " + path + "  " + i + equals);
                ((SelectedCoverModel) ((BaseAdapterView) ImageCoverItemView.this).adapter.getData().get(i)).setSelected(equals);
            }
            ImageCoverItemView imageCoverItemView = ImageCoverItemView.this;
            b bVar = imageCoverItemView.q0;
            if (bVar != null) {
                bVar.a((SelectedCoverModel) ((BaseView) imageCoverItemView).data);
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(SelectedCoverModel selectedCoverModel);
    }

    public ImageCoverItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_image_cover;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.o0 = (ImageView) findViewById(R.id.iv_cover);
        this.p0 = findViewById(R.id.v_shadow);
        setOnClickListener(new a());
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public void setListener(b bVar) {
        this.q0 = bVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.p0.setSelected(((SelectedCoverModel) this.data).isSelected());
        com.niming.weipa.c.a.i(this.context.getApplicationContext(), ((SelectedCoverModel) this.data).getPath(), this.o0);
    }
}

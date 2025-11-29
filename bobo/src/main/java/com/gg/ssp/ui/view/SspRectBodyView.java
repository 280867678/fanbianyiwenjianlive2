package com.gg.ssp.ui.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.gg.ssp.R;
import com.gg.ssp.a.g;
import com.gg.ssp.ggs.entity.SspEntity;
import com.gg.ssp.net.c;
import com.slzhibo.library.utils.ConstantUtils;

public class SspRectBodyView extends FrameLayout {
    private ImageView a;
    private TextView b;
    private TextView c;
    private ImageView d;

    public SspRectBodyView(Context context) {
        super(context);
        b();
    }

    private void b() {
        LayoutInflater.from(getContext()).inflate(R.layout.ssp_rectangle_layout, this);
        this.a = (ImageView) findViewById(R.id.ad_rectangle_top_icon);
        this.b = (TextView) findViewById(R.id.ad_rectangle_top_title);
        this.c = (TextView) findViewById(R.id.ad_rectangle_content_tv);
        this.d = (ImageView) findViewById(R.id.ad_rectangle_content_image);
    }

    public void setValue(SspEntity.BidsBean bidsBean) {
        if (bidsBean != null) {
            try {
                SspEntity.BidsBean.NativeBean nativeX = bidsBean.getNativeX();
                if (nativeX != null) {
                    for (SspEntity.BidsBean.NativeBean.AssetsBean assetsBean : nativeX.getAssets()) {
                        String id = assetsBean.getId();
                        if (ConstantUtils.QM_TASK_STATUS_101.equals(id)) {
                            this.b.setText(assetsBean.getTitle().getText());
                        } else if (ConstantUtils.QM_TASK_STATUS_201.equals(id)) {
                            this.c.setText(assetsBean.getData().getValue());
                        } else if ("301".equals(id)) {
                            c.a(assetsBean.getImg().getUrl(), this.a, g.a(30.0f));
                        } else if ("401".equals(id)) {
                            c.a(assetsBean.getImg().getUrl(), this.d);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void requestLayout() {
        super.requestLayout();
        a();
    }

    public void a() {
        if (getWidth() > 0 && getHeight() > 0) {
            measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
            layout(getPaddingLeft() + getLeft(), getPaddingTop() + getTop(), getWidth() + getPaddingLeft() + getLeft(), getHeight() + getPaddingTop() + getTop());
        }
    }
}

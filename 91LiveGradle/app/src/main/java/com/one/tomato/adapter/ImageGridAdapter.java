package com.one.tomato.adapter;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.mvp.ui.peripheral.adapter.CommonBaseAdapter;
import com.one.tomato.mvp.ui.peripheral.adapter.ViewHolder;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DisplayMetricsUtils;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.totfq.liverr.R;
import java.util.List;

/* loaded from: classes3.dex */
public class ImageGridAdapter extends CommonBaseAdapter<ImageBean> {
    private Context context;
    private int itemWidth = (int) ((DisplayMetricsUtils.getWidth() - DisplayMetricsUtils.dp2px(20.0f)) / 3.0f);

    public ImageGridAdapter(Context context, List<ImageBean> list, int i) {
        super(context, list, i);
        this.context = context;
    }

    public void convert(ViewHolder viewHolder, ImageBean imageBean, int i) {
        imageBean.setThumbWidth(this.itemWidth);
        imageBean.setThumbHeight(this.itemWidth);
        ImageView imageView = (ImageView) viewHolder.getView(R.id.siv_pic);
        if (imageBean.isLocal()) {
            ImageLoaderUtil.loadNormalLocalImage(this.context, imageView, imageBean.getImage(), ImageLoaderUtil.getDefaultImageOptions(imageView));
        } else {
            ImageLoaderUtil.loadRecyclerThumbImage(this.context, imageView, imageBean);
        }
        TextView textView = (TextView) viewHolder.getView(R.id.tv_image_num);
        TextView textView2 = (TextView) viewHolder.getView(R.id.tv_long_image);
        if (imageBean.getImageType() == 3) {
            textView2.setVisibility(0);
            if (i == 8) {
                textView2.setVisibility(8);
            }
        } else {
            textView2.setVisibility(8);
        }
        if (this.mDatas.size() <= 9 || i != 8) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        textView.setText(this.mDatas.size() + AppUtil.getString(R.string.circle_post_img_num));
    }
}

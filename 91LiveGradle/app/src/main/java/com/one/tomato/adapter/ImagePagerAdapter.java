package com.one.tomato.adapter;

import android.content.Context;
import android.support.v4.view.PagerAdapter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import com.luck.picture.lib.photoview.OnViewTapListener;
import com.luck.picture.lib.photoview.PhotoView;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.mvp.ui.showimage.ImageShowActivity;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.shizhefei.view.largeimage.LargeImageView;
import com.shizhefei.view.largeimage.factory.FileBitmapDecoderFactory;
import com.totfq.liverr.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class ImagePagerAdapter extends PagerAdapter {
    private Context context;
    private ArrayList<ImageBean> imageBeans = new ArrayList<>();
    private LayoutInflater inflater;

    public ImagePagerAdapter(Context context, ArrayList<ImageBean> arrayList) {
        this.context = context;
        this.inflater = LayoutInflater.from(context);
        this.imageBeans.addAll(arrayList);
    }

    @Override // android.support.v4.view.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        View inflate = this.inflater.inflate(R.layout.item_show_img, viewGroup, false);
        ViewGroup viewGroup2 = (ViewGroup) inflate.getParent();
        if (viewGroup2 != null) {
            viewGroup2.removeAllViews();
        }
        PhotoView photoView = (PhotoView) inflate.findViewById(R.id.iv_image);
        LargeImageView largeImageView = (LargeImageView) inflate.findViewById(R.id.longImg);
        ProgressBar progressBar = (ProgressBar) inflate.findViewById(R.id.loading);
        ImageBean imageBean = this.imageBeans.get(i);
        if (imageBean.isLocal()) {
            largeImageView.setVisibility(0);
            photoView.setVisibility(8);
            largeImageView.setImage(new FileBitmapDecoderFactory(imageBean.getImage()));
        } else {
            int width = imageBean.getWidth();
            int height = imageBean.getHeight();
            progressBar.setVisibility(0);
            if (height > width * 3) {
                largeImageView.setVisibility(0);
                photoView.setVisibility(8);
                if (imageBean.isSecret()) {
                    ImageLoaderUtil.loadViewPagerLongImage(this.context, largeImageView, progressBar, imageBean);
                } else if (imageBean.isAbsolute()) {
                    largeImageView.setVisibility(8);
                    photoView.setVisibility(0);
                    progressBar.setVisibility(8);
                    ImageLoaderUtil.loadNormalAbsoluteImage(this.context, photoView, imageBean.getImage(), ImageLoaderUtil.getFitCenterImageOption(photoView));
                }
            } else {
                photoView.setVisibility(0);
                largeImageView.setVisibility(8);
                if (imageBean.isSecret()) {
                    ImageLoaderUtil.loadViewPagerOriginImage(this.context, photoView, progressBar, imageBean);
                } else if (imageBean.isAbsolute()) {
                    progressBar.setVisibility(8);
                    ImageLoaderUtil.loadNormalAbsoluteImage(this.context, photoView, imageBean.getImage(), ImageLoaderUtil.getFitCenterImageOption(photoView));
                }
            }
        }
        photoView.setOnViewTapListener(new OnViewTapListener() { // from class: com.one.tomato.adapter.ImagePagerAdapter.1
            @Override // com.luck.picture.lib.photoview.OnViewTapListener
            public void onViewTap(View view, float f, float f2) {
                if (ImagePagerAdapter.this.context instanceof ImageShowActivity) {
                    ((ImageShowActivity) ImagePagerAdapter.this.context).onBackPressed();
                }
            }
        });
        largeImageView.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.adapter.ImagePagerAdapter.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ImagePagerAdapter.this.context instanceof ImageShowActivity) {
                    ((ImageShowActivity) ImagePagerAdapter.this.context).onBackPressed();
                }
            }
        });
        viewGroup.addView(inflate, 0);
        return inflate;
    }

    @Override // android.support.v4.view.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((View) obj);
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getCount() {
        return this.imageBeans.size();
    }

    @Override // android.support.v4.view.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        View view2 = (View) obj;
        return view == obj;
    }
}

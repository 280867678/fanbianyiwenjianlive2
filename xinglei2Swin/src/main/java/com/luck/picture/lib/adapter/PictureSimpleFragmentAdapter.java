package com.luck.picture.lib.adapter;

import android.content.Intent;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureConfig;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.photoview.PhotoView;
import com.luck.picture.lib.tools.JumpUtils;
import com.luck.picture.lib.tools.MediaUtils;
import com.luck.picture.lib.widget.longimage.ImageSource;
import com.luck.picture.lib.widget.longimage.ImageViewState;
import com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class PictureSimpleFragmentAdapter extends PagerAdapter {
    private static final int MAX_CACHE_SIZE = 20;
    private PictureSelectionConfig config;
    private List<LocalMedia> data;
    private SparseArray<View> mCacheView = new SparseArray();
    private PictureSimpleFragmentAdapter$OnCallBackActivity onBackPressed;

    public int getItemPosition(@NonNull Object obj) {
        return -2;
    }

    public boolean isViewFromObject(@NotNull View view, @NotNull Object obj) {
        return view == obj;
    }

    public void clear() {
        SparseArray sparseArray = this.mCacheView;
        if (sparseArray != null) {
            sparseArray.clear();
            this.mCacheView = null;
        }
    }

    public void removeCacheView(int i) {
        SparseArray sparseArray = this.mCacheView;
        if (sparseArray != null && i < sparseArray.size()) {
            this.mCacheView.removeAt(i);
        }
    }

    public PictureSimpleFragmentAdapter(PictureSelectionConfig pictureSelectionConfig, PictureSimpleFragmentAdapter$OnCallBackActivity pictureSimpleFragmentAdapter$OnCallBackActivity) {
        this.config = pictureSelectionConfig;
        this.onBackPressed = pictureSimpleFragmentAdapter$OnCallBackActivity;
    }

    public void bindData(List<LocalMedia> list) {
        this.data = list;
    }

    public List<LocalMedia> getData() {
        List<LocalMedia> list = this.data;
        return list == null ? new ArrayList() : list;
    }

    public int getSize() {
        List list = this.data;
        return list == null ? 0 : list.size();
    }

    public void remove(int i) {
        if (getSize() > i) {
            this.data.remove(i);
        }
    }

    public LocalMedia getItem(int i) {
        return (getSize() <= 0 || i >= getSize()) ? 0 : (LocalMedia) this.data.get(i);
    }

    public int getCount() {
        List list = this.data;
        return list != null ? list.size() : 0;
    }

    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((View) obj);
        if (this.mCacheView.size() > 20) {
            this.mCacheView.remove(i);
        }
    }

    @NotNull
    public Object instantiateItem(@NotNull ViewGroup viewGroup, int i) {
        View view = (View) this.mCacheView.get(i);
        if (view == null) {
            view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.picture_image_preview, viewGroup, false);
            this.mCacheView.put(i, view);
        }
        PhotoView photoView = (PhotoView) view.findViewById(R.id.preview_image);
        SubsamplingScaleImageView subsamplingScaleImageView = (SubsamplingScaleImageView) view.findViewById(R.id.longImg);
        ImageView imageView = (ImageView) view.findViewById(R.id.iv_play);
        i = getItem(i);
        if (i != 0) {
            String path;
            String mimeType = i.getMimeType();
            if (!i.isCut() || i.isCompressed()) {
                if (!i.isCompressed()) {
                    if (!i.isCut() || !i.isCompressed()) {
                        path = i.getPath();
                    }
                }
                path = i.getCompressPath();
            } else {
                path = i.getCutPath();
            }
            boolean isGif = PictureMimeType.isGif(mimeType);
            int i2 = 8;
            imageView.setVisibility(PictureMimeType.isHasVideo(mimeType) ? 0 : 8);
            imageView.setOnClickListener(new -$$Lambda$PictureSimpleFragmentAdapter$jOAy78BrzyzVndqdSRdbxSRByFk(i, path, viewGroup));
            boolean isLongImg = MediaUtils.isLongImg(i);
            int i3 = (!isLongImg || isGif) ? 0 : 8;
            photoView.setVisibility(i3);
            photoView.setOnViewTapListener(new -$$Lambda$PictureSimpleFragmentAdapter$sSulm-6kVTXvp8hx_1AdIXwIEVE());
            if (isLongImg && !isGif) {
                i2 = 0;
            }
            subsamplingScaleImageView.setVisibility(i2);
            subsamplingScaleImageView.setOnClickListener(new -$$Lambda$PictureSimpleFragmentAdapter$4HVDQawmiVUAtZ4L4JYHeoEXvGA(this));
            if (isGif && i.isCompressed() == 0) {
                if (this.config != 0) {
                    i = PictureSelectionConfig.imageEngine;
                    if (i != 0) {
                        i.loadAsGifImage(view.getContext(), path, photoView);
                    }
                }
            } else if (this.config != 0) {
                i = PictureSelectionConfig.imageEngine;
                if (i != 0) {
                    if (isLongImg) {
                        displayLongPic(PictureMimeType.isContent(path) != 0 ? Uri.parse(path) : Uri.fromFile(new File(path)), subsamplingScaleImageView);
                    } else {
                        i.loadImage(view.getContext(), path, photoView);
                    }
                }
            }
        }
        viewGroup.addView(view, 0);
        return view;
    }

    static /* synthetic */ void lambda$instantiateItem$0(LocalMedia localMedia, String str, ViewGroup viewGroup, View view) {
        view = PictureSelectionConfig.customVideoPlayCallback;
        if (view != null) {
            view.startPlayVideo(localMedia);
            return;
        }
        localMedia = new Intent();
        view = new Bundle();
        view.putBoolean(PictureConfig.EXTRA_PREVIEW_VIDEO, true);
        view.putString(PictureConfig.EXTRA_VIDEO_PATH, str);
        localMedia.putExtras(view);
        JumpUtils.startPictureVideoPlayActivity(viewGroup.getContext(), view, 166);
    }

    public /* synthetic */ void lambda$instantiateItem$1$PictureSimpleFragmentAdapter(View view, float f, float f2) {
        view = this.onBackPressed;
        if (view != null) {
            view.onActivityBackPressed();
        }
    }

    public /* synthetic */ void lambda$instantiateItem$2$PictureSimpleFragmentAdapter(View view) {
        view = this.onBackPressed;
        if (view != null) {
            view.onActivityBackPressed();
        }
    }

    private void displayLongPic(Uri uri, SubsamplingScaleImageView subsamplingScaleImageView) {
        subsamplingScaleImageView.setQuickScaleEnabled(true);
        subsamplingScaleImageView.setZoomEnabled(true);
        subsamplingScaleImageView.setPanEnabled(true);
        subsamplingScaleImageView.setDoubleTapZoomDuration(100);
        subsamplingScaleImageView.setMinimumScaleType(2);
        subsamplingScaleImageView.setDoubleTapZoomDpi(2);
        subsamplingScaleImageView.setImage(ImageSource.uri(uri), new ImageViewState(0.0f, new PointF(0.0f, 0.0f), 0));
    }
}

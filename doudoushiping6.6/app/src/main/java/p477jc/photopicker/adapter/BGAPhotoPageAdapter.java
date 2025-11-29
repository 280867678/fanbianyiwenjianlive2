package p477jc.photopicker.adapter;

import android.graphics.drawable.Drawable;
import android.support.p019v4.view.PagerAdapter;
import android.view.View;
import android.view.ViewGroup;
import co.tinode.tinodesdk.C1908R;
import java.util.ArrayList;
import java.util.Iterator;
import p477jc.photopicker.imageloader.BGAImage;
import p477jc.photopicker.util.BGABrowserPhotoViewAttacher;
import p477jc.photopicker.util.BGAPhotoPickerUtil;
import p477jc.photopicker.widget.BGAImageView;
import p477jc.photoview.PhotoViewAttacher;

/* renamed from: jc.photopicker.adapter.BGAPhotoPageAdapter */
/* loaded from: classes.dex */
public class BGAPhotoPageAdapter extends PagerAdapter {
    private PhotoViewAttacher.OnViewTapListener mOnViewTapListener;
    private ArrayList<Object> mPreviewPhotos;

    @Override // android.support.p019v4.view.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public BGAPhotoPageAdapter(PhotoViewAttacher.OnViewTapListener onViewTapListener, ArrayList<String> arrayList) {
        this.mOnViewTapListener = onViewTapListener;
        this.mPreviewPhotos = new ArrayList<>();
        Iterator<String> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            this.mPreviewPhotos.add(it2.next());
        }
    }

    public BGAPhotoPageAdapter(PhotoViewAttacher.OnViewTapListener onViewTapListener, ArrayList<Object> arrayList, boolean z) {
        this.mOnViewTapListener = onViewTapListener;
        this.mPreviewPhotos = arrayList;
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public int getCount() {
        return this.mPreviewPhotos == null ? 0 : Integer.MAX_VALUE;
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public View instantiateItem(ViewGroup viewGroup, int i) {
        BGAImageView bGAImageView = new BGAImageView(viewGroup.getContext());
        viewGroup.addView(bGAImageView, -1, -1);
        final BGABrowserPhotoViewAttacher bGABrowserPhotoViewAttacher = new BGABrowserPhotoViewAttacher(bGAImageView);
        bGABrowserPhotoViewAttacher.setOnViewTapListener(this.mOnViewTapListener);
        bGAImageView.setDelegate(new BGAImageView.Delegate() { // from class: jc.photopicker.adapter.BGAPhotoPageAdapter.1
            @Override // p477jc.photopicker.widget.BGAImageView.Delegate
            public void onDrawableChanged(Drawable drawable) {
                if (drawable == null || drawable.getIntrinsicHeight() <= drawable.getIntrinsicWidth() || drawable.getIntrinsicHeight() <= BGAPhotoPickerUtil.getScreenHeight()) {
                    bGABrowserPhotoViewAttacher.update();
                    return;
                }
                bGABrowserPhotoViewAttacher.setIsSetTopCrop(true);
                bGABrowserPhotoViewAttacher.setUpdateBaseMatrix();
            }
        });
        Object itemObject = getItemObject(i);
        if (itemObject instanceof Integer) {
            int intValue = ((Integer) itemObject).intValue();
            if (intValue > 0) {
                bGAImageView.setImageResource(intValue);
            } else {
                bGAImageView.setImageResource(C1908R.C1910drawable.jccore_bga_pp_ic_holder_dark);
            }
        } else if (itemObject instanceof String) {
            BGAImage.display(bGAImageView, C1908R.C1910drawable.jccore_bga_pp_ic_holder_dark, "" + itemObject, BGAPhotoPickerUtil.getScreenWidth(), BGAPhotoPickerUtil.getScreenHeight());
        } else if (itemObject instanceof byte[]) {
            BGAImage.display(bGAImageView, C1908R.C1910drawable.jccore_bga_pp_ic_holder_dark, (byte[]) itemObject, BGAPhotoPickerUtil.getScreenWidth(), BGAPhotoPickerUtil.getScreenHeight());
        }
        return bGAImageView;
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((View) obj);
    }

    public String getItem(int i) {
        ArrayList<Object> arrayList = this.mPreviewPhotos;
        if (arrayList != null && arrayList.size() >= 1) {
            Object obj = this.mPreviewPhotos.get(i % this.mPreviewPhotos.size());
            if (obj instanceof String) {
                return "" + obj;
            }
        }
        return "";
    }

    public Object getItemObject(int i) {
        ArrayList<Object> arrayList = this.mPreviewPhotos;
        if (arrayList == null || arrayList.size() < 1) {
            return null;
        }
        return this.mPreviewPhotos.get(i % this.mPreviewPhotos.size());
    }
}

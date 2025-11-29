package co.tinode.tinodesdk.basic.zlbum.p040ui.adapter;

import android.content.Context;
import android.net.Uri;
import android.support.p019v4.view.PagerAdapter;
import android.view.View;
import android.view.ViewGroup;
import co.tinode.tinodesdk.basic.zlbum.widget.AlbumViewPager;
import co.tinode.tinodesdk.basic.zlbum.widget.PhotoView;
import java.util.HashMap;
import java.util.List;

/* renamed from: co.tinode.tinodesdk.basic.zlbum.ui.adapter.AlbumAdapter */
/* loaded from: classes2.dex */
public class AlbumAdapter extends PagerAdapter {
    private Context mContext;
    private List<Object> mDataList;
    private HashMap<Integer, PhotoView> mViewCache = new HashMap<>();

    /* renamed from: co.tinode.tinodesdk.basic.zlbum.ui.adapter.AlbumAdapter$CloseInterface */
    /* loaded from: classes2.dex */
    public interface CloseInterface {
        void onClose();
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public AlbumAdapter(Context context, List<Object> list) {
        this.mContext = context;
        this.mDataList = list;
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public int getCount() {
        return this.mDataList.size();
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        super.setPrimaryItem(viewGroup, i, obj);
        ((AlbumViewPager) viewGroup).setCurrPhotoView(this.mViewCache.get(Integer.valueOf(i)));
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        PhotoView photoView = this.mViewCache.get(Integer.valueOf(i));
        if (photoView == null) {
            photoView = new PhotoView(this.mContext);
            photoView.openPullToFinish();
            photoView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            Object obj = this.mDataList.get(i);
            if (obj instanceof byte[]) {
                photoView.loadImageByte((byte[]) obj);
            } else if (obj instanceof Uri) {
                photoView.loadImage((Uri) obj);
            }
            this.mViewCache.put(Integer.valueOf(i), photoView);
        }
        viewGroup.addView(photoView);
        return photoView;
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((View) obj);
        if (this.mViewCache.get(Integer.valueOf(i)) != null) {
            this.mViewCache.remove(Integer.valueOf(i));
        }
    }
}

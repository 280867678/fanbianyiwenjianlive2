package co.tinode.tinodesdk.basic.zlbum.widget;

import android.content.Context;
import android.support.p019v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.View;
import co.tinode.tinodesdk.basic.zlbum.widget.pull.OnPullProgressListener;

/* loaded from: classes2.dex */
public class AlbumViewPager extends ViewPager {
    private PhotoView mCurrentView;
    private View.OnClickListener mOnClickListener;
    private OnPullProgressListener mProgressListener;

    public AlbumViewPager(Context context) {
        super(context);
    }

    public AlbumViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.view.ViewPager
    public boolean canScroll(View view, boolean z, int i, int i2, int i3) {
        if (view instanceof PhotoView) {
            return ((PhotoView) view).canScroll(i) || super.canScroll(view, z, i, i2, i3);
        }
        return super.canScroll(view, z, i, i2, i3);
    }

    public void setCurrPhotoView(PhotoView photoView) {
        this.mCurrentView = null;
        this.mCurrentView = photoView;
        this.mCurrentView.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tinodesdk.basic.zlbum.widget.AlbumViewPager.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (AlbumViewPager.this.mOnClickListener != null) {
                    AlbumViewPager.this.mOnClickListener.onClick(view);
                }
            }
        });
        this.mCurrentView.setOnPullProgressListener(new OnPullProgressListener() { // from class: co.tinode.tinodesdk.basic.zlbum.widget.AlbumViewPager.2
            @Override // co.tinode.tinodesdk.basic.zlbum.widget.pull.OnPullProgressListener
            public void startPull() {
                if (AlbumViewPager.this.mProgressListener != null) {
                    AlbumViewPager.this.mProgressListener.startPull();
                }
            }

            @Override // co.tinode.tinodesdk.basic.zlbum.widget.pull.OnPullProgressListener
            public void onProgress(float f) {
                if (AlbumViewPager.this.mProgressListener != null) {
                    AlbumViewPager.this.mProgressListener.onProgress(f);
                }
            }

            @Override // co.tinode.tinodesdk.basic.zlbum.widget.pull.OnPullProgressListener
            public void stopPull(boolean z) {
                if (AlbumViewPager.this.mProgressListener != null) {
                    AlbumViewPager.this.mProgressListener.stopPull(z);
                }
            }
        });
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.mOnClickListener = onClickListener;
    }

    public void setOnPullProgressListener(OnPullProgressListener onPullProgressListener) {
        this.mProgressListener = onPullProgressListener;
    }
}

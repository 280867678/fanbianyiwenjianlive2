package com.seven.movie.lvideo.mvp.view.rangeseek;

import android.content.Context;
import android.os.AsyncTask;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.view.rangeseek.FrameExtractor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes14.dex */
public class VideoThumbnailAdapter extends RecyclerView.Adapter<ThumbViewHolder> {
    private static final int DEFAULT_FRAME_COUNT = 10;
    private Context mContext;
    private long mDuration;
    private long mDurationLimit = 2147483647L;
    private FrameExtractor mFrameExtractor;
    private int maxRight;
    private float perSecond;
    private int right;
    private int screenWidth;

    public VideoThumbnailAdapter(Context context, FrameExtractor frameExtractor) {
        this.mContext = context;
        this.mFrameExtractor = frameExtractor;
        this.screenWidth = ((WindowManager) this.mContext.getSystemService("window")).getDefaultDisplay().getWidth();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ThumbViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new ThumbViewHolder(LayoutInflater.from(this.mContext).inflate(C4717R.C4724layout.video_thumb_item, viewGroup, false));
    }

    public void onBindViewHolder(ThumbViewHolder thumbViewHolder, int i) {
        this.perSecond = (((float) this.mDuration) / getItemCount()) / 1000.0f;
        ShareableBitmap shareableBitmap = thumbViewHolder.mBitmap;
        if (shareableBitmap != null) {
            shareableBitmap.release();
            thumbViewHolder.mBitmap = null;
        }
        ViewGroup.LayoutParams layoutParams = thumbViewHolder.thumbLayout.getLayoutParams();
        layoutParams.width = this.screenWidth / getItemCount();
        thumbViewHolder.thumbLayout.setLayoutParams(layoutParams);
        thumbViewHolder.task = this.mFrameExtractor.newTask(thumbViewHolder, TimeUnit.SECONDS.toNanos(i * this.perSecond));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        long j = this.mDuration;
        if (j == 0) {
            return 0;
        }
        long j2 = this.mDurationLimit;
        if (((int) (j / 1000)) > j2) {
            return Math.round((float) (((j / 1000) / j2) * 10));
        }
        return 10;
    }

    public long fetchDuration() {
        this.mDuration = this.mFrameExtractor.getVideoDuration();
        notifyDataSetChanged();
        return this.mDuration;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes14.dex */
    public static class ThumbViewHolder extends RecyclerView.ViewHolder implements FrameExtractor.Callback {
        ShareableBitmap mBitmap;
        AsyncTask<?, ?, ?> task;
        ImageView thumbImage;
        FrameLayout thumbLayout;

        ThumbViewHolder(@NonNull View view) {
            super(view);
            this.thumbLayout = (FrameLayout) view.findViewById(C4717R.C4722id.thumb_layout);
            this.thumbImage = (ImageView) view.findViewById(C4717R.C4722id.video_thumb);
        }

        @Override // com.seven.movie.lvideo.mvp.view.rangeseek.FrameExtractor.Callback
        public void onFrameExtracted(ShareableBitmap shareableBitmap, long j) {
            if (shareableBitmap != null) {
                this.mBitmap = shareableBitmap;
                this.thumbImage.setImageBitmap(shareableBitmap.getData());
            }
        }
    }
}

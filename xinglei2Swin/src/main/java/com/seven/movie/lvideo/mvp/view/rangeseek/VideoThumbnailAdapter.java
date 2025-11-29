package com.seven.movie.lvideo.mvp.view.rangeseek;

import android.content.Context;
import android.os.AsyncTask;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.mvp.view.rangeseek.FrameExtractor.Callback;
import java.util.concurrent.TimeUnit;

public class VideoThumbnailAdapter extends Adapter<ThumbViewHolder> {
    private static final int DEFAULT_FRAME_COUNT = 10;
    private Context mContext;
    private long mDuration;
    private long mDurationLimit = 2147483647L;
    private FrameExtractor mFrameExtractor;
    private int maxRight;
    private float perSecond;
    private int right;
    private int screenWidth;

    static class ThumbViewHolder extends ViewHolder implements Callback {
        ShareableBitmap mBitmap;
        AsyncTask<?, ?, ?> task;
        ImageView thumbImage;
        FrameLayout thumbLayout;

        ThumbViewHolder(@NonNull View view) {
            super(view);
            this.thumbLayout = (FrameLayout) view.findViewById(R.id.thumb_layout);
            this.thumbImage = (ImageView) view.findViewById(R.id.video_thumb);
        }

        public void onFrameExtracted(ShareableBitmap shareableBitmap, long j) {
            if (shareableBitmap != null) {
                this.mBitmap = shareableBitmap;
                this.thumbImage.setImageBitmap(shareableBitmap.getData());
            }
        }
    }

    public VideoThumbnailAdapter(Context context, FrameExtractor frameExtractor) {
        this.mContext = context;
        this.mFrameExtractor = frameExtractor;
        this.screenWidth = ((WindowManager) this.mContext.getSystemService("window")).getDefaultDisplay().getWidth();
    }

    public ThumbViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new ThumbViewHolder(LayoutInflater.from(this.mContext).inflate(R.layout.video_thumb_item, viewGroup, false));
    }

    public void onBindViewHolder(ThumbViewHolder thumbViewHolder, int i) {
        this.perSecond = (((float) this.mDuration) / ((float) getItemCount())) / 1000.0f;
        AtomicRefCounted atomicRefCounted = thumbViewHolder.mBitmap;
        if (atomicRefCounted != null) {
            atomicRefCounted.release();
            thumbViewHolder.mBitmap = null;
        }
        LayoutParams layoutParams = thumbViewHolder.thumbLayout.getLayoutParams();
        layoutParams.width = this.screenWidth / getItemCount();
        thumbViewHolder.thumbLayout.setLayoutParams(layoutParams);
        thumbViewHolder.task = this.mFrameExtractor.newTask(thumbViewHolder, TimeUnit.SECONDS.toNanos((long) (((float) i) * this.perSecond)));
    }

    public int getItemCount() {
        long j = this.mDuration;
        if (j == 0) {
            return 0;
        }
        long j2 = (long) ((int) (j / 1000));
        long j3 = this.mDurationLimit;
        return j2 > j3 ? Math.round((float) (((j / 1000) / j3) * 10)) : 10;
    }

    public long fetchDuration() {
        this.mDuration = this.mFrameExtractor.getVideoDuration();
        notifyDataSetChanged();
        return this.mDuration;
    }
}

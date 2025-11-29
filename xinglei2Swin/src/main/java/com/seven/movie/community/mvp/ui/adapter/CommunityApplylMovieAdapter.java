package com.seven.movie.community.mvp.ui.adapter;

import android.widget.ImageView;
import com.common.use.util.TimeUtils;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.content.bean.VideoListp;
import com.seven.movie.community.R;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\t"}, d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/CommunityApplylMovieAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/content/bean/VideoListp;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "data", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityApplylMovieAdapter extends HLWBaseAdapter<VideoListp, HLWBaseViewHolder> {
    public CommunityApplylMovieAdapter() {
        super(R.layout.item_apply_l_movie);
    }

    protected void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable VideoListp videoListp) {
        String str = "";
        if (videoListp != null) {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setText(R.id.tv_poster_video_duration, TimeUtils.stringForTime(videoListp.getDuration() * 1000));
            }
            if (hLWBaseViewHolder != null) {
                int i = R.id.tv_name;
                CharSequence vodName = videoListp.getVodName();
                if (vodName == null) {
                    vodName = str;
                }
                hLWBaseViewHolder.setText(i, vodName);
            }
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(R.id.tv_play_num, false);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(R.id.tv_good, false);
        }
        ImageView imageView = null;
        HImageConfig hImageConfig = hLWBaseViewHolder != null ? hLWBaseViewHolder.mHImageConfig : null;
        if (hLWBaseViewHolder != null) {
            imageView = (ImageView) hLWBaseViewHolder.getView(R.id.iv_video);
        }
        if (imageView != null && hImageConfig != null) {
            if (videoListp != null) {
                hLWBaseViewHolder = videoListp.getCoverImg();
                if (hLWBaseViewHolder != null) {
                    hImageConfig.loadImg(imageView, hLWBaseViewHolder);
                }
            }
            hLWBaseViewHolder = str;
            hImageConfig.loadImg(imageView, hLWBaseViewHolder);
        }
    }
}

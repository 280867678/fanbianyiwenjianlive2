package com.seven.movie.community.mvp.p073ui.adapter;

import android.widget.ImageView;
import com.common.use.util.TimeUtils;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.content.bean.VideoListp;
import com.seven.movie.community.C4334R;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/CommunityApplylMovieAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/content/bean/VideoListp;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "data", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.adapter.CommunityApplylMovieAdapter */
/* loaded from: classes11.dex */
public final class CommunityApplylMovieAdapter extends HLWBaseAdapter<VideoListp, HLWBaseViewHolder> {
    public CommunityApplylMovieAdapter() {
        super(C4334R.C4341layout.item_apply_l_movie);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable VideoListp videoListp) {
        String str;
        if (videoListp != null) {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setText(C4334R.C4339id.tv_poster_video_duration, TimeUtils.stringForTime(videoListp.getDuration() * 1000));
            }
            if (hLWBaseViewHolder != null) {
                int i = C4334R.C4339id.tv_name;
                String vodName = videoListp.getVodName();
                if (vodName == null) {
                    vodName = "";
                }
                hLWBaseViewHolder.setText(i, vodName);
            }
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(C4334R.C4339id.tv_play_num, false);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(C4334R.C4339id.tv_good, false);
        }
        ImageView imageView = null;
        HImageConfig hImageConfig = hLWBaseViewHolder != null ? hLWBaseViewHolder.mHImageConfig : null;
        if (hLWBaseViewHolder != null) {
            imageView = (ImageView) hLWBaseViewHolder.getView(C4334R.C4339id.iv_video);
        }
        if (imageView != null && hImageConfig != null) {
            if (videoListp == null || (str = videoListp.getCoverImg()) == null) {
                str = "";
            }
            hImageConfig.loadImg(imageView, str);
        }
    }
}

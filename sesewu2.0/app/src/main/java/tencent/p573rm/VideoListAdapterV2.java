package tencent.p573rm;

import com.qq.ssw.v2.nidongde.videolist.fragment.VideoListViewHolder;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p077bq.ImageLoaderHelper;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p523q3.Video;

/* renamed from: tencent.rm.a */
/* loaded from: classes.dex */
public class VideoListAdapterV2 extends BaseQuickAdapter<Video, VideoListViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public ImageLoaderHelper f20004q;

    public VideoListAdapterV2(ImageLoaderHelper bVar) {
        super(R.layout.video_detail_recommend_item, null);
        this.f20004q = bVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(VideoListViewHolder videoListViewHolder, Video bVar) {
        videoListViewHolder.onBind(this.f20004q, m8745e(), bVar);
    }
}

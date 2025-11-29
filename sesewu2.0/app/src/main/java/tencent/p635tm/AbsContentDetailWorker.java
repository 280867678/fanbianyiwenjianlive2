package tencent.p635tm;

import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;
import tencent.p554r3.IVideo;
import tencent.p583s1.outline;
import tencent.p616t3.RefreshCallback;
import tencent.p640tr.CompositeDisposable;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener;

/* renamed from: tencent.tm.a */
/* loaded from: classes.dex */
public abstract class AbsContentDetailWorker {
    private final CompositeDisposable disposable;
    private final RefreshCallback<VideoHome> searchCB;
    private final String serviceClassName;
    private final RefreshCallback<VideoDetails> videoDetailCB;

    public AbsContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
        this.serviceClassName = str;
        this.disposable = aVar;
        this.videoDetailCB = aVar2;
        this.searchCB = aVar3;
    }

    public final void fetchVideoDetailError() {
        this.videoDetailCB.mo3413r(0, "");
    }

    public final void fetchVideoDetailSuccess(VideoDetails cVar) {
        C5964j.m2153e(cVar, "videoDetails");
        this.videoDetailCB.mo3414q(0, cVar);
    }

    public ExoMediaSourceInterceptListener fetchVideoSourceInterceptorListener() {
        return null;
    }

    public final CompositeDisposable getDisposable() {
        return this.disposable;
    }

    public final RefreshCallback<VideoHome> getSearchCB() {
        return this.searchCB;
    }

    public final String getServiceClassName() {
        return this.serviceClassName;
    }

    public final RefreshCallback<VideoDetails> getVideoDetailCB() {
        return this.videoDetailCB;
    }

    public abstract void loadVideo(IVideo aVar);

    public abstract void search(int i, String str);

    public final void searchError() {
        this.searchCB.mo3413r(0, "");
    }

    public final void searchSuccess(VideoHome dVar) {
        C5964j.m2153e(dVar, "videoHome");
        this.searchCB.mo3414q(0, dVar);
    }

    public boolean supportLoadMoreRecommendVideos() {
        return true;
    }
}

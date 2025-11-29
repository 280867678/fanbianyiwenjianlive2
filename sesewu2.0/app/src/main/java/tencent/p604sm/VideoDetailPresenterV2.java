package tencent.p604sm;

import android.app.Activity;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import java.util.List;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p200fl.SearchOption;
import tencent.p256hf.HGPlatformService;
import tencent.p468oa.C4098j;
import tencent.p523q3.Video;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;
import tencent.p542qm.EnumC4689a;
import tencent.p585s3.RetrofitManager;
import tencent.p616t3.RefreshCallback;
import tencent.p635tm.AbsContentDetailWorker;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p762xp.AccountRepo;

/* renamed from: tencent.sm.b */
/* loaded from: classes.dex */
public class VideoDetailPresenterV2 {

    /* renamed from: a */
    public final CompositeDisposable f20351a;

    /* renamed from: b */
    public final String f20352b;

    /* renamed from: c */
    public AbstractC5345c f20353c;

    /* renamed from: d */
    public final RefreshCallback<VideoDetails> f20354d;

    /* renamed from: e */
    public int f20355e = 1;

    /* renamed from: f */
    public final RefreshCallback<VideoHome> f20356f;

    /* renamed from: g */
    public AbsContentDetailWorker f20357g;

    /* compiled from: VideoDetailPresenterV2.java */
    /* renamed from: tencent.sm.b$a */
    /* loaded from: classes.dex */
    public class C5343a implements RefreshCallback<VideoDetails> {
        public C5343a() {
        }

        @Override // tencent.p616t3.RefreshCallback
        /* renamed from: q */
        public void mo3414q(int i, VideoDetails cVar) {
            VideoDetails cVar2 = cVar;
            if (!cVar2.f17658a) {
                mo3413r(i, "未知錯誤");
                AbstractC5345c cVar3 = VideoDetailPresenterV2.this.f20353c;
                if (cVar3 != null) {
                    VideoDetailsActivityV2 videoDetailsActivityV2 = (VideoDetailsActivityV2) cVar3;
                    AnimatorSetCompat.m2317s0("获取视频信息失败,请稍后重试");
                    return;
                }
                return;
            }
            Video bVar = cVar2.f17659b;
            if (bVar.f17652b.isEmpty()) {
                Objects.requireNonNull(VideoDetailPresenterV2.this);
            }
            AbstractC5345c cVar4 = VideoDetailPresenterV2.this.f20353c;
            if (cVar4 != null) {
                VideoDetailsActivityV2 videoDetailsActivityV22 = (VideoDetailsActivityV2) cVar4;
                String str = bVar.f17652b;
                if (str == null) {
                    AnimatorSetCompat.m2317s0("获取视频信息失败,请稍后重试");
                    return;
                }
                if (str.isEmpty()) {
                    bVar.f17652b = videoDetailsActivityV22.f3009x.getTitle();
                }
                if (videoDetailsActivityV22.f3010y != null && !videoDetailsActivityV22.f2998W) {
                    String str2 = bVar.f17651a;
                    if (str2 != null && !str2.isEmpty()) {
                        videoDetailsActivityV22.f3010y.movieId = bVar.f17651a;
                    }
                    videoDetailsActivityV22.f3010y.url = bVar.f17654d;
                    videoDetailsActivityV22.f2998W = true;
                }
                videoDetailsActivityV22.f3003r.setTitle(bVar.f17652b);
                videoDetailsActivityV22.f3001p.release();
                videoDetailsActivityV22.f3011z.setUrl(bVar.f17654d).setVideoTitle(bVar.f17652b);
                if (bVar.f17657g.size() != 0) {
                    videoDetailsActivityV22.f3011z.setMapHeadData(bVar.f17657g);
                }
                videoDetailsActivityV22.f3011z.build(videoDetailsActivityV22.f3001p);
                videoDetailsActivityV22.f3006u.setVisibility(4);
                AccountRepo.m1210d().m1205i();
                videoDetailsActivityV22.f3001p.setSeekOnStart(0);
                videoDetailsActivityV22.f3001p.startPlayLogic();
                String str3 = bVar.f17656f;
                videoDetailsActivityV22.f2991P = str3;
                if (str3.isEmpty() && !videoDetailsActivityV22.f2992Q.isEmpty()) {
                    videoDetailsActivityV22.f2991P = videoDetailsActivityV22.f2992Q;
                }
                SearchOption aVar = videoDetailsActivityV22.f2994S;
                aVar.f9342a = videoDetailsActivityV22.f2991P;
                aVar.f9343b = bVar.f17655e;
                if (!videoDetailsActivityV22.f2995T) {
                    videoDetailsActivityV22.f2989D.m8741i().m9960i(false);
                    VideoDetailPresenterV2 bVar2 = videoDetailsActivityV22.f2993R;
                    SearchOption aVar2 = videoDetailsActivityV22.f2994S;
                    bVar2.f20355e = 1;
                    bVar2.f20357g.search(1, aVar2.f9342a);
                    videoDetailsActivityV22.f2995T = true;
                }
            }
        }

        @Override // tencent.p616t3.RefreshCallback
        /* renamed from: r */
        public void mo3413r(int i, String str) {
            AbstractC5345c cVar = VideoDetailPresenterV2.this.f20353c;
            if (cVar != null) {
                Objects.requireNonNull((VideoDetailsActivityV2) cVar);
                AnimatorSetCompat.m2317s0("获取视频信息失败,请稍后重试");
            }
        }
    }

    /* compiled from: VideoDetailPresenterV2.java */
    /* renamed from: tencent.sm.b$b */
    /* loaded from: classes.dex */
    public class C5344b implements RefreshCallback<VideoHome> {
        public C5344b() {
        }

        @Override // tencent.p616t3.RefreshCallback
        /* renamed from: q */
        public void mo3414q(int i, VideoHome dVar) {
            VideoHome dVar2 = dVar;
            VideoDetailPresenterV2 bVar = VideoDetailPresenterV2.this;
            AbstractC5345c cVar = bVar.f20353c;
            if (cVar != null) {
                if (!dVar2.f17660a) {
                    ((VideoDetailsActivityV2) cVar).m11433C("请求网络数据出错");
                    return;
                }
                List<Video> list = dVar2.f17662c;
                int i2 = bVar.f20355e;
                VideoDetailsActivityV2 videoDetailsActivityV2 = (VideoDetailsActivityV2) cVar;
                videoDetailsActivityV2.f2989D.m8741i().m9960i(true);
                if (list == null || list.size() == 0) {
                    videoDetailsActivityV2.f2989D.m8737p(videoDetailsActivityV2.f2988C);
                    LoadMoreModule i3 = videoDetailsActivityV2.f2989D.m8741i();
                    Objects.requireNonNull(i3);
                    LoadMoreModule.m9962g(i3, false, 1, null);
                } else {
                    if (i2 == 1) {
                        videoDetailsActivityV2.f2989D.m8735r(list);
                    } else {
                        videoDetailsActivityV2.f2989D.m8747b(list);
                    }
                    videoDetailsActivityV2.f2989D.m8741i().m9963f();
                    if (videoDetailsActivityV2.f3009x.mo4439u().equals(HGPlatformService.class.getName())) {
                        LoadMoreModule i4 = videoDetailsActivityV2.f2989D.m8741i();
                        Objects.requireNonNull(i4);
                        LoadMoreModule.m9962g(i4, false, 1, null);
                    }
                }
                if (list != null && list.size() != 0) {
                    VideoDetailPresenterV2.this.f20355e++;
                }
            }
        }

        @Override // tencent.p616t3.RefreshCallback
        /* renamed from: r */
        public void mo3413r(int i, String str) {
            AbstractC5345c cVar = VideoDetailPresenterV2.this.f20353c;
            if (cVar != null) {
                ((VideoDetailsActivityV2) cVar).m11433C(str);
            }
        }
    }

    /* compiled from: VideoDetailPresenterV2.java */
    /* renamed from: tencent.sm.b$c */
    /* loaded from: classes.dex */
    public interface AbstractC5345c {
    }

    public VideoDetailPresenterV2(RetrofitManager bVar, AbstractC5345c cVar, Activity activity, String str, CompositeDisposable aVar) {
        C5343a aVar2 = new C5343a();
        this.f20354d = aVar2;
        new C4098j();
        C5344b bVar2 = new C5344b();
        this.f20356f = bVar2;
        this.f20353c = cVar;
        this.f20351a = aVar;
        this.f20352b = str;
        this.f20357g = (AbsContentDetailWorker) Class.forName(EnumC4689a.m4488f(str).contendDetailWorkerName).getConstructor(String.class, CompositeDisposable.class, RefreshCallback.class, RefreshCallback.class).newInstance(str, aVar, aVar2, bVar2);
    }
}

package com.tencent.ugc;

import android.content.Context;
import android.os.Build;
import com.tencent.liteav.b.f;
import com.tencent.liteav.basic.c.e;
import com.tencent.liteav.basic.datareport.TXCDRApi;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.c.i;
import com.tencent.liteav.g.p;
import com.tencent.liteav.g.r;
import com.tencent.liteav.g.s;
import com.tencent.liteav.g.t;
import com.tencent.liteav.i.a;
import com.tencent.liteav.i.c;
import com.tencent.liteav.videoediter.ffmpeg.b;
import com.tencent.ugc.TXVideoEditConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class TXVideoJoiner {
    private static final String TAG = "TXVideoJoiner";
    private Context mContext;
    private b mQuickJointer;
    private f mTXCombineVideo;
    private TXVideoJoinerListener mTXVideoJoinerListener;
    private TXVideoPreviewListener mTXVideoPreviewListener;
    private p mVideoJoinGenerate;
    private r mVideoJoinPreview;
    private List<String> mVideoPathList;
    private c.b mTXCVideoPreviewListener = new c.b() { // from class: com.tencent.ugc.TXVideoJoiner.1
        @Override // com.tencent.liteav.i.c.b
        public void a(int i) {
            if (TXVideoJoiner.this.mTXVideoPreviewListener != null) {
                TXVideoJoiner.this.mTXVideoPreviewListener.onPreviewProgress(i);
            }
        }

        @Override // com.tencent.liteav.i.c.b
        public void a() {
            if (TXVideoJoiner.this.mTXVideoPreviewListener != null) {
                TXVideoJoiner.this.mTXVideoPreviewListener.onPreviewFinished();
            }
        }
    };
    private c.a mTXCVideoJoinerListener = new c.a() { // from class: com.tencent.ugc.TXVideoJoiner.2
        @Override // com.tencent.liteav.i.c.a
        public void a(float f) {
            if (TXVideoJoiner.this.mTXVideoJoinerListener != null) {
                TXVideoJoiner.this.mTXVideoJoinerListener.onJoinProgress(f);
            }
        }

        @Override // com.tencent.liteav.i.c.a
        public void a(a.d dVar) {
            TXVideoEditConstants.TXJoinerResult tXJoinerResult = new TXVideoEditConstants.TXJoinerResult();
            tXJoinerResult.retCode = dVar.f1207a;
            tXJoinerResult.descMsg = dVar.f1208b;
            if (tXJoinerResult.retCode == 0) {
                int p = i.a().p();
                int q = i.a().q();
                TXCDRApi.txReportDAU(TXVideoJoiner.this.mContext, com.tencent.liteav.basic.datareport.a.aY, p, "");
                TXCDRApi.txReportDAU(TXVideoJoiner.this.mContext, com.tencent.liteav.basic.datareport.a.aZ, q, "");
            }
            if (TXVideoJoiner.this.mTXVideoJoinerListener != null) {
                TXVideoJoiner.this.mTXVideoJoinerListener.onJoinComplete(tXJoinerResult);
            }
        }
    };
    private t mVideoSourceListConfig = t.a();
    private s mVideoOutputListConfig = s.r();

    /* loaded from: classes3.dex */
    public interface TXVideoJoinerListener {
        void onJoinComplete(TXVideoEditConstants.TXJoinerResult tXJoinerResult);

        void onJoinProgress(float f);
    }

    /* loaded from: classes3.dex */
    public interface TXVideoPreviewListener {
        void onPreviewFinished();

        void onPreviewProgress(int i);
    }

    public TXVideoJoiner(Context context) {
        TXCLog.init();
        this.mContext = context.getApplicationContext();
        TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.ax);
        TXCDRApi.initCrashReport(this.mContext);
        e.a().a((com.tencent.liteav.basic.c.f) null, this.mContext);
        this.mVideoJoinPreview = new r(this.mContext);
        this.mVideoJoinGenerate = new p(this.mContext);
        this.mTXCombineVideo = new f(context);
    }

    public int setVideoPathList(List<String> list) {
        if (list == null || list.size() == 0) {
            TXCLog.e(TAG, "==== setVideoPathList ==== is empty");
            return 0;
        }
        this.mVideoPathList = list;
        this.mVideoSourceListConfig.a(list);
        this.mTXCombineVideo.a(list);
        return this.mVideoSourceListConfig.b();
    }

    public void initWithPreview(TXVideoEditConstants.TXPreviewParam tXPreviewParam) {
        if (tXPreviewParam == null) {
            TXCLog.e(TAG, "=== initWithPreview === please set param not null");
            return;
        }
        TXCLog.i(TAG, "=== initWithPreview === rendeMode: " + tXPreviewParam.renderMode);
        a.f fVar = new a.f();
        fVar.f1211a = tXPreviewParam.videoView;
        fVar.f1212b = tXPreviewParam.renderMode;
        this.mVideoOutputListConfig.t = fVar.f1212b;
        r rVar = this.mVideoJoinPreview;
        if (rVar != null) {
            rVar.a(fVar);
        }
    }

    public void setTXVideoPreviewListener(TXVideoPreviewListener tXVideoPreviewListener) {
        TXCLog.i(TAG, "==== setTXVideoPreviewListener ====listener:" + tXVideoPreviewListener);
        this.mTXVideoPreviewListener = tXVideoPreviewListener;
        r rVar = this.mVideoJoinPreview;
        if (rVar == null) {
            return;
        }
        if (tXVideoPreviewListener == null) {
            rVar.a((c.b) null);
        } else {
            rVar.a(this.mTXCVideoPreviewListener);
        }
    }

    public void startPlay() {
        TXCLog.i(TAG, "==== startPlay ====");
        r rVar = this.mVideoJoinPreview;
        if (rVar != null) {
            rVar.a();
        }
    }

    public void pausePlay() {
        TXCLog.i(TAG, "==== pausePlay ====");
        r rVar = this.mVideoJoinPreview;
        if (rVar != null) {
            rVar.c();
        }
    }

    public void resumePlay() {
        TXCLog.i(TAG, "==== resumePlay ====");
        r rVar = this.mVideoJoinPreview;
        if (rVar != null) {
            rVar.d();
        }
    }

    public void stopPlay() {
        TXCLog.i(TAG, "==== stopPlay ====");
        r rVar = this.mVideoJoinPreview;
        if (rVar != null) {
            rVar.b();
        }
    }

    public void setVideoJoinerListener(TXVideoJoinerListener tXVideoJoinerListener) {
        TXCLog.i(TAG, "=== setVideoJoinerListener === listener:" + tXVideoJoinerListener);
        this.mTXVideoJoinerListener = tXVideoJoinerListener;
        p pVar = this.mVideoJoinGenerate;
        if (pVar == null) {
            return;
        }
        if (tXVideoJoinerListener == null) {
            pVar.a((c.a) null);
        } else {
            pVar.a(this.mTXCVideoJoinerListener);
        }
    }

    public void joinVideo(int i, String str) {
        p pVar;
        TXCLog.i(TAG, "==== joinVideo ====");
        int a2 = e.a().a((com.tencent.liteav.basic.c.f) null, this.mContext);
        if (a2 != 0 || e.a().c() == 2) {
            TXCLog.e(TAG, "joinVideo, checkErrCode = " + a2 + ", licenseVersionType = " + e.a().c());
            TXVideoEditConstants.TXJoinerResult tXJoinerResult = new TXVideoEditConstants.TXJoinerResult();
            tXJoinerResult.retCode = -5;
            tXJoinerResult.descMsg = "licence校验失败";
            TXVideoJoinerListener tXVideoJoinerListener = this.mTXVideoJoinerListener;
            if (tXVideoJoinerListener != null) {
                tXVideoJoinerListener.onJoinComplete(tXJoinerResult);
                return;
            }
            return;
        }
        s sVar = this.mVideoOutputListConfig;
        sVar.i = str;
        sVar.u = i;
        if (!quickJoin() && (pVar = this.mVideoJoinGenerate) != null) {
            pVar.a();
        }
    }

    public void cancel() {
        TXCLog.i(TAG, "==== cancel ====");
        p pVar = this.mVideoJoinGenerate;
        if (pVar != null) {
            pVar.b();
        }
        b bVar = this.mQuickJointer;
        if (bVar != null) {
            bVar.c();
            this.mQuickJointer = null;
        }
        f fVar = this.mTXCombineVideo;
        if (fVar != null) {
            fVar.a((c.a) null);
            this.mTXCombineVideo.b();
        }
    }

    private boolean quickJoin() {
        this.mQuickJointer = new b();
        this.mQuickJointer.a(this.mVideoPathList);
        this.mQuickJointer.a(this.mVideoOutputListConfig.i);
        boolean isMatchQuickJoin = isMatchQuickJoin();
        if (isMatchQuickJoin) {
            this.mQuickJointer.a(new b.a() { // from class: com.tencent.ugc.TXVideoJoiner.3
                @Override // com.tencent.liteav.videoediter.ffmpeg.b.a
                public void a(b bVar, int i, String str) {
                    bVar.c();
                    bVar.d();
                    TXVideoJoiner.this.mQuickJointer = null;
                    TXVideoEditConstants.TXJoinerResult tXJoinerResult = new TXVideoEditConstants.TXJoinerResult();
                    tXJoinerResult.retCode = i == 0 ? 0 : -1;
                    tXJoinerResult.descMsg = str;
                    if (TXVideoJoiner.this.mTXVideoJoinerListener != null) {
                        TXVideoJoiner.this.mTXVideoJoinerListener.onJoinComplete(tXJoinerResult);
                    }
                }

                @Override // com.tencent.liteav.videoediter.ffmpeg.b.a
                public void a(b bVar, float f) {
                    if (TXVideoJoiner.this.mTXVideoJoinerListener != null) {
                        TXVideoJoiner.this.mTXVideoJoinerListener.onJoinProgress(f);
                    }
                }
            });
            TXCLog.i(TAG, "==== quickJoin ====");
            this.mQuickJointer.b();
        }
        return isMatchQuickJoin;
    }

    private boolean isMatchQuickJoin() {
        boolean a2 = this.mQuickJointer.a();
        if (a2) {
            int e = this.mQuickJointer.e();
            int f = this.mQuickJointer.f();
            this.mVideoOutputListConfig.a(this.mVideoSourceListConfig.h());
            int[] a3 = com.tencent.liteav.j.c.a(this.mVideoOutputListConfig.u, e, f);
            a2 = e == a3[0] && f == a3[1];
        }
        if (a2 && isVideoDurationBiggerTooMuchThanAudio()) {
            return false;
        }
        return a2;
    }

    private boolean isVideoDurationBiggerTooMuchThanAudio() {
        if (Build.VERSION.SDK_INT >= 16) {
            com.tencent.liteav.g.e eVar = new com.tencent.liteav.g.e();
            for (int i = 0; i < this.mVideoPathList.size(); i++) {
                try {
                    eVar.a(this.mVideoPathList.get(i));
                } catch (IOException e) {
                    e.printStackTrace();
                }
                long j = eVar.j();
                long k = eVar.k();
                if (j <= 0 || k <= 0) {
                    return true;
                }
                if (j - k > 400000) {
                    TXCLog.i(TAG, "isVideoDurationBiggerTooMuchThanAudio, videoDuration = " + j + ", audioDuration = " + k);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0080, code lost:
        r2 = r2 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean hasBFrame() {
        if (Build.VERSION.SDK_INT >= 16) {
            com.tencent.liteav.g.e eVar = new com.tencent.liteav.g.e();
            int i = 0;
            while (i < this.mVideoPathList.size()) {
                long j = -1;
                try {
                    eVar.a(this.mVideoPathList.get(i));
                } catch (IOException e) {
                    e.printStackTrace();
                }
                int d = eVar.d();
                if (d <= 0) {
                    d = 1;
                }
                eVar.a(0L);
                while (true) {
                    long r = eVar.r();
                    TXCLog.i(TAG, "isMatchQuickJoin, video index = " + i + ", pts = " + r + ", lastVideoPts = " + j);
                    if (r < d * 1000000) {
                        if (r < j) {
                            eVar.o();
                            return true;
                        } else if (eVar.c(new com.tencent.liteav.d.e())) {
                            break;
                        } else {
                            j = r;
                        }
                    }
                }
            }
            eVar.o();
        }
        return false;
    }

    public void setSplitScreenList(List<TXVideoEditConstants.TXAbsoluteRect> list, int i, int i2) {
        TXCLog.i(TAG, "==== setSplitScreenList ====canvasWidth:" + i + ",canvasHeight:" + i2);
        if (list != null && list.size() > 0) {
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < list.size(); i3++) {
                TXVideoEditConstants.TXAbsoluteRect tXAbsoluteRect = list.get(i3);
                a.C0083a aVar = new a.C0083a();
                aVar.c = tXAbsoluteRect.width;
                aVar.d = tXAbsoluteRect.height;
                aVar.f1201a = tXAbsoluteRect.x;
                aVar.f1202b = tXAbsoluteRect.y;
                arrayList.add(aVar);
            }
            this.mTXCombineVideo.a(arrayList, i, i2);
        }
    }

    public void splitJoinVideo(int i, String str) {
        TXCLog.i(TAG, "==== splitJoinVideo ====");
        TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.aX);
        int a2 = e.a().a((com.tencent.liteav.basic.c.f) null, this.mContext);
        if (a2 != 0 || e.a().c() == 2) {
            TXCLog.e(TAG, "splitJoinVideo, checkErrCode = " + a2 + ", licenseVersionType = " + e.a().c());
            TXVideoEditConstants.TXJoinerResult tXJoinerResult = new TXVideoEditConstants.TXJoinerResult();
            tXJoinerResult.retCode = -5;
            tXJoinerResult.descMsg = "licence校验失败";
            TXVideoJoinerListener tXVideoJoinerListener = this.mTXVideoJoinerListener;
            if (tXVideoJoinerListener != null) {
                tXVideoJoinerListener.onJoinComplete(tXJoinerResult);
                return;
            }
            return;
        }
        f fVar = this.mTXCombineVideo;
        if (fVar != null) {
            fVar.a(str);
            this.mTXCombineVideo.a(this.mTXCVideoJoinerListener);
            this.mTXCombineVideo.a();
        }
    }
}

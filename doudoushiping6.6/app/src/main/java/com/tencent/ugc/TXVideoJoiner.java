package com.tencent.ugc;

import android.content.Context;
import android.os.Build;
import com.tencent.liteav.basic.datareport.C12415a;
import com.tencent.liteav.basic.datareport.TXCDRApi;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p361c.C12410e;
import com.tencent.liteav.basic.p361c.C12412f;
import com.tencent.liteav.p358b.C12385f;
import com.tencent.liteav.p372c.C12573i;
import com.tencent.liteav.p376g.C12703e;
import com.tencent.liteav.p376g.C12727p;
import com.tencent.liteav.p376g.C12740r;
import com.tencent.liteav.p376g.C12749s;
import com.tencent.liteav.p376g.C12750t;
import com.tencent.liteav.p378i.C12757a;
import com.tencent.liteav.p378i.C12775c;
import com.tencent.liteav.p379j.C12781c;
import com.tencent.liteav.videoediter.ffmpeg.C13007b;
import com.tencent.ugc.TXVideoEditConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class TXVideoJoiner {
    private static final String TAG = "TXVideoJoiner";
    private Context mContext;
    private C13007b mQuickJointer;
    private C12385f mTXCombineVideo;
    private TXVideoJoinerListener mTXVideoJoinerListener;
    private TXVideoPreviewListener mTXVideoPreviewListener;
    private C12727p mVideoJoinGenerate;
    private C12740r mVideoJoinPreview;
    private List<String> mVideoPathList;
    private C12775c.AbstractC12777b mTXCVideoPreviewListener = new C12775c.AbstractC12777b() { // from class: com.tencent.ugc.TXVideoJoiner.1
        @Override // com.tencent.liteav.p378i.C12775c.AbstractC12777b
        /* renamed from: a */
        public void mo26402a(int i) {
            if (TXVideoJoiner.this.mTXVideoPreviewListener != null) {
                TXVideoJoiner.this.mTXVideoPreviewListener.onPreviewProgress(i);
            }
        }

        @Override // com.tencent.liteav.p378i.C12775c.AbstractC12777b
        /* renamed from: a */
        public void mo26403a() {
            if (TXVideoJoiner.this.mTXVideoPreviewListener != null) {
                TXVideoJoiner.this.mTXVideoPreviewListener.onPreviewFinished();
            }
        }
    };
    private C12775c.AbstractC12776a mTXCVideoJoinerListener = new C12775c.AbstractC12776a() { // from class: com.tencent.ugc.TXVideoJoiner.2
        @Override // com.tencent.liteav.p378i.C12775c.AbstractC12776a
        /* renamed from: a */
        public void mo26401a(float f) {
            if (TXVideoJoiner.this.mTXVideoJoinerListener != null) {
                TXVideoJoiner.this.mTXVideoJoinerListener.onJoinProgress(f);
            }
        }

        @Override // com.tencent.liteav.p378i.C12775c.AbstractC12776a
        /* renamed from: a */
        public void mo26400a(C12757a.C12761d dVar) {
            TXVideoEditConstants.TXJoinerResult tXJoinerResult = new TXVideoEditConstants.TXJoinerResult();
            tXJoinerResult.retCode = dVar.f44360a;
            tXJoinerResult.descMsg = dVar.f44361b;
            if (tXJoinerResult.retCode == 0) {
                int p = C12573i.m29459a().m29431p();
                int q = C12573i.m29459a().m29430q();
                TXCDRApi.txReportDAU(TXVideoJoiner.this.mContext, C12415a.f42436aY, p, "");
                TXCDRApi.txReportDAU(TXVideoJoiner.this.mContext, C12415a.f42437aZ, q, "");
            }
            if (TXVideoJoiner.this.mTXVideoJoinerListener != null) {
                TXVideoJoiner.this.mTXVideoJoinerListener.onJoinComplete(tXJoinerResult);
            }
        }
    };
    private C12750t mVideoSourceListConfig = C12750t.m28482a();
    private C12749s mVideoOutputListConfig = C12749s.m28483r();

    /* loaded from: classes5.dex */
    public interface TXVideoJoinerListener {
        void onJoinComplete(TXVideoEditConstants.TXJoinerResult tXJoinerResult);

        void onJoinProgress(float f);
    }

    /* loaded from: classes5.dex */
    public interface TXVideoPreviewListener {
        void onPreviewFinished();

        void onPreviewProgress(int i);
    }

    public TXVideoJoiner(Context context) {
        TXCLog.init();
        this.mContext = context.getApplicationContext();
        TXCDRApi.txReportDAU(this.mContext, C12415a.f42461ax);
        TXCDRApi.initCrashReport(this.mContext);
        C12410e.m30122a().m30114a((C12412f) null, this.mContext);
        this.mVideoJoinPreview = new C12740r(this.mContext);
        this.mVideoJoinGenerate = new C12727p(this.mContext);
        this.mTXCombineVideo = new C12385f(context);
    }

    public int setVideoPathList(List<String> list) {
        if (list == null || list.size() == 0) {
            TXCLog.m29916e(TAG, "==== setVideoPathList ==== is empty");
            return 0;
        }
        this.mVideoPathList = list;
        this.mVideoSourceListConfig.m28481a(list);
        this.mTXCombineVideo.m30246a(list);
        return this.mVideoSourceListConfig.m28480b();
    }

    public void initWithPreview(TXVideoEditConstants.TXPreviewParam tXPreviewParam) {
        if (tXPreviewParam == null) {
            TXCLog.m29916e(TAG, "=== initWithPreview === please set param not null");
            return;
        }
        TXCLog.m29915i(TAG, "=== initWithPreview === rendeMode: " + tXPreviewParam.renderMode);
        C12757a.C12763f fVar = new C12757a.C12763f();
        fVar.f44366a = tXPreviewParam.videoView;
        fVar.f44367b = tXPreviewParam.renderMode;
        this.mVideoOutputListConfig.f44260t = fVar.f44367b;
        C12740r rVar = this.mVideoJoinPreview;
        if (rVar != null) {
            rVar.m28512a(fVar);
        }
    }

    public void setTXVideoPreviewListener(TXVideoPreviewListener tXVideoPreviewListener) {
        TXCLog.m29915i(TAG, "==== setTXVideoPreviewListener ====listener:" + tXVideoPreviewListener);
        this.mTXVideoPreviewListener = tXVideoPreviewListener;
        C12740r rVar = this.mVideoJoinPreview;
        if (rVar == null) {
            return;
        }
        if (tXVideoPreviewListener == null) {
            rVar.m28511a((C12775c.AbstractC12777b) null);
        } else {
            rVar.m28511a(this.mTXCVideoPreviewListener);
        }
    }

    public void startPlay() {
        TXCLog.m29915i(TAG, "==== startPlay ====");
        C12740r rVar = this.mVideoJoinPreview;
        if (rVar != null) {
            rVar.m28517a();
        }
    }

    public void pausePlay() {
        TXCLog.m29915i(TAG, "==== pausePlay ====");
        C12740r rVar = this.mVideoJoinPreview;
        if (rVar != null) {
            rVar.m28508c();
        }
    }

    public void resumePlay() {
        TXCLog.m29915i(TAG, "==== resumePlay ====");
        C12740r rVar = this.mVideoJoinPreview;
        if (rVar != null) {
            rVar.m28506d();
        }
    }

    public void stopPlay() {
        TXCLog.m29915i(TAG, "==== stopPlay ====");
        C12740r rVar = this.mVideoJoinPreview;
        if (rVar != null) {
            rVar.m28510b();
        }
    }

    public void setVideoJoinerListener(TXVideoJoinerListener tXVideoJoinerListener) {
        TXCLog.m29915i(TAG, "=== setVideoJoinerListener === listener:" + tXVideoJoinerListener);
        this.mTXVideoJoinerListener = tXVideoJoinerListener;
        C12727p pVar = this.mVideoJoinGenerate;
        if (pVar == null) {
            return;
        }
        if (tXVideoJoinerListener == null) {
            pVar.m28555a((C12775c.AbstractC12776a) null);
        } else {
            pVar.m28555a(this.mTXCVideoJoinerListener);
        }
    }

    public void joinVideo(int i, String str) {
        C12727p pVar;
        TXCLog.m29915i(TAG, "==== joinVideo ====");
        int a = C12410e.m30122a().m30114a((C12412f) null, this.mContext);
        if (a != 0 || C12410e.m30122a().m30103c() == 2) {
            TXCLog.m29916e(TAG, "joinVideo, checkErrCode = " + a + ", licenseVersionType = " + C12410e.m30122a().m30103c());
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
        C12749s sVar = this.mVideoOutputListConfig;
        sVar.f43359i = str;
        sVar.f44261u = i;
        if (!quickJoin() && (pVar = this.mVideoJoinGenerate) != null) {
            pVar.m28561a();
        }
    }

    public void cancel() {
        TXCLog.m29915i(TAG, "==== cancel ====");
        C12727p pVar = this.mVideoJoinGenerate;
        if (pVar != null) {
            pVar.m28554b();
        }
        C13007b bVar = this.mQuickJointer;
        if (bVar != null) {
            bVar.m27480c();
            this.mQuickJointer = null;
        }
        C12385f fVar = this.mTXCombineVideo;
        if (fVar != null) {
            fVar.m30248a((C12775c.AbstractC12776a) null);
            this.mTXCombineVideo.m30244b();
        }
    }

    private boolean quickJoin() {
        this.mQuickJointer = new C13007b();
        this.mQuickJointer.m27483a(this.mVideoPathList);
        this.mQuickJointer.m27484a(this.mVideoOutputListConfig.f43359i);
        boolean isMatchQuickJoin = isMatchQuickJoin();
        if (isMatchQuickJoin) {
            this.mQuickJointer.m27490a(new C13007b.AbstractC13012a() { // from class: com.tencent.ugc.TXVideoJoiner.3
                @Override // com.tencent.liteav.videoediter.ffmpeg.C13007b.AbstractC13012a
                /* renamed from: a */
                public void mo26398a(C13007b bVar, int i, String str) {
                    bVar.m27480c();
                    bVar.m27478d();
                    TXVideoJoiner.this.mQuickJointer = null;
                    TXVideoEditConstants.TXJoinerResult tXJoinerResult = new TXVideoEditConstants.TXJoinerResult();
                    tXJoinerResult.retCode = i == 0 ? 0 : -1;
                    tXJoinerResult.descMsg = str;
                    if (TXVideoJoiner.this.mTXVideoJoinerListener != null) {
                        TXVideoJoiner.this.mTXVideoJoinerListener.onJoinComplete(tXJoinerResult);
                    }
                }

                @Override // com.tencent.liteav.videoediter.ffmpeg.C13007b.AbstractC13012a
                /* renamed from: a */
                public void mo26399a(C13007b bVar, float f) {
                    if (TXVideoJoiner.this.mTXVideoJoinerListener != null) {
                        TXVideoJoiner.this.mTXVideoJoinerListener.onJoinProgress(f);
                    }
                }
            });
            TXCLog.m29915i(TAG, "==== quickJoin ====");
            this.mQuickJointer.m27482b();
        }
        return isMatchQuickJoin;
    }

    private boolean isMatchQuickJoin() {
        boolean a = this.mQuickJointer.m27492a();
        if (a) {
            int e = this.mQuickJointer.m27476e();
            int f = this.mQuickJointer.m27474f();
            this.mVideoOutputListConfig.m28486a(this.mVideoSourceListConfig.m28474h());
            int[] a2 = C12781c.m28433a(this.mVideoOutputListConfig.f44261u, e, f);
            a = e == a2[0] && f == a2[1];
        }
        if (a && isVideoDurationBiggerTooMuchThanAudio()) {
            return false;
        }
        return a;
    }

    private boolean isVideoDurationBiggerTooMuchThanAudio() {
        if (Build.VERSION.SDK_INT >= 16) {
            C12703e eVar = new C12703e();
            for (int i = 0; i < this.mVideoPathList.size(); i++) {
                try {
                    eVar.m28746a(this.mVideoPathList.get(i));
                } catch (IOException e) {
                    e.printStackTrace();
                }
                long j = eVar.m28732j();
                long k = eVar.m28731k();
                if (j <= 0 || k <= 0) {
                    return true;
                }
                if (j - k > 400000) {
                    TXCLog.m29915i(TAG, "isVideoDurationBiggerTooMuchThanAudio, videoDuration = " + j + ", audioDuration = " + k);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007c, code lost:
        r2 = r2 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean hasBFrame() {
        /*
            r13 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 0
            r2 = 16
            if (r0 < r2) goto L84
            com.tencent.liteav.g.e r0 = new com.tencent.liteav.g.e
            r0.<init>()
            r2 = 0
        Ld:
            java.util.List<java.lang.String> r3 = r13.mVideoPathList
            int r3 = r3.size()
            if (r2 >= r3) goto L81
            r3 = -1
            java.util.List<java.lang.String> r5 = r13.mVideoPathList     // Catch: java.io.IOException -> L23
            java.lang.Object r5 = r5.get(r2)     // Catch: java.io.IOException -> L23
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.io.IOException -> L23
            r0.m28746a(r5)     // Catch: java.io.IOException -> L23
            goto L27
        L23:
            r5 = move-exception
            r5.printStackTrace()
        L27:
            int r5 = r0.m28739d()
            r6 = 1
            if (r5 > 0) goto L2f
            r5 = 1
        L2f:
            r7 = 0
            r0.m28748a(r7)
        L34:
            long r7 = r0.m28724r()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "isMatchQuickJoin, video index = "
            r9.append(r10)
            r9.append(r2)
            java.lang.String r10 = ", pts = "
            r9.append(r10)
            r9.append(r7)
            java.lang.String r10 = ", lastVideoPts = "
            r9.append(r10)
            r9.append(r3)
            java.lang.String r9 = r9.toString()
            java.lang.String r10 = "TXVideoJoiner"
            com.tencent.liteav.basic.log.TXCLog.m29915i(r10, r9)
            long r9 = (long) r5
            r11 = 1000000(0xf4240, double:4.940656E-318)
            long r9 = r9 * r11
            int r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r11 < 0) goto L69
            goto L7c
        L69:
            int r9 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r9 >= 0) goto L71
            r0.m28727o()
            return r6
        L71:
            com.tencent.liteav.d.e r3 = new com.tencent.liteav.d.e
            r3.<init>()
            boolean r3 = r0.m28740c(r3)
            if (r3 == 0) goto L7f
        L7c:
            int r2 = r2 + 1
            goto Ld
        L7f:
            r3 = r7
            goto L34
        L81:
            r0.m28727o()
        L84:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.ugc.TXVideoJoiner.hasBFrame():boolean");
    }

    public void setSplitScreenList(List<TXVideoEditConstants.TXAbsoluteRect> list, int i, int i2) {
        TXCLog.m29915i(TAG, "==== setSplitScreenList ====canvasWidth:" + i + ",canvasHeight:" + i2);
        if (list != null && list.size() > 0) {
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < list.size(); i3++) {
                TXVideoEditConstants.TXAbsoluteRect tXAbsoluteRect = list.get(i3);
                C12757a.C12758a aVar = new C12757a.C12758a();
                aVar.f44351c = tXAbsoluteRect.width;
                aVar.f44352d = tXAbsoluteRect.height;
                aVar.f44349a = tXAbsoluteRect.f46634x;
                aVar.f44350b = tXAbsoluteRect.f46635y;
                arrayList.add(aVar);
            }
            this.mTXCombineVideo.m30245a(arrayList, i, i2);
        }
    }

    public void splitJoinVideo(int i, String str) {
        TXCLog.m29915i(TAG, "==== splitJoinVideo ====");
        TXCDRApi.txReportDAU(this.mContext, C12415a.f42435aX);
        int a = C12410e.m30122a().m30114a((C12412f) null, this.mContext);
        if (a != 0 || C12410e.m30122a().m30103c() == 2) {
            TXCLog.m29916e(TAG, "splitJoinVideo, checkErrCode = " + a + ", licenseVersionType = " + C12410e.m30122a().m30103c());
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
        C12385f fVar = this.mTXCombineVideo;
        if (fVar != null) {
            fVar.m30247a(str);
            this.mTXCombineVideo.m30248a(this.mTXCVideoJoinerListener);
            this.mTXCombineVideo.m30250a();
        }
    }
}

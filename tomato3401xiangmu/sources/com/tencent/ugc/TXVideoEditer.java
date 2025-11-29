package com.tencent.ugc;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.tencent.liteav.basic.c.e;
import com.tencent.liteav.basic.c.f;
import com.tencent.liteav.basic.datareport.TXCDRApi;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.c.d;
import com.tencent.liteav.c.i;
import com.tencent.liteav.c.j;
import com.tencent.liteav.c.k;
import com.tencent.liteav.d.c;
import com.tencent.liteav.e.ad;
import com.tencent.liteav.e.ae;
import com.tencent.liteav.e.ag;
import com.tencent.liteav.e.u;
import com.tencent.liteav.e.y;
import com.tencent.liteav.e.z;
import com.tencent.liteav.f.g;
import com.tencent.liteav.f.h;
import com.tencent.liteav.i.a;
import com.tencent.liteav.i.b;
import com.tencent.ugc.TXVideoEditConstants;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class TXVideoEditer {
    private static final String TAG = "TXVideoEditer";
    private Context mContext;
    private volatile boolean mIsPreviewStart;
    private TXThumbnailListener mTXThumbnailListener;
    private TXVideoCustomProcessListener mTXVideoCustomProcessListener;
    private TXVideoGenerateListener mTXVideoGenerateListener;
    private TXVideoPreviewListener mTXVideoPreviewListener;
    private TXVideoProcessListener mTXVideoProcessListener;
    private u mVideoAverageThumbnailGenerate;
    private y mVideoEditGenerate;
    private z mVideoEditerPreview;
    private ad mVideoProcessGenerate;
    private ae mVideoRecordGenerate;
    private ag mVideoTimelistThumbnailGenerate;
    private boolean mSmartLicenseSupport = true;
    private b.AbstractC0084b mTXCVideoCustomProcessListener = new b.AbstractC0084b() { // from class: com.tencent.ugc.TXVideoEditer.1
        @Override // com.tencent.liteav.i.b.AbstractC0084b
        public int a(int i, int i2, int i3, long j) {
            if (TXVideoEditer.this.mTXVideoCustomProcessListener != null) {
                return TXVideoEditer.this.mTXVideoCustomProcessListener.onTextureCustomProcess(i, i2, i3, j);
            }
            return 0;
        }

        @Override // com.tencent.liteav.i.b.AbstractC0084b
        public void a() {
            if (TXVideoEditer.this.mTXVideoCustomProcessListener != null) {
                TXVideoEditer.this.mTXVideoCustomProcessListener.onTextureDestroyed();
            }
        }
    };
    private b.e mTXCVideoProcessListener = new b.e() { // from class: com.tencent.ugc.TXVideoEditer.2
        @Override // com.tencent.liteav.i.b.e
        public void a(float f) {
            if (TXVideoEditer.this.mTXVideoProcessListener != null) {
                TXVideoEditer.this.mTXVideoProcessListener.onProcessProgress(f);
            }
        }

        @Override // com.tencent.liteav.i.b.e
        public void a(a.c cVar) {
            if (TXVideoEditer.this.mTXVideoProcessListener != null) {
                TXVideoEditConstants.TXGenerateResult tXGenerateResult = new TXVideoEditConstants.TXGenerateResult();
                tXGenerateResult.retCode = cVar.f1205a;
                tXGenerateResult.descMsg = cVar.f1206b;
                TXVideoEditer.this.mTXVideoProcessListener.onProcessComplete(tXGenerateResult);
            }
        }
    };
    private b.a mTXCThumbnailListener = new b.a() { // from class: com.tencent.ugc.TXVideoEditer.3
        @Override // com.tencent.liteav.i.b.a
        public void a(int i, long j, Bitmap bitmap) {
            if (TXVideoEditer.this.mTXThumbnailListener != null) {
                TXVideoEditer.this.mTXThumbnailListener.onThumbnail(i, j, bitmap);
            }
        }
    };
    private b.d mTXCVideoPreviewListener = new b.d() { // from class: com.tencent.ugc.TXVideoEditer.4
        @Override // com.tencent.liteav.i.b.d
        public void a(int i) {
            if (TXVideoEditer.this.mTXVideoPreviewListener != null) {
                TXVideoEditer.this.mTXVideoPreviewListener.onPreviewProgress(i);
            }
        }

        @Override // com.tencent.liteav.i.b.d
        public void a() {
            if (TXVideoEditer.this.mTXVideoPreviewListener != null) {
                TXVideoEditer.this.mTXVideoPreviewListener.onPreviewFinished();
            }
        }
    };
    private b.c mTXCVideoGenerateListener = new b.c() { // from class: com.tencent.ugc.TXVideoEditer.5
        @Override // com.tencent.liteav.i.b.c
        public void a(float f) {
            if (TXVideoEditer.this.mTXVideoGenerateListener != null) {
                TXVideoEditer.this.mTXVideoGenerateListener.onGenerateProgress(f);
            }
        }

        @Override // com.tencent.liteav.i.b.c
        public void a(a.c cVar) {
            TXVideoEditConstants.TXGenerateResult tXGenerateResult = new TXVideoEditConstants.TXGenerateResult();
            tXGenerateResult.retCode = cVar.f1205a;
            tXGenerateResult.descMsg = cVar.f1206b;
            if (tXGenerateResult.retCode == 0) {
                int p = i.a().p();
                int q = i.a().q();
                TXCDRApi.txReportDAU(TXVideoEditer.this.mContext, com.tencent.liteav.basic.datareport.a.aY, p, "");
                TXCDRApi.txReportDAU(TXVideoEditer.this.mContext, com.tencent.liteav.basic.datareport.a.aZ, q, "");
            }
            if (TXVideoEditer.this.mTXVideoGenerateListener != null) {
                TXVideoEditer.this.mTXVideoGenerateListener.onGenerateComplete(tXGenerateResult);
            }
        }
    };
    private i mVideoOutputConfig = i.a();
    private k mVideoSourceConfig = k.a();
    private j mVideoPreProcessConfig = j.a();
    private com.tencent.liteav.c.b mBgmConfig = com.tencent.liteav.c.b.a();
    private d mMotionFilterConfig = d.a();

    /* loaded from: classes3.dex */
    public interface TXPCMCallbackListener {
        TXAudioFrame onPCMCallback(TXAudioFrame tXAudioFrame);
    }

    /* loaded from: classes3.dex */
    public interface TXThumbnailListener {
        void onThumbnail(int i, long j, Bitmap bitmap);
    }

    /* loaded from: classes3.dex */
    public interface TXVideoCustomProcessListener {
        int onTextureCustomProcess(int i, int i2, int i3, long j);

        void onTextureDestroyed();
    }

    /* loaded from: classes3.dex */
    public interface TXVideoGenerateListener {
        void onGenerateComplete(TXVideoEditConstants.TXGenerateResult tXGenerateResult);

        void onGenerateProgress(float f);
    }

    /* loaded from: classes3.dex */
    public interface TXVideoPreviewListener {
        void onPreviewFinished();

        void onPreviewProgress(int i);
    }

    /* loaded from: classes3.dex */
    public interface TXVideoProcessListener {
        void onProcessComplete(TXVideoEditConstants.TXGenerateResult tXGenerateResult);

        void onProcessProgress(float f);
    }

    public TXVideoEditer(Context context) {
        TXCLog.init();
        this.mContext = context.getApplicationContext();
        TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.aw);
        TXCDRApi.initCrashReport(this.mContext);
        e.a().a((f) null, this.mContext);
        this.mVideoEditerPreview = new z(this.mContext);
        this.mVideoEditGenerate = new y(this.mContext);
        this.mVideoProcessGenerate = new ad(this.mContext);
        this.mVideoRecordGenerate = new ae(this.mContext);
        this.mVideoAverageThumbnailGenerate = new u(this.mContext);
        this.mVideoTimelistThumbnailGenerate = new ag(this.mContext);
    }

    public int setVideoPath(String str) {
        TXCLog.i(TAG, "=== setVideoPath === videoPath: " + str);
        k kVar = this.mVideoSourceConfig;
        kVar.f979a = str;
        return kVar.e();
    }

    private boolean isSmartLicense() {
        e.a().a((f) null, this.mContext);
        if (e.a().c() == -1) {
            this.mSmartLicenseSupport = false;
        } else if (e.a().c() == 2) {
            return true;
        }
        return false;
    }

    public void setCustomVideoProcessListener(TXVideoCustomProcessListener tXVideoCustomProcessListener) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "setCustomVideoProcessListener is not supported in UGC_Smart license");
            return;
        }
        this.mTXVideoCustomProcessListener = tXVideoCustomProcessListener;
        z zVar = this.mVideoEditerPreview;
        if (zVar != null) {
            zVar.a(this.mTXCVideoCustomProcessListener);
        }
        y yVar = this.mVideoEditGenerate;
        if (yVar != null) {
            yVar.a(this.mTXCVideoCustomProcessListener);
        }
    }

    public void setSpecialRatio(float f) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "setSpecialRatio is not supported in UGC_Smart license");
            return;
        }
        com.tencent.liteav.d.d d = this.mVideoPreProcessConfig.d();
        if (d == null) {
            d = new com.tencent.liteav.d.d();
        }
        d.a(f);
        d.b(0.0f);
        this.mVideoPreProcessConfig.a(d);
    }

    public void setFilter(Bitmap bitmap) {
        float f;
        float f2;
        if (isSmartLicense()) {
            TXCLog.e(TAG, "setFilter is not supported in UGC_Smart license");
            return;
        }
        com.tencent.liteav.d.d d = this.mVideoPreProcessConfig.d();
        if (d != null) {
            f2 = d.b();
            f = d.c();
        } else {
            f2 = 0.5f;
            f = 0.0f;
        }
        setFilter(bitmap, f2, null, f, 1.0f);
    }

    public void setFilter(Bitmap bitmap, float f, Bitmap bitmap2, float f2, float f3) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "setFilter is not supported in UGC_Smart license");
            return;
        }
        TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.aP);
        this.mVideoPreProcessConfig.a(new com.tencent.liteav.d.d(f3, bitmap, f, bitmap2, f2));
    }

    public void setBeautyFilter(int i, int i2) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "setBeautyFilter is not supported in UGC_Smart license");
            return;
        }
        TXCLog.i(TAG, "==== setBeautyFilter ==== beautyLevel: " + i + ",whiteningLevel:" + i2);
        this.mVideoPreProcessConfig.a(new c(i, i2));
    }

    public int setPictureList(List<Bitmap> list, int i) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "setBeautyFilter is not supported in UGC_Smart license");
            return -1;
        } else if (list == null || list.size() <= 0) {
            TXCLog.e(TAG, "setPictureList, bitmapList is empty!");
            return -1;
        } else {
            if (i <= 15) {
                TXCLog.i(TAG, "setPictureList, fps <= 15, set 15");
                i = 15;
            }
            if (i >= 30) {
                TXCLog.i(TAG, "setPictureList, fps >= 30, set 30");
                i = 30;
            }
            TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.aW);
            this.mVideoSourceConfig.a(list, i);
            this.mVideoEditerPreview.a(list, i);
            return 0;
        }
    }

    public long setPictureTransition(int i) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "setPictureTransition is not supported in UGC_Smart license");
            return 0L;
        }
        long a2 = this.mVideoEditerPreview.a(i);
        i.a().l = 1000 * a2;
        return a2;
    }

    public int setBGM(String str) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "setBGM is not supported in UGC_Smart license");
            return 0;
        }
        TXCLog.i(TAG, "==== setBGM ==== path: " + str);
        int a2 = !TextUtils.isEmpty(str) ? k.a().a(str) : 0;
        if (a2 != 0) {
            return a2;
        }
        TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.aQ);
        this.mBgmConfig.a(str);
        this.mVideoEditerPreview.b(str);
        stopPlay();
        return 0;
    }

    public void setBGMLoop(boolean z) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "setBGMLoop is not supported in UGC_Smart license");
            return;
        }
        TXCLog.i(TAG, "==== setBGMLoop ==== looping: " + z);
        this.mBgmConfig.e = z;
        this.mVideoEditerPreview.a(z);
    }

    public void setBGMAtVideoTime(long j) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "setBGMAtVideoTime is not supported in UGC_Smart license");
            return;
        }
        TXCLog.i(TAG, "==== setBGMAtVideoTime ==== videoStartTime: " + j);
        this.mBgmConfig.d = j;
        this.mVideoEditerPreview.a(j);
    }

    public void setBGMStartTime(long j, long j2) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "setBGMStartTime is not supported in UGC_Smart license");
            return;
        }
        TXCLog.i(TAG, "==== setBGMStartTime ==== startTime: " + j + ", endTime: " + j2);
        com.tencent.liteav.c.b bVar = this.mBgmConfig;
        bVar.f961b = j;
        bVar.c = j2;
        this.mVideoEditerPreview.a(j, j2);
    }

    public void setBGMVolume(float f) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "setBGMVolume is not supported in UGC_Smart license");
            return;
        }
        TXCLog.i(TAG, "==== setBGMVolume ==== volume: " + f);
        this.mBgmConfig.g = f;
        this.mVideoEditerPreview.b(f);
    }

    public void setBGMFadeInOutDuration(long j, long j2) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "setBGMFadeInOutDuration is not supported in UGC_Smart license");
            return;
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (!(i == 0 && j2 == 0) && i >= 0 && j2 >= 0) {
            com.tencent.liteav.c.b bVar = this.mBgmConfig;
            bVar.j = true;
            bVar.k = j;
            bVar.l = j2;
            return;
        }
        this.mBgmConfig.j = false;
    }

    public void setWaterMark(Bitmap bitmap, TXVideoEditConstants.TXRect tXRect) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "setWaterMark is not supported in UGC_Smart license");
            return;
        }
        TXCLog.i(TAG, "==== setWaterMark ==== waterMark: " + bitmap + ", rect: " + tXRect);
        TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.aU);
        a.g gVar = new a.g();
        gVar.c = tXRect.width;
        gVar.f1213a = tXRect.x;
        gVar.f1214b = tXRect.y;
        this.mVideoPreProcessConfig.a(new com.tencent.liteav.d.j(bitmap, gVar));
    }

    public void setTailWaterMark(Bitmap bitmap, TXVideoEditConstants.TXRect tXRect, int i) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "setTailWaterMark is not supported in UGC_Smart license");
            return;
        }
        TXCLog.i(TAG, "==== setTailWaterMark ==== tailWaterMark: " + bitmap + ", rect: " + tXRect + ", duration: " + i);
        TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.aV);
        a.g gVar = new a.g();
        gVar.c = tXRect.width;
        gVar.f1213a = tXRect.x;
        gVar.f1214b = tXRect.y;
        com.tencent.liteav.f.j.a().a(new com.tencent.liteav.d.i(bitmap, gVar, i));
    }

    public void setSubtitleList(List<TXVideoEditConstants.TXSubtitle> list) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "setSubtitleList is not supported in UGC_Smart license");
            return;
        }
        TXCLog.i(TAG, "==== setSubtitleList ==== subtitleList: " + list);
        if (list != null) {
            TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.aT);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                TXVideoEditConstants.TXSubtitle tXSubtitle = list.get(i);
                a.j jVar = new a.j();
                a.g gVar = new a.g();
                TXVideoEditConstants.TXRect tXRect = tXSubtitle.frame;
                gVar.c = tXRect.width;
                gVar.f1213a = tXRect.x;
                gVar.f1214b = tXRect.y;
                jVar.f1220b = gVar;
                jVar.f1219a = tXSubtitle.titleImage;
                jVar.c = tXSubtitle.startTime;
                jVar.d = tXSubtitle.endTime;
                arrayList.add(jVar);
            }
            h.a().a(arrayList);
            return;
        }
        h.a().a((List<a.j>) null);
    }

    public void setAnimatedPasterList(List<TXVideoEditConstants.TXAnimatedPaster> list) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "setAnimatedPasterList is not supported in UGC_Smart license");
            return;
        }
        TXCLog.i(TAG, "==== setAnimatedPasterList ==== animatedPasterList: " + list);
        if (list != null) {
            TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.aS);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                TXVideoEditConstants.TXAnimatedPaster tXAnimatedPaster = list.get(i);
                a.b bVar = new a.b();
                a.g gVar = new a.g();
                TXVideoEditConstants.TXRect tXRect = tXAnimatedPaster.frame;
                gVar.c = tXRect.width;
                gVar.f1213a = tXRect.x;
                gVar.f1214b = tXRect.y;
                bVar.f1204b = gVar;
                bVar.f1203a = tXAnimatedPaster.animatedPasterPathFolder;
                bVar.c = tXAnimatedPaster.startTime;
                bVar.d = tXAnimatedPaster.endTime;
                bVar.e = tXAnimatedPaster.rotation;
                arrayList.add(bVar);
            }
            com.tencent.liteav.f.a.a().a(arrayList);
            return;
        }
        com.tencent.liteav.f.a.a().a((List<a.b>) null);
    }

    public void setPasterList(List<TXVideoEditConstants.TXPaster> list) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "setPasterList is not supported in UGC_Smart license");
            return;
        }
        TXCLog.i(TAG, "==== setPasterList ==== pasterList: " + list);
        if (list != null) {
            TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.aR);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                TXVideoEditConstants.TXPaster tXPaster = list.get(i);
                a.e eVar = new a.e();
                a.g gVar = new a.g();
                TXVideoEditConstants.TXRect tXRect = tXPaster.frame;
                gVar.c = tXRect.width;
                gVar.f1213a = tXRect.x;
                gVar.f1214b = tXRect.y;
                eVar.f1210b = gVar;
                eVar.f1209a = tXPaster.pasterImage;
                eVar.c = tXPaster.startTime;
                eVar.d = tXPaster.endTime;
                arrayList.add(eVar);
            }
            com.tencent.liteav.f.f.a().a(arrayList);
            return;
        }
        com.tencent.liteav.f.f.a().a((List<a.e>) null);
    }

    public void setRenderRotation(int i) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "setRenderRotation is not supported in UGC_Smart license");
        } else {
            j.a().a(i);
        }
    }

    public void setSpeedList(List<TXVideoEditConstants.TXSpeed> list) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "setSpeedList is not supported in UGC_Smart license");
            return;
        }
        TXCLog.i(TAG, "==== setSpeedList ==== ");
        if (list != null) {
            TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.aL);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                TXVideoEditConstants.TXSpeed tXSpeed = list.get(i);
                a.i iVar = new a.i();
                iVar.f1217a = tXSpeed.speedLevel;
                iVar.f1218b = tXSpeed.startTime;
                iVar.c = tXSpeed.endTime;
                arrayList.add(iVar);
            }
            g.a().a(arrayList);
            return;
        }
        g.a().a((List<a.i>) null);
    }

    public void setRepeatPlay(List<TXVideoEditConstants.TXRepeat> list) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "setRepeatPlay is not supported in UGC_Smart license");
            return;
        }
        TXCLog.i(TAG, "==== setRepeatPlay ==== ");
        if (list != null) {
            TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.aM);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                TXVideoEditConstants.TXRepeat tXRepeat = list.get(i);
                a.h hVar = new a.h();
                hVar.c = tXRepeat.repeatTimes;
                hVar.f1215a = tXRepeat.startTime;
                hVar.f1216b = tXRepeat.endTime;
                arrayList.add(hVar);
            }
            com.tencent.liteav.c.f.a().a(arrayList);
            TXVideoEditConstants.TXRepeat tXRepeat2 = list.get(0);
            this.mVideoEditerPreview.c(tXRepeat2.startTime * 1000, tXRepeat2.endTime * 1000);
            return;
        }
        TXCLog.i(TAG, "==== cancel setRepeatPlay ==== ");
        com.tencent.liteav.c.f.a().a(null);
        this.mVideoEditerPreview.c(0L, 0L);
    }

    public void setReverse(boolean z) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "setReverse is not supported in UGC_Smart license");
            return;
        }
        TXCLog.i(TAG, "==== setReverse ====isReverse:" + z);
        if (z) {
            TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.aN);
        }
        this.mVideoEditerPreview.c();
        com.tencent.liteav.c.g.a().a(z);
    }

    public void startEffect(int i, long j) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "startEffect is not supported in UGC_Smart license");
            return;
        }
        TXCLog.i(TAG, "==== startEffect ==== type: " + i + ", startTime: " + j);
        TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.aO, i, "");
        com.tencent.liteav.d.f fVar = null;
        switch (i) {
            case 0:
                fVar = new com.tencent.liteav.d.f(2);
                break;
            case 1:
                fVar = new com.tencent.liteav.d.f(3);
                break;
            case 2:
                fVar = new com.tencent.liteav.d.f(0);
                break;
            case 3:
                fVar = new com.tencent.liteav.d.f(1);
                break;
            case 4:
                fVar = new com.tencent.liteav.d.f(4);
                break;
            case 5:
                fVar = new com.tencent.liteav.d.f(5);
                break;
            case 6:
                fVar = new com.tencent.liteav.d.f(6);
                break;
            case 7:
                fVar = new com.tencent.liteav.d.f(7);
                break;
            case 8:
                fVar = new com.tencent.liteav.d.f(8);
                break;
            case 9:
                fVar = new com.tencent.liteav.d.f(11);
                break;
            case 10:
                fVar = new com.tencent.liteav.d.f(10);
                break;
        }
        if (fVar != null) {
            if (com.tencent.liteav.c.g.a().b()) {
                fVar.c = j * 1000;
            } else {
                fVar.f1000b = j * 1000;
            }
            this.mMotionFilterConfig.a(fVar);
        }
    }

    public void stopEffect(int i, long j) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "stopEffect is not supported in UGC_Smart license");
            return;
        }
        TXCLog.i(TAG, "==== stopEffect ==== type: " + i + ", endTime: " + j);
        com.tencent.liteav.d.f b2 = this.mMotionFilterConfig.b();
        if (b2 == null) {
            return;
        }
        if (com.tencent.liteav.c.g.a().b()) {
            b2.f1000b = j * 1000;
        } else {
            b2.c = j * 1000;
        }
    }

    public void deleteLastEffect() {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "deleteLastEffect is not supported in UGC_Smart license");
            return;
        }
        TXCLog.i(TAG, "==== deleteLastEffect ====");
        this.mMotionFilterConfig.c();
    }

    public void deleteAllEffect() {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "deleteAllEffect is not supported in UGC_Smart license");
            return;
        }
        TXCLog.i(TAG, "==== deleteAllEffect ====");
        this.mMotionFilterConfig.e();
    }

    public void setVideoProcessListener(TXVideoProcessListener tXVideoProcessListener) {
        this.mTXVideoProcessListener = tXVideoProcessListener;
        if (tXVideoProcessListener == null) {
            ad adVar = this.mVideoProcessGenerate;
            if (adVar != null) {
                adVar.a((b.e) null);
            }
            ae aeVar = this.mVideoRecordGenerate;
            if (aeVar != null) {
                aeVar.a((b.e) null);
            }
            u uVar = this.mVideoAverageThumbnailGenerate;
            if (uVar != null) {
                uVar.a((b.e) null);
                return;
            }
            return;
        }
        ad adVar2 = this.mVideoProcessGenerate;
        if (adVar2 != null) {
            adVar2.a(this.mTXCVideoProcessListener);
        }
        ae aeVar2 = this.mVideoRecordGenerate;
        if (aeVar2 != null) {
            aeVar2.a(this.mTXCVideoProcessListener);
        }
        u uVar2 = this.mVideoAverageThumbnailGenerate;
        if (uVar2 != null) {
            uVar2.a(this.mTXCVideoProcessListener);
        }
    }

    public void getThumbnail(List<Long> list, int i, int i2, boolean z, TXThumbnailListener tXThumbnailListener) {
        if (list != null && list.size() != 0) {
            this.mTXThumbnailListener = tXThumbnailListener;
            com.tencent.liteav.c.h.a().i();
            com.tencent.liteav.c.h.a().a(z);
            ag agVar = this.mVideoTimelistThumbnailGenerate;
            if (agVar != null) {
                agVar.a(this.mTXCThumbnailListener);
                this.mVideoTimelistThumbnailGenerate.a(i);
                this.mVideoTimelistThumbnailGenerate.b(i2);
                this.mVideoTimelistThumbnailGenerate.b(z);
                this.mVideoTimelistThumbnailGenerate.a(list);
                this.mVideoTimelistThumbnailGenerate.a();
            }
        }
    }

    public void getThumbnail(int i, int i2, int i3, boolean z, TXThumbnailListener tXThumbnailListener) {
        com.tencent.liteav.c.h.a().i();
        this.mTXThumbnailListener = tXThumbnailListener;
        a.k kVar = new a.k();
        kVar.f1221a = i;
        kVar.f1222b = i2;
        kVar.c = i3;
        com.tencent.liteav.c.h.a().a(kVar);
        com.tencent.liteav.c.h.a().a(z);
        u uVar = this.mVideoAverageThumbnailGenerate;
        if (uVar != null) {
            uVar.a(this.mTXCThumbnailListener);
            this.mVideoAverageThumbnailGenerate.a(true);
            this.mVideoAverageThumbnailGenerate.b(z);
            this.mVideoAverageThumbnailGenerate.a();
        }
    }

    public void setThumbnail(TXVideoEditConstants.TXThumbnail tXThumbnail) {
        a.k kVar = new a.k();
        kVar.f1221a = tXThumbnail.count;
        kVar.f1222b = tXThumbnail.width;
        kVar.c = tXThumbnail.height;
        com.tencent.liteav.c.h.a().a(kVar);
    }

    public void setThumbnailListener(TXThumbnailListener tXThumbnailListener) {
        this.mTXThumbnailListener = tXThumbnailListener;
        if (tXThumbnailListener == null) {
            ad adVar = this.mVideoProcessGenerate;
            if (adVar != null) {
                adVar.a((b.a) null);
            }
            ae aeVar = this.mVideoRecordGenerate;
            if (aeVar != null) {
                aeVar.a((b.a) null);
            }
            u uVar = this.mVideoAverageThumbnailGenerate;
            if (uVar != null) {
                uVar.a((b.a) null);
            }
            ag agVar = this.mVideoTimelistThumbnailGenerate;
            if (agVar != null) {
                agVar.a((b.a) null);
                return;
            }
            return;
        }
        ad adVar2 = this.mVideoProcessGenerate;
        if (adVar2 != null) {
            adVar2.a(this.mTXCThumbnailListener);
        }
        ae aeVar2 = this.mVideoRecordGenerate;
        if (aeVar2 != null) {
            aeVar2.a(this.mTXCThumbnailListener);
        }
        u uVar2 = this.mVideoAverageThumbnailGenerate;
        if (uVar2 != null) {
            uVar2.a(this.mTXCThumbnailListener);
        }
        ag agVar2 = this.mVideoTimelistThumbnailGenerate;
        if (agVar2 != null) {
            agVar2.a(this.mTXCThumbnailListener);
        }
    }

    public void processVideo() {
        TXCLog.i(TAG, "=== processVideo ===");
        if (e.a().a((f) null, this.mContext) != 0 || (e.a().c() == 2 && !this.mSmartLicenseSupport)) {
            TXVideoEditConstants.TXGenerateResult tXGenerateResult = new TXVideoEditConstants.TXGenerateResult();
            tXGenerateResult.retCode = -5;
            tXGenerateResult.descMsg = "licence校验失败";
            TXVideoProcessListener tXVideoProcessListener = this.mTXVideoProcessListener;
            if (tXVideoProcessListener != null) {
                tXVideoProcessListener.onProcessComplete(tXGenerateResult);
                return;
            }
            return;
        }
        TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.ba);
        this.mVideoOutputConfig.o = com.tencent.liteav.j.f.a(1);
        i iVar = this.mVideoOutputConfig;
        iVar.j = 3;
        iVar.m = true;
        boolean f = this.mVideoSourceConfig.f();
        TXCLog.i(TAG, "allFullFrame:" + f);
        this.mVideoOutputConfig.r = f;
        if (f) {
            ae aeVar = this.mVideoRecordGenerate;
            if (aeVar != null) {
                aeVar.a();
                return;
            }
            return;
        }
        ad adVar = this.mVideoProcessGenerate;
        if (adVar != null) {
            adVar.a();
        }
    }

    public void release() {
        TXCLog.i(TAG, "=== release ===");
        i.a().o();
        k.a().g();
        com.tencent.liteav.c.c.a().h();
        com.tencent.liteav.c.g.a().c();
        com.tencent.liteav.c.f.a().c();
        g.a().d();
        j.a().f();
        h.a().c();
        com.tencent.liteav.f.f.a().c();
        com.tencent.liteav.f.a.a().c();
        d.a().e();
        com.tencent.liteav.c.b.a().b();
        com.tencent.liteav.f.j.a().i();
        com.tencent.liteav.c.h.a().j();
        z zVar = this.mVideoEditerPreview;
        if (zVar != null) {
            zVar.f();
        }
        ae aeVar = this.mVideoRecordGenerate;
        if (aeVar != null) {
            aeVar.c();
        }
        ad adVar = this.mVideoProcessGenerate;
        if (adVar != null) {
            adVar.c();
        }
        y yVar = this.mVideoEditGenerate;
        if (yVar != null) {
            yVar.c();
        }
        ag agVar = this.mVideoTimelistThumbnailGenerate;
        if (agVar != null) {
            agVar.c();
        }
        u uVar = this.mVideoAverageThumbnailGenerate;
        if (uVar != null) {
            uVar.c();
        }
        this.mTXCThumbnailListener = null;
        this.mTXCVideoCustomProcessListener = null;
        this.mTXCVideoGenerateListener = null;
        this.mTXCVideoPreviewListener = null;
        this.mTXCVideoProcessListener = null;
    }

    public void setTXVideoPreviewListener(TXVideoPreviewListener tXVideoPreviewListener) {
        this.mTXVideoPreviewListener = tXVideoPreviewListener;
        z zVar = this.mVideoEditerPreview;
        if (zVar == null) {
            return;
        }
        if (tXVideoPreviewListener == null) {
            zVar.a((b.d) null);
        } else {
            zVar.a(this.mTXCVideoPreviewListener);
        }
    }

    public void initWithPreview(TXVideoEditConstants.TXPreviewParam tXPreviewParam) {
        if (tXPreviewParam == null) {
            TXCLog.e(TAG, "=== initWithPreview === please set param not null");
            return;
        }
        TXCLog.i(TAG, "=== initWithPreview === rendeMode: " + tXPreviewParam.renderMode);
        a.f fVar = new a.f();
        fVar.f1212b = tXPreviewParam.renderMode;
        fVar.f1211a = tXPreviewParam.videoView;
        this.mVideoOutputConfig.s = fVar.f1212b;
        z zVar = this.mVideoEditerPreview;
        if (zVar != null) {
            zVar.a(fVar);
        }
    }

    public void startPlayFromTime(long j, long j2) {
        TXCLog.i(TAG, "==== startPlayFromTime ==== startTime: " + j + ", endTime: " + j2);
        if (this.mIsPreviewStart) {
            stopPlay();
        }
        this.mIsPreviewStart = true;
        if (this.mVideoEditerPreview != null) {
            com.tencent.liteav.c.c.a().b(j * 1000, 1000 * j2);
            this.mVideoEditerPreview.b(j, j2);
            this.mVideoEditerPreview.b();
        }
    }

    public void pausePlay() {
        TXCLog.i(TAG, "==== pausePlay ====");
        z zVar = this.mVideoEditerPreview;
        if (zVar != null) {
            zVar.e();
        }
    }

    public void resumePlay() {
        TXCLog.i(TAG, "==== resumePlay ====");
        z zVar = this.mVideoEditerPreview;
        if (zVar != null) {
            zVar.d();
        }
    }

    public void stopPlay() {
        TXCLog.i(TAG, "==== stopPlay ====");
        if (this.mIsPreviewStart) {
            z zVar = this.mVideoEditerPreview;
            if (zVar != null) {
                zVar.c();
            }
            this.mIsPreviewStart = false;
        }
    }

    public void previewAtTime(long j) {
        TXCLog.i(TAG, "==== previewAtTime ==== timeMs: " + j);
        z zVar = this.mVideoEditerPreview;
        if (zVar != null) {
            zVar.b(j);
        }
    }

    public void setVideoGenerateListener(TXVideoGenerateListener tXVideoGenerateListener) {
        TXCLog.i(TAG, "=== setVideoGenerateListener === listener:" + tXVideoGenerateListener);
        this.mTXVideoGenerateListener = tXVideoGenerateListener;
        y yVar = this.mVideoEditGenerate;
        if (yVar == null) {
            return;
        }
        if (tXVideoGenerateListener == null) {
            yVar.a((b.c) null);
        } else {
            yVar.a(this.mTXCVideoGenerateListener);
        }
    }

    public void setCutFromTime(long j, long j2) {
        TXCLog.i(TAG, "==== setCutFromTime ==== startTime: " + j + ", endTime: " + j2);
        TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.aK);
        com.tencent.liteav.c.c.a().a(j * 1000, j2 * 1000);
    }

    public void setVideoBitrate(int i) {
        TXCLog.i(TAG, "==== setVideoBitrate ==== videoBitrate: " + i);
        this.mVideoOutputConfig.p = i;
    }

    public void setAudioBitrate(int i) {
        TXCLog.i(TAG, "==== setAudioBitrate ==== audioBitrate: " + i);
        this.mVideoOutputConfig.q = i * 1024;
    }

    public void generateVideo(int i, String str) {
        TXCLog.i(TAG, "==== generateVideo ==== videoCompressed: " + i + ", videoOutputPath: " + str);
        if (e.a().a((f) null, this.mContext) != 0 || (e.a().c() == 2 && !this.mSmartLicenseSupport)) {
            TXVideoEditConstants.TXGenerateResult tXGenerateResult = new TXVideoEditConstants.TXGenerateResult();
            tXGenerateResult.retCode = -5;
            tXGenerateResult.descMsg = "licence校验失败";
            TXVideoGenerateListener tXVideoGenerateListener = this.mTXVideoGenerateListener;
            if (tXVideoGenerateListener != null) {
                tXVideoGenerateListener.onGenerateComplete(tXGenerateResult);
                return;
            }
            return;
        }
        i iVar = this.mVideoOutputConfig;
        iVar.i = str;
        iVar.j = i;
        iVar.m = false;
        y yVar = this.mVideoEditGenerate;
        if (yVar != null) {
            yVar.a();
        }
    }

    public void cancel() {
        TXCLog.i(TAG, "==== cancel ====");
        u uVar = this.mVideoAverageThumbnailGenerate;
        if (uVar != null) {
            uVar.b();
        }
        ag agVar = this.mVideoTimelistThumbnailGenerate;
        if (agVar != null) {
            agVar.b();
        }
        ae aeVar = this.mVideoRecordGenerate;
        if (aeVar != null) {
            aeVar.b();
        }
        ad adVar = this.mVideoProcessGenerate;
        if (adVar != null) {
            adVar.b();
        }
        y yVar = this.mVideoEditGenerate;
        if (yVar != null) {
            yVar.b();
        }
    }

    public void refreshOneFrame() {
        TXCLog.i(TAG, "==== refreshOneFrame ====");
        z zVar = this.mVideoEditerPreview;
        if (zVar != null) {
            zVar.a();
        }
    }

    public void setVideoVolume(float f) {
        TXCLog.i(TAG, "==== setVideoVolume ==== volume: " + f);
        this.mBgmConfig.f = f;
        z zVar = this.mVideoEditerPreview;
        if (zVar != null) {
            zVar.a(f);
        }
    }
}

package com.tencent.ugc;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.tencent.liteav.basic.datareport.C12415a;
import com.tencent.liteav.basic.datareport.TXCDRApi;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p361c.C12410e;
import com.tencent.liteav.basic.p361c.C12412f;
import com.tencent.liteav.p372c.C12566b;
import com.tencent.liteav.p372c.C12567c;
import com.tencent.liteav.p372c.C12568d;
import com.tencent.liteav.p372c.C12570f;
import com.tencent.liteav.p372c.C12571g;
import com.tencent.liteav.p372c.C12572h;
import com.tencent.liteav.p372c.C12573i;
import com.tencent.liteav.p372c.C12574j;
import com.tencent.liteav.p372c.C12575k;
import com.tencent.liteav.p373d.C12584c;
import com.tencent.liteav.p373d.C12585d;
import com.tencent.liteav.p373d.C12587f;
import com.tencent.liteav.p373d.C12590i;
import com.tencent.liteav.p373d.C12591j;
import com.tencent.liteav.p374e.C12612ad;
import com.tencent.liteav.p374e.C12617ae;
import com.tencent.liteav.p374e.C12619ag;
import com.tencent.liteav.p374e.C12657u;
import com.tencent.liteav.p374e.C12665y;
import com.tencent.liteav.p374e.C12668z;
import com.tencent.liteav.p375f.C12679a;
import com.tencent.liteav.p375f.C12685f;
import com.tencent.liteav.p375f.C12686g;
import com.tencent.liteav.p375f.C12687h;
import com.tencent.liteav.p375f.C12689j;
import com.tencent.liteav.p378i.C12757a;
import com.tencent.liteav.p378i.C12769b;
import com.tencent.liteav.p379j.C12784f;
import com.tencent.ugc.TXVideoEditConstants;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class TXVideoEditer {
    private static final String TAG = "TXVideoEditer";
    private Context mContext;
    private volatile boolean mIsPreviewStart;
    private TXThumbnailListener mTXThumbnailListener;
    private TXVideoCustomProcessListener mTXVideoCustomProcessListener;
    private TXVideoGenerateListener mTXVideoGenerateListener;
    private TXVideoPreviewListener mTXVideoPreviewListener;
    private TXVideoProcessListener mTXVideoProcessListener;
    private C12657u mVideoAverageThumbnailGenerate;
    private C12665y mVideoEditGenerate;
    private C12668z mVideoEditerPreview;
    private C12612ad mVideoProcessGenerate;
    private C12617ae mVideoRecordGenerate;
    private C12619ag mVideoTimelistThumbnailGenerate;
    private boolean mSmartLicenseSupport = true;
    private C12769b.AbstractC12771b mTXCVideoCustomProcessListener = new C12769b.AbstractC12771b() { // from class: com.tencent.ugc.TXVideoEditer.1
        @Override // com.tencent.liteav.p378i.C12769b.AbstractC12771b
        /* renamed from: a */
        public int mo26413a(int i, int i2, int i3, long j) {
            if (TXVideoEditer.this.mTXVideoCustomProcessListener != null) {
                return TXVideoEditer.this.mTXVideoCustomProcessListener.onTextureCustomProcess(i, i2, i3, j);
            }
            return 0;
        }

        @Override // com.tencent.liteav.p378i.C12769b.AbstractC12771b
        /* renamed from: a */
        public void mo26414a() {
            if (TXVideoEditer.this.mTXVideoCustomProcessListener != null) {
                TXVideoEditer.this.mTXVideoCustomProcessListener.onTextureDestroyed();
            }
        }
    };
    private C12769b.AbstractC12774e mTXCVideoProcessListener = new C12769b.AbstractC12774e() { // from class: com.tencent.ugc.TXVideoEditer.2
        @Override // com.tencent.liteav.p378i.C12769b.AbstractC12774e
        /* renamed from: a */
        public void mo26412a(float f) {
            if (TXVideoEditer.this.mTXVideoProcessListener != null) {
                TXVideoEditer.this.mTXVideoProcessListener.onProcessProgress(f);
            }
        }

        @Override // com.tencent.liteav.p378i.C12769b.AbstractC12774e
        /* renamed from: a */
        public void mo26411a(C12757a.C12760c cVar) {
            if (TXVideoEditer.this.mTXVideoProcessListener != null) {
                TXVideoEditConstants.TXGenerateResult tXGenerateResult = new TXVideoEditConstants.TXGenerateResult();
                tXGenerateResult.retCode = cVar.f44358a;
                tXGenerateResult.descMsg = cVar.f44359b;
                TXVideoEditer.this.mTXVideoProcessListener.onProcessComplete(tXGenerateResult);
            }
        }
    };
    private C12769b.AbstractC12770a mTXCThumbnailListener = new C12769b.AbstractC12770a() { // from class: com.tencent.ugc.TXVideoEditer.3
        @Override // com.tencent.liteav.p378i.C12769b.AbstractC12770a
        /* renamed from: a */
        public void mo26410a(int i, long j, Bitmap bitmap) {
            if (TXVideoEditer.this.mTXThumbnailListener != null) {
                TXVideoEditer.this.mTXThumbnailListener.onThumbnail(i, j, bitmap);
            }
        }
    };
    private C12769b.AbstractC12773d mTXCVideoPreviewListener = new C12769b.AbstractC12773d() { // from class: com.tencent.ugc.TXVideoEditer.4
        @Override // com.tencent.liteav.p378i.C12769b.AbstractC12773d
        /* renamed from: a */
        public void mo26408a(int i) {
            if (TXVideoEditer.this.mTXVideoPreviewListener != null) {
                TXVideoEditer.this.mTXVideoPreviewListener.onPreviewProgress(i);
            }
        }

        @Override // com.tencent.liteav.p378i.C12769b.AbstractC12773d
        /* renamed from: a */
        public void mo26409a() {
            if (TXVideoEditer.this.mTXVideoPreviewListener != null) {
                TXVideoEditer.this.mTXVideoPreviewListener.onPreviewFinished();
            }
        }
    };
    private C12769b.AbstractC12772c mTXCVideoGenerateListener = new C12769b.AbstractC12772c() { // from class: com.tencent.ugc.TXVideoEditer.5
        @Override // com.tencent.liteav.p378i.C12769b.AbstractC12772c
        /* renamed from: a */
        public void mo26407a(float f) {
            if (TXVideoEditer.this.mTXVideoGenerateListener != null) {
                TXVideoEditer.this.mTXVideoGenerateListener.onGenerateProgress(f);
            }
        }

        @Override // com.tencent.liteav.p378i.C12769b.AbstractC12772c
        /* renamed from: a */
        public void mo26406a(C12757a.C12760c cVar) {
            TXVideoEditConstants.TXGenerateResult tXGenerateResult = new TXVideoEditConstants.TXGenerateResult();
            tXGenerateResult.retCode = cVar.f44358a;
            tXGenerateResult.descMsg = cVar.f44359b;
            if (tXGenerateResult.retCode == 0) {
                int p = C12573i.m29459a().m29431p();
                int q = C12573i.m29459a().m29430q();
                TXCDRApi.txReportDAU(TXVideoEditer.this.mContext, C12415a.f42436aY, p, "");
                TXCDRApi.txReportDAU(TXVideoEditer.this.mContext, C12415a.f42437aZ, q, "");
            }
            if (TXVideoEditer.this.mTXVideoGenerateListener != null) {
                TXVideoEditer.this.mTXVideoGenerateListener.onGenerateComplete(tXGenerateResult);
            }
        }
    };
    private C12573i mVideoOutputConfig = C12573i.m29459a();
    private C12575k mVideoSourceConfig = C12575k.m29418a();
    private C12574j mVideoPreProcessConfig = C12574j.m29429a();
    private C12566b mBgmConfig = C12566b.m29507a();
    private C12568d mMotionFilterConfig = C12568d.m29493a();

    /* loaded from: classes5.dex */
    public interface TXPCMCallbackListener {
        TXAudioFrame onPCMCallback(TXAudioFrame tXAudioFrame);
    }

    /* loaded from: classes5.dex */
    public interface TXThumbnailListener {
        void onThumbnail(int i, long j, Bitmap bitmap);
    }

    /* loaded from: classes5.dex */
    public interface TXVideoCustomProcessListener {
        int onTextureCustomProcess(int i, int i2, int i3, long j);

        void onTextureDestroyed();
    }

    /* loaded from: classes5.dex */
    public interface TXVideoGenerateListener {
        void onGenerateComplete(TXVideoEditConstants.TXGenerateResult tXGenerateResult);

        void onGenerateProgress(float f);
    }

    /* loaded from: classes5.dex */
    public interface TXVideoPreviewListener {
        void onPreviewFinished();

        void onPreviewProgress(int i);
    }

    /* loaded from: classes5.dex */
    public interface TXVideoProcessListener {
        void onProcessComplete(TXVideoEditConstants.TXGenerateResult tXGenerateResult);

        void onProcessProgress(float f);
    }

    public TXVideoEditer(Context context) {
        TXCLog.init();
        this.mContext = context.getApplicationContext();
        TXCDRApi.txReportDAU(this.mContext, C12415a.f42460aw);
        TXCDRApi.initCrashReport(this.mContext);
        C12410e.m30122a().m30114a((C12412f) null, this.mContext);
        this.mVideoEditerPreview = new C12668z(this.mContext);
        this.mVideoEditGenerate = new C12665y(this.mContext);
        this.mVideoProcessGenerate = new C12612ad(this.mContext);
        this.mVideoRecordGenerate = new C12617ae(this.mContext);
        this.mVideoAverageThumbnailGenerate = new C12657u(this.mContext);
        this.mVideoTimelistThumbnailGenerate = new C12619ag(this.mContext);
    }

    public int setVideoPath(String str) {
        TXCLog.m29915i(TAG, "=== setVideoPath === videoPath: " + str);
        C12575k kVar = this.mVideoSourceConfig;
        kVar.f43382a = str;
        return kVar.m29412e();
    }

    private boolean isSmartLicense() {
        C12410e.m30122a().m30114a((C12412f) null, this.mContext);
        if (C12410e.m30122a().m30103c() == -1) {
            this.mSmartLicenseSupport = false;
        } else if (C12410e.m30122a().m30103c() == 2) {
            return true;
        }
        return false;
    }

    public void setCustomVideoProcessListener(TXVideoCustomProcessListener tXVideoCustomProcessListener) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setCustomVideoProcessListener is not supported in UGC_Smart license");
            return;
        }
        this.mTXVideoCustomProcessListener = tXVideoCustomProcessListener;
        C12668z zVar = this.mVideoEditerPreview;
        if (zVar != null) {
            zVar.m28977a(this.mTXCVideoCustomProcessListener);
        }
        C12665y yVar = this.mVideoEditGenerate;
        if (yVar != null) {
            yVar.m28993a(this.mTXCVideoCustomProcessListener);
        }
    }

    public void setSpecialRatio(float f) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setSpecialRatio is not supported in UGC_Smart license");
            return;
        }
        C12585d d = this.mVideoPreProcessConfig.m29422d();
        if (d == null) {
            d = new C12585d();
        }
        d.m29355a(f);
        d.m29353b(0.0f);
        this.mVideoPreProcessConfig.m29426a(d);
    }

    public void setFilter(Bitmap bitmap) {
        float f;
        float f2;
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setFilter is not supported in UGC_Smart license");
            return;
        }
        C12585d d = this.mVideoPreProcessConfig.m29422d();
        if (d != null) {
            f2 = d.m29354b();
            f = d.m29352c();
        } else {
            f2 = 0.5f;
            f = 0.0f;
        }
        setFilter(bitmap, f2, null, f, 1.0f);
    }

    public void setFilter(Bitmap bitmap, float f, Bitmap bitmap2, float f2, float f3) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setFilter is not supported in UGC_Smart license");
            return;
        }
        TXCDRApi.txReportDAU(this.mContext, C12415a.f42427aP);
        this.mVideoPreProcessConfig.m29426a(new C12585d(f3, bitmap, f, bitmap2, f2));
    }

    public void setBeautyFilter(int i, int i2) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setBeautyFilter is not supported in UGC_Smart license");
            return;
        }
        TXCLog.m29915i(TAG, "==== setBeautyFilter ==== beautyLevel: " + i + ",whiteningLevel:" + i2);
        this.mVideoPreProcessConfig.m29427a(new C12584c(i, i2));
    }

    public int setPictureList(List<Bitmap> list, int i) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setBeautyFilter is not supported in UGC_Smart license");
            return -1;
        } else if (list == null || list.size() <= 0) {
            TXCLog.m29916e(TAG, "setPictureList, bitmapList is empty!");
            return -1;
        } else {
            if (i <= 15) {
                TXCLog.m29915i(TAG, "setPictureList, fps <= 15, set 15");
                i = 15;
            }
            if (i >= 30) {
                TXCLog.m29915i(TAG, "setPictureList, fps >= 30, set 30");
                i = 30;
            }
            TXCDRApi.txReportDAU(this.mContext, C12415a.f42434aW);
            this.mVideoSourceConfig.m29416a(list, i);
            this.mVideoEditerPreview.m28974a(list, i);
            return 0;
        }
    }

    public long setPictureTransition(int i) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setPictureTransition is not supported in UGC_Smart license");
            return 0L;
        }
        long a = this.mVideoEditerPreview.m28986a(i);
        C12573i.m29459a().f43362l = 1000 * a;
        return a;
    }

    public int setBGM(String str) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setBGM is not supported in UGC_Smart license");
            return 0;
        }
        TXCLog.m29915i(TAG, "==== setBGM ==== path: " + str);
        int a = !TextUtils.isEmpty(str) ? C12575k.m29418a().m29417a(str) : 0;
        if (a != 0) {
            return a;
        }
        TXCDRApi.txReportDAU(this.mContext, C12415a.f42428aQ);
        this.mBgmConfig.m29506a(str);
        this.mVideoEditerPreview.m28967b(str);
        stopPlay();
        return 0;
    }

    public void setBGMLoop(boolean z) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setBGMLoop is not supported in UGC_Smart license");
            return;
        }
        TXCLog.m29915i(TAG, "==== setBGMLoop ==== looping: " + z);
        this.mBgmConfig.f43319e = z;
        this.mVideoEditerPreview.m28973a(z);
    }

    public void setBGMAtVideoTime(long j) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setBGMAtVideoTime is not supported in UGC_Smart license");
            return;
        }
        TXCLog.m29915i(TAG, "==== setBGMAtVideoTime ==== videoStartTime: " + j);
        this.mBgmConfig.f43318d = j;
        this.mVideoEditerPreview.m28984a(j);
    }

    public void setBGMStartTime(long j, long j2) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setBGMStartTime is not supported in UGC_Smart license");
            return;
        }
        TXCLog.m29915i(TAG, "==== setBGMStartTime ==== startTime: " + j + ", endTime: " + j2);
        C12566b bVar = this.mBgmConfig;
        bVar.f43316b = j;
        bVar.f43317c = j2;
        this.mVideoEditerPreview.m28983a(j, j2);
    }

    public void setBGMVolume(float f) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setBGMVolume is not supported in UGC_Smart license");
            return;
        }
        TXCLog.m29915i(TAG, "==== setBGMVolume ==== volume: " + f);
        this.mBgmConfig.f43321g = f;
        this.mVideoEditerPreview.m28971b(f);
    }

    public void setBGMFadeInOutDuration(long j, long j2) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setBGMFadeInOutDuration is not supported in UGC_Smart license");
        } else if (!(j == 0 && j2 == 0) && j >= 0 && j2 >= 0) {
            C12566b bVar = this.mBgmConfig;
            bVar.f43324j = true;
            bVar.f43325k = j;
            bVar.f43326l = j2;
        } else {
            this.mBgmConfig.f43324j = false;
        }
    }

    public void setWaterMark(Bitmap bitmap, TXVideoEditConstants.TXRect tXRect) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setWaterMark is not supported in UGC_Smart license");
            return;
        }
        TXCLog.m29915i(TAG, "==== setWaterMark ==== waterMark: " + bitmap + ", rect: " + tXRect);
        TXCDRApi.txReportDAU(this.mContext, C12415a.f42432aU);
        C12757a.C12764g gVar = new C12757a.C12764g();
        gVar.f44370c = tXRect.width;
        gVar.f44368a = tXRect.f46636x;
        gVar.f44369b = tXRect.f46637y;
        this.mVideoPreProcessConfig.m29425a(new C12591j(bitmap, gVar));
    }

    public void setTailWaterMark(Bitmap bitmap, TXVideoEditConstants.TXRect tXRect, int i) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setTailWaterMark is not supported in UGC_Smart license");
            return;
        }
        TXCLog.m29915i(TAG, "==== setTailWaterMark ==== tailWaterMark: " + bitmap + ", rect: " + tXRect + ", duration: " + i);
        TXCDRApi.txReportDAU(this.mContext, C12415a.f42433aV);
        C12757a.C12764g gVar = new C12757a.C12764g();
        gVar.f44370c = tXRect.width;
        gVar.f44368a = tXRect.f46636x;
        gVar.f44369b = tXRect.f46637y;
        C12689j.m28824a().m28823a(new C12590i(bitmap, gVar, i));
    }

    public void setSubtitleList(List<TXVideoEditConstants.TXSubtitle> list) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setSubtitleList is not supported in UGC_Smart license");
            return;
        }
        TXCLog.m29915i(TAG, "==== setSubtitleList ==== subtitleList: " + list);
        if (list != null) {
            TXCDRApi.txReportDAU(this.mContext, C12415a.f42431aT);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                TXVideoEditConstants.TXSubtitle tXSubtitle = list.get(i);
                C12757a.C12767j jVar = new C12757a.C12767j();
                C12757a.C12764g gVar = new C12757a.C12764g();
                gVar.f44370c = tXSubtitle.frame.width;
                gVar.f44368a = tXSubtitle.frame.f46636x;
                gVar.f44369b = tXSubtitle.frame.f46637y;
                jVar.f44378b = gVar;
                jVar.f44377a = tXSubtitle.titleImage;
                jVar.f44379c = tXSubtitle.startTime;
                jVar.f44380d = tXSubtitle.endTime;
                arrayList.add(jVar);
            }
            C12687h.m28843a().m28840a(arrayList);
            return;
        }
        C12687h.m28843a().m28840a((List<C12757a.C12767j>) null);
    }

    public void setAnimatedPasterList(List<TXVideoEditConstants.TXAnimatedPaster> list) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setAnimatedPasterList is not supported in UGC_Smart license");
            return;
        }
        TXCLog.m29915i(TAG, "==== setAnimatedPasterList ==== animatedPasterList: " + list);
        if (list != null) {
            TXCDRApi.txReportDAU(this.mContext, C12415a.f42430aS);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                TXVideoEditConstants.TXAnimatedPaster tXAnimatedPaster = list.get(i);
                C12757a.C12759b bVar = new C12757a.C12759b();
                C12757a.C12764g gVar = new C12757a.C12764g();
                gVar.f44370c = tXAnimatedPaster.frame.width;
                gVar.f44368a = tXAnimatedPaster.frame.f46636x;
                gVar.f44369b = tXAnimatedPaster.frame.f46637y;
                bVar.f44354b = gVar;
                bVar.f44353a = tXAnimatedPaster.animatedPasterPathFolder;
                bVar.f44355c = tXAnimatedPaster.startTime;
                bVar.f44356d = tXAnimatedPaster.endTime;
                bVar.f44357e = tXAnimatedPaster.rotation;
                arrayList.add(bVar);
            }
            C12679a.m28937a().m28933a(arrayList);
            return;
        }
        C12679a.m28937a().m28933a((List<C12757a.C12759b>) null);
    }

    public void setPasterList(List<TXVideoEditConstants.TXPaster> list) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setPasterList is not supported in UGC_Smart license");
            return;
        }
        TXCLog.m29915i(TAG, "==== setPasterList ==== pasterList: " + list);
        if (list != null) {
            TXCDRApi.txReportDAU(this.mContext, C12415a.f42429aR);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                TXVideoEditConstants.TXPaster tXPaster = list.get(i);
                C12757a.C12762e eVar = new C12757a.C12762e();
                C12757a.C12764g gVar = new C12757a.C12764g();
                gVar.f44370c = tXPaster.frame.width;
                gVar.f44368a = tXPaster.frame.f46636x;
                gVar.f44369b = tXPaster.frame.f46637y;
                eVar.f44363b = gVar;
                eVar.f44362a = tXPaster.pasterImage;
                eVar.f44364c = tXPaster.startTime;
                eVar.f44365d = tXPaster.endTime;
                arrayList.add(eVar);
            }
            C12685f.m28858a().m28855a(arrayList);
            return;
        }
        C12685f.m28858a().m28855a((List<C12757a.C12762e>) null);
    }

    public void setRenderRotation(int i) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setRenderRotation is not supported in UGC_Smart license");
        } else {
            C12574j.m29429a().m29428a(i);
        }
    }

    public void setSpeedList(List<TXVideoEditConstants.TXSpeed> list) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setSpeedList is not supported in UGC_Smart license");
            return;
        }
        TXCLog.m29915i(TAG, "==== setSpeedList ==== ");
        if (list != null) {
            TXCDRApi.txReportDAU(this.mContext, C12415a.f42423aL);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                TXVideoEditConstants.TXSpeed tXSpeed = list.get(i);
                C12757a.C12766i iVar = new C12757a.C12766i();
                iVar.f44374a = tXSpeed.speedLevel;
                iVar.f44375b = tXSpeed.startTime;
                iVar.f44376c = tXSpeed.endTime;
                arrayList.add(iVar);
            }
            C12686g.m28851a().m28848a(arrayList);
            return;
        }
        C12686g.m28851a().m28848a((List<C12757a.C12766i>) null);
    }

    public void setRepeatPlay(List<TXVideoEditConstants.TXRepeat> list) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setRepeatPlay is not supported in UGC_Smart license");
            return;
        }
        TXCLog.m29915i(TAG, "==== setRepeatPlay ==== ");
        if (list != null) {
            TXCDRApi.txReportDAU(this.mContext, C12415a.f42424aM);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                TXVideoEditConstants.TXRepeat tXRepeat = list.get(i);
                C12757a.C12765h hVar = new C12757a.C12765h();
                hVar.f44373c = tXRepeat.repeatTimes;
                hVar.f44371a = tXRepeat.startTime;
                hVar.f44372b = tXRepeat.endTime;
                arrayList.add(hVar);
            }
            C12570f.m29484a().m29483a(arrayList);
            TXVideoEditConstants.TXRepeat tXRepeat2 = list.get(0);
            this.mVideoEditerPreview.m28964c(tXRepeat2.startTime * 1000, tXRepeat2.endTime * 1000);
            return;
        }
        TXCLog.m29915i(TAG, "==== cancel setRepeatPlay ==== ");
        C12570f.m29484a().m29483a(null);
        this.mVideoEditerPreview.m28964c(0L, 0L);
    }

    public void setReverse(boolean z) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setReverse is not supported in UGC_Smart license");
            return;
        }
        TXCLog.m29915i(TAG, "==== setReverse ====isReverse:" + z);
        if (z) {
            TXCDRApi.txReportDAU(this.mContext, C12415a.f42425aN);
        }
        this.mVideoEditerPreview.m28966c();
        C12571g.m29480a().m29479a(z);
    }

    public void startEffect(int i, long j) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "startEffect is not supported in UGC_Smart license");
            return;
        }
        TXCLog.m29915i(TAG, "==== startEffect ==== type: " + i + ", startTime: " + j);
        TXCDRApi.txReportDAU(this.mContext, C12415a.f42426aO, i, "");
        C12587f fVar = null;
        switch (i) {
            case 0:
                fVar = new C12587f(2);
                break;
            case 1:
                fVar = new C12587f(3);
                break;
            case 2:
                fVar = new C12587f(0);
                break;
            case 3:
                fVar = new C12587f(1);
                break;
            case 4:
                fVar = new C12587f(4);
                break;
            case 5:
                fVar = new C12587f(5);
                break;
            case 6:
                fVar = new C12587f(6);
                break;
            case 7:
                fVar = new C12587f(7);
                break;
            case 8:
                fVar = new C12587f(8);
                break;
            case 9:
                fVar = new C12587f(11);
                break;
            case 10:
                fVar = new C12587f(10);
                break;
        }
        if (fVar != null) {
            if (C12571g.m29480a().m29478b()) {
                fVar.f43454c = j * 1000;
            } else {
                fVar.f43453b = j * 1000;
            }
            this.mMotionFilterConfig.m29492a(fVar);
        }
    }

    public void stopEffect(int i, long j) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "stopEffect is not supported in UGC_Smart license");
            return;
        }
        TXCLog.m29915i(TAG, "==== stopEffect ==== type: " + i + ", endTime: " + j);
        C12587f b = this.mMotionFilterConfig.m29491b();
        if (b == null) {
            return;
        }
        if (C12571g.m29480a().m29478b()) {
            b.f43453b = j * 1000;
        } else {
            b.f43454c = j * 1000;
        }
    }

    public void deleteLastEffect() {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "deleteLastEffect is not supported in UGC_Smart license");
            return;
        }
        TXCLog.m29915i(TAG, "==== deleteLastEffect ====");
        this.mMotionFilterConfig.m29490c();
    }

    public void deleteAllEffect() {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "deleteAllEffect is not supported in UGC_Smart license");
            return;
        }
        TXCLog.m29915i(TAG, "==== deleteAllEffect ====");
        this.mMotionFilterConfig.m29488e();
    }

    public void setVideoProcessListener(TXVideoProcessListener tXVideoProcessListener) {
        this.mTXVideoProcessListener = tXVideoProcessListener;
        if (tXVideoProcessListener == null) {
            C12612ad adVar = this.mVideoProcessGenerate;
            if (adVar != null) {
                adVar.m29208a((C12769b.AbstractC12774e) null);
            }
            C12617ae aeVar = this.mVideoRecordGenerate;
            if (aeVar != null) {
                aeVar.m29208a((C12769b.AbstractC12774e) null);
            }
            C12657u uVar = this.mVideoAverageThumbnailGenerate;
            if (uVar != null) {
                uVar.m29056a((C12769b.AbstractC12774e) null);
                return;
            }
            return;
        }
        C12612ad adVar2 = this.mVideoProcessGenerate;
        if (adVar2 != null) {
            adVar2.m29208a(this.mTXCVideoProcessListener);
        }
        C12617ae aeVar2 = this.mVideoRecordGenerate;
        if (aeVar2 != null) {
            aeVar2.m29208a(this.mTXCVideoProcessListener);
        }
        C12657u uVar2 = this.mVideoAverageThumbnailGenerate;
        if (uVar2 != null) {
            uVar2.m29056a(this.mTXCVideoProcessListener);
        }
    }

    public void getThumbnail(List<Long> list, int i, int i2, boolean z, TXThumbnailListener tXThumbnailListener) {
        if (list != null && list.size() != 0) {
            this.mTXThumbnailListener = tXThumbnailListener;
            C12572h.m29476a().m29462i();
            C12572h.m29476a().m29471a(z);
            C12619ag agVar = this.mVideoTimelistThumbnailGenerate;
            if (agVar != null) {
                agVar.m29200a(this.mTXCThumbnailListener);
                this.mVideoTimelistThumbnailGenerate.m29202a(i);
                this.mVideoTimelistThumbnailGenerate.m29198b(i2);
                this.mVideoTimelistThumbnailGenerate.m29197b(z);
                this.mVideoTimelistThumbnailGenerate.m29199a(list);
                this.mVideoTimelistThumbnailGenerate.mo28997a();
            }
        }
    }

    public void getThumbnail(int i, int i2, int i3, boolean z, TXThumbnailListener tXThumbnailListener) {
        C12572h.m29476a().m29462i();
        this.mTXThumbnailListener = tXThumbnailListener;
        C12757a.C12768k kVar = new C12757a.C12768k();
        kVar.f44381a = i;
        kVar.f44382b = i2;
        kVar.f44383c = i3;
        C12572h.m29476a().m29473a(kVar);
        C12572h.m29476a().m29471a(z);
        C12657u uVar = this.mVideoAverageThumbnailGenerate;
        if (uVar != null) {
            uVar.m29057a(this.mTXCThumbnailListener);
            this.mVideoAverageThumbnailGenerate.m29124a(true);
            this.mVideoAverageThumbnailGenerate.m29054b(z);
            this.mVideoAverageThumbnailGenerate.mo28997a();
        }
    }

    public void setThumbnail(TXVideoEditConstants.TXThumbnail tXThumbnail) {
        C12757a.C12768k kVar = new C12757a.C12768k();
        kVar.f44381a = tXThumbnail.count;
        kVar.f44382b = tXThumbnail.width;
        kVar.f44383c = tXThumbnail.height;
        C12572h.m29476a().m29473a(kVar);
    }

    public void setThumbnailListener(TXThumbnailListener tXThumbnailListener) {
        this.mTXThumbnailListener = tXThumbnailListener;
        if (tXThumbnailListener == null) {
            C12612ad adVar = this.mVideoProcessGenerate;
            if (adVar != null) {
                adVar.m29209a((C12769b.AbstractC12770a) null);
            }
            C12617ae aeVar = this.mVideoRecordGenerate;
            if (aeVar != null) {
                aeVar.m29209a((C12769b.AbstractC12770a) null);
            }
            C12657u uVar = this.mVideoAverageThumbnailGenerate;
            if (uVar != null) {
                uVar.m29057a((C12769b.AbstractC12770a) null);
            }
            C12619ag agVar = this.mVideoTimelistThumbnailGenerate;
            if (agVar != null) {
                agVar.m29200a((C12769b.AbstractC12770a) null);
                return;
            }
            return;
        }
        C12612ad adVar2 = this.mVideoProcessGenerate;
        if (adVar2 != null) {
            adVar2.m29209a(this.mTXCThumbnailListener);
        }
        C12617ae aeVar2 = this.mVideoRecordGenerate;
        if (aeVar2 != null) {
            aeVar2.m29209a(this.mTXCThumbnailListener);
        }
        C12657u uVar2 = this.mVideoAverageThumbnailGenerate;
        if (uVar2 != null) {
            uVar2.m29057a(this.mTXCThumbnailListener);
        }
        C12619ag agVar2 = this.mVideoTimelistThumbnailGenerate;
        if (agVar2 != null) {
            agVar2.m29200a(this.mTXCThumbnailListener);
        }
    }

    public void processVideo() {
        TXCLog.m29915i(TAG, "=== processVideo ===");
        if (C12410e.m30122a().m30114a((C12412f) null, this.mContext) != 0 || (C12410e.m30122a().m30103c() == 2 && !this.mSmartLicenseSupport)) {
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
        TXCDRApi.txReportDAU(this.mContext, C12415a.f42471ba);
        this.mVideoOutputConfig.f43365o = C12784f.m28422a(1);
        C12573i iVar = this.mVideoOutputConfig;
        iVar.f43360j = 3;
        iVar.f43363m = true;
        boolean f = this.mVideoSourceConfig.m29411f();
        TXCLog.m29915i(TAG, "allFullFrame:" + f);
        this.mVideoOutputConfig.f43368r = f;
        if (f) {
            C12617ae aeVar = this.mVideoRecordGenerate;
            if (aeVar != null) {
                aeVar.mo28997a();
                return;
            }
            return;
        }
        C12612ad adVar = this.mVideoProcessGenerate;
        if (adVar != null) {
            adVar.mo28997a();
        }
    }

    public void release() {
        TXCLog.m29915i(TAG, "=== release ===");
        C12573i.m29459a().m29432o();
        C12575k.m29418a().m29410g();
        C12567c.m29503a().m29494h();
        C12571g.m29480a().m29477c();
        C12570f.m29484a().m29481c();
        C12686g.m28851a().m28844d();
        C12574j.m29429a().m29420f();
        C12687h.m28843a().m28837c();
        C12685f.m28858a().m28852c();
        C12679a.m28937a().m28930c();
        C12568d.m29493a().m29488e();
        C12566b.m29507a().m29505b();
        C12689j.m28824a().m28814i();
        C12572h.m29476a().m29461j();
        C12668z zVar = this.mVideoEditerPreview;
        if (zVar != null) {
            zVar.m28958f();
        }
        C12617ae aeVar = this.mVideoRecordGenerate;
        if (aeVar != null) {
            aeVar.mo29053c();
        }
        C12612ad adVar = this.mVideoProcessGenerate;
        if (adVar != null) {
            adVar.mo29053c();
        }
        C12665y yVar = this.mVideoEditGenerate;
        if (yVar != null) {
            yVar.mo29053c();
        }
        C12619ag agVar = this.mVideoTimelistThumbnailGenerate;
        if (agVar != null) {
            agVar.mo29053c();
        }
        C12657u uVar = this.mVideoAverageThumbnailGenerate;
        if (uVar != null) {
            uVar.mo29053c();
        }
        this.mTXCThumbnailListener = null;
        this.mTXCVideoCustomProcessListener = null;
        this.mTXCVideoGenerateListener = null;
        this.mTXCVideoPreviewListener = null;
        this.mTXCVideoProcessListener = null;
    }

    public void setTXVideoPreviewListener(TXVideoPreviewListener tXVideoPreviewListener) {
        this.mTXVideoPreviewListener = tXVideoPreviewListener;
        C12668z zVar = this.mVideoEditerPreview;
        if (zVar == null) {
            return;
        }
        if (tXVideoPreviewListener == null) {
            zVar.m28976a((C12769b.AbstractC12773d) null);
        } else {
            zVar.m28976a(this.mTXCVideoPreviewListener);
        }
    }

    public void initWithPreview(TXVideoEditConstants.TXPreviewParam tXPreviewParam) {
        if (tXPreviewParam == null) {
            TXCLog.m29916e(TAG, "=== initWithPreview === please set param not null");
            return;
        }
        TXCLog.m29915i(TAG, "=== initWithPreview === rendeMode: " + tXPreviewParam.renderMode);
        C12757a.C12763f fVar = new C12757a.C12763f();
        fVar.f44367b = tXPreviewParam.renderMode;
        fVar.f44366a = tXPreviewParam.videoView;
        this.mVideoOutputConfig.f43369s = fVar.f44367b;
        C12668z zVar = this.mVideoEditerPreview;
        if (zVar != null) {
            zVar.m28978a(fVar);
        }
    }

    public void startPlayFromTime(long j, long j2) {
        TXCLog.m29915i(TAG, "==== startPlayFromTime ==== startTime: " + j + ", endTime: " + j2);
        if (this.mIsPreviewStart) {
            stopPlay();
        }
        this.mIsPreviewStart = true;
        if (this.mVideoEditerPreview != null) {
            C12567c.m29503a().m29500b(j * 1000, 1000 * j2);
            this.mVideoEditerPreview.m28969b(j, j2);
            this.mVideoEditerPreview.m28972b();
        }
    }

    public void pausePlay() {
        TXCLog.m29915i(TAG, "==== pausePlay ====");
        C12668z zVar = this.mVideoEditerPreview;
        if (zVar != null) {
            zVar.m28960e();
        }
    }

    public void resumePlay() {
        TXCLog.m29915i(TAG, "==== resumePlay ====");
        C12668z zVar = this.mVideoEditerPreview;
        if (zVar != null) {
            zVar.m28962d();
        }
    }

    public void stopPlay() {
        TXCLog.m29915i(TAG, "==== stopPlay ====");
        if (this.mIsPreviewStart) {
            C12668z zVar = this.mVideoEditerPreview;
            if (zVar != null) {
                zVar.m28966c();
            }
            this.mIsPreviewStart = false;
        }
    }

    public void previewAtTime(long j) {
        TXCLog.m29915i(TAG, "==== previewAtTime ==== timeMs: " + j);
        C12668z zVar = this.mVideoEditerPreview;
        if (zVar != null) {
            zVar.m28970b(j);
        }
    }

    public void setVideoGenerateListener(TXVideoGenerateListener tXVideoGenerateListener) {
        TXCLog.m29915i(TAG, "=== setVideoGenerateListener === listener:" + tXVideoGenerateListener);
        this.mTXVideoGenerateListener = tXVideoGenerateListener;
        C12665y yVar = this.mVideoEditGenerate;
        if (yVar == null) {
            return;
        }
        if (tXVideoGenerateListener == null) {
            yVar.m28992a((C12769b.AbstractC12772c) null);
        } else {
            yVar.m28992a(this.mTXCVideoGenerateListener);
        }
    }

    public void setCutFromTime(long j, long j2) {
        TXCLog.m29915i(TAG, "==== setCutFromTime ==== startTime: " + j + ", endTime: " + j2);
        TXCDRApi.txReportDAU(this.mContext, C12415a.f42422aK);
        C12567c.m29503a().m29502a(j * 1000, j2 * 1000);
    }

    public void setVideoBitrate(int i) {
        TXCLog.m29915i(TAG, "==== setVideoBitrate ==== videoBitrate: " + i);
        this.mVideoOutputConfig.f43366p = i;
    }

    public void setAudioBitrate(int i) {
        TXCLog.m29915i(TAG, "==== setAudioBitrate ==== audioBitrate: " + i);
        this.mVideoOutputConfig.f43367q = i * 1024;
    }

    public void generateVideo(int i, String str) {
        TXCLog.m29915i(TAG, "==== generateVideo ==== videoCompressed: " + i + ", videoOutputPath: " + str);
        if (C12410e.m30122a().m30114a((C12412f) null, this.mContext) != 0 || (C12410e.m30122a().m30103c() == 2 && !this.mSmartLicenseSupport)) {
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
        C12573i iVar = this.mVideoOutputConfig;
        iVar.f43359i = str;
        iVar.f43360j = i;
        iVar.f43363m = false;
        C12665y yVar = this.mVideoEditGenerate;
        if (yVar != null) {
            yVar.mo28997a();
        }
    }

    public void cancel() {
        TXCLog.m29915i(TAG, "==== cancel ====");
        C12657u uVar = this.mVideoAverageThumbnailGenerate;
        if (uVar != null) {
            uVar.mo28991b();
        }
        C12619ag agVar = this.mVideoTimelistThumbnailGenerate;
        if (agVar != null) {
            agVar.mo28991b();
        }
        C12617ae aeVar = this.mVideoRecordGenerate;
        if (aeVar != null) {
            aeVar.mo28991b();
        }
        C12612ad adVar = this.mVideoProcessGenerate;
        if (adVar != null) {
            adVar.mo28991b();
        }
        C12665y yVar = this.mVideoEditGenerate;
        if (yVar != null) {
            yVar.mo28991b();
        }
    }

    public void refreshOneFrame() {
        TXCLog.m29915i(TAG, "==== refreshOneFrame ====");
        C12668z zVar = this.mVideoEditerPreview;
        if (zVar != null) {
            zVar.m28988a();
        }
    }

    public void setVideoVolume(float f) {
        TXCLog.m29915i(TAG, "==== setVideoVolume ==== volume: " + f);
        this.mBgmConfig.f43320f = f;
        C12668z zVar = this.mVideoEditerPreview;
        if (zVar != null) {
            zVar.m28987a(f);
        }
    }
}

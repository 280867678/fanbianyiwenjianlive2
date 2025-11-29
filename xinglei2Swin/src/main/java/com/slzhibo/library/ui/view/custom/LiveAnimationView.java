package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.slzhibo.library.R;
import com.slzhibo.library.download.CarDownLoadManager;
import com.slzhibo.library.download.GiftDownLoadManager;
import com.slzhibo.library.download.NobilityDownLoadManager;
import com.slzhibo.library.model.CarDownloadEntity;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.LeftAnimEntity;
import com.slzhibo.library.model.SocketMessageEvent.ResultData;
import com.slzhibo.library.ui.interfaces.impl.SimpleSVGACallBack;
import com.slzhibo.library.ui.view.gift.CustomAnimImpl;
import com.slzhibo.library.ui.view.gift.GiftAnimManage;
import com.slzhibo.library.ui.view.gift.GiftAnimManage.OnLeftGiftAnimListener;
import com.slzhibo.library.ui.view.gift.GiftAnimModel;
import com.slzhibo.library.ui.view.widget.svga.SVGACallback;
import com.slzhibo.library.ui.view.widget.svga.SVGADynamicEntity;
import com.slzhibo.library.ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser$ParseCompletion;
import com.slzhibo.library.ui.view.widget.svga.SVGAVideoEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.FileUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.live.LeftAnimManager;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.URL;

public class LiveAnimationView extends RelativeLayout {
    private SimpleSVGACallBack carAnimCallback;
    private Disposable carDisposable;
    private SimpleSVGACallBack giftAnimCallback;
    private GiftAnimManage giftAnimManage;
    private Disposable giftDisposable;
    private SimpleSVGACallBack guardEnterAnimCallback;
    private LeftAnimManager leftAnimManager;
    private Context mContext;
    private OnLeftGiftCallback onGiftNotifyCallback;
    private SVGAImageView svBigAnim;
    private SVGAImageView svCarAnim;
    private SVGAImageView svEnterAnim;
    private SVGAParser svgaParser;

    public interface OnLeftGiftCallback {
        void onLeftGiftClickListener(GiftAnimModel giftAnimModel);

        void onLeftGiftDeleteListener(GiftAnimModel giftAnimModel);
    }

    public LiveAnimationView(Context context) {
        super(context);
        initView(context);
    }

    public LiveAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        RelativeLayout.inflate(context, R.layout.fq_layout_live_animation_view, this);
        this.mContext = context;
        this.svBigAnim = (SVGAImageView) findViewById(R.id.sv_anim_big_gift);
        this.svEnterAnim = (SVGAImageView) findViewById(R.id.sv_anim_enter);
        this.svCarAnim = (SVGAImageView) findViewById(R.id.sv_anim_car);
        initGiftAnimManage();
        initLeftAnimManage();
    }

    private void initLeftAnimManage() {
        this.leftAnimManager = new LeftAnimManager(this.mContext);
        this.leftAnimManager.setAnimLayout((LinearLayout) findViewById(R.id.ll_left_anim));
    }

    private void initListener() {
        SVGACallback sVGACallback = this.giftAnimCallback;
        if (sVGACallback != null) {
            this.svBigAnim.setCallback(sVGACallback);
        }
        sVGACallback = this.guardEnterAnimCallback;
        if (sVGACallback != null) {
            this.svEnterAnim.setCallback(sVGACallback);
        }
        sVGACallback = this.carAnimCallback;
        if (sVGACallback != null) {
            this.svCarAnim.setCallback(sVGACallback);
        }
    }

    private void initGiftAnimManage() {
        this.giftAnimManage = new GiftAnimManage(this.mContext);
        this.giftAnimManage.setGiftLayout((LinearLayout) findViewById(R.id.ll_left_anim_gift), 2).setHideMode(false).setCustomAnim(new CustomAnimImpl()).setOnLeftGiftAnimListener(new OnLeftGiftAnimListener() {
            public void onDelete(GiftAnimModel giftAnimModel) {
                if (LiveAnimationView.this.onGiftNotifyCallback != null) {
                    LiveAnimationView.this.onGiftNotifyCallback.onLeftGiftDeleteListener(giftAnimModel);
                }
            }

            public void onClick(GiftAnimModel giftAnimModel) {
                if (LiveAnimationView.this.onGiftNotifyCallback != null) {
                    LiveAnimationView.this.onGiftNotifyCallback.onLeftGiftClickListener(giftAnimModel);
                }
            }
        });
    }

    public void setAnimationCallback(SimpleSVGACallBack simpleSVGACallBack, SimpleSVGACallBack simpleSVGACallBack2, OnLeftGiftCallback onLeftGiftCallback, SimpleSVGACallBack simpleSVGACallBack3) {
        this.giftAnimCallback = simpleSVGACallBack;
        this.guardEnterAnimCallback = simpleSVGACallBack2;
        this.onGiftNotifyCallback = onLeftGiftCallback;
        this.carAnimCallback = simpleSVGACallBack3;
        initListener();
    }

    public void setGiftAnimViewVisibility(int i) {
        this.svBigAnim.setVisibility(i);
    }

    public void setGuardEnterAnimViewVisibility(int i) {
        this.svEnterAnim.setVisibility(i);
    }

    public boolean isGiftAnimating() {
        return this.svBigAnim.isAnimating();
    }

    public void stopGiftAnimating() {
        this.svBigAnim.stopAnimation(true);
    }

    public void loadGift(GiftAnimModel giftAnimModel, GiftItemEntity giftItemEntity) {
        if (giftItemEntity.isUpdateGiftAnimRes()) {
            GiftDownLoadManager.getInstance().updateAnimOnlineSingleRes(giftItemEntity);
        }
        this.giftAnimManage.loadGift(giftAnimModel);
    }

    public void loadReceiveGift(GiftAnimModel giftAnimModel, GiftItemEntity giftItemEntity) {
        if (giftItemEntity.isUpdateGiftAnimRes()) {
            GiftDownLoadManager.getInstance().updateAnimOnlineSingleRes(giftItemEntity);
        }
        this.giftAnimManage.loadReceiveGift(giftAnimModel);
    }

    private void onExceptionBigAnimCallback(SimpleSVGACallBack simpleSVGACallBack) {
        if (simpleSVGACallBack != null) {
            simpleSVGACallBack.onFinished();
        }
    }

    public void loadLocalGiftAnim(final GiftItemEntity giftItemEntity) {
        if (!TextUtils.isEmpty(giftItemEntity.giftDirPath)) {
            if (this.svBigAnim != null) {
                try {
                    Observable.just(Boolean.valueOf(true)).map(new -$$Lambda$LiveAnimationView$5RYJzQfhtTQFK3kFT7FKij2xbc4(this, giftItemEntity)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<InputStream>() {
                        public void onComplete() {
                        }

                        public void onSubscribe(Disposable disposable) {
                            LiveAnimationView.this.giftDisposable = disposable;
                        }

                        public void onNext(InputStream inputStream) {
                            if (inputStream == null) {
                                inputStream = LiveAnimationView.this;
                                inputStream.onExceptionBigAnimCallback(inputStream.giftAnimCallback);
                                return;
                            }
                            if (LiveAnimationView.this.svgaParser == null) {
                                LiveAnimationView liveAnimationView = LiveAnimationView.this;
                                liveAnimationView.svgaParser = new SVGAParser(liveAnimationView.mContext);
                            }
                            LiveAnimationView.this.svgaParser.decodeFromInputStream(inputStream, giftItemEntity.giftDirPath, new SVGAParser$ParseCompletion() {
                                public void onError() {
                                    AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                    LiveAnimationView.this.loadOnlineGiftAnim(giftItemEntity);
                                }

                                public void onComplete(SVGAVideoEntity sVGAVideoEntity) {
                                    LiveAnimationView.this.svBigAnim.setVisibility(0);
                                    LiveAnimationView.this.svBigAnim.setVideoItem(sVGAVideoEntity);
                                    LiveAnimationView.this.svBigAnim.startAnimation();
                                }
                            }, true);
                        }

                        public void onError(Throwable th) {
                            LiveAnimationView.this.loadOnlineGiftAnim(giftItemEntity);
                        }
                    });
                } catch (GiftItemEntity giftItemEntity2) {
                    giftItemEntity2.printStackTrace();
                    onExceptionBigAnimCallback(this.giftAnimCallback);
                }
                return;
            }
        }
        onExceptionBigAnimCallback(this.giftAnimCallback);
    }

    public /* synthetic */ InputStream lambda$loadLocalGiftAnim$0$LiveAnimationView(GiftItemEntity giftItemEntity, Boolean bool) throws Exception {
        return getSVGAFileInputStream(giftItemEntity.giftDirPath);
    }

    public void loadOnlineGiftAnim(GiftItemEntity giftItemEntity) {
        GiftDownLoadManager.getInstance().updateAnimOnlineSingleRes(giftItemEntity);
        loadPropAnimation(giftItemEntity.animalUrl);
    }

    public void loadPropAnimation(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.svBigAnim != null) {
                try {
                    if (this.svgaParser == null) {
                        this.svgaParser = new SVGAParser(this.mContext);
                    }
                    this.svgaParser.decodeFromURL(new URL(GlideUtils.formatDownUrl(str)), new SVGAParser$ParseCompletion() {
                        public void onComplete(SVGAVideoEntity sVGAVideoEntity) {
                            LiveAnimationView.this.svBigAnim.setVisibility(0);
                            LiveAnimationView.this.svBigAnim.setVideoItem(sVGAVideoEntity);
                            LiveAnimationView.this.svBigAnim.startAnimation();
                        }

                        public void onError() {
                            LiveAnimationView liveAnimationView = LiveAnimationView.this;
                            liveAnimationView.onExceptionBigAnimCallback(liveAnimationView.giftAnimCallback);
                        }
                    });
                } catch (String str2) {
                    str2.printStackTrace();
                    onExceptionBigAnimCallback(this.giftAnimCallback);
                }
                return;
            }
        }
        onExceptionBigAnimCallback(this.giftAnimCallback);
    }

    private void loadCarAnimation(final String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.svCarAnim != null) {
                try {
                    Observable.just(Boolean.valueOf(true)).map(new -$$Lambda$LiveAnimationView$8HkMhYgkc-QlhE6VU44HI7D65Wg(str)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<InputStream>() {
                        public void onComplete() {
                        }

                        public void onSubscribe(Disposable disposable) {
                            LiveAnimationView.this.carDisposable = disposable;
                        }

                        public void onNext(InputStream inputStream) {
                            if (inputStream == null) {
                                inputStream = LiveAnimationView.this;
                                inputStream.onExceptionBigAnimCallback(inputStream.carAnimCallback);
                                return;
                            }
                            if (LiveAnimationView.this.svgaParser == null) {
                                LiveAnimationView liveAnimationView = LiveAnimationView.this;
                                liveAnimationView.svgaParser = new SVGAParser(liveAnimationView.mContext);
                            }
                            LiveAnimationView.this.svgaParser.decodeFromInputStream(inputStream, str, new SVGAParser$ParseCompletion() {
                                public void onError() {
                                    LiveAnimationView liveAnimationView = LiveAnimationView.this;
                                    liveAnimationView.onExceptionBigAnimCallback(liveAnimationView.carAnimCallback);
                                }

                                public void onComplete(SVGAVideoEntity sVGAVideoEntity) {
                                    LiveAnimationView.this.svCarAnim.setVisibility(0);
                                    LiveAnimationView.this.svCarAnim.setVideoItem(sVGAVideoEntity);
                                    LiveAnimationView.this.svCarAnim.startAnimation();
                                }
                            }, true);
                        }

                        public void onError(Throwable th) {
                            th = LiveAnimationView.this;
                            th.onExceptionBigAnimCallback(th.carAnimCallback);
                        }
                    });
                } catch (String str2) {
                    str2.printStackTrace();
                    onExceptionBigAnimCallback(this.carAnimCallback);
                }
                return;
            }
        }
        onExceptionBigAnimCallback(this.carAnimCallback);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void loadLiveEnterAnimation(java.lang.String r5, final com.slzhibo.library.ui.view.widget.svga.SVGADynamicEntity r6) {
        /*
        r4 = this;
        r0 = r5.hashCode();
        r1 = 3;
        r2 = 2;
        r3 = 1;
        switch(r0) {
            case 48: goto L_0x0029;
            case 49: goto L_0x001f;
            case 50: goto L_0x0015;
            case 51: goto L_0x000b;
            default: goto L_0x000a;
        };
    L_0x000a:
        goto L_0x0033;
    L_0x000b:
        r0 = "3";
        r5 = r5.equals(r0);
        if (r5 == 0) goto L_0x0033;
    L_0x0013:
        r5 = 0;
        goto L_0x0034;
    L_0x0015:
        r0 = "2";
        r5 = r5.equals(r0);
        if (r5 == 0) goto L_0x0033;
    L_0x001d:
        r5 = 2;
        goto L_0x0034;
    L_0x001f:
        r0 = "1";
        r5 = r5.equals(r0);
        if (r5 == 0) goto L_0x0033;
    L_0x0027:
        r5 = 1;
        goto L_0x0034;
    L_0x0029:
        r0 = "0";
        r5 = r5.equals(r0);
        if (r5 == 0) goto L_0x0033;
    L_0x0031:
        r5 = 3;
        goto L_0x0034;
    L_0x0033:
        r5 = -1;
    L_0x0034:
        if (r5 == 0) goto L_0x0043;
    L_0x0036:
        if (r5 == r3) goto L_0x0040;
    L_0x0038:
        if (r5 == r2) goto L_0x0040;
    L_0x003a:
        if (r5 == r1) goto L_0x003d;
    L_0x003c:
        return;
    L_0x003d:
        r5 = "anim/car_enter.svga";
        goto L_0x0045;
    L_0x0040:
        r5 = "anim/mouth_guard_enter.svga";
        goto L_0x0045;
    L_0x0043:
        r5 = "anim/year_guard_enter.svga";
    L_0x0045:
        r0 = r4.svgaParser;
        if (r0 != 0) goto L_0x0052;
    L_0x0049:
        r0 = new com.slzhibo.library.ui.view.widget.svga.SVGAParser;
        r1 = r4.mContext;
        r0.<init>(r1);
        r4.svgaParser = r0;
    L_0x0052:
        r0 = r4.svgaParser;
        r1 = new com.slzhibo.library.ui.view.custom.LiveAnimationView$5;
        r1.<init>(r6);
        r0.decodeFromAssets(r5, r1);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.custom.LiveAnimationView.loadLiveEnterAnimation(java.lang.String, com.slzhibo.library.ui.view.widget.svga.SVGADynamicEntity):void");
    }

    public void loadGuardOpenAnimation(ResultData resultData) {
        LeftAnimEntity leftAnimEntity = new LeftAnimEntity();
        leftAnimEntity.userName = resultData.userName;
        leftAnimEntity.userId = resultData.userId;
        leftAnimEntity.avatar = resultData.avatar;
        leftAnimEntity.guardType = resultData.guardType;
        leftAnimEntity.leftAnimType = ConstantUtils.LEFT_ANIM_OPEN_GUARD_TYPE;
        this.leftAnimManager.addLeftAnim(leftAnimEntity);
    }

    public void loadNobilityOpenAnimation(ResultData resultData) {
        LeftAnimEntity leftAnimEntity = new LeftAnimEntity();
        leftAnimEntity.userName = resultData.userName;
        leftAnimEntity.userId = resultData.userId;
        leftAnimEntity.avatar = resultData.avatar;
        leftAnimEntity.nobilityType = resultData.nobilityType;
        leftAnimEntity.leftAnimType = ConstantUtils.LEFT_ANIM_OPEN_NOBILITY_TYPE;
        this.leftAnimManager.addLeftAnim(leftAnimEntity);
    }

    public void loadNobilityEnterAnimation(ResultData resultData) {
        LeftAnimEntity leftAnimEntity = new LeftAnimEntity();
        leftAnimEntity.userName = resultData.userName;
        leftAnimEntity.userId = resultData.userId;
        leftAnimEntity.avatar = resultData.avatar;
        leftAnimEntity.nobilityType = resultData.nobilityType;
        leftAnimEntity.leftAnimType = ConstantUtils.LEFT_ANIM_ENTER_NOBILITY_TYPE;
        this.leftAnimManager.addLeftAnim(leftAnimEntity);
    }

    public void loadCarJoinAnimation(ResultData resultData, boolean z) {
        CarDownloadEntity carItemEntity = CarDownLoadManager.getInstance().getCarItemEntity(resultData.carId);
        if (carItemEntity == null) {
            loadNetAnimation(resultData, z);
            return;
        }
        if (z) {
            loadLiveEnterAnimation("0", GlideUtils.getCarSVGADynamicEntity(this.mContext, resultData.avatar, resultData.userName, AppUtils.formatExpGrade(resultData.expGrade), carItemEntity.name));
        }
        loadCarAnimation(carItemEntity.id);
    }

    private void loadNetAnimation(final ResultData resultData, final boolean z) {
        CarDownloadEntity carDownloadEntity = new CarDownloadEntity();
        carDownloadEntity.imgUrl = resultData.carIcon;
        carDownloadEntity.id = resultData.carId;
        carDownloadEntity.name = resultData.carName;
        carDownloadEntity.animalUrl = resultData.carOnlineUrl;
        if (TextUtils.isEmpty(carDownloadEntity.animalUrl)) {
            CarDownLoadManager.getInstance().updateAnimOnlineAllRes();
            onExceptionBigAnimCallback(this.carAnimCallback);
            if (z) {
                onExceptionBigAnimCallback(this.guardEnterAnimCallback);
            }
            return;
        }
        CarDownLoadManager.getInstance().updateAnimOnlineSingleRes(carDownloadEntity);
        if (this.svgaParser == null) {
            this.svgaParser = new SVGAParser(this.mContext);
        }
        try {
            this.svgaParser.decodeFromURL(new URL(carDownloadEntity.getAnimalUrl()), new SVGAParser$ParseCompletion() {
                public void onComplete(SVGAVideoEntity sVGAVideoEntity) {
                    LiveAnimationView.this.svCarAnim.setVisibility(0);
                    LiveAnimationView.this.svCarAnim.setVideoItem(sVGAVideoEntity);
                    LiveAnimationView.this.svCarAnim.startAnimation();
                    if (z != null) {
                        sVGAVideoEntity = LiveAnimationView.this.mContext;
                        ResultData resultData = resultData;
                        LiveAnimationView.this.loadLiveEnterAnimation("0", GlideUtils.getCarSVGADynamicEntity(sVGAVideoEntity, resultData.avatar, resultData.userName, AppUtils.formatExpGrade(resultData.expGrade), resultData.carName));
                    }
                }

                public void onError() {
                    LiveAnimationView liveAnimationView = LiveAnimationView.this;
                    liveAnimationView.onExceptionBigAnimCallback(liveAnimationView.carAnimCallback);
                    if (z) {
                        liveAnimationView = LiveAnimationView.this;
                        liveAnimationView.onExceptionBigAnimCallback(liveAnimationView.guardEnterAnimCallback);
                    }
                }
            });
        } catch (ResultData resultData2) {
            resultData2.printStackTrace();
            onExceptionBigAnimCallback(this.carAnimCallback);
            if (z) {
                onExceptionBigAnimCallback(this.guardEnterAnimCallback);
            }
        }
    }

    public void onDestroy() {
        GiftAnimManage giftAnimManage = this.giftAnimManage;
        if (giftAnimManage != null) {
            giftAnimManage.cleanAll();
        }
        LeftAnimManager leftAnimManager = this.leftAnimManager;
        if (leftAnimManager != null) {
            leftAnimManager.cleanAll();
        }
        ImageView imageView = this.svBigAnim;
        if (imageView != null) {
            imageView.setVisibility(4);
            this.svBigAnim.stopAnimation(true);
            this.svBigAnim.clearAnimation();
        }
        imageView = this.svEnterAnim;
        if (imageView != null) {
            imageView.setVisibility(4);
            this.svEnterAnim.stopAnimation(true);
            this.svEnterAnim.clearAnimation();
        }
        imageView = this.svCarAnim;
        if (imageView != null) {
            imageView.setVisibility(4);
            this.svCarAnim.stopAnimation(true);
            this.svCarAnim.clearAnimation();
        }
        Disposable disposable = this.giftDisposable;
        if (!(disposable == null || disposable.isDisposed())) {
            this.giftDisposable.dispose();
            this.giftDisposable = null;
        }
        disposable = this.carDisposable;
        if (!(disposable == null || disposable.isDisposed())) {
            this.carDisposable.dispose();
            this.carDisposable = null;
        }
        if (this.svgaParser != null) {
            this.svgaParser = null;
        }
    }

    public void loadGuardOpenBigAnim(int i) {
        i = i == NumberUtils.string2int("3") ? ConstantUtils.YEAR_GUARD_OPEN_ANIM_PATH : ConstantUtils.MONTH_GUARD_OPEN_ANIM_PATH;
        if (this.svgaParser == null) {
            this.svgaParser = new SVGAParser(this.mContext);
        }
        this.svgaParser.decodeFromAssets(i, new SVGAParser$ParseCompletion() {
            public void onComplete(SVGAVideoEntity sVGAVideoEntity) {
                LiveAnimationView.this.svBigAnim.setVisibility(0);
                LiveAnimationView.this.svBigAnim.setVideoItem(sVGAVideoEntity);
                LiveAnimationView.this.svBigAnim.startAnimation();
            }

            public void onError() {
                LiveAnimationView liveAnimationView = LiveAnimationView.this;
                liveAnimationView.onExceptionBigAnimCallback(liveAnimationView.giftAnimCallback);
            }
        });
    }

    private InputStream getSVGAFileInputStream(String str) throws Exception {
        File file = new File(AppUtils.getLocalGiftFilePath(str));
        if (FileUtils.isFile(file) == null) {
            return null;
        }
        return new FileInputStream(file);
    }

    public void loadNobilityOpenBigAnimation(GiftItemEntity giftItemEntity) {
        final String str = giftItemEntity.name;
        final String str2 = giftItemEntity.avatar;
        giftItemEntity = giftItemEntity.nobilityType;
        String nobilityFilePath = NobilityDownLoadManager.getInstance().getNobilityFilePath(giftItemEntity);
        if (FileUtils.isFileExists(nobilityFilePath)) {
            try {
                Observable.just(new FileInputStream(new File(nobilityFilePath))).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<InputStream>() {
                    public void onComplete() {
                    }

                    public void onSubscribe(Disposable disposable) {
                        LiveAnimationView.this.giftDisposable = disposable;
                    }

                    public void onNext(InputStream inputStream) {
                        if (inputStream == null) {
                            inputStream = LiveAnimationView.this;
                            inputStream.onExceptionBigAnimCallback(inputStream.giftAnimCallback);
                            return;
                        }
                        final SVGADynamicEntity nobilitySVGADynamicEntity = GlideUtils.getNobilitySVGADynamicEntity(LiveAnimationView.this.mContext, str2, str, giftItemEntity);
                        if (LiveAnimationView.this.svgaParser == null) {
                            LiveAnimationView liveAnimationView = LiveAnimationView.this;
                            liveAnimationView.svgaParser = new SVGAParser(liveAnimationView.mContext);
                        }
                        LiveAnimationView.this.svgaParser.decodeFromInputStream(inputStream, String.valueOf(giftItemEntity), new SVGAParser$ParseCompletion() {
                            public void onError() {
                                LiveAnimationView liveAnimationView = LiveAnimationView.this;
                                liveAnimationView.onExceptionBigAnimCallback(liveAnimationView.giftAnimCallback);
                            }

                            public void onComplete(SVGAVideoEntity sVGAVideoEntity) {
                                LiveAnimationView.this.svBigAnim.setVisibility(0);
                                LiveAnimationView.this.svBigAnim.setVideoItem(sVGAVideoEntity, nobilitySVGADynamicEntity);
                                LiveAnimationView.this.svBigAnim.startAnimation();
                            }
                        }, true);
                    }

                    public void onError(Throwable th) {
                        th = LiveAnimationView.this;
                        th.onExceptionBigAnimCallback(th.giftAnimCallback);
                    }
                });
            } catch (GiftItemEntity giftItemEntity2) {
                giftItemEntity2.printStackTrace();
                onExceptionBigAnimCallback(this.giftAnimCallback);
            }
            return;
        }
        NobilityDownLoadManager.getInstance().updateAnimOnlineSingleRes(giftItemEntity2);
    }
}

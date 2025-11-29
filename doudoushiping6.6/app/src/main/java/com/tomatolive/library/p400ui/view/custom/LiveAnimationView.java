package com.tomatolive.library.p400ui.view.custom;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.opensource.svgaplayer.C11166e;
import com.opensource.svgaplayer.C11175f;
import com.opensource.svgaplayer.C11180g;
import com.opensource.svgaplayer.C11190i;
import com.opensource.svgaplayer.SVGAImageView;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.download.CarDownLoadManager;
import com.tomatolive.library.download.GiftDownLoadManager;
import com.tomatolive.library.download.NobilityDownLoadManager;
import com.tomatolive.library.model.CarDownloadEntity;
import com.tomatolive.library.model.GiftItemEntity;
import com.tomatolive.library.model.LeftAnimEntity;
import com.tomatolive.library.model.SocketMessageEvent;
import com.tomatolive.library.p400ui.interfaces.impl.SimpleSVGACallBack;
import com.tomatolive.library.p400ui.view.gift.CustomAnimImpl;
import com.tomatolive.library.p400ui.view.gift.GiftAnimManage;
import com.tomatolive.library.p400ui.view.gift.GiftAnimModel;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.FileUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.NumberUtils;
import com.tomatolive.library.utils.live.LeftAnimManager;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p471f.C17800b;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;

/* renamed from: com.tomatolive.library.ui.view.custom.LiveAnimationView */
/* loaded from: classes5.dex */
public class LiveAnimationView extends RelativeLayout {
    private SimpleSVGACallBack carAnimCallback;
    private AbstractC17789b carDisposable;
    private SimpleSVGACallBack giftAnimCallback;
    private GiftAnimManage giftAnimManage;
    private AbstractC17789b giftDisposable;
    private SimpleSVGACallBack guardEnterAnimCallback;
    private LeftAnimManager leftAnimManager;
    private Context mContext;
    private OnLeftGiftCallback onGiftNotifyCallback;
    private SVGAImageView svBigAnim;
    private SVGAImageView svCarAnim;
    private SVGAImageView svEnterAnim;
    private C11180g svgaParser;

    /* renamed from: com.tomatolive.library.ui.view.custom.LiveAnimationView$OnLeftGiftCallback */
    /* loaded from: classes5.dex */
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
        inflate(context, C14375R.C14379layout.fq_layout_live_animation_view, this);
        this.mContext = context;
        this.svBigAnim = (SVGAImageView) findViewById(C14375R.C14378id.sv_anim_big_gift);
        this.svEnterAnim = (SVGAImageView) findViewById(C14375R.C14378id.sv_anim_enter);
        this.svCarAnim = (SVGAImageView) findViewById(C14375R.C14378id.sv_anim_car);
        initGiftAnimManage();
        initLeftAnimManage();
    }

    private void initLeftAnimManage() {
        this.leftAnimManager = new LeftAnimManager(this.mContext);
        this.leftAnimManager.setAnimLayout((LinearLayout) findViewById(C14375R.C14378id.ll_left_anim));
    }

    private void initListener() {
        SimpleSVGACallBack simpleSVGACallBack = this.giftAnimCallback;
        if (simpleSVGACallBack != null) {
            this.svBigAnim.setCallback(simpleSVGACallBack);
        }
        SimpleSVGACallBack simpleSVGACallBack2 = this.guardEnterAnimCallback;
        if (simpleSVGACallBack2 != null) {
            this.svEnterAnim.setCallback(simpleSVGACallBack2);
        }
        SimpleSVGACallBack simpleSVGACallBack3 = this.carAnimCallback;
        if (simpleSVGACallBack3 != null) {
            this.svCarAnim.setCallback(simpleSVGACallBack3);
        }
    }

    private void initGiftAnimManage() {
        this.giftAnimManage = new GiftAnimManage(this.mContext);
        this.giftAnimManage.setGiftLayout((LinearLayout) findViewById(C14375R.C14378id.ll_left_anim_gift), 2).setHideMode(false).setCustomAnim(new CustomAnimImpl()).setOnLeftGiftAnimListener(new GiftAnimManage.OnLeftGiftAnimListener() { // from class: com.tomatolive.library.ui.view.custom.LiveAnimationView.1
            @Override // com.tomatolive.library.p400ui.view.gift.GiftAnimManage.OnLeftGiftAnimListener
            public void onDelete(GiftAnimModel giftAnimModel) {
                if (LiveAnimationView.this.onGiftNotifyCallback != null) {
                    LiveAnimationView.this.onGiftNotifyCallback.onLeftGiftDeleteListener(giftAnimModel);
                }
            }

            @Override // com.tomatolive.library.p400ui.view.gift.GiftAnimManage.OnLeftGiftAnimListener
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
        return this.svBigAnim.m34542a();
    }

    public void stopGiftAnimating() {
        this.svBigAnim.m34534a(true);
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

    /* JADX INFO: Access modifiers changed from: private */
    public void onExceptionBigAnimCallback(SimpleSVGACallBack simpleSVGACallBack) {
        if (simpleSVGACallBack != null) {
            simpleSVGACallBack.onFinished();
        }
    }

    public void loadLocalGiftAnim(final GiftItemEntity giftItemEntity) {
        if (TextUtils.isEmpty(giftItemEntity.giftDirPath) || this.svBigAnim == null) {
            onExceptionBigAnimCallback(this.giftAnimCallback);
            return;
        }
        try {
            AbstractC18590z.m15369a(true).m15073u(new AbstractC17774h() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$LiveAnimationView$cknWEH5Am0XEytu8aDGvHdAV0ys
                @Override // io.reactivex.p468c.AbstractC17774h
                public final Object apply(Object obj) {
                    return LiveAnimationView.this.lambda$loadLocalGiftAnim$0$LiveAnimationView(giftItemEntity, (Boolean) obj);
                }
            }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new AbstractC17742ag<InputStream>() { // from class: com.tomatolive.library.ui.view.custom.LiveAnimationView.2
                @Override // io.reactivex.AbstractC17742ag
                public void onComplete() {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onSubscribe(AbstractC17789b bVar) {
                    LiveAnimationView.this.giftDisposable = bVar;
                }

                public void onNext(InputStream inputStream) {
                    if (inputStream == null) {
                        LiveAnimationView liveAnimationView = LiveAnimationView.this;
                        liveAnimationView.onExceptionBigAnimCallback(liveAnimationView.giftAnimCallback);
                        return;
                    }
                    if (LiveAnimationView.this.svgaParser == null) {
                        LiveAnimationView liveAnimationView2 = LiveAnimationView.this;
                        liveAnimationView2.svgaParser = new C11180g(liveAnimationView2.mContext);
                    }
                    LiveAnimationView.this.svgaParser.m34356a(inputStream, giftItemEntity.giftDirPath, new C11180g.AbstractC11184c() { // from class: com.tomatolive.library.ui.view.custom.LiveAnimationView.2.1
                        @Override // com.opensource.svgaplayer.C11180g.AbstractC11184c
                        public void onError() {
                            LiveAnimationView.this.loadOnlineGiftAnim(giftItemEntity);
                        }

                        @Override // com.opensource.svgaplayer.C11180g.AbstractC11184c
                        public void onComplete(C11190i iVar) {
                            LiveAnimationView.this.svBigAnim.setVisibility(0);
                            LiveAnimationView.this.svBigAnim.setVideoItem(iVar);
                            LiveAnimationView.this.svBigAnim.m34533b();
                        }
                    }, true);
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onError(Throwable th) {
                    LiveAnimationView.this.loadOnlineGiftAnim(giftItemEntity);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            onExceptionBigAnimCallback(this.giftAnimCallback);
        }
    }

    public /* synthetic */ InputStream lambda$loadLocalGiftAnim$0$LiveAnimationView(GiftItemEntity giftItemEntity, Boolean bool) throws Exception {
        return getSVGAFileInputStream(giftItemEntity.giftDirPath);
    }

    public void loadOnlineGiftAnim(GiftItemEntity giftItemEntity) {
        GiftDownLoadManager.getInstance().updateAnimOnlineSingleRes(giftItemEntity);
        loadPropAnimation(giftItemEntity.animalUrl);
    }

    public void loadPropAnimation(String str) {
        if (TextUtils.isEmpty(str) || this.svBigAnim == null) {
            onExceptionBigAnimCallback(this.giftAnimCallback);
            return;
        }
        try {
            if (this.svgaParser == null) {
                this.svgaParser = new C11180g(this.mContext);
            }
            this.svgaParser.m34351a(new URL(GlideUtils.formatDownUrl(str)), new C11180g.AbstractC11184c() { // from class: com.tomatolive.library.ui.view.custom.LiveAnimationView.3
                @Override // com.opensource.svgaplayer.C11180g.AbstractC11184c
                public void onComplete(C11190i iVar) {
                    LiveAnimationView.this.svBigAnim.setVisibility(0);
                    LiveAnimationView.this.svBigAnim.setVideoItem(iVar);
                    LiveAnimationView.this.svBigAnim.m34533b();
                }

                @Override // com.opensource.svgaplayer.C11180g.AbstractC11184c
                public void onError() {
                    LiveAnimationView liveAnimationView = LiveAnimationView.this;
                    liveAnimationView.onExceptionBigAnimCallback(liveAnimationView.giftAnimCallback);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            onExceptionBigAnimCallback(this.giftAnimCallback);
        }
    }

    private void loadCarAnimation(final String str) {
        if (TextUtils.isEmpty(str) || this.svCarAnim == null) {
            onExceptionBigAnimCallback(this.carAnimCallback);
            return;
        }
        try {
            AbstractC18590z.m15369a(true).m15073u(new AbstractC17774h() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$LiveAnimationView$3PPOOfZaUkNqkVKR4V366dsY8LQ
                @Override // io.reactivex.p468c.AbstractC17774h
                public final Object apply(Object obj) {
                    InputStream carSVGAFileInputStream;
                    Boolean bool = (Boolean) obj;
                    carSVGAFileInputStream = AppUtils.getCarSVGAFileInputStream(str);
                    return carSVGAFileInputStream;
                }
            }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new AbstractC17742ag<InputStream>() { // from class: com.tomatolive.library.ui.view.custom.LiveAnimationView.4
                @Override // io.reactivex.AbstractC17742ag
                public void onComplete() {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onSubscribe(AbstractC17789b bVar) {
                    LiveAnimationView.this.carDisposable = bVar;
                }

                public void onNext(InputStream inputStream) {
                    if (inputStream == null) {
                        LiveAnimationView liveAnimationView = LiveAnimationView.this;
                        liveAnimationView.onExceptionBigAnimCallback(liveAnimationView.carAnimCallback);
                        return;
                    }
                    if (LiveAnimationView.this.svgaParser == null) {
                        LiveAnimationView liveAnimationView2 = LiveAnimationView.this;
                        liveAnimationView2.svgaParser = new C11180g(liveAnimationView2.mContext);
                    }
                    LiveAnimationView.this.svgaParser.m34356a(inputStream, str, new C11180g.AbstractC11184c() { // from class: com.tomatolive.library.ui.view.custom.LiveAnimationView.4.1
                        @Override // com.opensource.svgaplayer.C11180g.AbstractC11184c
                        public void onError() {
                            LiveAnimationView.this.onExceptionBigAnimCallback(LiveAnimationView.this.carAnimCallback);
                        }

                        @Override // com.opensource.svgaplayer.C11180g.AbstractC11184c
                        public void onComplete(C11190i iVar) {
                            LiveAnimationView.this.svCarAnim.setVisibility(0);
                            LiveAnimationView.this.svCarAnim.setVideoItem(iVar);
                            LiveAnimationView.this.svCarAnim.m34533b();
                        }
                    }, true);
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onError(Throwable th) {
                    LiveAnimationView liveAnimationView = LiveAnimationView.this;
                    liveAnimationView.onExceptionBigAnimCallback(liveAnimationView.carAnimCallback);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            onExceptionBigAnimCallback(this.carAnimCallback);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void loadLiveEnterAnimation(String str, final C11175f fVar) {
        char c;
        String str2;
        switch (str.hashCode()) {
            case 48:
                if (str.equals("0")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 49:
                if (str.equals("1")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 50:
                if (str.equals("2")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 51:
                if (str.equals("3")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            str2 = ConstantUtils.YEAR_GUARD_ENTER_ANIM_PATH;
        } else if (c == 1 || c == 2) {
            str2 = ConstantUtils.MONTH_GUARD_ENTER_ANIM_PATH;
        } else if (c == 3) {
            str2 = ConstantUtils.CAR_ENTER_ANIM_PATH;
        } else {
            return;
        }
        if (this.svgaParser == null) {
            this.svgaParser = new C11180g(this.mContext);
        }
        this.svgaParser.m34353a(str2, new C11180g.AbstractC11184c() { // from class: com.tomatolive.library.ui.view.custom.LiveAnimationView.5
            @Override // com.opensource.svgaplayer.C11180g.AbstractC11184c
            public void onComplete(C11190i iVar) {
                LiveAnimationView.this.svEnterAnim.setVisibility(0);
                LiveAnimationView.this.svEnterAnim.setImageDrawable(new C11166e(iVar, fVar));
                LiveAnimationView.this.svEnterAnim.m34533b();
            }

            @Override // com.opensource.svgaplayer.C11180g.AbstractC11184c
            public void onError() {
                LiveAnimationView liveAnimationView = LiveAnimationView.this;
                liveAnimationView.onExceptionBigAnimCallback(liveAnimationView.guardEnterAnimCallback);
            }
        });
    }

    public void loadGuardOpenAnimation(SocketMessageEvent.ResultData resultData) {
        LeftAnimEntity leftAnimEntity = new LeftAnimEntity();
        leftAnimEntity.userName = resultData.userName;
        leftAnimEntity.userId = resultData.userId;
        leftAnimEntity.avatar = resultData.avatar;
        leftAnimEntity.guardType = resultData.guardType;
        leftAnimEntity.leftAnimType = ConstantUtils.LEFT_ANIM_OPEN_GUARD_TYPE;
        this.leftAnimManager.addLeftAnim(leftAnimEntity);
    }

    public void loadNobilityOpenAnimation(SocketMessageEvent.ResultData resultData) {
        LeftAnimEntity leftAnimEntity = new LeftAnimEntity();
        leftAnimEntity.userName = resultData.userName;
        leftAnimEntity.userId = resultData.userId;
        leftAnimEntity.avatar = resultData.avatar;
        leftAnimEntity.nobilityType = resultData.nobilityType;
        leftAnimEntity.leftAnimType = ConstantUtils.LEFT_ANIM_OPEN_NOBILITY_TYPE;
        this.leftAnimManager.addLeftAnim(leftAnimEntity);
    }

    public void loadNobilityEnterAnimation(SocketMessageEvent.ResultData resultData) {
        LeftAnimEntity leftAnimEntity = new LeftAnimEntity();
        leftAnimEntity.userName = resultData.userName;
        leftAnimEntity.userId = resultData.userId;
        leftAnimEntity.avatar = resultData.avatar;
        leftAnimEntity.nobilityType = resultData.nobilityType;
        leftAnimEntity.leftAnimType = ConstantUtils.LEFT_ANIM_ENTER_NOBILITY_TYPE;
        this.leftAnimManager.addLeftAnim(leftAnimEntity);
    }

    public void loadCarJoinAnimation(SocketMessageEvent.ResultData resultData, boolean z) {
        CarDownloadEntity carItemEntity = CarDownLoadManager.getInstance().getCarItemEntity(resultData.carId);
        if (carItemEntity == null) {
            loadNetAnimation(resultData, z);
            return;
        }
        if (z) {
            loadLiveEnterAnimation("0", GlideUtils.getCarSVGADynamicEntity(this.mContext, resultData.avatar, resultData.userName, AppUtils.formatExpGrade(resultData.expGrade), carItemEntity.name));
        }
        loadCarAnimation(carItemEntity.f48988id);
    }

    private void loadNetAnimation(final SocketMessageEvent.ResultData resultData, final boolean z) {
        CarDownloadEntity carDownloadEntity = new CarDownloadEntity();
        carDownloadEntity.imgUrl = resultData.carIcon;
        carDownloadEntity.f48988id = resultData.carId;
        carDownloadEntity.name = resultData.carName;
        carDownloadEntity.animalUrl = resultData.carOnlineUrl;
        if (TextUtils.isEmpty(carDownloadEntity.animalUrl)) {
            CarDownLoadManager.getInstance().updateAnimOnlineAllRes();
            onExceptionBigAnimCallback(this.carAnimCallback);
            if (z) {
                onExceptionBigAnimCallback(this.guardEnterAnimCallback);
                return;
            }
            return;
        }
        CarDownLoadManager.getInstance().updateAnimOnlineSingleRes(carDownloadEntity);
        if (this.svgaParser == null) {
            this.svgaParser = new C11180g(this.mContext);
        }
        try {
            this.svgaParser.m34351a(new URL(carDownloadEntity.getAnimalUrl()), new C11180g.AbstractC11184c() { // from class: com.tomatolive.library.ui.view.custom.LiveAnimationView.6
                @Override // com.opensource.svgaplayer.C11180g.AbstractC11184c
                public void onComplete(C11190i iVar) {
                    LiveAnimationView.this.svCarAnim.setVisibility(0);
                    LiveAnimationView.this.svCarAnim.setVideoItem(iVar);
                    LiveAnimationView.this.svCarAnim.m34533b();
                    if (z) {
                        LiveAnimationView.this.loadLiveEnterAnimation("0", GlideUtils.getCarSVGADynamicEntity(LiveAnimationView.this.mContext, resultData.avatar, resultData.userName, AppUtils.formatExpGrade(resultData.expGrade), resultData.carName));
                    }
                }

                @Override // com.opensource.svgaplayer.C11180g.AbstractC11184c
                public void onError() {
                    LiveAnimationView liveAnimationView = LiveAnimationView.this;
                    liveAnimationView.onExceptionBigAnimCallback(liveAnimationView.carAnimCallback);
                    if (z) {
                        LiveAnimationView liveAnimationView2 = LiveAnimationView.this;
                        liveAnimationView2.onExceptionBigAnimCallback(liveAnimationView2.guardEnterAnimCallback);
                    }
                }
            });
        } catch (MalformedURLException e) {
            e.printStackTrace();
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
        SVGAImageView sVGAImageView = this.svBigAnim;
        if (sVGAImageView != null) {
            sVGAImageView.setVisibility(4);
            this.svBigAnim.m34534a(true);
            this.svBigAnim.clearAnimation();
        }
        SVGAImageView sVGAImageView2 = this.svEnterAnim;
        if (sVGAImageView2 != null) {
            sVGAImageView2.setVisibility(4);
            this.svEnterAnim.m34534a(true);
            this.svEnterAnim.clearAnimation();
        }
        SVGAImageView sVGAImageView3 = this.svCarAnim;
        if (sVGAImageView3 != null) {
            sVGAImageView3.setVisibility(4);
            this.svCarAnim.m34534a(true);
            this.svCarAnim.clearAnimation();
        }
        AbstractC17789b bVar = this.giftDisposable;
        if (bVar != null && !bVar.isDisposed()) {
            this.giftDisposable.dispose();
            this.giftDisposable = null;
        }
        AbstractC17789b bVar2 = this.carDisposable;
        if (bVar2 != null && !bVar2.isDisposed()) {
            this.carDisposable.dispose();
            this.carDisposable = null;
        }
        if (this.svgaParser != null) {
            this.svgaParser = null;
        }
    }

    public void loadGuardOpenBigAnim(int i) {
        String str = i == NumberUtils.string2int("3") ? ConstantUtils.YEAR_GUARD_OPEN_ANIM_PATH : ConstantUtils.MONTH_GUARD_OPEN_ANIM_PATH;
        if (this.svgaParser == null) {
            this.svgaParser = new C11180g(this.mContext);
        }
        this.svgaParser.m34353a(str, new C11180g.AbstractC11184c() { // from class: com.tomatolive.library.ui.view.custom.LiveAnimationView.7
            @Override // com.opensource.svgaplayer.C11180g.AbstractC11184c
            public void onComplete(C11190i iVar) {
                LiveAnimationView.this.svBigAnim.setVisibility(0);
                LiveAnimationView.this.svBigAnim.setVideoItem(iVar);
                LiveAnimationView.this.svBigAnim.m34533b();
            }

            @Override // com.opensource.svgaplayer.C11180g.AbstractC11184c
            public void onError() {
                LiveAnimationView liveAnimationView = LiveAnimationView.this;
                liveAnimationView.onExceptionBigAnimCallback(liveAnimationView.giftAnimCallback);
            }
        });
    }

    private InputStream getSVGAFileInputStream(String str) throws Exception {
        File file = new File(AppUtils.getLocalGiftFilePath(str));
        if (!FileUtils.isFile(file)) {
            return null;
        }
        return new FileInputStream(file);
    }

    public void loadNobilityOpenBigAnimation(GiftItemEntity giftItemEntity) {
        final String str = giftItemEntity.name;
        final String str2 = giftItemEntity.avatar;
        final int i = giftItemEntity.nobilityType;
        String nobilityFilePath = NobilityDownLoadManager.getInstance().getNobilityFilePath(i);
        if (!FileUtils.isFileExists(nobilityFilePath)) {
            NobilityDownLoadManager.getInstance().updateAnimOnlineSingleRes(i);
            return;
        }
        try {
            AbstractC18590z.m15369a(new FileInputStream(new File(nobilityFilePath))).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new AbstractC17742ag<InputStream>() { // from class: com.tomatolive.library.ui.view.custom.LiveAnimationView.8
                @Override // io.reactivex.AbstractC17742ag
                public void onComplete() {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onSubscribe(AbstractC17789b bVar) {
                    LiveAnimationView.this.giftDisposable = bVar;
                }

                public void onNext(InputStream inputStream) {
                    if (inputStream == null) {
                        LiveAnimationView liveAnimationView = LiveAnimationView.this;
                        liveAnimationView.onExceptionBigAnimCallback(liveAnimationView.giftAnimCallback);
                        return;
                    }
                    final C11175f nobilitySVGADynamicEntity = GlideUtils.getNobilitySVGADynamicEntity(LiveAnimationView.this.mContext, str2, str, i);
                    if (LiveAnimationView.this.svgaParser == null) {
                        LiveAnimationView liveAnimationView2 = LiveAnimationView.this;
                        liveAnimationView2.svgaParser = new C11180g(liveAnimationView2.mContext);
                    }
                    LiveAnimationView.this.svgaParser.m34356a(inputStream, String.valueOf(i), new C11180g.AbstractC11184c() { // from class: com.tomatolive.library.ui.view.custom.LiveAnimationView.8.1
                        @Override // com.opensource.svgaplayer.C11180g.AbstractC11184c
                        public void onError() {
                            LiveAnimationView.this.onExceptionBigAnimCallback(LiveAnimationView.this.giftAnimCallback);
                        }

                        @Override // com.opensource.svgaplayer.C11180g.AbstractC11184c
                        public void onComplete(C11190i iVar) {
                            LiveAnimationView.this.svBigAnim.setVisibility(0);
                            LiveAnimationView.this.svBigAnim.setVideoItem(iVar, nobilitySVGADynamicEntity);
                            LiveAnimationView.this.svBigAnim.m34533b();
                        }
                    }, true);
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onError(Throwable th) {
                    LiveAnimationView liveAnimationView = LiveAnimationView.this;
                    liveAnimationView.onExceptionBigAnimCallback(liveAnimationView.giftAnimCallback);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            onExceptionBigAnimCallback(this.giftAnimCallback);
        }
    }
}

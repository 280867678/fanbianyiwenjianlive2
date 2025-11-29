package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.google.android.material.badge.BadgeDrawable;
import com.slzhibo.library.R;
import com.slzhibo.library.model.db.GiftBoxEntity;
import com.slzhibo.library.ui.view.widget.badgeView.QBadgeView;
import com.slzhibo.library.ui.view.widget.progress.AnimDownloadProgressButton;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.DBUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.RxViewUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class GiftBoxView extends RelativeLayout {
    private RelativeLayout boxRoot;
    private Disposable chronographDisposable;
    private Disposable countDownDisposable;
    private Disposable expiredDisposable;
    private List<GiftBoxEntity> giftBoxEntityList;
    private ImageView ivIcon;
    private OnSendGiftBoxMsgListener listener;
    private State mState;
    private AnimDownloadProgressButton progressLoading;
    private QBadgeView qBadgeView;
    private TextView tvShowTip;

    /* renamed from: com.slzhibo.library.ui.view.custom.GiftBoxView$3 */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$slzhibo$library$ui$view$custom$GiftBoxView$State = new int[State.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = com.slzhibo.library.ui.view.custom.GiftBoxView.State.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$slzhibo$library$ui$view$custom$GiftBoxView$State = r0;
            r0 = $SwitchMap$com$slzhibo$library$ui$view$custom$GiftBoxView$State;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = com.slzhibo.library.ui.view.custom.GiftBoxView.State.INIT;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$custom$GiftBoxView$State;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = com.slzhibo.library.ui.view.custom.GiftBoxView.State.EXPIRED;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$custom$GiftBoxView$State;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = com.slzhibo.library.ui.view.custom.GiftBoxView.State.OPENING;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$custom$GiftBoxView$State;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = com.slzhibo.library.ui.view.custom.GiftBoxView.State.LOADING;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$custom$GiftBoxView$State;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = com.slzhibo.library.ui.view.custom.GiftBoxView.State.WAITING;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0040 }
            r2 = 5;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0040 }
        L_0x0040:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.custom.GiftBoxView.3.<clinit>():void");
        }
    }

    public interface OnSendGiftBoxMsgListener {
        void onSendGiftBoxMsg(GiftBoxEntity giftBoxEntity);

        void onShowDialog(GiftBoxEntity giftBoxEntity);
    }

    public enum State {
        INIT,
        WAITING,
        OPENING,
        LOADING,
        EXPIRED
    }

    public GiftBoxView(Context context) {
        this(context, null);
    }

    public GiftBoxView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GiftBoxView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mState = State.INIT;
        init(context);
    }

    private void init(Context context) {
        RelativeLayout.inflate(context, R.layout.fq_giftbox_layout, this);
        this.ivIcon = (ImageView) findViewById(R.id.iv_box);
        this.boxRoot = (RelativeLayout) findViewById(R.id.rl_box_root);
        this.tvShowTip = (TextView) findViewById(R.id.tv_show_tip);
        this.progressLoading = (AnimDownloadProgressButton) findViewById(R.id.fq_loading_btn);
        this.boxRoot.setVisibility(8);
        this.qBadgeView = new QBadgeView(context);
        this.qBadgeView.bindTarget(this.boxRoot).setBadgeTextColor(-1).setBadgePadding(1.0f, true).setBadgeGravity(BadgeDrawable.TOP_END).setBadgeBackgroundColor(ContextCompat.getColor(getContext(), R.color.fq_colorRed)).setBadgeTextSize(8.0f, true).stroke(-1, 1.0f, true);
        this.progressLoading.setVisibility(4);
        this.giftBoxEntityList = new ArrayList();
        initListener();
    }

    private void initListener() {
        RxViewUtils.getInstance().throttleFirst(this.boxRoot, 500, new -$$Lambda$GiftBoxView$_uzCsAC7w9jyxfWwlVth7E0Dm10());
    }

    public /* synthetic */ void lambda$initListener$0$GiftBoxView(Object obj) {
        if (AppUtils.isConsumptionPermissionUser(getContext()) != null) {
            obj = AnonymousClass3.$SwitchMap$com$slzhibo$library$ui$view$custom$GiftBoxView$State[this.mState.ordinal()];
            if (!(obj == 1 || obj == 2)) {
                if (obj == 3) {
                    cancelExpiredDisposable();
                    GiftBoxEntity giftBoxEntity = (GiftBoxEntity) this.giftBoxEntityList.remove(0);
                    DBUtils.saveOneGiftBox(giftBoxEntity);
                    OnSendGiftBoxMsgListener onSendGiftBoxMsgListener = this.listener;
                    if (onSendGiftBoxMsgListener != null) {
                        onSendGiftBoxMsgListener.onSendGiftBoxMsg(giftBoxEntity);
                    }
                    if (this.giftBoxEntityList.size() == null) {
                        showEmptyBox();
                    } else {
                        setBadgeCount();
                        showLoading();
                    }
                } else if (obj == 4 || obj == 5) {
                    obj = this.listener;
                    if (obj != null) {
                        obj.onShowDialog((GiftBoxEntity) this.giftBoxEntityList.get(0));
                    }
                }
            }
        }
    }

    private void showEmptyBox() {
        this.mState = State.INIT;
        cancelChronographDisposable();
        this.boxRoot.setVisibility(8);
    }

    public void showLoading() {
        this.mState = State.LOADING;
        this.ivIcon.setImageResource(R.drawable.fq_imgs_box_close);
        this.tvShowTip.setVisibility(4);
        this.progressLoading.setVisibility(0);
        this.progressLoading.setLoadingEndListener(new -$$Lambda$GiftBoxView$kqI4Ux9rsYCf-iswLlWuVLNfnuI());
        this.progressLoading.setProgressText("loading...", 100.0f);
    }

    public /* synthetic */ void lambda$showLoading$1$GiftBoxView() {
        this.progressLoading.setVisibility(8);
        this.progressLoading.setProgress(0.0f);
        showNextBox();
    }

    public void setOnSendGiftBoxMsgListener(OnSendGiftBoxMsgListener onSendGiftBoxMsgListener) {
        this.listener = onSendGiftBoxMsgListener;
    }

    public void startChronographTimer() {
        this.chronographDisposable = Observable.interval(1, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new -$$Lambda$GiftBoxView$CRemDrFGr18Lpk9Z8AfFQeDwj9E());
    }

    public /* synthetic */ void lambda$startChronographTimer$2$GiftBoxView(Long l) throws Exception {
        synchronized (GiftBoxView.class) {
            for (int size = this.giftBoxEntityList.size() - 1; size >= 0; size--) {
                GiftBoxEntity giftBoxEntity = (GiftBoxEntity) this.giftBoxEntityList.get(size);
                giftBoxEntity.incrementTime++;
            }
        }
    }

    public void cancelChronographDisposable() {
        Disposable disposable = this.chronographDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.chronographDisposable.dispose();
            this.chronographDisposable = null;
        }
    }

    public void cancelCountDownDisposable() {
        Disposable disposable = this.countDownDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.countDownDisposable.dispose();
            this.countDownDisposable = null;
        }
    }

    public void cancelExpiredDisposable() {
        Disposable disposable = this.expiredDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.expiredDisposable.dispose();
            this.expiredDisposable = null;
        }
    }

    public void cancelLoading() {
        AnimDownloadProgressButton animDownloadProgressButton = this.progressLoading;
        if (animDownloadProgressButton != null) {
            animDownloadProgressButton.cancelAnimaiton();
        }
    }

    public void showBoxList(List<GiftBoxEntity> list, String str) {
        if (list != null) {
            if (list.size() != 0) {
                this.giftBoxEntityList.clear();
                List giftBoxIdList = DBUtils.getGiftBoxIdList(str);
                Collection arrayList = new ArrayList();
                for (GiftBoxEntity giftBoxEntity : list) {
                    if (!giftBoxIdList.contains(giftBoxEntity.giftBoxUniqueCode)) {
                        giftBoxEntity.liveId = str;
                        giftBoxEntity.userId = UserInfoManager.getInstance().getUserId();
                        arrayList.add(giftBoxEntity);
                    }
                }
                for (list = arrayList.size() - 1; list >= null; list--) {
                    GiftBoxEntity giftBoxEntity2 = (GiftBoxEntity) arrayList.get(list);
                    if (giftBoxEntity2.openTime == 0 && giftBoxEntity2.expirationTime == 0) {
                        arrayList.remove(list);
                    }
                }
                if (arrayList.size() == null) {
                    this.boxRoot.setVisibility(8);
                    return;
                }
                this.giftBoxEntityList.addAll(arrayList);
                startChronographTimer();
                setBadgeCount();
                this.boxRoot.setVisibility(null);
                showLoading();
                return;
            }
        }
        DBUtils.deleteGiftBoxList(str);
        this.boxRoot.setVisibility(8);
    }

    private void showAnim() {
        this.mState = State.LOADING;
        this.boxRoot.setVisibility(0);
        this.progressLoading.setVisibility(8);
        this.progressLoading.setProgress(0.0f);
        showNextBox();
    }

    public void addOneBox(GiftBoxEntity giftBoxEntity) {
        this.giftBoxEntityList.add(giftBoxEntity);
        setBadgeCount();
        if (this.mState == State.INIT) {
            startChronographTimer();
            showAnim();
        }
    }

    public void showNextBox() {
        if (this.giftBoxEntityList.size() > 0) {
            GiftBoxEntity giftBoxEntity = (GiftBoxEntity) this.giftBoxEntityList.get(0);
            long j = giftBoxEntity.incrementTime;
            long j2 = giftBoxEntity.openTime;
            long j3 = giftBoxEntity.expirationTime;
            if (j < j2) {
                this.mState = State.WAITING;
                this.ivIcon.setImageResource(R.drawable.fq_imgs_box_close);
                startWaitCountDown(j, j2, j3);
                return;
            }
            if (j >= j2) {
                long j4 = j - j2;
                if (j4 < j3) {
                    showOpenBoxAnim();
                    startExpiredCountDown(j3 - j4);
                    return;
                }
            }
            if (j >= j2 + j3) {
                this.mState = State.EXPIRED;
                this.ivIcon.setImageResource(R.drawable.fq_imgs_box_open);
                this.tvShowTip.setVisibility(0);
                this.tvShowTip.setText(AppUtils.isConsumptionPermissionUser() ? R.string.fq_receive_box : R.string.fq_receive_task_box);
                giftBoxEntity = (GiftBoxEntity) this.giftBoxEntityList.remove(0);
                setBadgeCount();
                this.progressLoading.setVisibility(8);
                this.progressLoading.setProgress(0.0f);
                showNextBox();
                return;
            }
            return;
        }
        showEmptyBox();
    }

    private void startWaitCountDown(long j, long j2, final long j3) {
        this.tvShowTip.setVisibility(0);
        this.tvShowTip.setText(AppUtils.isConsumptionPermissionUser() ? DateUtils.secondToString(j2 - j) : getContext().getString(R.string.fq_receive_task_box));
        Observable.interval(1, TimeUnit.SECONDS).take((j2 - j) + 1).map(new -$$Lambda$GiftBoxView$QTRCPGqEQwOHvaaCSZR2rYACbqU(j2, j)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Long>() {
            public void accept(Long l) {
                if (AppUtils.isConsumptionPermissionUser()) {
                    GiftBoxView.this.tvShowTip.setText(DateUtils.secondToString(l.longValue()));
                }
            }

            public void onComplete() {
                GiftBoxView.this.showOpenBoxAnim();
                GiftBoxView.this.startExpiredCountDown(j3);
            }

            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                GiftBoxView.this.countDownDisposable = disposable;
            }
        });
    }

    private void startExpiredCountDown(long j) {
        Observable.interval(1, TimeUnit.SECONDS).take(1 + j).map(new -$$Lambda$GiftBoxView$ZwDCabyrvAv3GhVtVE52M5G5HNI(j)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Long>() {
            public void accept(Long l) {
            }

            public void onComplete() {
                GiftBoxEntity giftBoxEntity = (GiftBoxEntity) GiftBoxView.this.giftBoxEntityList.remove(0);
                GiftBoxView.this.setBadgeCount();
                if (GiftBoxView.this.giftBoxEntityList.size() == 0) {
                    GiftBoxView.this.showEmptyBox();
                } else {
                    GiftBoxView.this.showLoading();
                }
            }

            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                GiftBoxView.this.expiredDisposable = disposable;
            }
        });
    }

    private void showOpenBoxAnim() {
        this.mState = State.OPENING;
        this.ivIcon.setImageResource(R.drawable.fq_imgs_box_open);
        this.tvShowTip.setVisibility(0);
        this.tvShowTip.setText(AppUtils.isConsumptionPermissionUser() ? R.string.fq_receive_box : R.string.fq_receive_task_box);
    }

    public void setBadgeCount() {
        int size = this.giftBoxEntityList.size();
        if (size == 1) {
            size = 0;
        }
        this.qBadgeView.setBadgeNumber(size);
    }

    public void clear() {
        this.boxRoot.setVisibility(8);
        this.giftBoxEntityList.clear();
        this.mState = State.INIT;
        cancelExpiredDisposable();
        cancelCountDownDisposable();
        cancelChronographDisposable();
        cancelLoading();
    }

    public void release() {
        clear();
    }
}

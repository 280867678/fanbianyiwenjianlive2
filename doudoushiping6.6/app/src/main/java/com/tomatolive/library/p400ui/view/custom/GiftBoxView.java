package com.tomatolive.library.p400ui.view.custom;

import android.content.Context;
import android.support.p019v4.content.ContextCompat;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.p399db.GiftBoxEntity;
import com.tomatolive.library.p400ui.view.widget.badgeView.QBadgeView;
import com.tomatolive.library.p400ui.view.widget.progress.AnimDownloadProgressButton;
import com.tomatolive.library.utils.AnimUtils;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.DBUtils;
import com.tomatolive.library.utils.DateUtils;
import com.tomatolive.library.utils.RxViewUtils;
import com.tomatolive.library.utils.UserInfoManager;
import com.tomatolive.library.utils.live.SimpleRxObserver;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p471f.C17800b;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: com.tomatolive.library.ui.view.custom.GiftBoxView */
/* loaded from: classes5.dex */
public class GiftBoxView extends RelativeLayout {
    private RelativeLayout boxRoot;
    private AbstractC17789b chronographDisposable;
    private AbstractC17789b countDownDisposable;
    private AbstractC17789b expiredDisposable;
    private List<GiftBoxEntity> giftBoxEntityList;
    private ImageView ivIcon;
    private OnSendGiftBoxMsgListener listener;
    private State mState;
    private AnimDownloadProgressButton progressLoading;
    private QBadgeView qBadgeView;
    private TextView tvShowTip;

    /* renamed from: com.tomatolive.library.ui.view.custom.GiftBoxView$OnSendGiftBoxMsgListener */
    /* loaded from: classes5.dex */
    public interface OnSendGiftBoxMsgListener {
        void onSendGiftBoxMsg(GiftBoxEntity giftBoxEntity);

        void onShowDialog(GiftBoxEntity giftBoxEntity);
    }

    /* renamed from: com.tomatolive.library.ui.view.custom.GiftBoxView$State */
    /* loaded from: classes5.dex */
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
        inflate(context, C14375R.C14379layout.fq_giftbox_layout, this);
        this.ivIcon = (ImageView) findViewById(C14375R.C14378id.iv_box);
        this.boxRoot = (RelativeLayout) findViewById(C14375R.C14378id.rl_box_root);
        this.tvShowTip = (TextView) findViewById(C14375R.C14378id.tv_show_tip);
        this.progressLoading = (AnimDownloadProgressButton) findViewById(C14375R.C14378id.fq_loading_btn);
        this.boxRoot.setVisibility(8);
        this.qBadgeView = new QBadgeView(context);
        this.qBadgeView.bindTarget(this.ivIcon).setBadgeTextColor(-1).setBadgePadding(1.0f, true).setBadgeGravity(8388661).setBadgeBackgroundColor(ContextCompat.getColor(getContext(), C14375R.color.fq_colorRed)).stroke(-1, 1.0f, true);
        this.progressLoading.setVisibility(4);
        this.giftBoxEntityList = new ArrayList();
        initListener();
    }

    private void initListener() {
        RxViewUtils.getInstance().throttleFirst(this.boxRoot, 500, new RxViewUtils.RxViewAction() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$GiftBoxView$nhF59Ri1YbdqCUpmY-c8uE7OoWI
            @Override // com.tomatolive.library.utils.RxViewUtils.RxViewAction
            public final void action(Object obj) {
                GiftBoxView.this.lambda$initListener$0$GiftBoxView(obj);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$GiftBoxView(Object obj) {
        int i;
        OnSendGiftBoxMsgListener onSendGiftBoxMsgListener;
        if (AppUtils.isConsumptionPermissionUser(getContext()) && (i = C150523.f49005xa873243d[this.mState.ordinal()]) != 1 && i != 2) {
            if (i == 3) {
                cancelExpiredDisposable();
                GiftBoxEntity remove = this.giftBoxEntityList.remove(0);
                DBUtils.saveOneGiftBox(remove);
                OnSendGiftBoxMsgListener onSendGiftBoxMsgListener2 = this.listener;
                if (onSendGiftBoxMsgListener2 != null) {
                    onSendGiftBoxMsgListener2.onSendGiftBoxMsg(remove);
                }
                if (this.giftBoxEntityList.size() == 0) {
                    showEmptyBox();
                    return;
                }
                setBadgeCount();
                showLoading();
            } else if ((i == 4 || i == 5) && (onSendGiftBoxMsgListener = this.listener) != null) {
                onSendGiftBoxMsgListener.onShowDialog(this.giftBoxEntityList.get(0));
            }
        }
    }

    /* renamed from: com.tomatolive.library.ui.view.custom.GiftBoxView$3 */
    /* loaded from: classes5.dex */
    static /* synthetic */ class C150523 {

        /* renamed from: $SwitchMap$com$tomatolive$library$ui$view$custom$GiftBoxView$State */
        static final /* synthetic */ int[] f49005xa873243d = new int[State.values().length];

        static {
            try {
                f49005xa873243d[State.INIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f49005xa873243d[State.EXPIRED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f49005xa873243d[State.OPENING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f49005xa873243d[State.LOADING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f49005xa873243d[State.WAITING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showEmptyBox() {
        this.mState = State.INIT;
        cancelChronographDisposable();
        this.boxRoot.setVisibility(8);
    }

    public void showLoading() {
        this.mState = State.LOADING;
        this.ivIcon.setImageResource(C14375R.C14377drawable.fq_imgs_box_close);
        this.tvShowTip.setVisibility(4);
        this.progressLoading.setVisibility(0);
        this.progressLoading.setLoadingEndListener(new AnimDownloadProgressButton.LoadingEndListener() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$GiftBoxView$xovRGYXDzcFJVJhUgp54pk-67i8
            @Override // com.tomatolive.library.p400ui.view.widget.progress.AnimDownloadProgressButton.LoadingEndListener
            public final void onLoadingEnd() {
                GiftBoxView.this.lambda$showLoading$1$GiftBoxView();
            }
        });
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
        this.chronographDisposable = AbstractC18590z.m15479a(1L, TimeUnit.SECONDS).m15250c(C17800b.m17020b()).m15425a(C17800b.m17020b()).m15126j(new AbstractC17773g() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$GiftBoxView$0CGJXkyRUpx7ehnzha1WPStxZHM
            @Override // io.reactivex.p468c.AbstractC17773g
            public final void accept(Object obj) {
                GiftBoxView.this.lambda$startChronographTimer$2$GiftBoxView((Long) obj);
            }
        });
    }

    public /* synthetic */ void lambda$startChronographTimer$2$GiftBoxView(Long l) throws Exception {
        synchronized (GiftBoxView.class) {
            for (int size = this.giftBoxEntityList.size() - 1; size >= 0; size--) {
                this.giftBoxEntityList.get(size).incrementTime++;
            }
        }
    }

    public void cancelChronographDisposable() {
        AbstractC17789b bVar = this.chronographDisposable;
        if (bVar != null && !bVar.isDisposed()) {
            this.chronographDisposable.dispose();
            this.chronographDisposable = null;
        }
    }

    public void cancelCountDownDisposable() {
        AbstractC17789b bVar = this.countDownDisposable;
        if (bVar != null && !bVar.isDisposed()) {
            this.countDownDisposable.dispose();
            this.countDownDisposable = null;
        }
    }

    public void cancelExpiredDisposable() {
        AbstractC17789b bVar = this.expiredDisposable;
        if (bVar != null && !bVar.isDisposed()) {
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
        if (list == null || list.size() == 0) {
            DBUtils.deleteGiftBoxList(str);
            this.boxRoot.setVisibility(8);
            return;
        }
        this.giftBoxEntityList.clear();
        List<String> giftBoxIdList = DBUtils.getGiftBoxIdList(str);
        ArrayList arrayList = new ArrayList();
        for (GiftBoxEntity giftBoxEntity : list) {
            if (!giftBoxIdList.contains(giftBoxEntity.giftBoxUniqueCode)) {
                giftBoxEntity.liveId = str;
                giftBoxEntity.userId = UserInfoManager.getInstance().getUserId();
                arrayList.add(giftBoxEntity);
            }
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            GiftBoxEntity giftBoxEntity2 = (GiftBoxEntity) arrayList.get(size);
            if (giftBoxEntity2.openTime == 0 && giftBoxEntity2.expirationTime == 0) {
                arrayList.remove(size);
            }
        }
        if (arrayList.size() == 0) {
            this.boxRoot.setVisibility(8);
            return;
        }
        this.giftBoxEntityList.addAll(arrayList);
        startChronographTimer();
        setBadgeCount();
        this.boxRoot.setVisibility(0);
        showLoading();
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
            GiftBoxEntity giftBoxEntity = this.giftBoxEntityList.get(0);
            long j = giftBoxEntity.incrementTime;
            long j2 = giftBoxEntity.openTime;
            long j3 = giftBoxEntity.expirationTime;
            if (j < j2) {
                this.mState = State.WAITING;
                this.ivIcon.setImageResource(C14375R.C14377drawable.fq_imgs_box_close);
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
                this.ivIcon.setImageResource(C14375R.C14377drawable.fq_imgs_box_open);
                this.tvShowTip.setVisibility(0);
                this.tvShowTip.setText(AppUtils.isConsumptionPermissionUser() ? C14375R.string.fq_receive_box : C14375R.string.fq_receive_task_box);
                this.giftBoxEntityList.remove(0);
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

    private void startWaitCountDown(final long j, final long j2, final long j3) {
        this.tvShowTip.setVisibility(0);
        this.tvShowTip.setText(AppUtils.isConsumptionPermissionUser() ? DateUtils.secondToString(j2 - j) : getContext().getString(C14375R.string.fq_receive_task_box));
        AbstractC18590z.m15479a(1L, TimeUnit.SECONDS).m15181f((j2 - j) + 1).m15073u(new AbstractC17774h() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$GiftBoxView$IhgtS1VdbZOEVYCvBmcR4JMoiBE
            @Override // io.reactivex.p468c.AbstractC17774h
            public final Object apply(Object obj) {
                Long valueOf;
                valueOf = Long.valueOf(((j2 - j) - 1) - ((Long) obj).longValue());
                return valueOf;
            }
        }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<Long>() { // from class: com.tomatolive.library.ui.view.custom.GiftBoxView.1
            public void accept(Long l) {
                if (AppUtils.isConsumptionPermissionUser()) {
                    GiftBoxView.this.tvShowTip.setText(DateUtils.secondToString(l.longValue()));
                }
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onComplete() {
                GiftBoxView.this.showOpenBoxAnim();
                GiftBoxView.this.startExpiredCountDown(j3);
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                GiftBoxView.this.countDownDisposable = bVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startExpiredCountDown(final long j) {
        AbstractC18590z.m15479a(1L, TimeUnit.SECONDS).m15181f(1 + j).m15073u(new AbstractC17774h() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$GiftBoxView$_kx7RqAtXDTPqo77-4F4ejZST1o
            @Override // io.reactivex.p468c.AbstractC17774h
            public final Object apply(Object obj) {
                Long valueOf;
                valueOf = Long.valueOf(j - ((Long) obj).longValue());
                return valueOf;
            }
        }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<Long>() { // from class: com.tomatolive.library.ui.view.custom.GiftBoxView.2
            public void accept(Long l) {
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onComplete() {
                GiftBoxEntity giftBoxEntity = (GiftBoxEntity) GiftBoxView.this.giftBoxEntityList.remove(0);
                GiftBoxView.this.setBadgeCount();
                if (GiftBoxView.this.giftBoxEntityList.size() == 0) {
                    GiftBoxView.this.showEmptyBox();
                } else {
                    GiftBoxView.this.showLoading();
                }
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                GiftBoxView.this.expiredDisposable = bVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showOpenBoxAnim() {
        this.mState = State.OPENING;
        this.ivIcon.setImageResource(C14375R.C14377drawable.fq_imgs_box_open);
        AnimUtils.playShakeAnim(this.boxRoot);
        this.tvShowTip.setVisibility(0);
        this.tvShowTip.setText(AppUtils.isConsumptionPermissionUser() ? C14375R.string.fq_receive_box : C14375R.string.fq_receive_task_box);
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

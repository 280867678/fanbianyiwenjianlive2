package com.slzhibo.library.p095ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.p002v4.content.ContextCompat;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.YYRTCEntity;
import com.slzhibo.library.p095ui.interfaces.YYLinkCallback;
import com.slzhibo.library.p095ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.p095ui.view.dialog.base.BaseRxDialogFragment;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscription;
import p114io.reactivex.Flowable;
import p114io.reactivex.Observable;
import p114io.reactivex.android.schedulers.AndroidSchedulers;
import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.Action;
import p114io.reactivex.functions.Consumer;
import p114io.reactivex.schedulers.Schedulers;

/* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkAnchorInviteDialog */
public class YYLinkAnchorInviteDialog extends BaseDialogFragment {
    private String anchorAvatar;
    private long countdownSecond = 60;
    private boolean isRunning;
    private boolean isVoiceRoom = false;
    private ImageView ivAnchorAvatar;
    private YYLinkCallback linkCallback;
    private String liveCount;
    private String liveId;
    private Disposable mCountdownDisposable;
    private TextView tvCancel;

    @Override // com.slzhibo.library.p095ui.view.dialog.base.BaseDialogFragment
    public boolean getCancelOutside() {
        return false;
    }

    public static YYLinkAnchorInviteDialog newInstance(String str, String str2, String str3, boolean z, YYLinkCallback yYLinkCallback) {
        Bundle bundle = new Bundle();
        YYLinkAnchorInviteDialog yYLinkAnchorInviteDialog = new YYLinkAnchorInviteDialog();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putString(ConstantUtils.RESULT_COUNT, str2);
        bundle.putString(ConstantUtils.RESULT_ITEM, str3);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        yYLinkAnchorInviteDialog.setLinkCallback(yYLinkCallback);
        yYLinkAnchorInviteDialog.setArguments(bundle);
        return yYLinkAnchorInviteDialog;
    }

    @Override // com.slzhibo.library.p095ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.liveId = bundle.getString(ConstantUtils.RESULT_ID);
        this.liveCount = bundle.getString(ConstantUtils.RESULT_COUNT);
        this.anchorAvatar = bundle.getString(ConstantUtils.RESULT_ITEM);
        this.isVoiceRoom = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.p095ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_yy_link_anchor_invite;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.p095ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.ivAnchorAvatar = (ImageView) view.findViewById(R$id.iv_anchor_avatar);
        this.tvCancel = (TextView) view.findViewById(R$id.tv_cancel);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.p095ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R$id.tv_sure).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.p095ui.view.dialog.YYLinkAnchorInviteDialog.View$OnClickListenerC39831 */

            public void onClick(View view) {
                YYLinkAnchorInviteDialog.this.senUserAcceptRequest();
            }
        });
        this.tvCancel.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.p095ui.view.dialog.YYLinkAnchorInviteDialog.View$OnClickListenerC39862 */

            public void onClick(View view) {
                YYLinkAnchorInviteDialog.this.senUserRefuseRequest();
            }
        });
    }

    @Override // android.support.p002v4.app.Fragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment
    public void onResume() {
        super.onResume();
        startCountdown();
        Context context = this.mContext;
        GlideUtils.loadAvatar(context, this.ivAnchorAvatar, this.anchorAvatar, 2, ContextCompat.getColor(context, R$color.fq_colorWhite));
    }

    @Override // android.support.p002v4.app.Fragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment
    public void onDestroy() {
        super.onDestroy();
        this.isRunning = false;
        countdownDispose();
    }

    public void setLinkCallback(YYLinkCallback yYLinkCallback) {
        this.linkCallback = yYLinkCallback;
    }

    private void startCountdown() {
        if (this.countdownSecond > 0 && !this.isRunning) {
            countdownDispose();
            this.mCountdownDisposable = Flowable.intervalRange(0, this.countdownSecond + 1, 0, 1, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new Consumer<Subscription>() {
                /* class com.slzhibo.library.p095ui.view.dialog.YYLinkAnchorInviteDialog.C39895 */

                public void accept(Subscription subscription) throws Exception {
                    YYLinkAnchorInviteDialog.this.isRunning = true;
                }
            }).doOnNext(new Consumer<Long>() {
                /* class com.slzhibo.library.p095ui.view.dialog.YYLinkAnchorInviteDialog.C39884 */

                public void accept(Long l) throws Exception {
                    long longValue = YYLinkAnchorInviteDialog.this.countdownSecond - l.longValue();
                    YYLinkAnchorInviteDialog.this.tvCancel.setText(((BaseRxDialogFragment) YYLinkAnchorInviteDialog.this).mContext.getString(R$string.fq_yy_link_refuse_time, String.valueOf(longValue)));
                }
            }).doOnComplete(new Action() {
                /* class com.slzhibo.library.p095ui.view.dialog.YYLinkAnchorInviteDialog.C39873 */

                @Override // p114io.reactivex.functions.Action
                public void run() throws Exception {
                    YYLinkAnchorInviteDialog.this.isRunning = false;
                    YYLinkAnchorInviteDialog.this.dismiss();
                }
            }).subscribe();
        }
    }

    public void countdownDispose() {
        Disposable disposable = this.mCountdownDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.mCountdownDisposable.dispose();
            this.isRunning = false;
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void senUserAcceptRequest() {
        Observable<R> observable;
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        if (this.isVoiceRoom) {
            observable = apiService.voiceRoomUserAcceptService(new RequestParams().getLiveIdCountParams(this.liveId, this.liveCount)).map(new ServerResultFunction<YYRTCEntity>(this) {
                /* class com.slzhibo.library.p095ui.view.dialog.YYLinkAnchorInviteDialog.C39906 */
            }).onErrorResumeNext(new HttpResultFunction());
        } else {
            observable = apiService.videoRoomUserAcceptService(new RequestParams().getVideoRoomAcceptParams(this.liveId, this.liveCount, true)).map(new ServerResultFunction<YYRTCEntity>(this) {
                /* class com.slzhibo.library.p095ui.view.dialog.YYLinkAnchorInviteDialog.C39917 */
            }).onErrorResumeNext(new HttpResultFunction());
        }
        observable.subscribeOn(Schedulers.m3306io()).observeOn(AndroidSchedulers.mainThread()).compose(bindUntilEvent(FragmentEvent.DESTROY)).subscribe(new SimpleRxObserver<YYRTCEntity>(this.mContext) {
            /* class com.slzhibo.library.p095ui.view.dialog.YYLinkAnchorInviteDialog.C39928 */

            @Override // p114io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(YYRTCEntity yYRTCEntity) {
                YYLinkAnchorInviteDialog.this.countdownDispose();
                YYLinkAnchorInviteDialog.this.dismiss();
                if (YYLinkAnchorInviteDialog.this.linkCallback != null) {
                    YYLinkAnchorInviteDialog.this.linkCallback.onUserAcceptRefuseLinkListener(YYLinkAnchorInviteDialog.this.isVoiceRoom, true, yYRTCEntity);
                }
            }

            @Override // p114io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
                super.onError(th);
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void senUserRefuseRequest() {
        Observable<R> observable;
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        if (this.isVoiceRoom) {
            observable = apiService.voiceRoomUserRefuseService(new RequestParams().getLiveIdCountParams(this.liveId, this.liveCount)).map(new ServerResultFunction<YYRTCEntity>(this) {
                /* class com.slzhibo.library.p095ui.view.dialog.YYLinkAnchorInviteDialog.C39939 */
            }).onErrorResumeNext(new HttpResultFunction());
        } else {
            observable = apiService.videoRoomUserAcceptService(new RequestParams().getVideoRoomAcceptParams(this.liveId, this.liveCount, false)).map(new ServerResultFunction<YYRTCEntity>(this) {
                /* class com.slzhibo.library.p095ui.view.dialog.YYLinkAnchorInviteDialog.C398410 */
            }).onErrorResumeNext(new HttpResultFunction());
        }
        observable.subscribeOn(Schedulers.m3306io()).observeOn(AndroidSchedulers.mainThread()).compose(bindUntilEvent(FragmentEvent.DESTROY)).subscribe(new SimpleRxObserver<YYRTCEntity>(this.mContext) {
            /* class com.slzhibo.library.p095ui.view.dialog.YYLinkAnchorInviteDialog.C398511 */

            @Override // p114io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(YYRTCEntity yYRTCEntity) {
                YYLinkAnchorInviteDialog.this.countdownDispose();
                YYLinkAnchorInviteDialog.this.dismiss();
                if (YYLinkAnchorInviteDialog.this.linkCallback != null) {
                    YYLinkAnchorInviteDialog.this.linkCallback.onUserAcceptRefuseLinkListener(YYLinkAnchorInviteDialog.this.isVoiceRoom, false, yYRTCEntity);
                }
            }

            @Override // p114io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
                super.onError(th);
                YYLinkAnchorInviteDialog.this.dismiss();
            }
        });
    }
}

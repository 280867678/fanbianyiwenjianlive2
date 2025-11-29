package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.YYRTCEntity;
import com.slzhibo.library.ui.interfaces.YYLinkCallback;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscription;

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

    public boolean getCancelOutside() {
        return false;
    }

    public static YYLinkAnchorInviteDialog newInstance(String str, String str2, String str3, boolean z, YYLinkCallback yYLinkCallback) {
        Bundle bundle = new Bundle();
        Fragment yYLinkAnchorInviteDialog = new YYLinkAnchorInviteDialog();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putString(ConstantUtils.RESULT_COUNT, str2);
        bundle.putString(ConstantUtils.RESULT_ITEM, str3);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        yYLinkAnchorInviteDialog.setLinkCallback(yYLinkCallback);
        yYLinkAnchorInviteDialog.setArguments(bundle);
        return yYLinkAnchorInviteDialog;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.liveId = bundle.getString(ConstantUtils.RESULT_ID);
        this.liveCount = bundle.getString(ConstantUtils.RESULT_COUNT);
        this.anchorAvatar = bundle.getString(ConstantUtils.RESULT_ITEM);
        this.isVoiceRoom = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
    }

    protected int getLayoutRes() {
        return R.layout.fq_dialog_yy_link_anchor_invite;
    }

    protected void initView(View view) {
        this.ivAnchorAvatar = (ImageView) view.findViewById(R.id.iv_anchor_avatar);
        this.tvCancel = (TextView) view.findViewById(R.id.tv_cancel);
    }

    protected void initListener(View view) {
        super.initListener(view);
        view.findViewById(R.id.tv_sure).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                YYLinkAnchorInviteDialog.this.senUserAcceptRequest();
            }
        });
        this.tvCancel.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                YYLinkAnchorInviteDialog.this.senUserRefuseRequest();
            }
        });
    }

    public void onResume() {
        super.onResume();
        startCountdown();
        Context context = this.mContext;
        GlideUtils.loadAvatar(context, this.ivAnchorAvatar, this.anchorAvatar, 2, ContextCompat.getColor(context, R.color.fq_colorWhite));
    }

    public void onDestroy() {
        super.onDestroy();
        this.isRunning = false;
        countdownDispose();
    }

    public void setLinkCallback(YYLinkCallback yYLinkCallback) {
        this.linkCallback = yYLinkCallback;
    }

    private void startCountdown() {
        if (this.countdownSecond <= 0) {
            return;
        }
        if (!this.isRunning) {
            countdownDispose();
            this.mCountdownDisposable = Flowable.intervalRange(0, this.countdownSecond + 1, 0, 1, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new Consumer<Subscription>() {
                public void accept(Subscription subscription) throws Exception {
                    YYLinkAnchorInviteDialog.this.isRunning = true;
                }
            }).doOnNext(new Consumer<Long>() {
                public void accept(Long l) throws Exception {
                    long access$300 = YYLinkAnchorInviteDialog.this.countdownSecond - l.longValue();
                    YYLinkAnchorInviteDialog.this.tvCancel.setText(YYLinkAnchorInviteDialog.this.mContext.getString(R.string.fq_yy_link_refuse_time, new Object[]{String.valueOf(access$300)}));
                }
            }).doOnComplete(new Action() {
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

    private void senUserAcceptRequest() {
        Observable onErrorResumeNext;
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        if (this.isVoiceRoom) {
            onErrorResumeNext = apiService.voiceRoomUserAcceptService(new RequestParams().getLiveIdCountParams(this.liveId, this.liveCount)).map(new ServerResultFunction<YYRTCEntity>() {
            }).onErrorResumeNext(new HttpResultFunction());
        } else {
            onErrorResumeNext = apiService.videoRoomUserAcceptService(new RequestParams().getVideoRoomAcceptParams(this.liveId, this.liveCount, true)).map(new ServerResultFunction<YYRTCEntity>() {
            }).onErrorResumeNext(new HttpResultFunction());
        }
        onErrorResumeNext.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindUntilEvent(FragmentEvent.DESTROY)).subscribe(new SimpleRxObserver<YYRTCEntity>(this.mContext) {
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

            public void onError(Throwable th) {
                super.onError(th);
            }
        });
    }

    private void senUserRefuseRequest() {
        Observable onErrorResumeNext;
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        if (this.isVoiceRoom) {
            onErrorResumeNext = apiService.voiceRoomUserRefuseService(new RequestParams().getLiveIdCountParams(this.liveId, this.liveCount)).map(new ServerResultFunction<YYRTCEntity>() {
            }).onErrorResumeNext(new HttpResultFunction());
        } else {
            onErrorResumeNext = apiService.videoRoomUserAcceptService(new RequestParams().getVideoRoomAcceptParams(this.liveId, this.liveCount, false)).map(new ServerResultFunction<YYRTCEntity>() {
            }).onErrorResumeNext(new HttpResultFunction());
        }
        onErrorResumeNext.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindUntilEvent(FragmentEvent.DESTROY)).subscribe(new SimpleRxObserver<YYRTCEntity>(this.mContext) {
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

            public void onError(Throwable th) {
                super.onError(th);
                YYLinkAnchorInviteDialog.this.dismiss();
            }
        });
    }
}

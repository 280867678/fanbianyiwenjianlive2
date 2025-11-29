package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.YYLinkApplyEntity;
import com.slzhibo.library.ui.adapter.YYLinkApplyAdapter;
import com.slzhibo.library.ui.interfaces.YYLinkCallback;
import com.slzhibo.library.ui.view.dialog.alert.WarnDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.emptyview.YYLinkEmptyView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscription;

public class YYLinkSendApplyDialog extends BaseBottomDialogFragment {
    private final int CONTENT_TYPE_APPLY_LIST = 1;
    private final int CONTENT_TYPE_DETAIL = 2;
    private String anchorAvatar;
    private YYLinkApplyAdapter applyAdapter;
    private YYLinkEmptyView applyEmptyView;
    private int contentType = 1;
    private long diffTime;
    private View flMuteBg;
    private boolean isResetApplyListTimer = false;
    private boolean isVideoLinking = false;
    private boolean isVoiceRoomType;
    private ImageView ivMicMute;
    private ImageView ivUserAvatar;
    private long lastTime;
    private YYLinkCallback linkCallback;
    private int linkMode;
    private String liveCount;
    private String liveId;
    private View llApplyListBg;
    private View llLinkCallBg;
    private View llLinkDetail;
    private Disposable mTimerMeterDisposable;
    private RecyclerView rvApply;
    private SureCancelDialog tipsDialog;
    private TextView tvApplyLink;
    private TextView tvApplyNum;
    private TextView tvLinkStatus;
    private TextView tvLinkTime;
    private YYLinkApplyEntity userEntity;

    public static YYLinkSendApplyDialog newInstance(AnchorEntity anchorEntity, int i, boolean z, boolean z2, boolean z3, YYLinkCallback yYLinkCallback) {
        Bundle bundle = new Bundle();
        Fragment yYLinkSendApplyDialog = new YYLinkSendApplyDialog();
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        bundle.putInt(ConstantUtils.RESULT_COUNT, i);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        bundle.putBoolean(ConstantUtils.RESULT_ENTER_SOURCE, z2);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG_VAR, z3);
        yYLinkSendApplyDialog.setLinkCallback(yYLinkCallback);
        yYLinkSendApplyDialog.setArguments(bundle);
        return yYLinkSendApplyDialog;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        AnchorEntity anchorEntity = (AnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        this.linkMode = bundle.getInt(ConstantUtils.RESULT_COUNT);
        this.isVoiceRoomType = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
        this.isVideoLinking = bundle.getBoolean(ConstantUtils.RESULT_ENTER_SOURCE, false);
        this.isResetApplyListTimer = bundle.getBoolean(ConstantUtils.RESULT_FLAG_VAR, false);
        bundle = "";
        this.liveId = anchorEntity != null ? anchorEntity.liveId : bundle;
        this.liveCount = anchorEntity != null ? anchorEntity.liveCount : bundle;
        if (anchorEntity != null) {
            bundle = anchorEntity.avatar;
        }
        this.anchorAvatar = bundle;
    }

    protected int getLayoutRes() {
        return R.layout.fq_dialog_yy_link_apply_audience;
    }

    protected void initView(View view) {
        this.llApplyListBg = view.findViewById(R.id.ll_apply_list_bg);
        this.llLinkDetail = view.findViewById(R.id.ll_link_detail);
        this.tvApplyNum = (TextView) view.findViewById(R.id.tv_apply_num);
        this.rvApply = (RecyclerView) view.findViewById(R.id.rv_apply);
        this.ivUserAvatar = (ImageView) view.findViewById(R.id.iv_user_avatar);
        this.ivMicMute = (ImageView) view.findViewById(R.id.iv_mic_icon);
        this.tvLinkStatus = (TextView) view.findViewById(R.id.tv_link_status);
        this.tvLinkTime = (TextView) view.findViewById(R.id.tv_link_time);
        this.llLinkCallBg = view.findViewById(R.id.ll_link_call_bg);
        this.flMuteBg = view.findViewById(R.id.fl_mute_bg);
        this.tvApplyLink = (TextView) view.findViewById(R.id.tv_apply_link);
        initApplyAdapter();
    }

    protected void initListener(View view) {
        super.initListener(view);
        this.ivMicMute.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                YYLinkSendApplyDialog.this.sendMuteLinkRequest();
            }
        });
        this.tvApplyLink.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (YYLinkSendApplyDialog.this.isRestrictionUser() != null) {
                    YYLinkSendApplyDialog.this.senUserCallApplyRequest();
                }
            }
        });
        this.llLinkCallBg.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                view = YYLinkSendApplyDialog.this;
                view.tipsDialog = SureCancelDialog.newInstance(null, view.mContext.getString(R.string.fq_yy_close_current_link_tips), YYLinkSendApplyDialog.this.mContext.getString(R.string.fq_btn_cancel), YYLinkSendApplyDialog.this.mContext.getString(R.string.fq_btn_confirm), R.color.fq_text_black, new OnClickListener() {
                    public void onClick(View view) {
                        YYLinkSendApplyDialog.this.lastTime = 0;
                        YYLinkSendApplyDialog.this.diffTime = 0;
                        YYLinkSendApplyDialog.this.sendDisconnectLinkRequest();
                    }
                });
                YYLinkSendApplyDialog.this.tipsDialog.show(YYLinkSendApplyDialog.this.getChildFragmentManager());
            }
        });
    }

    public void onResume() {
        super.onResume();
        if (this.isVoiceRoomType && this.linkMode == 1) {
            this.tvApplyLink.setEnabled(false);
            this.applyEmptyView.initEmptyView(62);
            this.applyAdapter.setNewData(null);
            initApplyNum();
            timerMeterDispose();
            showContentView(1);
            return;
        }
        this.tvApplyLink.setEnabled(true);
        this.applyEmptyView.initEmptyView(60);
        senUserApplyListRequest();
    }

    public void updateVoiceSeatChange(int i) {
        this.linkMode = i;
        if (i == 1) {
            this.tvApplyLink.setEnabled(false);
            this.applyEmptyView.initEmptyView(62);
            this.applyAdapter.setNewData(null);
            initApplyNum();
            return;
        }
        this.tvApplyLink.setEnabled(true);
        this.applyEmptyView.initEmptyView(60);
    }

    public void setLinkCallback(YYLinkCallback yYLinkCallback) {
        this.linkCallback = yYLinkCallback;
    }

    public void updateCurrentUserLinkingStatus() {
        YYLinkApplyEntity yYLinkApplyEntity = this.userEntity;
        String str = "1";
        if (yYLinkApplyEntity == null) {
            this.userEntity = new YYLinkApplyEntity();
            this.userEntity.userId = UserInfoManager.getInstance().getUserId();
            this.userEntity.status = str;
        } else {
            yYLinkApplyEntity.status = str;
            yYLinkApplyEntity.userId = UserInfoManager.getInstance().getUserId();
        }
        timerMeterDispose();
        updateLinkDetailView(this.userEntity);
    }

    public boolean isUserLinkApplying() {
        YYLinkApplyEntity yYLinkApplyEntity = this.userEntity;
        return yYLinkApplyEntity != null && yYLinkApplyEntity.isLinkApplying();
    }

    public void updateCurrentUserMuteStatus(String str) {
        YYLinkApplyEntity yYLinkApplyEntity = this.userEntity;
        if (yYLinkApplyEntity != null) {
            yYLinkApplyEntity.isQuiet = str;
            this.ivMicMute.setImageResource(yYLinkApplyEntity.isMuteStatus() ? R.drawable.fq_ic_yy_link_mute : R.drawable.fq_ic_yy_link_mute_cancel);
        }
    }

    private void initApplyAdapter() {
        this.applyEmptyView = new YYLinkEmptyView(this.mContext, 60);
        this.rvApply.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.applyAdapter = new YYLinkApplyAdapter(R.layout.fq_item_list_yy_link_apply_audience);
        this.rvApply.setAdapter(this.applyAdapter);
        this.applyAdapter.bindToRecyclerView(this.rvApply);
        this.applyAdapter.setEmptyView(this.applyEmptyView);
    }

    private void showContentView(int i) {
        this.contentType = i;
        int i2 = 0;
        this.llApplyListBg.setVisibility(this.contentType == 1 ? 0 : 4);
        i = this.llLinkDetail;
        if (this.contentType != 2) {
            i2 = 4;
        }
        i.setVisibility(i2);
    }

    private void senUserApplyListRequest() {
        if (this.isVoiceRoomType || !this.isVideoLinking) {
            Observable onErrorResumeNext;
            ApiService apiService = ApiRetrofit.getInstance().getApiService();
            Map liveIdCountParams = new RequestParams().getLiveIdCountParams(this.liveId, this.liveCount);
            if (this.isVoiceRoomType) {
                onErrorResumeNext = apiService.voiceRoomUserApplyListService(liveIdCountParams).map(new ServerResultFunction<List<YYLinkApplyEntity>>() {
                }).onErrorResumeNext(new HttpResultFunction());
            } else {
                onErrorResumeNext = apiService.videoRoomUserApplyListService(liveIdCountParams).map(new ServerResultFunction<List<YYLinkApplyEntity>>() {
                }).onErrorResumeNext(new HttpResultFunction());
            }
            onErrorResumeNext.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindUntilEvent(FragmentEvent.DESTROY)).subscribe(new SimpleRxObserver<List<YYLinkApplyEntity>>(this.mContext) {
                public void onSubscribe(Disposable disposable) {
                    super.onSubscribe(disposable);
                }

                public void accept(List<YYLinkApplyEntity> list) {
                    if (list == null) {
                        YYLinkSendApplyDialog.this.timerMeterDispose();
                        YYLinkSendApplyDialog.this.showContentView(1);
                        YYLinkSendApplyDialog.this.applyAdapter.setNewData(null);
                        YYLinkSendApplyDialog.this.initApplyNum();
                        return;
                    }
                    YYLinkSendApplyDialog.this.applyAdapter.setNewData(list);
                    YYLinkSendApplyDialog.this.initApplyNum();
                    list = YYLinkSendApplyDialog.this;
                    list.userEntity = list.getUserEntity();
                    if (YYLinkSendApplyDialog.this.userEntity == null || TextUtils.isEmpty(YYLinkSendApplyDialog.this.userEntity.userId) != null) {
                        YYLinkSendApplyDialog.this.showContentView(1);
                    } else {
                        if (TextUtils.isEmpty(YYLinkSendApplyDialog.this.userEntity.status) != null) {
                            YYLinkSendApplyDialog.this.userEntity.status = "2";
                        }
                        if (YYLinkSendApplyDialog.this.isResetApplyListTimer != null) {
                            YYLinkSendApplyDialog.this.timerMeterDispose();
                        }
                        list = YYLinkSendApplyDialog.this;
                        list.updateLinkDetailView(list.userEntity);
                    }
                }

                public void onError(Throwable th) {
                    super.onError(th);
                }
            });
            return;
        }
        onSendVideoLinkDetailRequest(this.liveId, this.liveCount);
    }

    private void senUserCallApplyRequest() {
        Observable onErrorResumeNext;
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        Map liveIdCountParams = new RequestParams().getLiveIdCountParams(this.liveId, this.liveCount);
        if (this.isVoiceRoomType) {
            onErrorResumeNext = apiService.voiceRoomUserApplyService(liveIdCountParams).map(new ServerResultFunction<Object>() {
            }).onErrorResumeNext(new HttpResultFunction());
        } else {
            onErrorResumeNext = apiService.videoRoomUserApplyLinkService(liveIdCountParams).map(new ServerResultFunction<Object>() {
            }).onErrorResumeNext(new HttpResultFunction());
        }
        onErrorResumeNext.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindUntilEvent(FragmentEvent.DESTROY)).subscribe(new SimpleRxObserver<Object>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(Object obj) {
                if (YYLinkSendApplyDialog.this.userEntity == null) {
                    YYLinkSendApplyDialog.this.userEntity = new YYLinkApplyEntity();
                    YYLinkSendApplyDialog.this.userEntity.userId = UserInfoManager.getInstance().getUserId();
                    YYLinkSendApplyDialog.this.userEntity.status = "2";
                }
                YYLinkSendApplyDialog.this.timerMeterDispose();
                obj = YYLinkSendApplyDialog.this;
                obj.updateLinkDetailView(obj.userEntity);
            }

            public void onError(int i, String str) {
                super.onError(i, str);
                if (i == ConstantUtils.USER_APPLY_ERROR_CODE) {
                    WarnDialog.newInstance(WarnDialog.YY_LINK_APPLY, AppUtils.getUserApplyLinkErrorCodeTips(str)).show(YYLinkSendApplyDialog.this.getChildFragmentManager());
                }
            }
        });
    }

    private void sendDisconnectLinkRequest() {
        Observable onErrorResumeNext;
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        Map liveIdCountParams = new RequestParams().getLiveIdCountParams(this.liveId, this.liveCount);
        if (this.isVoiceRoomType) {
            onErrorResumeNext = apiService.voiceRoomUserDisconnectLinkService(liveIdCountParams).map(new ServerResultFunction<Object>() {
            }).onErrorResumeNext(new HttpResultFunction());
        } else {
            onErrorResumeNext = apiService.videoRoomUserDisconnectLinkService(liveIdCountParams).map(new ServerResultFunction<Object>() {
            }).onErrorResumeNext(new HttpResultFunction());
        }
        onErrorResumeNext.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindUntilEvent(FragmentEvent.DESTROY)).subscribe(new SimpleRxObserver<Object>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(Object obj) {
                YYLinkSendApplyDialog.this.timerMeterDispose();
                if (YYLinkSendApplyDialog.this.userEntity != null) {
                    YYLinkSendApplyDialog.this.userEntity.setMuteStatus(false);
                    YYLinkSendApplyDialog.this.ivMicMute.setImageResource(R.drawable.fq_ic_yy_link_mute_cancel);
                    YYLinkSendApplyDialog.this.userEntity = null;
                }
                YYLinkSendApplyDialog.this.showContentView(1);
                YYLinkSendApplyDialog.this.dismiss();
                if (YYLinkSendApplyDialog.this.linkCallback != null) {
                    YYLinkSendApplyDialog.this.linkCallback.onDisconnectLinkListener();
                }
            }

            public void onError(Throwable th) {
                super.onError(th);
            }
        });
    }

    private void sendMuteLinkRequest() {
        if (this.userEntity != null) {
            Observable onErrorResumeNext;
            String userId = UserInfoManager.getInstance().getUserId();
            YYLinkApplyEntity yYLinkApplyEntity = this.userEntity;
            int i = (yYLinkApplyEntity == null || !yYLinkApplyEntity.isMuteStatus()) ? 1 : 0;
            ApiService apiService = ApiRetrofit.getInstance().getApiService();
            Map yYLinkMuteSeatParams = new RequestParams().getYYLinkMuteSeatParams(this.liveId, this.liveCount, userId, i);
            if (this.isVoiceRoomType) {
                onErrorResumeNext = apiService.voiceRoomMuteActionService(yYLinkMuteSeatParams).map(new ServerResultFunction<Object>() {
                }).onErrorResumeNext(new HttpResultFunction());
            } else {
                onErrorResumeNext = apiService.videoRoomAnchorSetQuietService(yYLinkMuteSeatParams).map(new ServerResultFunction<Object>() {
                }).onErrorResumeNext(new HttpResultFunction());
            }
            onErrorResumeNext.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindUntilEvent(FragmentEvent.DESTROY)).subscribe(new SimpleRxObserver<Object>(this.mContext) {
                public void onSubscribe(Disposable disposable) {
                    super.onSubscribe(disposable);
                }

                public void accept(Object obj) {
                    if (YYLinkSendApplyDialog.this.linkCallback != null) {
                        YYLinkSendApplyDialog.this.linkCallback.onSetMuteStatusListener(YYLinkSendApplyDialog.this.userEntity.isMuteStatus());
                    }
                }

                public void onError(Throwable th) {
                    super.onError(th);
                }
            });
        }
    }

    private void onSendVideoLinkDetailRequest(String str, String str2) {
        ApiRetrofit.getInstance().getApiService().videoRoomLinkDetailService(new RequestParams().getLiveIdCountParams(str, str2)).map(new ServerResultFunction<YYLinkApplyEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<YYLinkApplyEntity>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(YYLinkApplyEntity yYLinkApplyEntity) {
                if (yYLinkApplyEntity != null) {
                    yYLinkApplyEntity.status = "1";
                    YYLinkSendApplyDialog.this.updateLinkDetailView(yYLinkApplyEntity);
                }
            }

            public void onError(int i, String str) {
                super.onError(i, str);
            }
        });
    }

    private void initApplyNum() {
        List data = this.applyAdapter.getData();
        if (data != null) {
            if (!data.isEmpty()) {
                Observable.just(data).flatMap(new Function<List<YYLinkApplyEntity>, ObservableSource<Integer>>() {
                    public ObservableSource<Integer> apply(List<YYLinkApplyEntity> list) throws Exception {
                        List arrayList = new ArrayList();
                        for (YYLinkApplyEntity yYLinkApplyEntity : list) {
                            if (!yYLinkApplyEntity.isLinking()) {
                                arrayList.add(yYLinkApplyEntity);
                            }
                        }
                        return Observable.just(Integer.valueOf(arrayList.size()));
                    }
                }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<Integer>() {
                    public void accept(Integer num) throws Exception {
                        if (num.intValue() <= 0) {
                            YYLinkSendApplyDialog.this.tvApplyNum.setText(R.string.fq_yy_link_no_one_apply_tips);
                            return;
                        }
                        TextView access$1800 = YYLinkSendApplyDialog.this.tvApplyNum;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("(");
                        stringBuilder.append(num);
                        stringBuilder.append("/");
                        stringBuilder.append(20);
                        stringBuilder.append(")");
                        access$1800.setText(stringBuilder.toString());
                    }
                });
                return;
            }
        }
        this.tvApplyNum.setText(R.string.fq_yy_link_no_one_apply_tips);
    }

    public void startTimerMeter() {
        Disposable disposable = this.mTimerMeterDisposable;
        if (disposable == null || disposable.isDisposed()) {
            if (this.lastTime != 0) {
                this.diffTime = (System.currentTimeMillis() - this.lastTime) / 1000;
            }
            this.mTimerMeterDisposable = Flowable.interval(0, 1, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new Consumer<Subscription>() {
                public void accept(Subscription subscription) throws Exception {
                }
            }).doOnNext(new Consumer<Long>() {
                public void accept(Long l) throws Exception {
                    if (YYLinkSendApplyDialog.this.tvLinkTime != null) {
                        YYLinkSendApplyDialog.this.tvLinkTime.setText(DateUtils.secondToMinutesString(l.longValue() + YYLinkSendApplyDialog.this.diffTime));
                    }
                }
            }).doOnComplete(new Action() {
                public void run() throws Exception {
                }
            }).subscribe();
        }
    }

    private void timerMeterDispose() {
        Disposable disposable = this.mTimerMeterDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.mTimerMeterDisposable.dispose();
        }
    }

    public void updateLinkDetailView(YYLinkApplyEntity yYLinkApplyEntity) {
        showContentView(2);
        GlideUtils.loadAvatar(this.mContext, this.ivUserAvatar, this.anchorAvatar, R.drawable.fq_ic_placeholder_avatar);
        startTimerMeter();
        if (yYLinkApplyEntity.isLinking()) {
            this.flMuteBg.setVisibility(0);
            this.tvLinkStatus.setText(R.string.fq_yy_linking);
        } else {
            this.tvLinkStatus.setText(R.string.fq_yy_link_apply_send_tips);
            this.flMuteBg.setVisibility(4);
        }
        this.ivMicMute.setImageResource(yYLinkApplyEntity.isMuteStatus() != null ? R.drawable.fq_ic_yy_link_mute : R.drawable.fq_ic_yy_link_mute_cancel);
    }

    private YYLinkApplyEntity getUserEntity() {
        for (YYLinkApplyEntity yYLinkApplyEntity : this.applyAdapter.getData()) {
            if (AppUtils.isCurrentLoginUser(yYLinkApplyEntity.userId)) {
                return yYLinkApplyEntity;
            }
        }
        return null;
    }

    public void resetTime() {
        timerMeterDispose();
        TextView textView = this.tvLinkTime;
        if (textView != null) {
            textView.setText(DateUtils.secondToMinutesString(0));
            this.lastTime = System.currentTimeMillis();
        }
    }

    public void clearDiffTime() {
        this.lastTime = 0;
        this.diffTime = 0;
    }
}

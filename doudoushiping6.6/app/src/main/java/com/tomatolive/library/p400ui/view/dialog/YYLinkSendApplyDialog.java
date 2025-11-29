package com.tomatolive.library.p400ui.view.dialog;

import android.os.Bundle;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.http.ApiRetrofit;
import com.tomatolive.library.http.ApiService;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.function.HttpResultFunction;
import com.tomatolive.library.http.function.ServerResultFunction;
import com.tomatolive.library.model.AnchorEntity;
import com.tomatolive.library.model.YYLinkApplyEntity;
import com.tomatolive.library.p400ui.adapter.YYLinkApplyAdapter;
import com.tomatolive.library.p400ui.interfaces.YYLinkCallback;
import com.tomatolive.library.p400ui.view.dialog.alert.WarnDialog;
import com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment;
import com.tomatolive.library.p400ui.view.dialog.confirm.SureCancelDialog;
import com.tomatolive.library.p400ui.view.emptyview.YYLinkEmptyView;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.DateUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.UserInfoManager;
import com.tomatolive.library.utils.live.SimpleRxObserver;
import com.trello.rxlifecycle2.android.FragmentEvent;
import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17741af;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p471f.C17800b;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.p551b.AbstractC20361d;

/* renamed from: com.tomatolive.library.ui.view.dialog.YYLinkSendApplyDialog */
/* loaded from: classes5.dex */
public class YYLinkSendApplyDialog extends BaseBottomDialogFragment {
    private String anchorAvatar;
    private YYLinkApplyAdapter applyAdapter;
    private YYLinkEmptyView applyEmptyView;
    private View flMuteBg;
    private boolean isVoiceRoomType;
    private ImageView ivMicMute;
    private ImageView ivUserAvatar;
    private YYLinkCallback linkCallback;
    private int linkMode;
    private String liveCount;
    private String liveId;
    private View llApplyListBg;
    private View llLinkCallBg;
    private View llLinkDetail;
    private AbstractC17789b mTimerMeterDisposable;
    private RecyclerView rvApply;
    private SureCancelDialog tipsDialog;
    private TextView tvApplyLink;
    private TextView tvApplyNum;
    private TextView tvLinkStatus;
    private TextView tvLinkTime;
    private YYLinkApplyEntity userEntity;
    private final int CONTENT_TYPE_APPLY_LIST = 1;
    private final int CONTENT_TYPE_DETAIL = 2;
    private int contentType = 1;
    private boolean isVideoLinking = false;
    private boolean isResetApplyListTimer = false;

    public static YYLinkSendApplyDialog newInstance(AnchorEntity anchorEntity, int i, boolean z, boolean z2, boolean z3, YYLinkCallback yYLinkCallback) {
        Bundle bundle = new Bundle();
        YYLinkSendApplyDialog yYLinkSendApplyDialog = new YYLinkSendApplyDialog();
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        bundle.putInt(ConstantUtils.RESULT_COUNT, i);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        bundle.putBoolean(ConstantUtils.RESULT_ENTER_SOURCE, z2);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG_VAR, z3);
        yYLinkSendApplyDialog.setLinkCallback(yYLinkCallback);
        yYLinkSendApplyDialog.setArguments(bundle);
        return yYLinkSendApplyDialog;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        AnchorEntity anchorEntity = (AnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        this.linkMode = bundle.getInt(ConstantUtils.RESULT_COUNT);
        this.isVoiceRoomType = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
        this.isVideoLinking = bundle.getBoolean(ConstantUtils.RESULT_ENTER_SOURCE, false);
        this.isResetApplyListTimer = bundle.getBoolean(ConstantUtils.RESULT_FLAG_VAR, false);
        String str = "";
        this.liveId = anchorEntity != null ? anchorEntity.liveId : str;
        this.liveCount = anchorEntity != null ? anchorEntity.liveCount : str;
        if (anchorEntity != null) {
            str = anchorEntity.avatar;
        }
        this.anchorAvatar = str;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment
    protected int getLayoutRes() {
        return C14375R.C14379layout.fq_dialog_yy_link_apply_audience;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment
    protected void initView(View view) {
        this.llApplyListBg = view.findViewById(C14375R.C14378id.ll_apply_list_bg);
        this.llLinkDetail = view.findViewById(C14375R.C14378id.ll_link_detail);
        this.tvApplyNum = (TextView) view.findViewById(C14375R.C14378id.tv_apply_num);
        this.rvApply = (RecyclerView) view.findViewById(C14375R.C14378id.rv_apply);
        this.ivUserAvatar = (ImageView) view.findViewById(C14375R.C14378id.iv_user_avatar);
        this.ivMicMute = (ImageView) view.findViewById(C14375R.C14378id.iv_mic_icon);
        this.tvLinkStatus = (TextView) view.findViewById(C14375R.C14378id.tv_link_status);
        this.tvLinkTime = (TextView) view.findViewById(C14375R.C14378id.tv_link_time);
        this.llLinkCallBg = view.findViewById(C14375R.C14378id.ll_link_call_bg);
        this.flMuteBg = view.findViewById(C14375R.C14378id.fl_mute_bg);
        this.tvApplyLink = (TextView) view.findViewById(C14375R.C14378id.tv_apply_link);
        initApplyAdapter();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.ivMicMute.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkSendApplyDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                YYLinkSendApplyDialog.this.sendMuteLinkRequest();
            }
        });
        this.tvApplyLink.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkSendApplyDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (YYLinkSendApplyDialog.this.isRestrictionUser()) {
                    YYLinkSendApplyDialog.this.senUserCallApplyRequest();
                }
            }
        });
        this.llLinkCallBg.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkSendApplyDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                YYLinkSendApplyDialog yYLinkSendApplyDialog = YYLinkSendApplyDialog.this;
                yYLinkSendApplyDialog.tipsDialog = SureCancelDialog.newInstance(null, yYLinkSendApplyDialog.mContext.getString(C14375R.string.fq_yy_close_current_link_tips), YYLinkSendApplyDialog.this.mContext.getString(C14375R.string.fq_btn_cancel), YYLinkSendApplyDialog.this.mContext.getString(C14375R.string.fq_btn_confirm), C14375R.color.fq_text_black, new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkSendApplyDialog.3.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view3) {
                        YYLinkSendApplyDialog.this.sendDisconnectLinkRequest();
                    }
                });
                YYLinkSendApplyDialog.this.tipsDialog.show(YYLinkSendApplyDialog.this.getChildFragmentManager());
            }
        });
    }

    @Override // com.trello.rxlifecycle2.components.support.RxDialogFragment, android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (!this.isVoiceRoomType || this.linkMode != 1) {
            this.tvApplyLink.setEnabled(true);
            this.applyEmptyView.initEmptyView(60);
            senUserApplyListRequest();
            return;
        }
        this.tvApplyLink.setEnabled(false);
        this.applyEmptyView.initEmptyView(62);
        this.applyAdapter.setNewData(null);
        initApplyNum();
        timerMeterDispose();
        showContentView(1);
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
        if (yYLinkApplyEntity == null) {
            this.userEntity = new YYLinkApplyEntity();
            this.userEntity.userId = UserInfoManager.getInstance().getUserId();
            this.userEntity.status = "1";
        } else {
            yYLinkApplyEntity.status = "1";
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
            this.ivMicMute.setImageResource(yYLinkApplyEntity.isMuteStatus() ? C14375R.C14377drawable.fq_ic_yy_link_mute : C14375R.C14377drawable.fq_ic_yy_link_mute_cancel);
        }
    }

    private void initApplyAdapter() {
        this.applyEmptyView = new YYLinkEmptyView(this.mContext, 60);
        this.rvApply.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.applyAdapter = new YYLinkApplyAdapter(C14375R.C14379layout.fq_item_list_yy_link_apply_audience);
        this.rvApply.setAdapter(this.applyAdapter);
        this.applyAdapter.bindToRecyclerView(this.rvApply);
        this.applyAdapter.setEmptyView(this.applyEmptyView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showContentView(int i) {
        this.contentType = i;
        int i2 = 0;
        this.llApplyListBg.setVisibility(this.contentType == 1 ? 0 : 4);
        View view = this.llLinkDetail;
        if (this.contentType != 2) {
            i2 = 4;
        }
        view.setVisibility(i2);
    }

    private void senUserApplyListRequest() {
        AbstractC18590z zVar;
        if (this.isVoiceRoomType || !this.isVideoLinking) {
            ApiService apiService = ApiRetrofit.getInstance().getApiService();
            Map<String, Object> liveIdCountParams = new RequestParams().getLiveIdCountParams(this.liveId, this.liveCount);
            if (this.isVoiceRoomType) {
                zVar = apiService.voiceRoomUserApplyListService(liveIdCountParams).m15073u(new ServerResultFunction<List<YYLinkApplyEntity>>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkSendApplyDialog.4
                }).m15070v(new HttpResultFunction());
            } else {
                zVar = apiService.videoRoomUserApplyListService(liveIdCountParams).m15073u(new ServerResultFunction<List<YYLinkApplyEntity>>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkSendApplyDialog.5
                }).m15070v(new HttpResultFunction());
            }
            zVar.m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15426a((AbstractC17741af) bindUntilEvent(FragmentEvent.DESTROY)).subscribe(new SimpleRxObserver<List<YYLinkApplyEntity>>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkSendApplyDialog.6
                @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                public void onSubscribe(AbstractC17789b bVar) {
                    super.onSubscribe(bVar);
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
                    YYLinkSendApplyDialog yYLinkSendApplyDialog = YYLinkSendApplyDialog.this;
                    yYLinkSendApplyDialog.userEntity = yYLinkSendApplyDialog.getUserEntity();
                    if (YYLinkSendApplyDialog.this.userEntity == null || TextUtils.isEmpty(YYLinkSendApplyDialog.this.userEntity.userId)) {
                        YYLinkSendApplyDialog.this.showContentView(1);
                        return;
                    }
                    if (TextUtils.isEmpty(YYLinkSendApplyDialog.this.userEntity.status)) {
                        YYLinkSendApplyDialog.this.userEntity.status = "2";
                    }
                    if (YYLinkSendApplyDialog.this.isResetApplyListTimer) {
                        YYLinkSendApplyDialog.this.timerMeterDispose();
                    }
                    YYLinkSendApplyDialog yYLinkSendApplyDialog2 = YYLinkSendApplyDialog.this;
                    yYLinkSendApplyDialog2.updateLinkDetailView(yYLinkSendApplyDialog2.userEntity);
                }

                @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                public void onError(Throwable th) {
                    super.onError(th);
                }
            });
            return;
        }
        onSendVideoLinkDetailRequest(this.liveId, this.liveCount);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void senUserCallApplyRequest() {
        AbstractC18590z zVar;
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        Map<String, Object> liveIdCountParams = new RequestParams().getLiveIdCountParams(this.liveId, this.liveCount);
        if (this.isVoiceRoomType) {
            zVar = apiService.voiceRoomUserApplyService(liveIdCountParams).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkSendApplyDialog.7
            }).m15070v(new HttpResultFunction());
        } else {
            zVar = apiService.videoRoomUserApplyLinkService(liveIdCountParams).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkSendApplyDialog.8
            }).m15070v(new HttpResultFunction());
        }
        zVar.m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15426a((AbstractC17741af) bindUntilEvent(FragmentEvent.DESTROY)).subscribe(new SimpleRxObserver<Object>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkSendApplyDialog.9
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
                if (YYLinkSendApplyDialog.this.userEntity == null) {
                    YYLinkSendApplyDialog.this.userEntity = new YYLinkApplyEntity();
                    YYLinkSendApplyDialog.this.userEntity.userId = UserInfoManager.getInstance().getUserId();
                    YYLinkSendApplyDialog.this.userEntity.status = "2";
                }
                YYLinkSendApplyDialog.this.timerMeterDispose();
                YYLinkSendApplyDialog yYLinkSendApplyDialog = YYLinkSendApplyDialog.this;
                yYLinkSendApplyDialog.updateLinkDetailView(yYLinkSendApplyDialog.userEntity);
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void onError(int i, String str) {
                super.onError(i, str);
                if (i == 210024) {
                    WarnDialog.newInstance(WarnDialog.YY_LINK_APPLY, AppUtils.getUserApplyLinkErrorCodeTips(str)).show(YYLinkSendApplyDialog.this.getChildFragmentManager());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendDisconnectLinkRequest() {
        AbstractC18590z zVar;
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        Map<String, Object> liveIdCountParams = new RequestParams().getLiveIdCountParams(this.liveId, this.liveCount);
        if (this.isVoiceRoomType) {
            zVar = apiService.voiceRoomUserDisconnectLinkService(liveIdCountParams).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkSendApplyDialog.10
            }).m15070v(new HttpResultFunction());
        } else {
            zVar = apiService.videoRoomUserDisconnectLinkService(liveIdCountParams).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkSendApplyDialog.11
            }).m15070v(new HttpResultFunction());
        }
        zVar.m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15426a((AbstractC17741af) bindUntilEvent(FragmentEvent.DESTROY)).subscribe(new SimpleRxObserver<Object>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkSendApplyDialog.12
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
                YYLinkSendApplyDialog.this.timerMeterDispose();
                if (YYLinkSendApplyDialog.this.userEntity != null) {
                    YYLinkSendApplyDialog.this.userEntity.setMuteStatus(false);
                    YYLinkSendApplyDialog.this.ivMicMute.setImageResource(C14375R.C14377drawable.fq_ic_yy_link_mute_cancel);
                    YYLinkSendApplyDialog.this.userEntity = null;
                }
                YYLinkSendApplyDialog.this.showContentView(1);
                YYLinkSendApplyDialog.this.dismiss();
                if (YYLinkSendApplyDialog.this.linkCallback != null) {
                    YYLinkSendApplyDialog.this.linkCallback.onDisconnectLinkListener();
                }
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                super.onError(th);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendMuteLinkRequest() {
        AbstractC18590z zVar;
        if (this.userEntity != null) {
            String userId = UserInfoManager.getInstance().getUserId();
            YYLinkApplyEntity yYLinkApplyEntity = this.userEntity;
            int i = (yYLinkApplyEntity == null || !yYLinkApplyEntity.isMuteStatus()) ? 1 : 0;
            ApiService apiService = ApiRetrofit.getInstance().getApiService();
            Map<String, Object> yYLinkMuteSeatParams = new RequestParams().getYYLinkMuteSeatParams(this.liveId, this.liveCount, userId, i);
            if (this.isVoiceRoomType) {
                zVar = apiService.voiceRoomMuteActionService(yYLinkMuteSeatParams).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkSendApplyDialog.13
                }).m15070v(new HttpResultFunction());
            } else {
                zVar = apiService.videoRoomAnchorSetQuietService(yYLinkMuteSeatParams).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkSendApplyDialog.14
                }).m15070v(new HttpResultFunction());
            }
            zVar.m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15426a((AbstractC17741af) bindUntilEvent(FragmentEvent.DESTROY)).subscribe(new SimpleRxObserver<Object>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkSendApplyDialog.15
                @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                public void onSubscribe(AbstractC17789b bVar) {
                    super.onSubscribe(bVar);
                }

                @Override // com.tomatolive.library.utils.live.SimpleRxObserver
                public void accept(Object obj) {
                    if (YYLinkSendApplyDialog.this.linkCallback != null) {
                        YYLinkSendApplyDialog.this.linkCallback.onSetMuteStatusListener(YYLinkSendApplyDialog.this.userEntity.isMuteStatus());
                    }
                }

                @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                public void onError(Throwable th) {
                    super.onError(th);
                }
            });
        }
    }

    private void onSendVideoLinkDetailRequest(String str, String str2) {
        ApiRetrofit.getInstance().getApiService().videoRoomLinkDetailService(new RequestParams().getLiveIdCountParams(str, str2)).m15073u(new ServerResultFunction<YYLinkApplyEntity>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkSendApplyDialog.17
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<YYLinkApplyEntity>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkSendApplyDialog.16
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
            }

            public void accept(YYLinkApplyEntity yYLinkApplyEntity) {
                if (yYLinkApplyEntity != null) {
                    yYLinkApplyEntity.status = "1";
                    YYLinkSendApplyDialog.this.updateLinkDetailView(yYLinkApplyEntity);
                }
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void onError(int i, String str3) {
                super.onError(i, str3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initApplyNum() {
        List<YYLinkApplyEntity> data = this.applyAdapter.getData();
        if (data == null || data.isEmpty()) {
            this.tvApplyNum.setText(C14375R.string.fq_yy_link_no_one_apply_tips);
        } else {
            AbstractC18590z.m15369a(data).m15097o(new AbstractC17774h<List<YYLinkApplyEntity>, AbstractC17740ae<Integer>>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkSendApplyDialog.19
                public AbstractC17740ae<Integer> apply(List<YYLinkApplyEntity> list) throws Exception {
                    ArrayList arrayList = new ArrayList();
                    for (YYLinkApplyEntity yYLinkApplyEntity : list) {
                        if (!yYLinkApplyEntity.isLinking()) {
                            arrayList.add(yYLinkApplyEntity);
                        }
                    }
                    return AbstractC18590z.m15369a(Integer.valueOf(arrayList.size()));
                }
            }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15126j((AbstractC17773g) new AbstractC17773g<Integer>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkSendApplyDialog.18
                public void accept(Integer num) throws Exception {
                    if (num.intValue() <= 0) {
                        YYLinkSendApplyDialog.this.tvApplyNum.setText(C14375R.string.fq_yy_link_no_one_apply_tips);
                        return;
                    }
                    TextView textView = YYLinkSendApplyDialog.this.tvApplyNum;
                    textView.setText("(" + num + "/20)");
                }
            });
        }
    }

    public void startTimerMeter() {
        AbstractC17789b bVar = this.mTimerMeterDisposable;
        if (bVar == null || bVar.isDisposed()) {
            this.mTimerMeterDisposable = AbstractC18536j.m16468a(0L, 1L, TimeUnit.SECONDS).m16443a(C17730a.m17310a()).m16113h(new AbstractC17773g<AbstractC20361d>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkSendApplyDialog.22
                public void accept(AbstractC20361d dVar) throws Exception {
                }
            }).m16127g(new AbstractC17773g<Long>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkSendApplyDialog.21
                public void accept(Long l) throws Exception {
                    if (YYLinkSendApplyDialog.this.tvLinkTime != null) {
                        YYLinkSendApplyDialog.this.tvLinkTime.setText(DateUtils.secondToMinutesString(l.longValue()));
                    }
                }
            }).m16188d(new AbstractC17767a() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkSendApplyDialog.20
                @Override // io.reactivex.p468c.AbstractC17767a
                public void run() throws Exception {
                }
            }).m16494M();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void timerMeterDispose() {
        AbstractC17789b bVar = this.mTimerMeterDisposable;
        if (bVar != null && !bVar.isDisposed()) {
            this.mTimerMeterDisposable.dispose();
        }
    }

    public void updateLinkDetailView(YYLinkApplyEntity yYLinkApplyEntity) {
        showContentView(2);
        GlideUtils.loadAvatar(this.mContext, this.ivUserAvatar, this.anchorAvatar, C14375R.C14377drawable.fq_ic_placeholder_avatar);
        startTimerMeter();
        if (yYLinkApplyEntity.isLinking()) {
            this.flMuteBg.setVisibility(0);
            this.tvLinkStatus.setText(C14375R.string.fq_yy_linking);
        } else {
            this.tvLinkStatus.setText(C14375R.string.fq_yy_link_apply_send_tips);
            this.flMuteBg.setVisibility(4);
        }
        this.ivMicMute.setImageResource(yYLinkApplyEntity.isMuteStatus() ? C14375R.C14377drawable.fq_ic_yy_link_mute : C14375R.C14377drawable.fq_ic_yy_link_mute_cancel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public YYLinkApplyEntity getUserEntity() {
        for (YYLinkApplyEntity yYLinkApplyEntity : this.applyAdapter.getData()) {
            if (AppUtils.isCurrentLoginUser(yYLinkApplyEntity.userId)) {
                return yYLinkApplyEntity;
            }
        }
        return null;
    }
}

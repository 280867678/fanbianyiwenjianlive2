package com.tomatolive.library.p400ui.view.dialog;

import android.os.Bundle;
import android.support.p019v4.content.ContextCompat;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.http.ApiRetrofit;
import com.tomatolive.library.http.ApiService;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.function.HttpResultFunction;
import com.tomatolive.library.http.function.ServerResultFunction;
import com.tomatolive.library.model.YYRTCEntity;
import com.tomatolive.library.p400ui.interfaces.YYLinkCallback;
import com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.LogManager;
import com.tomatolive.library.utils.live.SimpleRxObserver;
import com.trello.rxlifecycle2.android.FragmentEvent;
import io.reactivex.AbstractC17741af;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p471f.C17800b;
import java.util.concurrent.TimeUnit;
import org.p551b.AbstractC20361d;

/* renamed from: com.tomatolive.library.ui.view.dialog.YYLinkAnchorInviteDialog */
/* loaded from: classes5.dex */
public class YYLinkAnchorInviteDialog extends BaseDialogFragment {
    private String anchorAvatar;
    private boolean isRunning;
    private ImageView ivAnchorAvatar;
    private YYLinkCallback linkCallback;
    private String liveCount;
    private String liveId;
    private AbstractC17789b mCountdownDisposable;
    private TextView tvCancel;
    private boolean isVoiceRoom = false;
    private long countdownSecond = 60;

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment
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

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.liveId = bundle.getString(ConstantUtils.RESULT_ID);
        this.liveCount = bundle.getString(ConstantUtils.RESULT_COUNT);
        this.anchorAvatar = bundle.getString(ConstantUtils.RESULT_ITEM);
        this.isVoiceRoom = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment
    protected int getLayoutRes() {
        return C14375R.C14379layout.fq_dialog_yy_link_anchor_invite;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment
    protected void initView(View view) {
        this.ivAnchorAvatar = (ImageView) view.findViewById(C14375R.C14378id.iv_anchor_avatar);
        this.tvCancel = (TextView) view.findViewById(C14375R.C14378id.tv_cancel);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(C14375R.C14378id.tv_sure).setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkAnchorInviteDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                YYLinkAnchorInviteDialog.this.senUserAcceptRequest();
            }
        });
        this.tvCancel.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkAnchorInviteDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                YYLinkAnchorInviteDialog.this.senUserRefuseRequest();
            }
        });
    }

    @Override // com.trello.rxlifecycle2.components.support.RxDialogFragment, android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        startCountdown();
        GlideUtils.loadAvatar(this.mContext, this.ivAnchorAvatar, this.anchorAvatar, 2, ContextCompat.getColor(this.mContext, C14375R.color.fq_colorWhite));
    }

    @Override // com.trello.rxlifecycle2.components.support.RxDialogFragment, android.support.p019v4.app.Fragment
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
            this.mCountdownDisposable = AbstractC18536j.m16470a(0L, this.countdownSecond + 1, 0L, 1L, TimeUnit.SECONDS).m16443a(C17730a.m17310a()).m16113h(new AbstractC17773g<AbstractC20361d>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkAnchorInviteDialog.5
                public void accept(AbstractC20361d dVar) throws Exception {
                    YYLinkAnchorInviteDialog.this.isRunning = true;
                }
            }).m16127g(new AbstractC17773g<Long>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkAnchorInviteDialog.4
                public void accept(Long l) throws Exception {
                    YYLinkAnchorInviteDialog.this.tvCancel.setText(YYLinkAnchorInviteDialog.this.mContext.getString(C14375R.string.fq_yy_link_refuse_time, String.valueOf(YYLinkAnchorInviteDialog.this.countdownSecond - l.longValue())));
                }
            }).m16188d(new AbstractC17767a() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkAnchorInviteDialog.3
                @Override // io.reactivex.p468c.AbstractC17767a
                public void run() throws Exception {
                    YYLinkAnchorInviteDialog.this.isRunning = false;
                    YYLinkAnchorInviteDialog.this.dismiss();
                }
            }).m16494M();
        }
    }

    public void countdownDispose() {
        AbstractC17789b bVar = this.mCountdownDisposable;
        if (bVar != null && !bVar.isDisposed()) {
            this.mCountdownDisposable.dispose();
            this.isRunning = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void senUserAcceptRequest() {
        AbstractC18590z zVar;
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        if (this.isVoiceRoom) {
            zVar = apiService.voiceRoomUserAcceptService(new RequestParams().getLiveIdCountParams(this.liveId, this.liveCount)).m15073u(new ServerResultFunction<YYRTCEntity>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkAnchorInviteDialog.6
            }).m15070v(new HttpResultFunction());
        } else {
            zVar = apiService.videoRoomUserAcceptService(new RequestParams().getVideoRoomAcceptParams(this.liveId, this.liveCount, true)).m15073u(new ServerResultFunction<YYRTCEntity>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkAnchorInviteDialog.7
            }).m15070v(new HttpResultFunction());
        }
        zVar.m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15426a((AbstractC17741af) bindUntilEvent(FragmentEvent.DESTROY)).subscribe(new SimpleRxObserver<YYRTCEntity>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkAnchorInviteDialog.8
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
            }

            public void accept(YYRTCEntity yYRTCEntity) {
                YYLinkAnchorInviteDialog.this.countdownDispose();
                YYLinkAnchorInviteDialog.this.dismiss();
                LogManager.m25255t("调用接受接口成功，，，");
                if (YYLinkAnchorInviteDialog.this.linkCallback != null) {
                    YYLinkAnchorInviteDialog.this.linkCallback.onUserAcceptRefuseLinkListener(YYLinkAnchorInviteDialog.this.isVoiceRoom, true, yYRTCEntity);
                }
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                super.onError(th);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void senUserRefuseRequest() {
        AbstractC18590z zVar;
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        if (this.isVoiceRoom) {
            zVar = apiService.voiceRoomUserRefuseService(new RequestParams().getLiveIdCountParams(this.liveId, this.liveCount)).m15073u(new ServerResultFunction<YYRTCEntity>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkAnchorInviteDialog.9
            }).m15070v(new HttpResultFunction());
        } else {
            zVar = apiService.videoRoomUserAcceptService(new RequestParams().getVideoRoomAcceptParams(this.liveId, this.liveCount, false)).m15073u(new ServerResultFunction<YYRTCEntity>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkAnchorInviteDialog.10
            }).m15070v(new HttpResultFunction());
        }
        zVar.m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15426a((AbstractC17741af) bindUntilEvent(FragmentEvent.DESTROY)).subscribe(new SimpleRxObserver<YYRTCEntity>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkAnchorInviteDialog.11
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
            }

            public void accept(YYRTCEntity yYRTCEntity) {
                LogManager.m25255t("调用拒绝接口成功，，，");
                YYLinkAnchorInviteDialog.this.countdownDispose();
                YYLinkAnchorInviteDialog.this.dismiss();
                if (YYLinkAnchorInviteDialog.this.linkCallback != null) {
                    YYLinkAnchorInviteDialog.this.linkCallback.onUserAcceptRefuseLinkListener(YYLinkAnchorInviteDialog.this.isVoiceRoom, false, yYRTCEntity);
                }
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                super.onError(th);
                YYLinkAnchorInviteDialog.this.dismiss();
            }
        });
    }
}

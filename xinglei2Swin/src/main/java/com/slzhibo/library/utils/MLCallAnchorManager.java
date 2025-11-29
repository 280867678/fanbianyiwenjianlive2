package com.slzhibo.library.utils;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.blankj.utilcode.util.ToastUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.MLAnchorEntity;
import com.slzhibo.library.model.MLCallAnchorEntity;
import com.slzhibo.library.model.event.MLCallAnchorEvent;
import com.slzhibo.library.model.event.MLCallSocketEvent;
import com.slzhibo.library.ui.activity.ml.MLVideoMainActivity;
import com.slzhibo.library.ui.interfaces.MLCommonCallback;
import com.slzhibo.library.ui.interfaces.impl.SimpleMLCommonCallback;
import com.slzhibo.library.ui.view.dialog.MLChoiceAnchorDialog;
import com.slzhibo.library.ui.view.dialog.MLUserDetailDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.utils.permission.PermissionX;
import com.slzhibo.library.utils.permission.callback.RequestCallback;
import com.yanzhenjie.permission.Permission;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.EventBus;

public class MLCallAnchorManager {
    private SureCancelDialog balanceDialog;
    private MLChoiceAnchorDialog choiceAnchorDialog;
    private MLCommonCallback globalCommonCallback;
    private boolean isChoiceDialogSendCall = false;
    private Context mContext;
    private FragmentManager mFragmentManager;
    private MLUserDetailDialog userDetailDialog;
    private String videoCallAnchorId;

    public MLCallAnchorManager(Context context, FragmentManager fragmentManager) {
        this.mContext = context;
        this.mFragmentManager = fragmentManager;
    }

    public void onDealCallAnchorSuccess(MLCallAnchorEntity mLCallAnchorEntity) {
        this.isChoiceDialogSendCall = false;
        if (mLCallAnchorEntity == null) {
            showToast(R.string.fq_ml_invite_video_fail_tips);
            return;
        }
        this.videoCallAnchorId = mLCallAnchorEntity.inviteeId;
        long string2long = NumberUtils.string2long(mLCallAnchorEntity.getAccountBalance());
        if (string2long <= 0) {
            showBalanceDialog();
            return;
        }
        if (string2long < new Double(NumberUtils.mul(NumberUtils.string2Double(mLCallAnchorEntity.videoCallUnitPrice), 5.0d)).longValue()) {
            showBalanceDialog();
        } else {
            EventBus.getDefault().post(new MLCallAnchorEvent(mLCallAnchorEntity.videoCallNo));
            MLVideoMainActivity.startMLVideoMainActivity(this.mContext, 2, mLCallAnchorEntity);
        }
    }

    public void onDealCallAnchorFail(int i) {
        if (i == ConstantUtils.ML_NOT_BALANCE_ENOUGH_ERROR_CODE) {
            showBalanceDialog();
        } else {
            if (!(i == ConstantUtils.ML_CALL_STATUS_BUSY_ERROR_CODE || i == ConstantUtils.ML_REFUSE_CALL_INVITE_ERROR_CODE)) {
                if (i != ConstantUtils.ML_OPEN_ORDER_RECEIVING_ERROR_CODE) {
                    if (i == ConstantUtils.ML_CALL_WEB_SOCKET_DISCONNECT_CODE) {
                        EventBus.getDefault().post(new MLCallSocketEvent(true, this.videoCallAnchorId));
                    } else {
                        showToast(R.string.fq_ml_invite_video_fail_tips);
                    }
                }
            }
            if (!this.isChoiceDialogSendCall) {
                i = this.globalCommonCallback;
                if (i != 0) {
                    i.onShowRecommendAnchorCallback();
                }
            } else if (i == ConstantUtils.ML_OPEN_ORDER_RECEIVING_ERROR_CODE) {
                showToast(R.string.fq_ml_invite_video_fail_tips_2);
            } else {
                showToast(R.string.fq_ml_invite_video_fail_tips);
            }
        }
        this.isChoiceDialogSendCall = false;
    }

    public void showChoiceAnchorDialog(ArrayList<MLAnchorEntity> arrayList) {
        showChoiceAnchorDialog(false, arrayList);
    }

    public void showChoiceAnchorDialog(boolean z, ArrayList<MLAnchorEntity> arrayList) {
        MLCommonCallback anonymousClass1 = new SimpleMLCommonCallback() {
            public void onVideoChatCallback(MLAnchorEntity mLAnchorEntity) {
                super.onVideoChatCallback(mLAnchorEntity);
                if (AppUtils.isConsumptionPermissionUser(MLCallAnchorManager.this.mContext)) {
                    MLCallAnchorManager.this.isChoiceDialogSendCall = true;
                    if (MLCallAnchorManager.this.globalCommonCallback != null) {
                        MLCallAnchorManager.this.globalCommonCallback.onVideoChatCallback(mLAnchorEntity);
                    }
                }
            }

            public void onShowUserDetailCallback(MLAnchorEntity mLAnchorEntity) {
                super.onShowUserDetailCallback(mLAnchorEntity);
                MLCallAnchorManager.this.showUserDetailDialog(mLAnchorEntity);
            }
        };
        if (this.choiceAnchorDialog == null) {
            this.choiceAnchorDialog = MLChoiceAnchorDialog.newInstance(z, arrayList, anonymousClass1);
            this.choiceAnchorDialog.show(this.mFragmentManager);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        bundle.putParcelableArrayList(ConstantUtils.RESULT_ITEM, arrayList);
        this.choiceAnchorDialog.setCommonCallback(anonymousClass1);
        this.choiceAnchorDialog.setArguments(bundle);
        this.choiceAnchorDialog.show(this.mFragmentManager);
    }

    public void showUserDetailDialog(MLAnchorEntity mLAnchorEntity) {
        Fragment fragment = this.userDetailDialog;
        if (fragment == null || !fragment.isAdded()) {
            this.userDetailDialog = MLUserDetailDialog.newInstance(mLAnchorEntity.anchorId, mLAnchorEntity.videoCallAvatar, new SimpleMLCommonCallback() {
                public void onVideoChatCallback(MLAnchorEntity mLAnchorEntity) {
                    super.onVideoChatCallback(mLAnchorEntity);
                    if (MLCallAnchorManager.this.globalCommonCallback != null) {
                        MLCallAnchorManager.this.globalCommonCallback.onVideoChatCallback(mLAnchorEntity);
                    }
                }
            });
            this.userDetailDialog.show(this.mFragmentManager);
        }
    }

    public /* synthetic */ void lambda$showBalanceDialog$0$MLCallAnchorManager(View view) {
        AppUtils.onRechargeListener(this.mContext);
    }

    public void showBalanceDialog() {
        OnClickListener -__lambda_mlcallanchormanager_imen7cuq9od-rnhojmyxtahrsv0 = new -$$Lambda$MLCallAnchorManager$iMEN7CUQ9od-rNHojmYxTAHrSv0();
        String string = this.mContext.getString(R.string.fq_ml_balance_not_enough_tips);
        SureCancelDialog sureCancelDialog = this.balanceDialog;
        if (sureCancelDialog == null) {
            this.balanceDialog = SureCancelDialog.newInstance(this.mContext.getString(R.string.fq_ml_balance_not_enough), string, this.mContext.getString(R.string.fq_btn_cancel), this.mContext.getString(R.string.fq_go_recharge), R.color.fq_text_black, -__lambda_mlcallanchormanager_imen7cuq9od-rnhojmyxtahrsv0);
            this.balanceDialog.show(this.mFragmentManager);
            return;
        }
        sureCancelDialog.setOnSureListener(-__lambda_mlcallanchormanager_imen7cuq9od-rnhojmyxtahrsv0);
        this.balanceDialog.show(this.mFragmentManager);
    }

    public void checkPermission(final ResultCallBack<Boolean> resultCallBack) {
        PermissionX.init((FragmentActivity) this.mContext).permissions(Permission.RECORD_AUDIO, Permission.CAMERA).request(new RequestCallback() {
            public void onResult(boolean z, List<String> list, List<String> list2) {
                list = resultCallBack;
                if (list == null) {
                    return;
                }
                if (z) {
                    list.onSuccess(Boolean.valueOf(true));
                    return;
                }
                MLCallAnchorManager.this.showToast(R.string.fq_ml_send_video_permission_error_tips);
                resultCallBack.onError(null, "");
            }
        });
    }

    public void dismissDialogs() {
        dismissDialogFragments(this.balanceDialog, this.choiceAnchorDialog, this.userDetailDialog);
    }

    public void dismissDialogFragments(BaseRxDialogFragment... baseRxDialogFragmentArr) {
        for (Fragment fragment : baseRxDialogFragmentArr) {
            if (fragment != null && fragment.isAdded()) {
                fragment.dismiss();
            }
        }
    }

    public void setCommonCallback(MLCommonCallback mLCommonCallback) {
        this.globalCommonCallback = mLCommonCallback;
    }

    private void showToast(int i) {
        ToastUtils.showShort(i);
    }
}

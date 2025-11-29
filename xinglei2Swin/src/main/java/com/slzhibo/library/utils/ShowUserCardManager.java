package com.slzhibo.library.utils;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.interfaces.impl.SimpleUserCardCallback;
import com.slzhibo.library.ui.view.dialog.GiftWallDialog;
import com.slzhibo.library.ui.view.dialog.NobilityOpenTipsDialog;
import com.slzhibo.library.ui.view.dialog.UserAchieveDialog;
import com.slzhibo.library.ui.view.dialog.UserNobilityAvatarDialog;
import com.slzhibo.library.ui.view.dialog.UserNormalAvatarDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment;

public class ShowUserCardManager {
    private Bundle bundleArgs;
    private GiftWallDialog giftWallDialog;
    private Context mContext;
    private FragmentManager mFragmentManager;
    private UserAchieveDialog userAchieveDialog;
    private UserNormalAvatarDialog userAvatarDialog;
    private UserNobilityAvatarDialog userNobilityAvatarDialog;

    public ShowUserCardManager(Context context, FragmentManager fragmentManager) {
        this.mContext = context;
        this.mFragmentManager = fragmentManager;
    }

    public void showUserCard(AnchorEntity anchorEntity) {
        if (!anchorEntity.isRankHideBoolean() || TextUtils.equals(anchorEntity.userId, UserInfoManager.getInstance().getUserId())) {
            boolean isNobilityUser = AppUtils.isNobilityUser(anchorEntity.nobilityType);
            String str = ConstantUtils.RESULT_ITEM;
            String str2 = "liveType";
            String str3 = ConstantUtils.BUNDLE_VALUE_REPORT;
            String str4 = ConstantUtils.BUNDLE_VALUE_IMPRESSION;
            String str5 = ConstantUtils.BUNDLE_VALUE_MANAGER;
            if (isNobilityUser) {
                if (this.userNobilityAvatarDialog == null) {
                    this.userNobilityAvatarDialog = UserNobilityAvatarDialog.newInstance(anchorEntity, 2, false, false, false, new SimpleUserCardCallback() {
                        public void onClickNobilityListener(View view) {
                            AppUtils.toNobilityOpenActivity(ShowUserCardManager.this.mContext, null);
                        }

                        public void onUserAchieveListener(UserEntity userEntity, String str) {
                            super.onUserAchieveListener(userEntity, str);
                            ShowUserCardManager.this.showUserAchieveDialog(userEntity, str);
                        }

                        public void onGiftWallClickListener(AnchorEntity anchorEntity) {
                            super.onGiftWallClickListener(anchorEntity);
                            ShowUserCardManager.this.showGiftWallDialog(anchorEntity);
                        }
                    });
                    this.userNobilityAvatarDialog.show(this.mFragmentManager);
                } else {
                    this.bundleArgs = new Bundle();
                    this.bundleArgs.putBoolean(str5, false);
                    this.bundleArgs.putBoolean(str4, false);
                    this.bundleArgs.putBoolean(str3, false);
                    this.bundleArgs.putInt(str2, 2);
                    this.bundleArgs.putParcelable(str, anchorEntity);
                    this.userNobilityAvatarDialog.setArguments(this.bundleArgs);
                    showDialogFragment(this.userNobilityAvatarDialog);
                }
                return;
            }
            if (this.userAvatarDialog == null) {
                this.userAvatarDialog = UserNormalAvatarDialog.newInstance(anchorEntity, 2, false, false, false, new SimpleUserCardCallback() {
                    public void onUserAchieveListener(UserEntity userEntity, String str) {
                        super.onUserAchieveListener(userEntity, str);
                        ShowUserCardManager.this.showUserAchieveDialog(userEntity, str);
                    }

                    public void onGiftWallClickListener(AnchorEntity anchorEntity) {
                        super.onGiftWallClickListener(anchorEntity);
                        ShowUserCardManager.this.showGiftWallDialog(anchorEntity);
                    }
                });
                this.userAvatarDialog.show(this.mFragmentManager);
            } else {
                this.bundleArgs = new Bundle();
                this.bundleArgs.putBoolean(str5, false);
                this.bundleArgs.putBoolean(str4, false);
                this.bundleArgs.putBoolean(str3, false);
                this.bundleArgs.putInt(str2, 2);
                this.bundleArgs.putParcelable(str, anchorEntity);
                this.userAvatarDialog.setArguments(this.bundleArgs);
                showDialogFragment(this.userAvatarDialog);
            }
            return;
        }
        NobilityOpenTipsDialog.newInstance(13, new -$$Lambda$ShowUserCardManager$c5m1iXggxYOKwBUS-eHI8n1n3jE()).show(this.mFragmentManager);
    }

    public /* synthetic */ void lambda$showUserCard$0$ShowUserCardManager(View view) {
        AppUtils.toNobilityOpenActivity(this.mContext, null);
    }

    public void dismissDialogs() {
        dismissDialogFragment(this.giftWallDialog, this.userNobilityAvatarDialog, this.userAvatarDialog, this.userAchieveDialog);
    }

    private void showGiftWallDialog(AnchorEntity anchorEntity) {
        if (this.giftWallDialog == null) {
            this.giftWallDialog = GiftWallDialog.newInstance(anchorEntity, true);
            this.giftWallDialog.show(this.mFragmentManager);
            return;
        }
        this.bundleArgs = new Bundle();
        this.bundleArgs.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        this.bundleArgs.putBoolean(ConstantUtils.RESULT_FLAG, true);
        this.giftWallDialog.setArguments(this.bundleArgs);
        showDialogFragment(this.giftWallDialog);
    }

    private void showUserAchieveDialog(UserEntity userEntity, String str) {
        if (this.userAchieveDialog == null) {
            this.userAchieveDialog = UserAchieveDialog.newInstance(userEntity, str, true);
            this.userAchieveDialog.show(this.mFragmentManager);
            return;
        }
        this.bundleArgs = new Bundle();
        this.bundleArgs.putParcelable(ConstantUtils.RESULT_ITEM, userEntity);
        this.bundleArgs.putString(ConstantUtils.RESULT_COUNT, str);
        this.bundleArgs.putBoolean(ConstantUtils.RESULT_FLAG, true);
        this.userAchieveDialog.setArguments(this.bundleArgs);
        showDialogFragment(this.userAchieveDialog);
    }

    private void showDialogFragment(BaseRxDialogFragment baseRxDialogFragment) {
        if (baseRxDialogFragment != null && !baseRxDialogFragment.isAdded()) {
            baseRxDialogFragment.show(this.mFragmentManager);
        }
    }

    private void dismissDialogFragment(BaseRxDialogFragment... baseRxDialogFragmentArr) {
        for (Fragment fragment : baseRxDialogFragmentArr) {
            if (fragment != null && fragment.isAdded()) {
                fragment.dismiss();
            }
        }
    }
}

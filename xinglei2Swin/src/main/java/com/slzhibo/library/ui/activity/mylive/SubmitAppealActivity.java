package com.slzhibo.library.ui.activity.mylive;

import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.UploadFileEntity;
import com.slzhibo.library.ui.interfaces.impl.UploadImageActionListener;
import com.slzhibo.library.ui.presenter.SubmitAppealPresenter;
import com.slzhibo.library.ui.view.dialog.LoadingDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogBuilder;
import com.slzhibo.library.ui.view.iview.ISubmitAppealView;
import com.slzhibo.library.ui.view.widget.ActionSheetView;
import com.slzhibo.library.ui.view.widget.ActionSheetView.ActionSheetOperateListener;
import com.slzhibo.library.ui.view.widget.luban.Luban;
import com.slzhibo.library.ui.view.widget.luban.OnCompressListener;
import com.slzhibo.library.ui.view.widget.matisse.Matisse;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.CaptureStrategy;
import com.slzhibo.library.ui.view.widget.matisse.internal.utils.MediaStoreCompat;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.RxViewUtils;
import com.slzhibo.library.utils.ucrop.UCrop;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class SubmitAppealActivity extends BaseActivity<SubmitAppealPresenter> implements ISubmitAppealView {
    private String appealDesc;
    private int currentIndex;
    private String[] imgUrl;
    private String liveDrawRecordId;
    private LoadingDialog loadingDialog;
    private EditText mEtAppealContent;
    private ImageView[] mImageView;
    private TextView mTextLength;
    private View mTvSubmit;
    private MediaStoreCompat mediaStoreCompat;
    private String parentImgPath;
    private File[] tempFile = new File[3];
    private File[] upFile = new File[3];
    private String userWinningRecordId;

    private void setSubmitAble() {
    }

    public void onPointerCaptureChanged(boolean z) {
    }

    public SubmitAppealActivity() {
        String str = "";
        this.appealDesc = str;
        this.imgUrl = new String[]{str, str, str};
        this.currentIndex = -1;
        this.parentImgPath = str;
        this.mImageView = new ImageView[3];
    }

    protected SubmitAppealPresenter createPresenter() {
        return new SubmitAppealPresenter(this.mContext, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_activity_appeal_detail;
    }

    protected View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    private String getDrawTypeText(String str) {
        if ("1".equals(str) != null) {
            return getString(R.string.fq_hd_gift_lottery);
        }
        return getString(R.string.fq_hd_gift_lottery);
    }

    public void initView(Bundle bundle) {
        setActivityTitle(R.string.fq_hd_appeal_center);
        bundle = getIntent();
        String stringExtra = bundle.getStringExtra(ConstantUtils.KEY_ANCHOR_NAME);
        String stringExtra2 = bundle.getStringExtra(ConstantUtils.KEY_ANCHOR_ID);
        String stringExtra3 = bundle.getStringExtra(ConstantUtils.KEY_WINNING_TIME);
        String stringExtra4 = bundle.getStringExtra(ConstantUtils.KEY_DRAW_TYPE);
        CharSequence stringExtra5 = bundle.getStringExtra(ConstantUtils.KEY_LIVE_ID);
        CharSequence stringExtra6 = bundle.getStringExtra(ConstantUtils.KEY_PRIZE_NAME);
        this.userWinningRecordId = bundle.getStringExtra(ConstantUtils.KEY_RECORD_ID);
        this.liveDrawRecordId = bundle.getStringExtra(ConstantUtils.KEY_DRAW_ID);
        ((TextView) findViewById(R.id.tv_prize_name)).setText(stringExtra6);
        ((TextView) findViewById(R.id.tv_live_name)).setText(stringExtra5);
        ((TextView) findViewById(R.id.tv_winning_time)).setText(DateUtils.getTimeStrFromLongSecond(stringExtra3, DateUtils.C_TIME_PATTON_DEFAULT_2));
        ((TextView) findViewById(R.id.tv_live_draw_type)).setText(getDrawTypeText(stringExtra4));
        ((TextView) findViewById(R.id.tv_user_name)).setText(getString(R.string.fq_hd_name_id, new Object[]{stringExtra, stringExtra2}));
        findViewById(R.id.ll_appeal_status).setVisibility(8);
        findViewById(R.id.tv_appeal_desc).setVisibility(8);
        this.mEtAppealContent = (EditText) findViewById(R.id.et_appeal_content);
        this.mTextLength = (TextView) findViewById(R.id.tv_current_max_length);
        this.mTextLength.setText(getString(R.string.fq_hd_current_max_length, new Object[]{Integer.valueOf(this.mEtAppealContent.length())}));
        ((TextView) findViewById(R.id.tv_upload_label)).setText(R.string.fq_hd_appeal_image2);
        this.mTvSubmit = findViewById(R.id.tv_submit_appeal);
        this.mImageView[0] = (ImageView) findViewById(R.id.iv_appeal_img0);
        this.mImageView[1] = (ImageView) findViewById(R.id.iv_appeal_img1);
        this.mImageView[2] = (ImageView) findViewById(R.id.iv_appeal_img2);
        this.mImageView[0].setVisibility(0);
        this.mImageView[0].setImageResource(R.drawable.fq_ic_hd_add);
        this.mImageView[1].setVisibility(8);
        this.mImageView[1].setImageResource(R.drawable.fq_ic_hd_add);
        this.mImageView[2].setVisibility(8);
        this.mImageView[2].setImageResource(R.drawable.fq_ic_hd_add);
        initFile();
        if (this.loadingDialog == null) {
            this.loadingDialog = new LoadingDialog(this.mContext, getString(R.string.hint_text_dialog_loading_data));
        }
    }

    public void initListener() {
        super.initListener();
        RxViewUtils.getInstance().throttleFirst(this.mImageView[0], 800, new -$$Lambda$SubmitAppealActivity$t8GRmLo3LcAubE_o92KY_zeRueA());
        RxViewUtils.getInstance().throttleFirst(this.mTvSubmit, 800, new -$$Lambda$SubmitAppealActivity$Bkgkn_BgrPF-V_88fNQEvVqqfPg());
        this.mEtAppealContent.addTextChangedListener(new TextWatcher() {
            public void afterTextChanged(Editable editable) {
            }

            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                SubmitAppealActivity.this.mTextLength.setText(SubmitAppealActivity.this.getString(R.string.fq_hd_current_max_length, new Object[]{Integer.valueOf(i.mEtAppealContent.length())}));
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$SubmitAppealActivity(Object obj) {
        this.currentIndex = null;
        showTakePhotoDialog(new UploadImageActionListener(this, this.mediaStoreCompat));
    }

    public /* synthetic */ void lambda$initListener$2$SubmitAppealActivity(Object obj) {
        this.appealDesc = this.mEtAppealContent.getText().toString();
        if (TextUtils.isEmpty(this.appealDesc) != null) {
            showToast(R.string.fq_hd_appeal_content_can_not_be_empty);
        } else if (isUploadImg() == null) {
            showToast(R.string.fq_hd_no_image_empty_tips);
        } else {
            new BaseDialogBuilder().setTitleRes(R.string.fq_hd_submit_appeal).setContentRes(R.string.fq_hd_submit_appeal_content).setPositiveBtnRes(R.string.fq_hd_sure_submit).setPositiveBtnClickListener(new -$$Lambda$SubmitAppealActivity$GAuMoum1jXrOEnFGcUnhUfUG8RA()).build().show(getSupportFragmentManager());
        }
    }

    public /* synthetic */ void lambda$null$1$SubmitAppealActivity(View view) {
        commitInfo();
    }

    private void commitInfo() {
        File[] fileArr = this.upFile;
        if (fileArr[0] == null || !fileArr[0].exists()) {
            sendRequest();
            return;
        }
        Dialog dialog = this.loadingDialog;
        if (dialog != null) {
            dialog.show();
        }
        ((SubmitAppealPresenter) this.mPresenter).onUpload(this.upFile[0].getAbsolutePath(), 0);
    }

    private void sendRequest() {
        this.appealDesc = this.mEtAppealContent.getText().toString();
        if (this.appealDesc.isEmpty()) {
            dismissDialog();
            showToast(R.string.fq_hd_appeal_content_can_not_be_empty);
            return;
        }
        SubmitAppealPresenter submitAppealPresenter = (SubmitAppealPresenter) this.mPresenter;
        String str = this.liveDrawRecordId;
        String str2 = this.userWinningRecordId;
        String str3 = this.appealDesc;
        String[] strArr = this.imgUrl;
        submitAppealPresenter.submitAppeal(str, str2, str3, strArr[0], strArr[1], strArr[2], true);
    }

    public void onSubmitAppealSuccess() {
        dismissDialog();
        showToast(R.string.fq_hd_submit_appeal_success);
        finish();
    }

    public void onSubmitAppealFailure(int i, String str) {
        dismissDialog();
    }

    public void onResultError(int i) {
        runOnUiThread(new -$$Lambda$SubmitAppealActivity$0uHWPUddVLeb2UL4wLCvOIpQOjk());
    }

    public void initImmersionBar() {
        super.initImmersionBar();
        this.mImmersionBar.keyboardEnable(true).init();
    }

    private String getAuthority() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mContext.getPackageName());
        stringBuilder.append(".provider");
        return stringBuilder.toString();
    }

    public void onCameraActivityResult() {
        Uri currentPhotoUri = this.mediaStoreCompat.getCurrentPhotoUri();
        if (currentPhotoUri == null) {
            showToast(R.string.fq_pic_take_fail);
        } else {
            picCrop(currentPhotoUri);
        }
    }

    private void picCrop(@NonNull Uri uri) {
        UCrop.of(uri, Uri.fromFile(this.tempFile[this.currentIndex])).withAspectRatio(1.0f, 1.0f).withMaxResultSize(1080, 1080).start(this.mActivity);
    }

    private void initFile() {
        this.mediaStoreCompat = new MediaStoreCompat(this.mActivity);
        this.mediaStoreCompat.setCaptureStrategy(new CaptureStrategy(true, getAuthority()));
        this.parentImgPath = AppUtils.getUploadPicPath();
        int i = 0;
        while (true) {
            File[] fileArr = this.tempFile;
            if (i < fileArr.length) {
                String str = this.parentImgPath;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("tempImg");
                stringBuilder.append(i);
                stringBuilder.append(".jpg");
                fileArr[i] = new File(str, stringBuilder.toString());
                i++;
            } else {
                return;
            }
        }
    }

    private void showTakePhotoDialog(ActionSheetOperateListener actionSheetOperateListener) {
        String[] stringArray = this.mContext.getResources().getStringArray(R.array.take_photo_text);
        List arrayList = new ArrayList();
        for (String menuEntity : stringArray) {
            arrayList.add(new MenuEntity(menuEntity));
        }
        ActionSheetView.showOperateCancelDialog(this.mContext, arrayList, actionSheetOperateListener);
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i == 69) {
                picPress(this.tempFile[this.currentIndex]);
            } else if (i == ConstantUtils.REQUEST_CAMERA) {
                onCameraActivityResult();
            } else if (i == 909) {
                onAlbumActivityResult(intent);
            }
        }
    }

    public void onAlbumActivityResult(Intent intent) {
        if (intent != null) {
            if (isPicUseAge((String) Matisse.obtainPathResult(intent).get(0))) {
                Uri uri = (Uri) Matisse.obtainResult(intent).get(0);
                if (uri == null) {
                    showToast(R.string.fq_pic_format_error);
                    return;
                } else {
                    picCrop(uri);
                    return;
                }
            }
            showToast(R.string.fq_pic_format_error);
        }
    }

    private boolean isPicUseAge(String str) {
        if (str == null) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        str = str.split("\\.");
        str = str[str.length - 1].toLowerCase();
        if (str.equals("jpg") || str.equals("jpeg") || str.equals("png") != null) {
            return true;
        }
        return false;
    }

    private void picPress(File file) {
        if (file != null) {
            if (file.exists()) {
                try {
                    Luban.with(this).load(file).ignoreBy(50).setTargetDir(this.parentImgPath).setCompressListener(new OnCompressListener() {
                        public void onStart() {
                        }

                        public void onSuccess(File file) {
                            SubmitAppealActivity.this.upFile[SubmitAppealActivity.this.currentIndex] = file;
                            GlideUtils.loadRoundCornersImage(SubmitAppealActivity.this.mContext, SubmitAppealActivity.this.mImageView[SubmitAppealActivity.this.currentIndex], file, 4);
                            if (SubmitAppealActivity.this.currentIndex == null || SubmitAppealActivity.this.currentIndex == 1) {
                                file = SubmitAppealActivity.this.currentIndex + 1;
                                View view = SubmitAppealActivity.this.mImageView[file];
                                view.setVisibility(0);
                                RxViewUtils.getInstance().throttleFirst(view, 800, new -$$Lambda$SubmitAppealActivity$2$zuzZEVHGN8qhkpB_taS4B1sjiSk(this, file));
                            }
                            SubmitAppealActivity.this.setSubmitAble();
                        }

                        public /* synthetic */ void lambda$onSuccess$0$SubmitAppealActivity$2(int i, Object obj) {
                            SubmitAppealActivity.this.currentIndex = i;
                            i = SubmitAppealActivity.this;
                            i.showTakePhotoDialog(new UploadImageActionListener(i, i.mediaStoreCompat));
                        }

                        public void onError(Throwable th) {
                            SubmitAppealActivity.this.showToast(R.string.fq_pic_compress_fail);
                        }
                    }).launch();
                } catch (File file2) {
                    file2.printStackTrace();
                    showToast(R.string.fq_pic_compress_fail);
                }
                return;
            }
        }
        showToast(R.string.fq_pic_compress_fail);
    }

    public void onUploadSuc(UploadFileEntity uploadFileEntity, int i) {
        this.imgUrl[i] = uploadFileEntity.getFilename();
        i++;
        uploadFileEntity = this.upFile;
        if (i < uploadFileEntity.length) {
            if (uploadFileEntity[i] != null) {
                if (uploadFileEntity[i] != null && uploadFileEntity[i].exists() != null) {
                    ((SubmitAppealPresenter) this.mPresenter).onUpload(this.upFile[i].getAbsolutePath(), i);
                    return;
                }
                return;
            }
        }
        sendRequest();
    }

    public void onUploadFail() {
        showToast(R.string.fq_pic_upload_fail);
        dismissDialog();
    }

    private void dismissDialog() {
        Dialog dialog = this.loadingDialog;
        if (dialog != null && dialog.isShowing()) {
            this.loadingDialog.dismiss();
        }
    }

    private boolean isUploadImg() {
        File[] fileArr = this.upFile;
        return fileArr[0] != null && fileArr[0].exists();
    }
}

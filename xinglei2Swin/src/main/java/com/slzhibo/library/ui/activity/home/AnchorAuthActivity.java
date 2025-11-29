package com.slzhibo.library.ui.activity.home;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.CountryCodeEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.UploadFileEntity;
import com.slzhibo.library.ui.interfaces.impl.UploadImageActionListener;
import com.slzhibo.library.ui.presenter.AnchorAuthPresenter;
import com.slzhibo.library.ui.view.dialog.BottomDialogUtils;
import com.slzhibo.library.ui.view.dialog.CommonRuleTipsDialog;
import com.slzhibo.library.ui.view.dialog.LoadingDialog;
import com.slzhibo.library.ui.view.iview.IAnchorAuthView;
import com.slzhibo.library.ui.view.widget.ActionSheetView;
import com.slzhibo.library.ui.view.widget.ActionSheetView.ActionSheetOperateListener;
import com.slzhibo.library.ui.view.widget.luban.Luban;
import com.slzhibo.library.ui.view.widget.luban.OnCompressListener;
import com.slzhibo.library.ui.view.widget.matisse.Matisse;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.CaptureStrategy;
import com.slzhibo.library.ui.view.widget.matisse.internal.utils.MediaStoreCompat;
import com.slzhibo.library.ui.view.widget.rxbinding2.view.RxView;
import com.slzhibo.library.ui.view.widget.rxbinding2.widget.RxTextView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.FileUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.LogEventUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.emoji.EmojiParser;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.ucrop.UCrop;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class AnchorAuthActivity extends BaseActivity<AnchorAuthPresenter> implements IAnchorAuthView, OnClickListener {
    private String countryCode;
    private List<CountryCodeEntity> countryCodeList;
    private EditText etCode;
    private EditText etIdCard;
    private EditText etName;
    private EditText etPhone;
    private FrameLayout flIdCardBack;
    private FrameLayout flIdCardFront;
    private String idCardFront;
    private boolean isFront = true;
    private LoadingDialog loadingDialog;
    private ImageView mIdCardBack;
    private ImageView mIdCardFront;
    private MediaStoreCompat mediaStoreCompat;
    private String parentImgPath;
    private File tempBackImgFile;
    private File tempFrontImgFile;
    private final int timeCount = 60;
    private TextView tvCountryCode;
    private TextView tvSendCode;
    private TextView tvSubmit;
    private File upBackFile;
    private File upFrontFile;

    public AnchorAuthActivity() {
        String str = "";
        this.idCardFront = str;
        this.parentImgPath = str;
        this.countryCode = "86";
    }

    protected AnchorAuthPresenter createPresenter() {
        return new AnchorAuthPresenter(this.mContext, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_activity_anchor_identy;
    }

    public void initImmersionBar() {
        super.initImmersionBar();
        this.mImmersionBar.keyboardEnable(true).init();
    }

    public void initView(Bundle bundle) {
        setActivityTitle(R.string.fq_anchor_identy);
        this.mIdCardBack = (ImageView) findViewById(R.id.iv_up_idcrad_back);
        this.mIdCardFront = (ImageView) findViewById(R.id.iv_up_idcrad_front);
        this.etName = (EditText) findViewById(R.id.edit_name);
        this.etIdCard = (EditText) findViewById(R.id.edit_idcard);
        this.etPhone = (EditText) findViewById(R.id.edit_phone);
        this.etCode = (EditText) findViewById(R.id.edit_code);
        this.tvSendCode = (TextView) findViewById(R.id.tv_send_code);
        this.tvSubmit = (TextView) findViewById(R.id.tv_commit_info);
        this.tvCountryCode = (TextView) findViewById(R.id.tv_country_code);
        this.flIdCardFront = (FrameLayout) findViewById(R.id.fl_id_card_front);
        this.flIdCardBack = (FrameLayout) findViewById(R.id.fl_id_card_back);
        initFile();
        if (this.loadingDialog == null) {
            this.loadingDialog = new LoadingDialog(this.mContext, getString(R.string.hint_text_dialog_loading_data));
        }
        CommonRuleTipsDialog.newInstance(ConstantUtils.APP_PARAM_AUTH_PROMPT, getString(R.string.fq_contact_warm_tips), true, 0.32d).show(getSupportFragmentManager());
    }

    public void initListener() {
        super.initListener();
        this.mIdCardFront.setOnClickListener(this);
        this.mIdCardBack.setOnClickListener(this);
        this.tvSendCode.setOnClickListener(this);
        this.flIdCardFront.setOnClickListener(this);
        this.flIdCardBack.setOnClickListener(this);
        RxView.clicks(this.tvSubmit).throttleFirst(3, TimeUnit.SECONDS).subscribe(new SimpleRxObserver<Object>() {
            public void accept(Object obj) {
                AnchorAuthActivity.this.commitInfo();
            }
        });
        Observable.combineLatest(RxTextView.textChanges(this.etName), RxTextView.textChanges(this.etIdCard), RxTextView.textChanges(this.etPhone), RxTextView.textChanges(this.etCode), -$$Lambda$AnchorAuthActivity$Q59sB15l6fsoPvhj1XiUSSUR5C0.INSTANCE).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<Boolean>() {
            public void accept(Boolean bool) {
                if (AnchorAuthActivity.this.upFrontFile != null && AnchorAuthActivity.this.upFrontFile.exists() && AnchorAuthActivity.this.upBackFile != null && AnchorAuthActivity.this.upBackFile.exists()) {
                    AnchorAuthActivity.this.tvSubmit.setEnabled(bool.booleanValue());
                }
            }
        });
        RxTextView.textChanges(this.etPhone).map(-$$Lambda$AnchorAuthActivity$WCVsx5JF_xqPab4aRvy768Phg6c.INSTANCE).compose(bindToLifecycle()).subscribe(new Observer<Boolean>() {
            public void onComplete() {
            }

            public void onError(Throwable th) {
            }

            public void onSubscribe(Disposable disposable) {
            }

            public void onNext(Boolean bool) {
                AnchorAuthActivity.this.tvSendCode.setEnabled(bool.booleanValue());
            }
        });
        this.tvCountryCode.setOnClickListener(new -$$Lambda$AnchorAuthActivity$P1HRoWwxydhiOlRHl9Pz-jm8R-0());
    }

    static /* synthetic */ Boolean lambda$initListener$0(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4) throws Exception {
        charSequence = (TextUtils.isEmpty(charSequence) == null && TextUtils.isEmpty(charSequence2) == null && TextUtils.isEmpty(charSequence3) == null && TextUtils.isEmpty(charSequence4) == null) ? true : null;
        return Boolean.valueOf(charSequence);
    }

    public /* synthetic */ void lambda$initListener$2$AnchorAuthActivity(View view) {
        initTvCountryCodeDrawable(true);
        view = this.countryCodeList;
        if (view == null || view.size() <= null) {
            ((AnchorAuthPresenter) this.mPresenter).onCountryCode();
        } else {
            showPhoneCountryCodeDialog(this.countryCodeList);
        }
    }

    private void sendPhoneCode() {
        Observable.interval(0, 1, TimeUnit.SECONDS).take(61).map(new -$$Lambda$AnchorAuthActivity$L6HO0Mt0--uVNqPXQTr2rS2nvko()).observeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new -$$Lambda$AnchorAuthActivity$hJca4wNlmy4bCCZQmMYt_Pahrkk()).compose(bindToLifecycle()).subscribe(new Observer<Long>() {
            public void onError(Throwable th) {
            }

            public void onSubscribe(Disposable disposable) {
            }

            public void onNext(Long l) {
                AnchorAuthActivity.this.tvSendCode.setText(AnchorAuthActivity.this.getString(R.string.fq_second, new Object[]{String.valueOf(l)}));
            }

            public void onComplete() {
                AnchorAuthActivity.this.tvSendCode.setText(R.string.fq_get_code);
                AnchorAuthActivity.this.tvSendCode.setEnabled(true);
            }
        });
    }

    public /* synthetic */ Long lambda$sendPhoneCode$3$AnchorAuthActivity(Long l) throws Exception {
        return Long.valueOf(60 - l.longValue());
    }

    public /* synthetic */ void lambda$sendPhoneCode$4$AnchorAuthActivity(Disposable disposable) throws Exception {
        showToast(R.string.fq_code_send_suc);
        this.tvSendCode.setEnabled(false);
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
        UCrop.of(uri, Uri.fromFile(this.isFront ? this.tempFrontImgFile : this.tempBackImgFile)).withAspectRatio(1.0f, 1.0f).withMaxResultSize(1080, 1080).start(this.mActivity);
    }

    private void initFile() {
        this.mediaStoreCompat = new MediaStoreCompat(this.mActivity);
        this.mediaStoreCompat.setCaptureStrategy(new CaptureStrategy(true, getAuthority()));
        this.parentImgPath = AppUtils.getUploadPicPath();
        this.tempFrontImgFile = new File(this.parentImgPath, "tempFrontImg.jpg");
        this.tempBackImgFile = new File(this.parentImgPath, "tempBackImg.jpg");
    }

    public void onClick(View view) {
        view = view.getId();
        if (view != R.id.iv_up_idcrad_front) {
            if (view != R.id.fl_id_card_front) {
                if (view != R.id.iv_up_idcrad_back) {
                    if (view != R.id.fl_id_card_back) {
                        if (view == R.id.tv_send_code) {
                            if (TextUtils.isEmpty(this.countryCode) != null) {
                                showToast(R.string.fq_choose_phone_encode);
                                return;
                            } else {
                                ((AnchorAuthPresenter) this.mPresenter).onSendPhoneCode(StringUtils.formatPhoneRemoveSpaces(this.etPhone.getText().toString().trim()), this.countryCode);
                            }
                        }
                    }
                }
                this.isFront = null;
                showTakePhotoDialog(new UploadImageActionListener(this, this.mediaStoreCompat));
            }
        }
        this.isFront = true;
        showTakePhotoDialog(new UploadImageActionListener(this, this.mediaStoreCompat));
    }

    private void commitInfo() {
        File file = this.upFrontFile;
        if (file != null && file.exists()) {
            file = this.upBackFile;
            if (file != null && file.exists()) {
                Dialog dialog = this.loadingDialog;
                if (dialog != null) {
                    dialog.show();
                }
                ((AnchorAuthPresenter) this.mPresenter).onUpload(this.upFrontFile.getAbsolutePath(), true);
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
        if (i2 != -1) {
            return;
        }
        if (i != 69) {
            if (i != ConstantUtils.REQUEST_CAMERA) {
                if (i == 909) {
                    if (i2 == -1) {
                        onAlbumActivityResult(intent);
                    }
                }
            } else if (i2 == -1) {
                onCameraActivityResult();
            }
        } else if (i2 == -1) {
            picPress(this.isFront != 0 ? this.tempFrontImgFile : this.tempBackImgFile, Boolean.valueOf(this.isFront));
        } else if (i2 == 96) {
            showToast(R.string.fq_pic_cut_fail);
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

    private void picPress(File file, final Boolean bool) {
        if (file != null) {
            if (file.exists()) {
                try {
                    Luban.with(this).load(file).ignoreBy(50).setTargetDir(this.parentImgPath).setCompressListener(new OnCompressListener() {
                        public void onStart() {
                        }

                        public void onSuccess(File file) {
                            if (bool.booleanValue()) {
                                AnchorAuthActivity.this.upFrontFile = file;
                                AnchorAuthActivity.this.flIdCardFront.setVisibility(4);
                                AnchorAuthActivity.this.mIdCardFront.setVisibility(0);
                                GlideUtils.loadRoundCornersImage(AnchorAuthActivity.this.mContext, AnchorAuthActivity.this.mIdCardFront, AnchorAuthActivity.this.upFrontFile, 6);
                                AnchorAuthActivity.this.setSubmitAble();
                                return;
                            }
                            AnchorAuthActivity.this.upBackFile = file;
                            AnchorAuthActivity.this.flIdCardBack.setVisibility(4);
                            AnchorAuthActivity.this.mIdCardBack.setVisibility(0);
                            GlideUtils.loadRoundCornersImage(AnchorAuthActivity.this.mContext, AnchorAuthActivity.this.mIdCardBack, AnchorAuthActivity.this.upBackFile, 6);
                            AnchorAuthActivity.this.setSubmitAble();
                        }

                        public void onError(Throwable th) {
                            AnchorAuthActivity.this.showToast(R.string.fq_pic_compress_fail);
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

    private void setSubmitAble() {
        String trim = this.etName.getText().toString().trim();
        String trim2 = this.etIdCard.getText().toString().trim();
        CharSequence formatPhoneRemoveSpaces = StringUtils.formatPhoneRemoveSpaces(this.etPhone.getText().toString().trim());
        CharSequence trim3 = this.etCode.getText().toString().trim();
        CharSequence removeAllEmojis = EmojiParser.removeAllEmojis(trim);
        CharSequence removeAllEmojis2 = EmojiParser.removeAllEmojis(trim2);
        if (!(TextUtils.isEmpty(removeAllEmojis) || TextUtils.isEmpty(removeAllEmojis2) || TextUtils.isEmpty(formatPhoneRemoveSpaces) || TextUtils.isEmpty(trim3))) {
            File file = this.upFrontFile;
            if (file != null && file.exists()) {
                file = this.upBackFile;
                if (file != null && file.exists()) {
                    this.tvSubmit.setEnabled(true);
                    return;
                }
            }
        }
        this.tvSubmit.setEnabled(false);
    }

    public void onResultError(int i) {
        LogEventUtils.uploadStartRealNameAuthentication("0");
        runOnUiThread(new -$$Lambda$AnchorAuthActivity$WS_UAGXLRfxe-SV6vXabQU_dik0());
    }

    public void onAuthSuccess() {
        runOnUiThread(new -$$Lambda$AnchorAuthActivity$WS_UAGXLRfxe-SV6vXabQU_dik0());
        LogEventUtils.uploadStartRealNameAuthentication("1");
        showToast(R.string.fq_submit_suc);
        FileUtils.delAllFile(this.parentImgPath);
        Intent intent = new Intent(this.mContext, AnchorAuthResultActivity.class);
        intent.putExtra(ConstantUtils.AUTH_TYPE, 0);
        startActivity(intent);
        finish();
    }

    public void onUploadSuc(UploadFileEntity uploadFileEntity, boolean z) {
        if (z) {
            this.idCardFront = uploadFileEntity.getFilename();
            ((AnchorAuthPresenter) this.mPresenter).onUpload(this.upBackFile.getAbsolutePath(), false);
            return;
        }
        z = this.etName.getText().toString().trim();
        String trim = this.etIdCard.getText().toString().trim();
        String formatPhoneRemoveSpaces = StringUtils.formatPhoneRemoveSpaces(this.etPhone.getText().toString().trim());
        String trim2 = this.etCode.getText().toString().trim();
        ((AnchorAuthPresenter) this.mPresenter).onAnchorAuth(EmojiParser.removeAllEmojis(z), EmojiParser.removeAllEmojis(trim), formatPhoneRemoveSpaces, trim2, this.idCardFront, uploadFileEntity.getFilename(), this.countryCode);
    }

    public void onUploadFail(boolean z) {
        showToast(R.string.fq_pic_upload_fail);
        dismissDialog();
    }

    public void onSendPhoneCodeSuccess() {
        sendPhoneCode();
        LogEventUtils.uploadGetCodeResult(StringUtils.formatPhoneRemoveSpaces(this.etPhone.getText().toString().trim()), 1);
    }

    public void onSendPhoneCodeFail() {
        LogEventUtils.uploadGetCodeResult(StringUtils.formatPhoneRemoveSpaces(this.etPhone.getText().toString().trim()), 0);
    }

    public void onCountryPhoneCodeSuccess(List<CountryCodeEntity> list) {
        if (list != null) {
            this.countryCodeList = list;
            showPhoneCountryCodeDialog(list);
        }
    }

    private void initTvCountryCodeDrawable(boolean z) {
        this.tvCountryCode.setCompoundDrawablesWithIntrinsicBounds(null, null, ContextCompat.getDrawable(this.mContext, z ? R.drawable.fq_ic_code_arrow_up : R.drawable.fq_ic_code_arrow_down), null);
    }

    private void showPhoneCountryCodeDialog(List<CountryCodeEntity> list) {
        BottomDialogUtils.showPhoneCountryCodeDialog(this.mContext, list, new -$$Lambda$AnchorAuthActivity$s_yWDc_VvQY-JlUmmNCCircoEgA()).setOnDismissListener(new -$$Lambda$AnchorAuthActivity$usaWWIUBFSiFHaQ35s7_8Wp4xr0());
    }

    public /* synthetic */ void lambda$showPhoneCountryCodeDialog$5$AnchorAuthActivity(CountryCodeEntity countryCodeEntity, int i) {
        this.countryCode = countryCodeEntity.countryCode;
        this.tvCountryCode.setText(String.format(getString(R.string.fq_add), new Object[]{countryCodeEntity.countryCode}));
    }

    public /* synthetic */ void lambda$showPhoneCountryCodeDialog$6$AnchorAuthActivity(DialogInterface dialogInterface) {
        initTvCountryCodeDrawable(null);
    }

    private void dismissDialog() {
        Dialog dialog = this.loadingDialog;
        if (dialog != null && dialog.isShowing()) {
            this.loadingDialog.dismiss();
        }
    }
}

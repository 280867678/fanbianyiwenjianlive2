package com.tomatolive.library.p400ui.activity.home;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.content.ContextCompat;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.jakewharton.rxbinding2.p260a.C7794o;
import com.jakewharton.rxbinding2.p261b.C7867ax;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.base.BaseActivity;
import com.tomatolive.library.model.CountryCodeEntity;
import com.tomatolive.library.model.MenuEntity;
import com.tomatolive.library.model.UploadFileEntity;
import com.tomatolive.library.p400ui.interfaces.impl.UploadImageActionListener;
import com.tomatolive.library.p400ui.presenter.AnchorAuthPresenter;
import com.tomatolive.library.p400ui.view.dialog.BottomDialogUtils;
import com.tomatolive.library.p400ui.view.dialog.CommonRuleTipsDialog;
import com.tomatolive.library.p400ui.view.dialog.LoadingDialog;
import com.tomatolive.library.p400ui.view.iview.IAnchorAuthView;
import com.tomatolive.library.p400ui.view.widget.ActionSheetView;
import com.tomatolive.library.p400ui.view.widget.matisse.Matisse;
import com.tomatolive.library.p400ui.view.widget.matisse.internal.entity.CaptureStrategy;
import com.tomatolive.library.p400ui.view.widget.matisse.internal.utils.MediaStoreCompat;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.FileUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.LogEventUtils;
import com.tomatolive.library.utils.StringUtils;
import com.tomatolive.library.utils.emoji.EmojiParser;
import com.tomatolive.library.utils.live.SimpleRxObserver;
import com.yalantis.ucrop.UCrop;
import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17741af;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p468c.AbstractC17776j;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import top.zibin.luban.AbstractC22219f;
import top.zibin.luban.C22212e;

/* renamed from: com.tomatolive.library.ui.activity.home.AnchorAuthActivity */
/* loaded from: classes5.dex */
public class AnchorAuthActivity extends BaseActivity<AnchorAuthPresenter> implements View.OnClickListener, IAnchorAuthView {
    private List<CountryCodeEntity> countryCodeList;
    private EditText etCode;
    private EditText etIdCard;
    private EditText etName;
    private EditText etPhone;
    private FrameLayout flIdCardBack;
    private FrameLayout flIdCardFront;
    private LoadingDialog loadingDialog;
    private ImageView mIdCardBack;
    private ImageView mIdCardFront;
    private MediaStoreCompat mediaStoreCompat;
    private File tempBackImgFile;
    private File tempFrontImgFile;
    private TextView tvCountryCode;
    private TextView tvSendCode;
    private TextView tvSubmit;
    private File upBackFile;
    private File upFrontFile;
    private final int timeCount = 60;
    private boolean isFront = true;
    private String idCardFront = "";
    private String parentImgPath = "";
    private String countryCode = "86";

    @Override // com.tomatolive.library.base.BaseActivity
    public AnchorAuthPresenter createPresenter() {
        return new AnchorAuthPresenter(this.mContext, this);
    }

    @Override // com.tomatolive.library.base.BaseActivity
    protected int getLayoutId() {
        return C14375R.C14379layout.fq_activity_anchor_identy;
    }

    @Override // com.tomatolive.library.base.BaseActivity
    public void initImmersionBar() {
        super.initImmersionBar();
        this.mImmersionBar.m44950f(true).m44956f();
    }

    @Override // com.tomatolive.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setActivityTitle(C14375R.string.fq_anchor_identy);
        this.mIdCardBack = (ImageView) findViewById(C14375R.C14378id.iv_up_idcrad_back);
        this.mIdCardFront = (ImageView) findViewById(C14375R.C14378id.iv_up_idcrad_front);
        this.etName = (EditText) findViewById(C14375R.C14378id.edit_name);
        this.etIdCard = (EditText) findViewById(C14375R.C14378id.edit_idcard);
        this.etPhone = (EditText) findViewById(C14375R.C14378id.edit_phone);
        this.etCode = (EditText) findViewById(C14375R.C14378id.edit_code);
        this.tvSendCode = (TextView) findViewById(C14375R.C14378id.tv_send_code);
        this.tvSubmit = (TextView) findViewById(C14375R.C14378id.tv_commit_info);
        this.tvCountryCode = (TextView) findViewById(C14375R.C14378id.tv_country_code);
        this.flIdCardFront = (FrameLayout) findViewById(C14375R.C14378id.fl_id_card_front);
        this.flIdCardBack = (FrameLayout) findViewById(C14375R.C14378id.fl_id_card_back);
        initFile();
        if (this.loadingDialog == null) {
            this.loadingDialog = new LoadingDialog(this.mContext, getString(C14375R.string.hint_text_dialog_loading_data));
        }
        CommonRuleTipsDialog.newInstance(ConstantUtils.APP_PARAM_AUTH_PROMPT, getString(C14375R.string.fq_contact_warm_tips), true, 0.32d).show(getSupportFragmentManager());
    }

    @Override // com.tomatolive.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        this.mIdCardFront.setOnClickListener(this);
        this.mIdCardBack.setOnClickListener(this);
        this.tvSendCode.setOnClickListener(this);
        this.flIdCardFront.setOnClickListener(this);
        this.flIdCardBack.setOnClickListener(this);
        C7794o.m43912d(this.tvSubmit).m15110m(3L, TimeUnit.SECONDS).subscribe(new SimpleRxObserver<Object>() { // from class: com.tomatolive.library.ui.activity.home.AnchorAuthActivity.1
            {
                AnchorAuthActivity.this = this;
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
                AnchorAuthActivity.this.commitInfo();
            }
        });
        AbstractC18590z.m15446a((AbstractC17740ae) C7867ax.m43811c(this.etName), (AbstractC17740ae) C7867ax.m43811c(this.etIdCard), (AbstractC17740ae) C7867ax.m43811c(this.etPhone), (AbstractC17740ae) C7867ax.m43811c(this.etCode), (AbstractC17776j) $$Lambda$AnchorAuthActivity$s_lueEeKQcIPM0j8dd2Fn87DPXc.INSTANCE).m15250c(C17730a.m17310a()).m15425a(C17730a.m17310a()).m15426a((AbstractC17741af) bindToLifecycle()).subscribe(new SimpleRxObserver<Boolean>() { // from class: com.tomatolive.library.ui.activity.home.AnchorAuthActivity.2
            {
                AnchorAuthActivity.this = this;
            }

            public void accept(Boolean bool) {
                if (AnchorAuthActivity.this.upFrontFile != null && AnchorAuthActivity.this.upFrontFile.exists() && AnchorAuthActivity.this.upBackFile != null && AnchorAuthActivity.this.upBackFile.exists()) {
                    AnchorAuthActivity.this.tvSubmit.setEnabled(bool.booleanValue());
                }
            }
        });
        C7867ax.m43811c(this.etPhone).m15073u($$Lambda$AnchorAuthActivity$O8cktgLHNxxQbjxOm4lLghynofY.INSTANCE).m15426a(bindToLifecycle()).subscribe(new AbstractC17742ag<Boolean>() { // from class: com.tomatolive.library.ui.activity.home.AnchorAuthActivity.3
            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
            }

            {
                AnchorAuthActivity.this = this;
            }

            public void onNext(Boolean bool) {
                AnchorAuthActivity.this.tvSendCode.setEnabled(bool.booleanValue());
            }
        });
        this.tvCountryCode.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.home.-$$Lambda$AnchorAuthActivity$1SHbz4QwEQeRd8NVqogQmxsMZB0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnchorAuthActivity.this.lambda$initListener$2$AnchorAuthActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$2$AnchorAuthActivity(View view) {
        initTvCountryCodeDrawable(true);
        List<CountryCodeEntity> list = this.countryCodeList;
        if (list == null || list.size() <= 0) {
            ((AnchorAuthPresenter) this.mPresenter).onCountryCode();
        } else {
            showPhoneCountryCodeDialog(this.countryCodeList);
        }
    }

    private void sendPhoneCode() {
        AbstractC18590z.m15486a(0L, 1L, TimeUnit.SECONDS).m15181f(61L).m15073u(new AbstractC17774h() { // from class: com.tomatolive.library.ui.activity.home.-$$Lambda$AnchorAuthActivity$KWzuINb35YboRLwebGMke5HCvVY
            @Override // io.reactivex.p468c.AbstractC17774h
            public final Object apply(Object obj) {
                return AnchorAuthActivity.this.lambda$sendPhoneCode$3$AnchorAuthActivity((Long) obj);
            }
        }).m15425a(C17730a.m17310a()).m15146h(new AbstractC17773g() { // from class: com.tomatolive.library.ui.activity.home.-$$Lambda$AnchorAuthActivity$HuQ0dOwFnvRiCnAsViN2-HCIB30
            @Override // io.reactivex.p468c.AbstractC17773g
            public final void accept(Object obj) {
                AnchorAuthActivity.this.lambda$sendPhoneCode$4$AnchorAuthActivity((AbstractC17789b) obj);
            }
        }).m15426a((AbstractC17741af) bindToLifecycle()).subscribe(new AbstractC17742ag<Long>() { // from class: com.tomatolive.library.ui.activity.home.AnchorAuthActivity.4
            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
            }

            {
                AnchorAuthActivity.this = this;
            }

            public void onNext(Long l) {
                AnchorAuthActivity.this.tvSendCode.setText(AnchorAuthActivity.this.getString(C14375R.string.fq_second, new Object[]{String.valueOf(l)}));
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
                AnchorAuthActivity.this.tvSendCode.setText(C14375R.string.fq_get_code);
                AnchorAuthActivity.this.tvSendCode.setEnabled(true);
            }
        });
    }

    public /* synthetic */ Long lambda$sendPhoneCode$3$AnchorAuthActivity(Long l) throws Exception {
        return Long.valueOf(60 - l.longValue());
    }

    public /* synthetic */ void lambda$sendPhoneCode$4$AnchorAuthActivity(AbstractC17789b bVar) throws Exception {
        showToast(C14375R.string.fq_code_send_suc);
        this.tvSendCode.setEnabled(false);
    }

    private String getAuthority() {
        return this.mContext.getPackageName() + ".provider";
    }

    public void onCameraActivityResult() {
        Uri currentPhotoUri = this.mediaStoreCompat.getCurrentPhotoUri();
        if (currentPhotoUri == null) {
            showToast(C14375R.string.fq_pic_take_fail);
        } else {
            picCrop(currentPhotoUri);
        }
    }

    private void picCrop(@AbstractC0208af Uri uri) {
        UCrop.m19041of(uri, Uri.fromFile(this.isFront ? this.tempFrontImgFile : this.tempBackImgFile)).withAspectRatio(1.0f, 1.0f).withMaxResultSize(1080, 1080).start(this.mActivity);
    }

    private void initFile() {
        this.mediaStoreCompat = new MediaStoreCompat(this.mActivity);
        this.mediaStoreCompat.setCaptureStrategy(new CaptureStrategy(true, getAuthority()));
        this.parentImgPath = AppUtils.getUploadPicPath();
        this.tempFrontImgFile = new File(this.parentImgPath, "tempFrontImg.jpg");
        this.tempBackImgFile = new File(this.parentImgPath, "tempBackImg.jpg");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == C14375R.C14378id.iv_up_idcrad_front || id == C14375R.C14378id.fl_id_card_front) {
            this.isFront = true;
            showTakePhotoDialog(new UploadImageActionListener(this, this.mediaStoreCompat));
        } else if (id == C14375R.C14378id.iv_up_idcrad_back || id == C14375R.C14378id.fl_id_card_back) {
            this.isFront = false;
            showTakePhotoDialog(new UploadImageActionListener(this, this.mediaStoreCompat));
        } else if (id != C14375R.C14378id.tv_send_code) {
        } else {
            if (TextUtils.isEmpty(this.countryCode)) {
                showToast(C14375R.string.fq_choose_phone_encode);
                return;
            }
            ((AnchorAuthPresenter) this.mPresenter).onSendPhoneCode(StringUtils.formatPhoneRemoveSpaces(this.etPhone.getText().toString().trim()), this.countryCode);
        }
    }

    public void commitInfo() {
        File file;
        File file2 = this.upFrontFile;
        if (file2 != null && file2.exists() && (file = this.upBackFile) != null && file.exists()) {
            LoadingDialog loadingDialog = this.loadingDialog;
            if (loadingDialog != null) {
                loadingDialog.show();
            }
            ((AnchorAuthPresenter) this.mPresenter).onUpload(this.upFrontFile.getAbsolutePath(), true);
        }
    }

    private void showTakePhotoDialog(ActionSheetView.ActionSheetOperateListener actionSheetOperateListener) {
        String[] stringArray = this.mContext.getResources().getStringArray(C14375R.array.take_photo_text);
        ArrayList arrayList = new ArrayList();
        for (String str : stringArray) {
            arrayList.add(new MenuEntity(str));
        }
        ActionSheetView.showOperateCancelDialog(this.mContext, arrayList, actionSheetOperateListener);
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 != -1) {
            return;
        }
        if (i != 69) {
            if (i != 908) {
                if (i == 909 && i2 == -1) {
                    onAlbumActivityResult(intent);
                }
            } else if (i2 == -1) {
                onCameraActivityResult();
            }
        } else if (i2 == -1) {
            picPress(this.isFront ? this.tempFrontImgFile : this.tempBackImgFile, Boolean.valueOf(this.isFront));
        } else if (i2 == 96) {
            showToast(C14375R.string.fq_pic_cut_fail);
        }
    }

    public void onAlbumActivityResult(Intent intent) {
        if (intent != null) {
            if (!isPicUseAge(Matisse.obtainPathResult(intent).get(0))) {
                showToast(C14375R.string.fq_pic_format_error);
                return;
            }
            Uri uri = Matisse.obtainResult(intent).get(0);
            if (uri == null) {
                showToast(C14375R.string.fq_pic_format_error);
            } else {
                picCrop(uri);
            }
        }
    }

    private boolean isPicUseAge(String str) {
        if (str == null || TextUtils.isEmpty(str)) {
            return false;
        }
        String[] split = str.split("\\.");
        String lowerCase = split[split.length - 1].toLowerCase();
        return lowerCase.equals("jpg") || lowerCase.equals("jpeg") || lowerCase.equals("png");
    }

    private void picPress(File file, final Boolean bool) {
        if (file == null || !file.exists()) {
            showToast(C14375R.string.fq_pic_compress_fail);
            return;
        }
        try {
            C22212e.m223a(this).m206a(file).m196b(50).m195b(this.parentImgPath).m200a(new AbstractC22219f() { // from class: com.tomatolive.library.ui.activity.home.AnchorAuthActivity.5
                @Override // top.zibin.luban.AbstractC22219f
                public void onStart() {
                }

                {
                    AnchorAuthActivity.this = this;
                }

                @Override // top.zibin.luban.AbstractC22219f
                public void onSuccess(File file2) {
                    if (bool.booleanValue()) {
                        AnchorAuthActivity.this.upFrontFile = file2;
                        AnchorAuthActivity.this.flIdCardFront.setVisibility(4);
                        AnchorAuthActivity.this.mIdCardFront.setVisibility(0);
                        GlideUtils.loadRoundCornersImage(AnchorAuthActivity.this.mContext, AnchorAuthActivity.this.mIdCardFront, AnchorAuthActivity.this.upFrontFile, 6);
                        AnchorAuthActivity.this.setSubmitAble();
                        return;
                    }
                    AnchorAuthActivity.this.upBackFile = file2;
                    AnchorAuthActivity.this.flIdCardBack.setVisibility(4);
                    AnchorAuthActivity.this.mIdCardBack.setVisibility(0);
                    GlideUtils.loadRoundCornersImage(AnchorAuthActivity.this.mContext, AnchorAuthActivity.this.mIdCardBack, AnchorAuthActivity.this.upBackFile, 6);
                    AnchorAuthActivity.this.setSubmitAble();
                }

                @Override // top.zibin.luban.AbstractC22219f
                public void onError(Throwable th) {
                    AnchorAuthActivity.this.showToast(C14375R.string.fq_pic_compress_fail);
                }
            }).m209a();
        } catch (Exception e) {
            e.printStackTrace();
            showToast(C14375R.string.fq_pic_compress_fail);
        }
    }

    public void setSubmitAble() {
        File file;
        File file2;
        String trim = this.etName.getText().toString().trim();
        String trim2 = this.etIdCard.getText().toString().trim();
        String formatPhoneRemoveSpaces = StringUtils.formatPhoneRemoveSpaces(this.etPhone.getText().toString().trim());
        String trim3 = this.etCode.getText().toString().trim();
        String removeAllEmojis = EmojiParser.removeAllEmojis(trim);
        String removeAllEmojis2 = EmojiParser.removeAllEmojis(trim2);
        if (TextUtils.isEmpty(removeAllEmojis) || TextUtils.isEmpty(removeAllEmojis2) || TextUtils.isEmpty(formatPhoneRemoveSpaces) || TextUtils.isEmpty(trim3) || (file = this.upFrontFile) == null || !file.exists() || (file2 = this.upBackFile) == null || !file2.exists()) {
            this.tvSubmit.setEnabled(false);
        } else {
            this.tvSubmit.setEnabled(true);
        }
    }

    @Override // com.tomatolive.library.base.BaseView
    public void onResultError(int i) {
        LogEventUtils.uploadStartRealNameAuthentication("0");
        runOnUiThread(new $$Lambda$AnchorAuthActivity$YxqwtFwvV2p_hcotJLfiZQol9Q(this));
    }

    @Override // com.tomatolive.library.p400ui.view.iview.IAnchorAuthView
    public void onAuthSuccess() {
        runOnUiThread(new $$Lambda$AnchorAuthActivity$YxqwtFwvV2p_hcotJLfiZQol9Q(this));
        LogEventUtils.uploadStartRealNameAuthentication("1");
        showToast(C14375R.string.fq_submit_suc);
        FileUtils.delAllFile(this.parentImgPath);
        Intent intent = new Intent(this.mContext, AnchorAuthResultActivity.class);
        intent.putExtra(ConstantUtils.AUTH_TYPE, 0);
        startActivity(intent);
        finish();
    }

    @Override // com.tomatolive.library.p400ui.view.iview.IAnchorAuthView
    public void onUploadSuc(UploadFileEntity uploadFileEntity, boolean z) {
        if (z) {
            this.idCardFront = uploadFileEntity.getFilename();
            ((AnchorAuthPresenter) this.mPresenter).onUpload(this.upBackFile.getAbsolutePath(), false);
            return;
        }
        String trim = this.etName.getText().toString().trim();
        String trim2 = this.etIdCard.getText().toString().trim();
        String formatPhoneRemoveSpaces = StringUtils.formatPhoneRemoveSpaces(this.etPhone.getText().toString().trim());
        String trim3 = this.etCode.getText().toString().trim();
        ((AnchorAuthPresenter) this.mPresenter).onAnchorAuth(EmojiParser.removeAllEmojis(trim), EmojiParser.removeAllEmojis(trim2), formatPhoneRemoveSpaces, trim3, this.idCardFront, uploadFileEntity.getFilename(), this.countryCode);
    }

    @Override // com.tomatolive.library.p400ui.view.iview.IAnchorAuthView
    public void onUploadFail(boolean z) {
        showToast(C14375R.string.fq_pic_upload_fail);
        dismissDialog();
    }

    @Override // com.tomatolive.library.p400ui.view.iview.IAnchorAuthView
    public void onSendPhoneCodeSuccess() {
        sendPhoneCode();
        LogEventUtils.uploadGetCodeResult(StringUtils.formatPhoneRemoveSpaces(this.etPhone.getText().toString().trim()), 1);
    }

    @Override // com.tomatolive.library.p400ui.view.iview.IAnchorAuthView
    public void onSendPhoneCodeFail() {
        LogEventUtils.uploadGetCodeResult(StringUtils.formatPhoneRemoveSpaces(this.etPhone.getText().toString().trim()), 0);
    }

    @Override // com.tomatolive.library.p400ui.view.iview.IAnchorAuthView
    public void onCountryPhoneCodeSuccess(List<CountryCodeEntity> list) {
        if (list != null) {
            this.countryCodeList = list;
            showPhoneCountryCodeDialog(list);
        }
    }

    private void initTvCountryCodeDrawable(boolean z) {
        this.tvCountryCode.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, ContextCompat.getDrawable(this.mContext, z ? C14375R.C14377drawable.fq_ic_code_arrow_up : C14375R.C14377drawable.fq_ic_code_arrow_down), (Drawable) null);
    }

    private void showPhoneCountryCodeDialog(List<CountryCodeEntity> list) {
        BottomDialogUtils.showPhoneCountryCodeDialog(this.mContext, list, new BottomDialogUtils.CountryCodeListener() { // from class: com.tomatolive.library.ui.activity.home.-$$Lambda$AnchorAuthActivity$AJlUFELmCTMs5MFSV0onCZ_qTEE
            @Override // com.tomatolive.library.p400ui.view.dialog.BottomDialogUtils.CountryCodeListener
            public final void onCountryCodeListener(CountryCodeEntity countryCodeEntity, int i) {
                AnchorAuthActivity.this.lambda$showPhoneCountryCodeDialog$5$AnchorAuthActivity(countryCodeEntity, i);
            }
        }).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.tomatolive.library.ui.activity.home.-$$Lambda$AnchorAuthActivity$Kv3o16KxhmUFr7T08XdtMz4H4IA
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                AnchorAuthActivity.this.lambda$showPhoneCountryCodeDialog$6$AnchorAuthActivity(dialogInterface);
            }
        });
    }

    public /* synthetic */ void lambda$showPhoneCountryCodeDialog$5$AnchorAuthActivity(CountryCodeEntity countryCodeEntity, int i) {
        this.countryCode = countryCodeEntity.countryCode;
        this.tvCountryCode.setText(String.format(getString(C14375R.string.fq_add), countryCodeEntity.countryCode));
    }

    public /* synthetic */ void lambda$showPhoneCountryCodeDialog$6$AnchorAuthActivity(DialogInterface dialogInterface) {
        initTvCountryCodeDrawable(false);
    }

    public void dismissDialog() {
        LoadingDialog loadingDialog = this.loadingDialog;
        if (loadingDialog != null && loadingDialog.isShowing()) {
            this.loadingDialog.dismiss();
        }
    }
}

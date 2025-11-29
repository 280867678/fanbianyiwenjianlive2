package com.slzhibo.library.ui.activity.shelf;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.TextView.OnEditorActionListener;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.UploadFileEntity;
import com.slzhibo.library.ui.activity.home.WebViewActivity;
import com.slzhibo.library.ui.presenter.HJProductAddPresenter;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.iview.IHJProductAddView;
import com.slzhibo.library.ui.view.widget.rxbinding2.widget.RxTextView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.ImageUploadManager;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.live.ProductVideoUploadManage;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Function4;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class HJProductAddActivity extends BaseActivity<HJProductAddPresenter> implements IHJProductAddView {
    private static final int REQUEST_CODE = 16;
    private final int MAX_DESC_NUM = 50;
    private final int MAX_NAME_NUM = 20;
    private CheckBox cbPromotion;
    private CheckBox cbProtocol;
    private CheckBox cbUpShelf;
    private String coverImg;
    private List<String> deleteProductItemIds;
    private EditText etProductDesc;
    private EditText etProductName;
    private EditText etProductPrice;
    private EditText etPromotionPrice;
    private ImageUploadManager imageUploadManager;
    private ImageView ivProductCover;
    private HJProductEntity productEntity = null;
    private TextView tvContentManage;
    private TextView tvContentManageTitle;
    private TextView tvDescNum;
    private TextView tvNameNum;
    private TextView tvPromotionPriceTips;
    private TextView tvPromotionPriceTitle;
    private TextView tvProtocol;
    private TextView tvSubmitModify;
    private List<String> upLoadIds;

    public void onResultError(int i) {
    }

    public void onSubmitProductFail() {
    }

    protected HJProductAddPresenter createPresenter() {
        return new HJProductAddPresenter(this.mContext, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_hj_activity_product_add;
    }

    public void initView(Bundle bundle) {
        setActivityTitle(R.string.fq_hj_live_product_manage);
        this.productEntity = (HJProductEntity) getIntent().getParcelableExtra(ConstantUtils.RESULT_ITEM);
        this.etProductName = (EditText) findViewById(R.id.et_product_name);
        this.etProductDesc = (EditText) findViewById(R.id.et_product_desc);
        this.etProductPrice = (EditText) findViewById(R.id.et_product_price);
        this.etPromotionPrice = (EditText) findViewById(R.id.et_promotion_price);
        this.tvNameNum = (TextView) findViewById(R.id.tv_name_num);
        this.tvDescNum = (TextView) findViewById(R.id.tv_desc_num);
        this.tvPromotionPriceTitle = (TextView) findViewById(R.id.tv_promotion_price_title);
        this.tvContentManageTitle = (TextView) findViewById(R.id.tv_content_manage_title);
        this.tvContentManage = (TextView) findViewById(R.id.tv_content_manage);
        this.tvSubmitModify = (TextView) findViewById(R.id.tv_submit_modify);
        this.cbPromotion = (CheckBox) findViewById(R.id.cb_promotion);
        this.cbUpShelf = (CheckBox) findViewById(R.id.cb_up_shelf);
        this.cbProtocol = (CheckBox) findViewById(R.id.cb_protocol);
        this.ivProductCover = (ImageView) findViewById(R.id.iv_product_cover);
        this.tvProtocol = (TextView) findViewById(R.id.tv_protocol);
        this.tvPromotionPriceTips = (TextView) findViewById(R.id.tv_promotion_price_tips);
        this.upLoadIds = new ArrayList();
        this.deleteProductItemIds = new ArrayList();
        this.tvProtocol.setText(Html.fromHtml(getString(R.string.fq_hj_product_manage_protocol)));
        this.cbProtocol.setChecked(SysConfigInfoManager.getInstance().isCheckedProductProtocol());
        this.imageUploadManager = new ImageUploadManager(this);
        bundle = this.productEntity;
        if (bundle != null) {
            this.coverImg = bundle.image;
            bundle = bundle.isPromotionFlag();
            this.etProductName.setText(this.productEntity.name);
            this.etProductDesc.setText(this.productEntity.description);
            this.etProductPrice.setText(AppUtils.formatDisplayPrice(this.productEntity.price, false));
            this.cbPromotion.setChecked(bundle);
            this.cbUpShelf.setChecked(this.productEntity.isPutAwayFlag());
            GlideUtils.loadRoundCornersImage(this.mContext, this.ivProductCover, this.productEntity.image, 6, R.drawable.fq_ic_hj_cover_default);
            ((HJProductAddPresenter) this.mPresenter).sendProductItemCountRequest(this.productEntity.id);
            updatePromotionPriceView(bundle);
            if (bundle != null) {
                this.etPromotionPrice.setText(AppUtils.formatDisplayPrice(this.productEntity.promotionPrice, false));
                return;
            } else {
                this.etPromotionPrice.setText("");
                return;
            }
        }
        updatePromotionPriceView(false);
        updateContentManageTitle(0);
    }

    public void initListener() {
        super.initListener();
        this.cbPromotion.setOnCheckedChangeListener(new OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                HJProductAddActivity.this.updatePromotionPriceView(z);
                if (z) {
                    compoundButton = HJProductAddActivity.this.etPromotionPrice.getText().toString().trim();
                    z = HJProductAddActivity.this.tvSubmitModify;
                    compoundButton = (HJProductAddActivity.this.isEnableSubmit() && TextUtils.isEmpty(compoundButton) == null) ? true : null;
                    z.setEnabled(compoundButton);
                    return;
                }
                HJProductAddActivity.this.tvSubmitModify.setEnabled(HJProductAddActivity.this.isEnableSubmit());
            }
        });
        this.cbProtocol.setOnCheckedChangeListener(new OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                SysConfigInfoManager.getInstance().setCheckedProductProtocol(z);
            }
        });
        RxTextView.textChanges(this.etProductName).map(new Function<CharSequence, Integer>() {
            public Integer apply(CharSequence charSequence) throws Exception {
                return Integer.valueOf(charSequence.toString().trim().length());
            }
        }).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Integer>() {
            public void accept(Integer num) {
                int intValue = num.intValue();
                if (num.intValue() <= null) {
                    intValue = 0;
                }
                num = HJProductAddActivity.this.tvNameNum;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(intValue);
                stringBuilder.append("/");
                stringBuilder.append(20);
                num.setText(stringBuilder.toString());
            }
        });
        RxTextView.textChanges(this.etProductDesc).map(new Function<CharSequence, Integer>() {
            public Integer apply(CharSequence charSequence) throws Exception {
                return Integer.valueOf(charSequence.toString().trim().length());
            }
        }).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Integer>() {
            public void accept(Integer num) {
                int intValue = num.intValue();
                if (num.intValue() <= null) {
                    intValue = 0;
                }
                num = HJProductAddActivity.this.tvDescNum;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(intValue);
                stringBuilder.append("/");
                stringBuilder.append(50);
                num.setText(stringBuilder.toString());
            }
        });
        this.etProductDesc.setOnEditorActionListener(new OnEditorActionListener() {
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return keyEvent.getKeyCode() == 66 ? true : null;
            }
        });
        Observable.combineLatest(RxTextView.textChanges(this.etProductName), RxTextView.textChanges(this.etProductDesc), RxTextView.textChanges(this.etProductPrice), RxTextView.textChanges(this.etPromotionPrice), new Function4<CharSequence, CharSequence, CharSequence, CharSequence, Boolean>() {
            public Boolean apply(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4) throws Exception {
                boolean z = false;
                charSequence = (TextUtils.isEmpty(charSequence.toString().trim()) == null && TextUtils.isEmpty(charSequence2.toString().trim()) == null && TextUtils.isEmpty(charSequence3) == null) ? true : null;
                charSequence2 = HJProductAddActivity.this.cbPromotion.isChecked() != null ? TextUtils.isEmpty(charSequence4) ^ 1 : true;
                if (!(charSequence == null || charSequence2 == null)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new Consumer<Boolean>() {
            public void accept(Boolean bool) throws Exception {
                HJProductAddActivity.this.tvSubmitModify.setEnabled(bool.booleanValue());
            }
        });
        this.ivProductCover.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                HJProductAddActivity.this.imageUploadManager.showTakePhotoDialog();
            }
        });
        this.tvSubmitModify.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (TextUtils.isEmpty(HJProductAddActivity.this.coverImg) != null) {
                    HJProductAddActivity.this.showToast(R.string.fq_hj_upload_img_tips);
                } else if (HJProductAddActivity.this.cbProtocol.isChecked() == null) {
                    HJProductAddActivity.this.showToast(R.string.fq_hj_product_manage_protocol_tips);
                } else {
                    view = HJProductAddActivity.this.getAddProductEntityParams();
                    if (NumberUtils.string2long(view.promotionPrice) > NumberUtils.string2long(view.price)) {
                        HJProductAddActivity.this.showToast(R.string.fq_hj_promotion_more_than_price_tips);
                        return;
                    }
                    if (HJProductAddActivity.this.productEntity == null) {
                        if (HJProductAddActivity.this.upLoadIds != null) {
                            if (!HJProductAddActivity.this.upLoadIds.isEmpty()) {
                                ((HJProductAddPresenter) HJProductAddActivity.this.mPresenter).sendSubmitProductRequest(view, HJProductAddActivity.this.upLoadIds);
                            }
                        }
                        HJProductAddActivity.this.showToast(R.string.fq_hj_add_product_content_empty_tips);
                        return;
                    }
                    ((HJProductAddPresenter) HJProductAddActivity.this.mPresenter).sendEditProductRequest(HJProductAddActivity.this.getEditProductEntityParams(), HJProductAddActivity.this.upLoadIds, HJProductAddActivity.this.deleteProductItemIds);
                }
            }
        });
        this.tvProtocol.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                view = new Intent(HJProductAddActivity.this.mContext, WebViewActivity.class);
                view.putExtra(ConstantUtils.WEB_VIEW_FROM_SERVICE, true);
                view.putExtra("url", ConstantUtils.APP_PARAM_PRODUCT_MANAGE_DESC);
                view.putExtra("title", HJProductAddActivity.this.getString(R.string.fq_hj_product_manage_protocol_title));
                HJProductAddActivity.this.mContext.startActivity(view);
            }
        });
        this.tvContentManage.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                view = HJProductAddActivity.this.productEntity != null ? true : null;
                String trim = HJProductAddActivity.this.etProductName.getText().toString().trim();
                Intent intent = new Intent(HJProductAddActivity.this, ProductContentActivity.class);
                String str = "";
                if (TextUtils.isEmpty(trim)) {
                    trim = str;
                }
                intent.putExtra(ConstantUtils.RESULT_ITEM, trim);
                if (HJProductAddActivity.this.productEntity != null) {
                    str = HJProductAddActivity.this.productEntity.id;
                }
                intent.putExtra(ConstantUtils.RESULT_ID, str);
                intent.putExtra(ConstantUtils.RESULT_ENTER_SOURCE, view);
                HJProductAddActivity.this.startActivityForResult(intent, 16);
            }
        });
    }

    private void updateContentManageTitle(int i) {
        this.tvContentManageTitle.setText(Html.fromHtml(getString(R.string.fq_hj_add_product_content_manage, new Object[]{String.valueOf(i)})));
    }

    private boolean isEnableSubmit() {
        return (TextUtils.isEmpty(this.etProductName.getText().toString().trim()) || TextUtils.isEmpty(this.etProductDesc.getText().toString().trim()) || TextUtils.isEmpty(this.etProductPrice.getText().toString().trim())) ? false : true;
    }

    private void updatePromotionPriceView(boolean z) {
        this.tvPromotionPriceTitle.setTextColor(ContextCompat.getColor(this.mContext, z ? R.color.fq_text_black : R.color.fq_text_gray));
        this.etPromotionPrice.setEnabled(z);
        int i = 8;
        this.tvPromotionPriceTips.setVisibility(z ? 8 : 0);
        EditText editText = this.etPromotionPrice;
        if (z) {
            i = 0;
        }
        editText.setVisibility(i);
    }

    private HJProductEntity getAddProductEntityParams() {
        HJProductEntity hJProductEntity = new HJProductEntity();
        hJProductEntity.name = this.etProductName.getText().toString().trim();
        hJProductEntity.description = this.etProductDesc.getText().toString().trim();
        hJProductEntity.price = formatPrice(this.etProductPrice.getText().toString().trim());
        String str = "1";
        String str2 = "0";
        hJProductEntity.isPromotion = this.cbPromotion.isChecked() ? str : str2;
        hJProductEntity.promotionPrice = formatPrice(this.etPromotionPrice.getText().toString().trim());
        if (!this.cbUpShelf.isChecked()) {
            str = str2;
        }
        hJProductEntity.isPutAway = str;
        hJProductEntity.image = this.coverImg;
        return hJProductEntity;
    }

    private HJProductEntity getEditProductEntityParams() {
        HJProductEntity addProductEntityParams = getAddProductEntityParams();
        addProductEntityParams.id = this.productEntity.id;
        return addProductEntityParams;
    }

    private String formatPrice(String str) {
        return AppUtils.formatPriceByCent(str);
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i == 16) {
                this.upLoadIds = ProductVideoUploadManage.getInstance().getUploadIds();
                this.deleteProductItemIds = ProductVideoUploadManage.getInstance().getDeleteIds();
                i = this.upLoadIds.size();
                if (i > 0) {
                    this.tvContentManage.setText(getString(R.string.fq_hj_current_add_count, new Object[]{String.valueOf(i)}));
                }
                if (i == 0) {
                    this.tvContentManage.setHint(R.string.fq_hj_add_manage_content);
                    this.tvContentManage.setText("");
                }
            } else if (i == 69) {
                this.imageUploadManager.imageCropSuccessCallback(new ResultCallBack<File>() {
                    public void onError(int i, String str) {
                    }

                    public void onSuccess(File file) {
                        GlideUtils.loadRoundCornersImage(HJProductAddActivity.this.mContext, HJProductAddActivity.this.ivProductCover, file, 6);
                        ((HJProductAddPresenter) HJProductAddActivity.this.mPresenter).sendUploadCoverImgRequest(file.getAbsolutePath());
                    }
                });
            } else if (i == ConstantUtils.REQUEST_CAMERA) {
                this.imageUploadManager.onCameraActivityResult();
            } else if (i == 909) {
                this.imageUploadManager.onAlbumActivityResult(intent);
            }
        }
    }

    public void onDestroy() {
        super.onDestroy();
        this.imageUploadManager.deleteTempImage();
    }

    public void onSubmitProductSuccess() {
        ProductVideoUploadManage.getInstance().clearSaveList();
        showToast(R.string.fq_submit_suc);
        setResult(-1);
        finish();
    }

    public void onUploadCoverImgSuccess(UploadFileEntity uploadFileEntity) {
        if (uploadFileEntity == null) {
            showToast(R.string.fq_pic_upload_fail);
        } else {
            this.coverImg = uploadFileEntity.getFilename();
        }
    }

    public void onUploadCoverImgFail() {
        showToast(R.string.fq_pic_upload_fail);
    }

    public void onProductItemCountSuccess(int i) {
        updateContentManageTitle(i);
    }

    public void onBackPressed() {
        if (isShowBackTipsDialog()) {
            SureCancelDialog.newInstance(null, this.mContext.getString(R.string.fq_hj_product_change_back_tips), this.mContext.getString(R.string.fq_btn_cancel), this.mContext.getString(R.string.fq_btn_confirm), R.color.fq_text_black, true, null, new OnClickListener() {
                public void onClick(View view) {
                    ProductVideoUploadManage.getInstance().clearSaveList();
                    super.onBackPressed();
                }
            }).show(getSupportFragmentManager());
            return;
        }
        ProductVideoUploadManage.getInstance().clearSaveList();
        super.onBackPressed();
    }

    private boolean isShowBackTipsDialog() {
        CharSequence trim = this.etProductName.getText().toString().trim();
        CharSequence trim2 = this.etProductDesc.getText().toString().trim();
        CharSequence trim3 = this.etProductPrice.getText().toString().trim();
        CharSequence trim4 = this.etPromotionPrice.getText().toString().trim();
        List list = this.upLoadIds;
        boolean z = true;
        Object obj = (list == null || list.isEmpty()) ? null : 1;
        if (this.productEntity == null) {
            if (TextUtils.isEmpty(trim) && TextUtils.isEmpty(trim2) && TextUtils.isEmpty(trim3) && TextUtils.isEmpty(trim4) && !this.cbPromotion.isChecked() && !this.cbUpShelf.isChecked() && TextUtils.isEmpty(this.coverImg)) {
                if (obj == null) {
                    z = false;
                }
            }
            return z;
        }
        CharSequence charSequence = "1";
        String str = "0";
        trim4 = this.cbPromotion.isChecked() ? charSequence : str;
        if (!this.cbUpShelf.isChecked()) {
            charSequence = str;
        }
        CharSequence formatDisplayPrice = AppUtils.formatDisplayPrice(this.productEntity.price, false);
        AppUtils.formatDisplayPrice(this.productEntity.promotionPrice, false);
        if (TextUtils.equals(trim, this.productEntity.name) && TextUtils.equals(trim2, this.productEntity.description) && TextUtils.equals(trim3, formatDisplayPrice) && TextUtils.equals(trim4, this.productEntity.isPromotion) && TextUtils.equals(r7, this.productEntity.isPutAway) && TextUtils.equals(this.coverImg, this.productEntity.image)) {
            if (obj == null) {
                z = false;
            }
        }
        return z;
    }
}

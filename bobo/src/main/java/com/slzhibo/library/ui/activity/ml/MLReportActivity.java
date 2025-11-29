package com.slzhibo.library.ui.activity.ml;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.UploadFileEntity;
import com.slzhibo.library.ui.adapter.MLReportAdapter;
import com.slzhibo.library.ui.adapter.MLReportImgUploadAdapter;
import com.slzhibo.library.ui.presenter.MLReportPresenter;
import com.slzhibo.library.ui.view.dialog.alert.WarnDialog;
import com.slzhibo.library.ui.view.divider.RVDividerGridCommon;
import com.slzhibo.library.ui.view.iview.IMLReportView;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.ImageUploadManager;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class MLReportActivity extends BaseActivity<MLReportPresenter> implements IMLReportView {
    private String anchorId;
    private EditText etDesc;
    private ImageUploadManager imageUploadManager;
    private MLReportAdapter reportAdapter;
    private String reportType = "1";
    private RecyclerView rvReportType;
    private RecyclerView rvUploadImg;
    private MLReportImgUploadAdapter uploadAdapter;

    @Override // com.slzhibo.library.ui.view.iview.IMLReportView
    public void onReportFail() {
    }

    @Override // com.slzhibo.library.base.BaseView
    public void onResultError(int i) {
    }

    @Override // com.slzhibo.library.ui.view.iview.IMLReportView
    public void onUploadImgFail() {
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public MLReportPresenter createPresenter() {
        return new MLReportPresenter(this.mContext, this);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public int getLayoutId() {
        return R.layout.fq_ml_activity_report;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initImmersionBar() {
        super.initImmersionBar();
        this.mImmersionBar.keyboardEnable(true).init();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.anchorId = getIntent().getStringExtra(ConstantUtils.RESULT_ID);
        setActivityRightTitle("", getString(R.string.fq_btn_submit), new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.ml.MLReportActivity.AnonymousClass1 */

            public void onClick(View view) {
                ((MLReportPresenter) MLReportActivity.this.mPresenter).sendReportRequest(MLReportActivity.this.anchorId, MLReportActivity.this.reportType, MLReportActivity.this.getReportImage(), MLReportActivity.this.etDesc.getText().toString().trim());
            }
        });
        this.rvReportType = (RecyclerView) findViewById(R.id.rv_content);
        this.rvUploadImg = (RecyclerView) findViewById(R.id.rv_upload_img);
        this.etDesc = (EditText) findViewById(R.id.et_desc);
        this.imageUploadManager = new ImageUploadManager(this);
        initReportAdapter();
        initUploadAdapter();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        this.reportAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.ui.activity.ml.MLReportActivity.AnonymousClass2 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i);
                if (menuEntity != null) {
                    MLReportActivity.this.reportType = menuEntity.menuID;
                    MLReportActivity.this.reportAdapter.setSelectedPosition(i);
                }
            }
        });
        this.uploadAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.ui.activity.ml.MLReportActivity.AnonymousClass3 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                if (i != 0) {
                    return;
                }
                if (MLReportActivity.this.isUploadMaxImg()) {
                    MLReportActivity.this.showToast(R.string.fq_ml_report_img_max_upload_tips);
                } else {
                    MLReportActivity.this.imageUploadManager.showTakePhotoDialog();
                }
            }
        });
        this.uploadAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() {
            /* class com.slzhibo.library.ui.activity.ml.MLReportActivity.AnonymousClass4 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                if (view.getId() == R.id.iv_delete) {
                    baseQuickAdapter.remove(i);
                }
            }
        });
    }

    /* access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i == 69) {
                this.imageUploadManager.imageCropSuccessCallback(new ResultCallBack<File>() {
                    /* class com.slzhibo.library.ui.activity.ml.MLReportActivity.AnonymousClass5 */

                    @Override // com.slzhibo.library.http.ResultCallBack
                    public void onError(int i, String str) {
                    }

                    public void onSuccess(File file) {
                        ((MLReportPresenter) MLReportActivity.this.mPresenter).sendUploadImgRequest(file);
                    }
                });
            } else if (i == 908) {
                this.imageUploadManager.onCameraActivityResult();
            } else if (i == 909) {
                this.imageUploadManager.onAlbumActivityResult(intent);
            }
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, com.slzhibo.library.base.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity
    public void onDestroy() {
        super.onDestroy();
        this.imageUploadManager.deleteTempImage();
    }

    private void initReportAdapter() {
        this.rvReportType.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.reportAdapter = new MLReportAdapter(R.layout.fq_ml_item_list_report);
        this.rvReportType.setAdapter(this.reportAdapter);
        this.reportAdapter.bindToRecyclerView(this.rvReportType);
        this.reportAdapter.setNewData(getReportList());
        this.reportAdapter.setSelectedPosition(0);
    }

    private void initUploadAdapter() {
        this.rvUploadImg.setLayoutManager(new GridLayoutManager(this.mContext, 4));
        this.uploadAdapter = new MLReportImgUploadAdapter(R.layout.fq_ml_item_grid_report_upload_view);
        this.rvUploadImg.addItemDecoration(new RVDividerGridCommon(4, ConvertUtils.dp2px(12.0f), false));
        this.rvUploadImg.setAdapter(this.uploadAdapter);
        this.uploadAdapter.bindToRecyclerView(this.rvUploadImg);
        LabelEntity labelEntity = new LabelEntity();
        labelEntity.id = "addImg";
        this.uploadAdapter.addData(labelEntity);
    }

    private List<MenuEntity> getReportList() {
        ArrayList arrayList = new ArrayList();
        String[] stringArray = getResources().getStringArray(R.array.fq_ml_report_key);
        String[] stringArray2 = getResources().getStringArray(R.array.fq_ml_report_content);
        for (int i = 0; i < stringArray.length; i++) {
            MenuEntity menuEntity = new MenuEntity();
            menuEntity.menuID = stringArray[i];
            menuEntity.menuTitle = stringArray2[i];
            arrayList.add(menuEntity);
        }
        return arrayList;
    }

    @Override // com.slzhibo.library.ui.view.iview.IMLReportView
    public void onUploadImgSuccess(UploadFileEntity uploadFileEntity) {
        LabelEntity labelEntity = new LabelEntity();
        labelEntity.id = null;
        labelEntity.img = uploadFileEntity.getFilename();
        this.uploadAdapter.addData(labelEntity);
    }

    public /* synthetic */ void lambda$onReportSuccess$0$MLReportActivity(View view) {
        finish();
    }

    @Override // com.slzhibo.library.ui.view.iview.IMLReportView
    public void onReportSuccess() {
        WarnDialog.newInstance(WarnDialog.REPORT_ML_TIP, new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.ml.$$Lambda$MLReportActivity$zC6uwgdcUmz7aNGtNxBHxxc */

            public final void onClick(View view) {
                MLReportActivity.this.lambda$onReportSuccess$0$MLReportActivity(view);
            }
        }).show(getSupportFragmentManager());
    }

    private String getReportType() {
        List<MenuEntity> data = this.reportAdapter.getData();
        ArrayList arrayList = new ArrayList();
        for (MenuEntity menuEntity : data) {
            if (menuEntity.isSelected) {
                arrayList.add(menuEntity.menuID);
            }
        }
        return StringUtils.getCommaSpliceStrByList(arrayList);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private String getReportImage() {
        List<LabelEntity> data = this.uploadAdapter.getData();
        ArrayList arrayList = new ArrayList();
        for (LabelEntity labelEntity : data) {
            if (TextUtils.isEmpty(labelEntity.id)) {
                arrayList.add(labelEntity.img);
            }
        }
        return StringUtils.getCommaSpliceStrByList(arrayList);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private boolean isUploadMaxImg() {
        return this.uploadAdapter.getData().size() - 1 >= 9;
    }
}

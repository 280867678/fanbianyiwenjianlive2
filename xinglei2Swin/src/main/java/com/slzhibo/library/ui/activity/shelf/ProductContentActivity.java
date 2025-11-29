package com.slzhibo.library.ui.activity.shelf;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferListener;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkLossHandler;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferState;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.SPUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.model.HJProductKeyEntity;
import com.slzhibo.library.model.UploadFileEntity;
import com.slzhibo.library.ui.adapter.HJProductContentAdapter;
import com.slzhibo.library.ui.presenter.ProductContentPresenter;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.iview.IProductContentView;
import com.slzhibo.library.ui.view.widget.luban.Luban;
import com.slzhibo.library.ui.view.widget.luban.OnCompressListener;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.MediaGridInset;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.RxViewUtils;
import com.slzhibo.library.utils.UriUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.ProductImageUploadManage;
import com.slzhibo.library.utils.live.ProductVideoUploadManage;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.live.UploadAmazonUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ProductContentActivity extends BaseActivity<ProductContentPresenter> implements IProductContentView {
    private static final int UPLOAD_REQUEST_CODE = 100;
    private HJProductContentAdapter adapter;
    private List<HJProductContentEntity> allProductContentList;
    private RelativeLayout allSelectRoot;
    private boolean isEdit = false;
    private boolean isMLModel = false;
    private boolean isModifyMode = false;
    private ImageView ivAllSelectIcon;
    private TransferListener listener;
    private SmartRefreshLayout mSmartRefreshLayout;
    private List<HJProductContentEntity> orderList = new ArrayList();
    private String productId;
    private String productName;
    private RecyclerView recyclerView;
    private List<HJProductContentEntity> selectDelList = new ArrayList();
    private TransferNetworkLossHandler transferNetworkLossHandler;
    private TextView tvDelCount;
    private TextView tvProductName;
    private TextView tvSubmit;
    private UploadAmazonUtils uploadAmazonUtils;

    /* renamed from: com.slzhibo.library.ui.activity.shelf.ProductContentActivity$8 */
    static /* synthetic */ class AnonymousClass8 {
        static final /* synthetic */ int[] $SwitchMap$com$amazonaws$mobileconnectors$s3$transferutility$TransferState = new int[TransferState.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = com.amazonaws.mobileconnectors.s3.transferutility.TransferState.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$amazonaws$mobileconnectors$s3$transferutility$TransferState = r0;
            r0 = $SwitchMap$com$amazonaws$mobileconnectors$s3$transferutility$TransferState;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = com.amazonaws.mobileconnectors.s3.transferutility.TransferState.FAILED;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$com$amazonaws$mobileconnectors$s3$transferutility$TransferState;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = com.amazonaws.mobileconnectors.s3.transferutility.TransferState.COMPLETED;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$com$amazonaws$mobileconnectors$s3$transferutility$TransferState;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = com.amazonaws.mobileconnectors.s3.transferutility.TransferState.IN_PROGRESS;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.activity.shelf.ProductContentActivity.8.<clinit>():void");
        }
    }

    public void onProductKeyFail() {
    }

    public void onResultError(int i) {
    }

    protected ProductContentPresenter createPresenter() {
        return new ProductContentPresenter(this.mContext, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_hj_activity_product_content;
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.transferNetworkLossHandler = TransferNetworkLossHandler.getInstance(getApplicationContext());
        registerReceiver(this.transferNetworkLossHandler, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver(this.transferNetworkLossHandler);
    }

    public void initView(Bundle bundle) {
        this.productName = getIntent().getStringExtra(ConstantUtils.RESULT_ITEM);
        this.productId = getIntent().getStringExtra(ConstantUtils.RESULT_ID);
        int i = 0;
        this.isModifyMode = getIntent().getBooleanExtra(ConstantUtils.RESULT_ENTER_SOURCE, false);
        this.isMLModel = getIntent().getBooleanExtra(ConstantUtils.RESULT_FLAG, false);
        setActivityRightTitle(getActivityTitle(), getString(R.string.fq_hj_deal), new -$$Lambda$ProductContentActivity$5TW2WU6SIGuAkC643UV9snUqK6Q());
        this.tvProductName = (TextView) findViewById(R.id.tv_product_name);
        this.recyclerView = (RecyclerView) findViewById(R.id.rv_pic);
        this.allSelectRoot = (RelativeLayout) findViewById(R.id.rl_all_select);
        this.ivAllSelectIcon = (ImageView) findViewById(R.id.iv_all_select);
        this.tvDelCount = (TextView) findViewById(R.id.tv_del_count);
        this.tvSubmit = (TextView) findViewById(R.id.tv_submit);
        bundle = this.tvSubmit;
        if (!this.isMLModel || !this.isModifyMode) {
            i = 4;
        }
        bundle.setVisibility(i);
        initAdapter();
    }

    public /* synthetic */ void lambda$initView$0$ProductContentActivity(View view) {
        view = getProductListSize();
        if (this.isEdit || view > null) {
            this.isEdit ^= 1;
            updateEditStatusView(this.isEdit);
        }
    }

    public void initData() {
        this.allProductContentList = new ArrayList();
        this.allProductContentList.add(new HJProductContentEntity(true));
        setUploadTitleTips(getProductListSize());
        this.uploadAmazonUtils = new UploadAmazonUtils(this);
        if (this.isModifyMode) {
            ((ProductContentPresenter) this.mPresenter).getOnLineProductList(this.productId, isImgUploadModeFlag(), this.pageNum, true);
        } else {
            this.mSmartRefreshLayout.finishLoadMoreWithNoMoreData();
        }
        Object saveList = getSaveList();
        this.orderList.addAll(saveList);
        if (saveList.size() > 0) {
            this.allProductContentList.addAll(1, saveList);
        }
        saveList.clear();
        this.adapter.setNewData(this.allProductContentList);
        if (isVideoUploadModeFlag()) {
            ((ProductContentPresenter) this.mPresenter).getProductKey();
        }
    }

    public void initListener() {
        super.initListener();
        this.uploadAmazonUtils.setUpdateKeyListener(new -$$Lambda$ProductContentActivity$HRE15NtQIdBuv9Zyx66xmaK-m1M());
        this.mSmartRefreshLayout.setOnLoadMoreListener(new OnLoadMoreListener() {
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                refreshLayout = ProductContentActivity.this;
                refreshLayout.pageNum++;
                ((ProductContentPresenter) refreshLayout.mPresenter).getOnLineProductList(ProductContentActivity.this.productId, ProductContentActivity.this.isImgUploadModeFlag(), ProductContentActivity.this.pageNum, false);
            }
        });
        this.listener = new TransferListener() {
            public void onStateChanged(int i, TransferState transferState) {
                i = ProductContentActivity.this.uploadAmazonUtils.getEntityById(i);
                if (i != 0) {
                    transferState = AnonymousClass8.$SwitchMap$com$amazonaws$mobileconnectors$s3$transferutility$TransferState[transferState.ordinal()];
                    if (transferState == 1) {
                        i.uploadStatus = 8;
                    } else if (transferState != 2) {
                        if (transferState == 3) {
                            i.uploadStatus = 6;
                        }
                    } else if (i.hasUploadS3CompleteBoolean() == null) {
                        i.uploadStatus = 9;
                        i.hasUploadS3Complete = true;
                        ((ProductContentPresenter) ProductContentActivity.this.mPresenter).uploadComplete(i);
                    }
                    ProductContentActivity.this.adapterNotifyItemChanged(i);
                }
            }

            public void onProgressChanged(int i, long j, long j2) {
                j = (double) j;
                Double.isNaN(j);
                j *= 4636737291354636288L;
                j2 = (double) j2;
                Double.isNaN(j2);
                j = (int) (j / j2);
                i = ProductContentActivity.this.uploadAmazonUtils.getEntityById(i);
                if (i != 0) {
                    i.progress = (float) j;
                    if (i.uploadStatus == 8) {
                        i.uploadStatus = 6;
                    }
                    ProductContentActivity.this.adapterNotifyItemChanged(i);
                }
            }

            public void onError(int i, Exception exception) {
                i = ProductContentActivity.this.uploadAmazonUtils.getEntityById(i);
                if (i != 0) {
                    i.uploadStatus = 8;
                    ProductContentActivity.this.adapterNotifyItemChanged(i);
                }
            }
        };
        this.ivAllSelectIcon.setOnClickListener(new -$$Lambda$ProductContentActivity$alkaKR0pcIw89JlfE3u02dU9cBs());
        this.adapter.setOnItemClickListener(new -$$Lambda$ProductContentActivity$6m-suZ8tFWH0LleImysC6el2mg8());
        this.adapter.setOnItemChildClickListener(new -$$Lambda$ProductContentActivity$KTpEJTV_mKYfFkPVn_Cqd7Ujda4());
        this.tvDelCount.setOnClickListener(new -$$Lambda$ProductContentActivity$mnBcUN7f6jvQ5Pc98Gsq7f71BEg());
        RxViewUtils.getInstance().throttleFirst(this.tvSubmit, 500, new -$$Lambda$ProductContentActivity$03-p_65vPYMtyIT0ot8DrULRlmE());
    }

    public /* synthetic */ void lambda$initListener$1$ProductContentActivity(HJProductContentEntity hJProductContentEntity) {
        hJProductContentEntity.uploadStatus = 8;
        adapterNotifyItemChanged(hJProductContentEntity);
    }

    public /* synthetic */ void lambda$initListener$2$ProductContentActivity(View view) {
        view.setSelected(view.isSelected() ^ true);
        this.ivAllSelectIcon.setImageResource(view.isSelected() ? R.drawable.fq_hj_icon_manage_selected : R.drawable.fq_hj_icon_manage_frame_gray);
        this.adapter.setSelectStatus(view.isSelected() ? 1 : 2);
        this.selectDelList.clear();
        if (view.isSelected() != null) {
            this.selectDelList.addAll(this.adapter.getData());
        }
        this.tvDelCount.setText(getString(R.string.fq_hj_del_count, new Object[]{Integer.valueOf(this.selectDelList.size())}));
        this.adapter.setSelectList(this.selectDelList);
        this.adapter.notifyDataSetChanged();
    }

    public /* synthetic */ void lambda$initListener$3$ProductContentActivity(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        HJProductContentEntity hJProductContentEntity = (HJProductContentEntity) baseQuickAdapter.getItem(i);
        if (this.isEdit != null) {
            this.adapter.setSelectStatus(0);
            if (hJProductContentEntity.isSelect() != null) {
                hJProductContentEntity.selectStatus = 0;
                this.selectDelList.remove(hJProductContentEntity);
                this.ivAllSelectIcon.setSelected(false);
                this.ivAllSelectIcon.setImageResource(R.drawable.fq_hj_icon_manage_frame_gray);
            } else {
                hJProductContentEntity.selectStatus = 1;
                this.selectDelList.add(hJProductContentEntity);
                if (this.selectDelList.size() == this.adapter.getData().size()) {
                    this.ivAllSelectIcon.setSelected(true);
                    this.ivAllSelectIcon.setImageResource(R.drawable.fq_hj_icon_manage_selected);
                }
            }
            this.adapter.setSelectList(this.selectDelList);
            this.adapter.notifyDataSetChanged();
            this.tvDelCount.setText(getString(R.string.fq_hj_del_count, new Object[]{Integer.valueOf(this.selectDelList.size())}));
        } else if (i == 0) {
            baseQuickAdapter = new Intent(this.mContext, ProductContentUploadActivity.class);
            baseQuickAdapter.putExtra(ConstantUtils.RESULT_ENTER_SOURCE, isImgUploadModeFlag());
            baseQuickAdapter.putExtra(ConstantUtils.RESULT_FLAG, this.isMLModel);
            baseQuickAdapter.putExtra(ConstantUtils.RESULT_COUNT, getMaxUploadCount());
            startActivityForResult(baseQuickAdapter, 100);
        } else {
            view = hJProductContentEntity.getUploadStatus();
            if (view != 24) {
                switch (view) {
                    case 3:
                        hJProductContentEntity.uploadStatus = 4;
                        break;
                    case 4:
                        if (hJProductContentEntity.isPreUpLoadSucBoolean() == null) {
                            hJProductContentEntity.uploadStatus = 3;
                            break;
                        }
                        hJProductContentEntity.uploadStatus = 6;
                        this.uploadAmazonUtils.beginUpload(UriUtils.uri2File(hJProductContentEntity.getUri()), hJProductContentEntity, this.listener);
                        break;
                    case 5:
                        hJProductContentEntity.uploadStatus = 3;
                        ((ProductContentPresenter) this.mPresenter).preUpload(hJProductContentEntity);
                        break;
                    case 6:
                        hJProductContentEntity.uploadStatus = 7;
                        this.uploadAmazonUtils.pauseTask(hJProductContentEntity.s3TaskId);
                        break;
                    case 7:
                    case 8:
                        hJProductContentEntity.uploadStatus = 6;
                        this.uploadAmazonUtils.resumeTask(hJProductContentEntity.s3TaskId, this.listener);
                        break;
                    case 9:
                    case 11:
                        break;
                    case 10:
                        showToast(R.string.fq_hj_file_upload_retry_tips);
                        ((ProductContentPresenter) this.mPresenter).uploadComplete(hJProductContentEntity);
                        break;
                    case 12:
                    case 13:
                        break;
                    default:
                        break;
                }
            }
            toVodPreviewPlayerActivity(hJProductContentEntity);
            this.adapter.notifyItemChanged(i);
        }
    }

    public /* synthetic */ void lambda$initListener$4$ProductContentActivity(BaseQuickAdapter baseQuickAdapter, View view, final int i) {
        if (view.getId() == R.id.iv_del) {
            final HJProductContentEntity hJProductContentEntity = (HJProductContentEntity) baseQuickAdapter.getItem(i);
            if (hJProductContentEntity != null) {
                if (hJProductContentEntity.isPreUpLoadFailBoolean() == null && hJProductContentEntity.isOnLineFileTranscodeFail() == null) {
                    if (hJProductContentEntity.isS3UpLoadFailBoolean() == null) {
                        if (!(this.isMLModel == null || this.isModifyMode == null)) {
                            if (isImgUploadModeFlag() != null && getProductListSize() <= 6) {
                                showToast(getString(R.string.fq_ml_upload_image_delete_tips, new Object[]{String.valueOf(6)}));
                                return;
                            } else if (isImgUploadModeFlag() == null && getProductListSize() <= 2) {
                                showToast(getString(R.string.fq_ml_upload_video_delete_tips, new Object[]{String.valueOf(2)}));
                                return;
                            }
                        }
                        SureCancelDialog.newInstance(null, getSelectDeleteTips(), getString(R.string.fq_btn_confirm), new OnClickListener() {
                            public void onClick(View view) {
                                ProductContentActivity.this.deleteSingleTask(hJProductContentEntity, i);
                            }
                        }).show(getSupportFragmentManager());
                    }
                }
                deleteSingleTask(hJProductContentEntity, i);
            }
        }
    }

    public /* synthetic */ void lambda$initListener$5$ProductContentActivity(View view) {
        if (this.selectDelList.size() != null) {
            if (this.ivAllSelectIcon.isSelected() == null) {
                view = this.allProductContentList.size();
                if (this.isMLModel && this.isModifyMode) {
                    if (isImgUploadModeFlag() && view <= 6) {
                        showToast(getString(R.string.fq_ml_upload_image_delete_tips, new Object[]{String.valueOf(6)}));
                        return;
                    } else if (!isImgUploadModeFlag() && view <= 2) {
                        showToast(getString(R.string.fq_ml_upload_video_delete_tips, new Object[]{String.valueOf(2)}));
                        return;
                    }
                }
            }
            SureCancelDialog.newInstance(getSelectDeleteTips(), new OnClickListener() {
                public void onClick(View view) {
                    Observable.just(ProductContentActivity.this.selectDelList).flatMap(new Function<List<HJProductContentEntity>, ObservableSource<List<HJProductContentEntity>>>() {
                        public ObservableSource<List<HJProductContentEntity>> apply(List<HJProductContentEntity> list) throws Exception {
                            for (HJProductContentEntity access$1700 : list) {
                                ProductContentActivity.this.delUploadTask(access$1700);
                            }
                            return Observable.just(list);
                        }
                    }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<List<HJProductContentEntity>>() {
                        public void accept(List<HJProductContentEntity> list) {
                            ProductContentActivity.this.allProductContentList.removeAll(list);
                            ProductContentActivity.this.isEdit = false;
                            ProductContentActivity.this.updateEditStatusView(false);
                        }
                    });
                }
            }).show(getSupportFragmentManager());
        }
    }

    public /* synthetic */ void lambda$initListener$6$ProductContentActivity(Object obj) {
        if (isImgUploadModeFlag() == null) {
            if (this.allProductContentList != null) {
                if (getProductListSize() < 2) {
                }
            }
            obj = this.allProductContentList == null ? null : getProductListSize();
            showToast(this.mContext.getString(R.string.fq_ml_upload_video_error_tips, new Object[]{String.valueOf(2), String.valueOf(obj), String.valueOf(2)}));
            return;
        } else if (this.allProductContentList == null || getProductListSize() < 6) {
            obj = this.allProductContentList == null ? null : getProductListSize();
            showToast(this.mContext.getString(R.string.fq_ml_upload_image_error_tips, new Object[]{String.valueOf(6), String.valueOf(obj), String.valueOf(6)}));
            return;
        }
        ((ProductContentPresenter) this.mPresenter).sendVideoImageListUpdateRequest(isImgUploadModeFlag(), getUploadIDList(), getDeleteIDList());
    }

    private void setUploadTitleTips(int i) {
        if (!this.isMLModel) {
            this.tvProductName.setText(getString(R.string.fq_hj_product_name_count, new Object[]{this.productName, Integer.valueOf(i)}));
        } else if (TextUtils.equals(this.productName, getString(R.string.fq_ml_auth_upload_img)) != 0) {
            this.tvProductName.setText(R.string.fq_ml_auth_upload_img_tips);
        } else {
            this.tvProductName.setText(R.string.fq_ml_auth_upload_video_tips);
        }
    }

    private List<HJProductContentEntity> getPreViewList() {
        List<HJProductContentEntity> arrayList = new ArrayList();
        for (HJProductContentEntity hJProductContentEntity : this.adapter.getData()) {
            if (isImgUploadModeFlag()) {
                if (hJProductContentEntity.getUploadStatus() == 24) {
                    arrayList.add(hJProductContentEntity);
                }
            } else if (hJProductContentEntity.isS3UploadSucBoolean() || hJProductContentEntity.isOnlineTranscodingSucBoolean()) {
                arrayList.add(hJProductContentEntity);
            }
        }
        return arrayList;
    }

    private void delUploadTask(HJProductContentEntity hJProductContentEntity) {
        if (isVideoUploadModeFlag()) {
            this.uploadAmazonUtils.delTask(hJProductContentEntity.s3TaskId);
        }
        if (this.orderList.contains(hJProductContentEntity)) {
            this.orderList.remove(hJProductContentEntity);
        }
        if (this.isModifyMode && !TextUtils.isEmpty(hJProductContentEntity.id)) {
            addDeleteId(hJProductContentEntity.id);
        }
    }

    private void initAdapter() {
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        this.adapter = new HJProductContentAdapter(R.layout.fq_hj_item_grid_product_content, isImgUploadModeFlag());
        ((SimpleItemAnimator) this.recyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 3));
        this.recyclerView.addItemDecoration(new MediaGridInset(3, ConvertUtils.dp2px(10.0f), true));
        this.recyclerView.setAdapter(this.adapter);
        this.adapter.bindToRecyclerView(this.recyclerView);
    }

    public void onBackPressed() {
        if (this.adapter.hasUploadStatus()) {
            SureCancelDialog.newInstance(null, getString(R.string.fq_hj_goOut), getString(R.string.fq_btn_confirm), getString(R.string.fq_btn_cancel), R.color.fq_text_black, new -$$Lambda$ProductContentActivity$ZUVPfsA_S7iWv7e05H_8rmxG3IE(), null).show(getSupportFragmentManager());
        } else {
            onReleaseAndFinish();
        }
    }

    public /* synthetic */ void lambda$onBackPressed$7$ProductContentActivity(View view) {
        clearSaveListAndFinish();
    }

    private void onReleaseAndFinish() {
        Object obj = 1;
        Object obj2 = (this.isMLModel && this.isModifyMode) ? 1 : null;
        if (getUploadIDList().isEmpty()) {
            if (getDeleteIDList().isEmpty()) {
                obj = null;
            }
        }
        if (obj2 == null || r1 == null) {
            UploadAmazonUtils uploadAmazonUtils = this.uploadAmazonUtils;
            if (uploadAmazonUtils != null) {
                uploadAmazonUtils.delAll();
            }
            ((ProductContentPresenter) this.mPresenter).clearCompositeDisposable();
            saveUploadIdsList();
            Intent intent = getIntent();
            intent.putExtra(ConstantUtils.RESULT_COUNT, getProductListSize());
            setResult(-1, intent);
            super.onBackPressed();
            return;
        }
        SureCancelDialog.newInstance(null, this.mContext.getString(R.string.fq_hj_product_change_back_tips), this.mContext.getString(R.string.fq_btn_cancel), this.mContext.getString(R.string.fq_btn_confirm), R.color.fq_text_black, true, null, new -$$Lambda$ProductContentActivity$gUxo2oh-TXALf8WZMIDoc8_-jwc()).show(getSupportFragmentManager());
    }

    public /* synthetic */ void lambda$onReleaseAndFinish$8$ProductContentActivity(View view) {
        clearSaveListAndFinish();
    }

    private void clearSaveListAndFinish() {
        UploadAmazonUtils uploadAmazonUtils = this.uploadAmazonUtils;
        if (uploadAmazonUtils != null) {
            uploadAmazonUtils.delAll();
        }
        ((ProductContentPresenter) this.mPresenter).clearCompositeDisposable();
        clearSaveList();
        super.onBackPressed();
    }

    protected void onActivityResult(int i, int i2, @Nullable Intent intent) {
        if (i2 == -1 && i == 100) {
            Observable.just(getUploadList()).flatMap(new Function<List<HJProductContentEntity>, ObservableSource<List<HJProductContentEntity>>>() {
                public ObservableSource<List<HJProductContentEntity>> apply(List<HJProductContentEntity> list) throws Exception {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        HJProductContentEntity hJProductContentEntity = (HJProductContentEntity) it.next();
                        for (HJProductContentEntity hJProductContentEntity2 : ProductContentActivity.this.allProductContentList) {
                            if (hJProductContentEntity.cursor_id == hJProductContentEntity2.cursor_id) {
                                it.remove();
                            }
                        }
                    }
                    int i = 0;
                    ProductContentActivity.this.orderList.addAll(0, list);
                    ProductContentActivity.this.allProductContentList.addAll(1, list);
                    while (i < list.size()) {
                        HJProductContentEntity hJProductContentEntity3 = (HJProductContentEntity) list.get(i);
                        if (ProductContentActivity.this.isImgUploadModeFlag()) {
                            hJProductContentEntity3.uploadStatus = 23;
                            ProductContentActivity.this.imageCropSuccessCallback(hJProductContentEntity3);
                        } else {
                            hJProductContentEntity3.uploadStatus = 3;
                            ((ProductContentPresenter) ProductContentActivity.this.mPresenter).preUpload(hJProductContentEntity3);
                        }
                        i++;
                    }
                    return Observable.just(list);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<List<HJProductContentEntity>>() {
                public void accept(List<HJProductContentEntity> list) throws Exception {
                    list = ProductContentActivity.this;
                    list.setUploadTitleTips(list.getProductListSize());
                    ProductContentActivity.this.adapter.notifyDataSetChanged();
                    ProductContentActivity.this.clearUploadPreviewList();
                }
            });
        }
    }

    public void onProductKeySuccess(HJProductKeyEntity hJProductKeyEntity) {
        this.uploadAmazonUtils.initTransferUtility(hJProductKeyEntity.accessKey, hJProductKeyEntity.secretKey, hJProductKeyEntity.endPoint);
        SPUtils.getInstance().put(ConstantUtils.S3_KEY_EXPIRE, hJProductKeyEntity.expiration);
        SPUtils.getInstance().put(ConstantUtils.S3_KEY_START_TIME, System.currentTimeMillis());
    }

    public void onPreUploadSuccess(HJProductContentEntity hJProductContentEntity, File file) {
        hJProductContentEntity.isPreUpLoadSuc = true;
        if (hJProductContentEntity.isFastUpload()) {
            hJProductContentEntity.uploadStatus = 9;
            hJProductContentEntity.hasUploadS3Complete = true;
            hJProductContentEntity.isUploadComplete = true;
            mlModelSaveUploadIdsList();
            adapterNotifyItemChanged(hJProductContentEntity);
        } else if (!hJProductContentEntity.isPreUpLoadPauseBoolean()) {
            hJProductContentEntity.uploadStatus = 6;
            this.uploadAmazonUtils.beginUpload(file, hJProductContentEntity, this.listener);
        }
    }

    public void onPreUploadFail(HJProductContentEntity hJProductContentEntity) {
        hJProductContentEntity.isPreUpLoadSuc = false;
        hJProductContentEntity.uploadStatus = 5;
        adapterNotifyItemChanged(hJProductContentEntity);
    }

    public void onLineListSuccess(List<HJProductContentEntity> list, boolean z, boolean z2) {
        this.allProductContentList.addAll(list);
        this.adapter.notifyDataSetChanged();
        setUploadTitleTips(getProductListSize());
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z, z2);
    }

    public void onLineListFail() {
        this.mSmartRefreshLayout.finishLoadMore();
    }

    public void onUploadComplete(HJProductContentEntity hJProductContentEntity) {
        mlModelSaveUploadIdsList();
        adapterNotifyItemChanged(hJProductContentEntity);
    }

    public void onUploadCompleteFail(HJProductContentEntity hJProductContentEntity) {
        adapterNotifyItemChanged(hJProductContentEntity);
    }

    public void onUploadImageComplete(HJProductContentEntity hJProductContentEntity, UploadFileEntity uploadFileEntity) {
        hJProductContentEntity.uploadId = uploadFileEntity.getFilename();
        hJProductContentEntity.imgUrl = uploadFileEntity.getFilename();
        hJProductContentEntity.isUploadComplete = true;
        hJProductContentEntity.uploadStatus = 24;
        adapterNotifyItemChanged(hJProductContentEntity);
        mlModelSaveUploadIdsList();
    }

    public void onUploadImageFail(HJProductContentEntity hJProductContentEntity) {
        hJProductContentEntity.uploadStatus = 25;
        adapterNotifyItemChanged(hJProductContentEntity);
    }

    public void onVideoImageListUpdateSuccess() {
        this.isModifyMode = false;
        showToast(R.string.fq_ml_edit_info_success_tips);
        clearSaveList();
        Intent intent = getIntent();
        intent.putExtra(ConstantUtils.RESULT_COUNT, getProductListSize());
        setResult(-1, intent);
        super.onBackPressed();
    }

    private void deleteSingleTask(HJProductContentEntity hJProductContentEntity, int i) {
        delUploadTask(hJProductContentEntity);
        this.adapter.remove(i);
        setUploadTitleTips(getProductListSize());
    }

    private void adapterNotifyItemChanged(HJProductContentEntity hJProductContentEntity) {
        if (hJProductContentEntity != null) {
            Adapter adapter = this.adapter;
            adapter.notifyItemChanged(adapter.getData().indexOf(hJProductContentEntity));
        }
    }

    private void updateEditStatusView(boolean z) {
        if (z) {
            this.allProductContentList.remove(0);
            this.adapter.setNewData(this.allProductContentList);
            this.adapter.setSelectStatus(2);
            this.adapter.setEdit(true);
            setActivityRightStr(getString(R.string.fq_hj_out_deal));
            z = this.allProductContentList.size();
            this.allSelectRoot.setVisibility(0);
        } else {
            this.allProductContentList.add(0, new HJProductContentEntity(true));
            this.adapter.setNewData(this.allProductContentList);
            this.adapter.setEdit(false);
            setActivityRightStr(getString(R.string.fq_hj_deal));
            z = getProductListSize();
            this.ivAllSelectIcon.setImageResource(R.drawable.fq_hj_icon_manage_frame_gray);
            this.allSelectRoot.setVisibility(8);
        }
        setUploadTitleTips(z);
        this.selectDelList.clear();
        this.tvDelCount.setText(getString(R.string.fq_hj_del_count, new Object[]{Integer.valueOf(0)}));
        this.adapter.notifyDataSetChanged();
    }

    private String getActivityTitle() {
        return this.isMLModel ? this.productName : getString(R.string.fq_hj_product_content);
    }

    private int getProductListSize() {
        return this.allProductContentList.size() - 1;
    }

    private boolean isImgUploadModeFlag() {
        return this.isMLModel ? TextUtils.equals(this.productName, getString(R.string.fq_ml_auth_upload_img)) : false;
    }

    private boolean isVideoUploadModeFlag() {
        if (this.isMLModel) {
            if (!TextUtils.equals(this.productName, getString(R.string.fq_ml_auth_upload_video))) {
                return false;
            }
        }
        return true;
    }

    private void imageCropSuccessCallback(final HJProductContentEntity hJProductContentEntity) {
        File uri2File = ((ProductContentPresenter) this.mPresenter).uri2File(hJProductContentEntity.getUri());
        if (uri2File != null) {
            if (uri2File.exists()) {
                try {
                    Luban.with(this.mContext).load(uri2File).ignoreBy(100).setCompressListener(new OnCompressListener() {
                        public void onStart() {
                        }

                        public void onSuccess(File file) {
                            ((ProductContentPresenter) ProductContentActivity.this.mPresenter).sendImageUploadRequest(file, hJProductContentEntity);
                        }

                        public void onError(Throwable th) {
                            ProductContentActivity.this.showToast(R.string.fq_pic_compress_fail);
                        }
                    }).launch();
                } catch (HJProductContentEntity hJProductContentEntity2) {
                    hJProductContentEntity2.printStackTrace();
                    showToast(R.string.fq_pic_compress_fail);
                }
                return;
            }
        }
        showToast(R.string.fq_pic_compress_fail);
    }

    private List<HJProductContentEntity> getUploadList() {
        if (isImgUploadModeFlag()) {
            return ProductImageUploadManage.getInstance().getUploadList();
        }
        return ProductVideoUploadManage.getInstance().getUploadList();
    }

    private List<String> getUploadIDList() {
        if (isImgUploadModeFlag()) {
            return ProductImageUploadManage.getInstance().getUploadIds();
        }
        return ProductVideoUploadManage.getInstance().getUploadIds();
    }

    private List<String> getDeleteIDList() {
        if (isImgUploadModeFlag()) {
            return ProductImageUploadManage.getInstance().getDeleteIds();
        }
        return ProductVideoUploadManage.getInstance().getDeleteIds();
    }

    private List<HJProductContentEntity> getSaveList() {
        if (isImgUploadModeFlag()) {
            return ProductImageUploadManage.getInstance().getSaveList();
        }
        return ProductVideoUploadManage.getInstance().getSaveList();
    }

    private void clearSaveList() {
        if (isImgUploadModeFlag()) {
            ProductImageUploadManage.getInstance().clearSaveList();
        } else {
            ProductVideoUploadManage.getInstance().clearSaveList();
        }
    }

    private void saveUploadIdsList() {
        if (isImgUploadModeFlag()) {
            ProductImageUploadManage.getInstance().setUploadIds(this.orderList);
            ProductImageUploadManage.getInstance().saveList(this.orderList);
            return;
        }
        ProductVideoUploadManage.getInstance().setUploadIds(this.orderList);
        ProductVideoUploadManage.getInstance().saveList(this.orderList);
    }

    private void clearUploadPreviewList() {
        if (isImgUploadModeFlag()) {
            ProductImageUploadManage.getInstance().clear();
        } else {
            ProductVideoUploadManage.getInstance().clear();
        }
    }

    private void addDeleteId(String str) {
        if (isImgUploadModeFlag()) {
            ProductImageUploadManage.getInstance().addDeleteId(str);
        } else {
            ProductVideoUploadManage.getInstance().addDeleteId(str);
        }
    }

    private void setPreviewList(List<HJProductContentEntity> list) {
        if (isImgUploadModeFlag()) {
            ProductImageUploadManage.getInstance().setPreviewList(list);
        } else {
            ProductVideoUploadManage.getInstance().setPreviewList(list);
        }
    }

    private int getMaxUploadCount() {
        int productListSize;
        if (isImgUploadModeFlag()) {
            productListSize = 9 - getProductListSize();
            if (productListSize < 0) {
                productListSize = 9;
            }
            return productListSize;
        }
        productListSize = 9 - getProductListSize();
        if (productListSize < 0) {
            productListSize = 9;
        }
        return productListSize;
    }

    private void toVodPreviewPlayerActivity(HJProductContentEntity hJProductContentEntity) {
        List preViewList = getPreViewList();
        setPreviewList(preViewList);
        Intent intent = new Intent(this.mContext, VodPreviewPlayerActivity.class);
        intent.putExtra(VodPreviewPlayerActivity.HIDE_INDEX, true);
        intent.putExtra(VodPreviewPlayerActivity.PARAM_POS, preViewList.indexOf(hJProductContentEntity));
        intent.putExtra(VodPreviewPlayerActivity.IS_ML_PREVIEW_MODE_TYPE, this.isMLModel);
        intent.putExtra(ConstantUtils.RESULT_FLAG, isImgUploadModeFlag());
        startActivity(intent);
    }

    private void mlModelSaveUploadIdsList() {
        if (this.isModifyMode && this.isMLModel) {
            saveUploadIdsList();
        }
    }

    private String getSelectDeleteTips() {
        if (!this.isMLModel) {
            return getString(R.string.fq_hj_del_product);
        }
        if (isImgUploadModeFlag()) {
            return getString(R.string.fq_ml_sure_select_img_delete_tips);
        }
        return getString(R.string.fq_ml_sure_select_video_delete_tips);
    }
}

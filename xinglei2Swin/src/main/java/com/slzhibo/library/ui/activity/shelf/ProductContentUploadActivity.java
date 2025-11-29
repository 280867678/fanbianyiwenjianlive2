package com.slzhibo.library.ui.activity.shelf;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore.Video.Media;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.ui.adapter.HJProductVideoAdapter;
import com.slzhibo.library.ui.adapter.HJProductVideoSelectDragAdapter;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.MediaGridInset;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;
import com.slzhibo.library.utils.adapter.callback.ItemDragAndSwipeCallback;
import com.slzhibo.library.utils.adapter.listener.OnItemDragListener;
import com.slzhibo.library.utils.live.ProductImageUploadManage;
import com.slzhibo.library.utils.live.ProductVideoUploadManage;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.permission.PermissionX;
import com.slzhibo.library.utils.permission.callback.RequestCallback;
import com.slzhibo.library.utils.picker.ImageSet;
import com.slzhibo.library.utils.picker.MediaItemsDataSource.MediaItemProvider;
import com.slzhibo.library.utils.picker.MimeType;
import com.slzhibo.library.utils.picker.VideoPicker;
import com.yanzhenjie.permission.Permission;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

public class ProductContentUploadActivity extends BaseActivity {
    private static final int PREVIEW_REQUEST_CODE = 1;
    private static final int UPLOAD_REQUEST_CODE = 0;
    private HJProductVideoAdapter adapter;
    private boolean isImgUploadMode = false;
    private boolean isMLModel = false;
    private int maxUploadCount = 9;
    private RecyclerView rvSelect;
    private RecyclerView rvVideo;
    private HJProductVideoSelectDragAdapter selectAdapter;
    private List<HJProductContentEntity> selectList = new ArrayList();
    private TextView tvPublish;
    private TextView tvPublishTip;
    private List<HJProductContentEntity> unSelectList = new ArrayList();

    protected BasePresenter createPresenter() {
        return null;
    }

    protected int getLayoutId() {
        return R.layout.fq_hj_activity_product_content_upload;
    }

    public void initView(Bundle bundle) {
        this.isMLModel = getIntent().getBooleanExtra(ConstantUtils.RESULT_FLAG, false);
        this.isImgUploadMode = getIntent().getBooleanExtra(ConstantUtils.RESULT_ENTER_SOURCE, false);
        this.maxUploadCount = getIntent().getIntExtra(ConstantUtils.RESULT_COUNT, 9);
        setActivityTitle(R.drawable.fq_ic_title_close, "", getString(R.string.fq_hj_doc), new OnClickListener() {
            public void onClick(View view) {
                ProductContentUploadActivity.this.startActivityForResult(new Intent("android.intent.action.PICK", Media.EXTERNAL_CONTENT_URI), 0);
            }
        });
        this.tvPublish = (TextView) findViewById(R.id.tv_publish);
        this.tvPublishTip = (TextView) findViewById(R.id.tv_count_tips);
        this.rvVideo = (RecyclerView) findViewById(R.id.rv_video);
        this.rvSelect = (RecyclerView) findViewById(R.id.rv_select_list);
        initAdapter();
    }

    private void initAdapter() {
        this.adapter = new HJProductVideoAdapter(R.layout.fq_hj_item_grid_product_video, this.isImgUploadMode);
        ((SimpleItemAnimator) this.rvVideo.getItemAnimator()).setSupportsChangeAnimations(false);
        this.adapter.setHasStableIds(true);
        this.rvVideo.setLayoutManager(new GridLayoutManager(this.mContext, 3));
        this.rvVideo.addItemDecoration(new MediaGridInset(3, ConvertUtils.dp2px(10.0f), true));
        this.rvVideo.setAdapter(this.adapter);
        this.rvVideo.setHasFixedSize(true);
        this.adapter.bindToRecyclerView(this.rvVideo);
        this.adapter.setSelectList(this.selectList);
        this.selectAdapter = new HJProductVideoSelectDragAdapter(R.layout.fq_hj_item_product_video_select, this.selectList, this.isImgUploadMode);
        ((SimpleItemAnimator) this.rvSelect.getItemAnimator()).setSupportsChangeAnimations(false);
        this.rvSelect.setLayoutManager(new LinearLayoutManager(this.mContext, 0, false));
        this.rvSelect.setAdapter(this.selectAdapter);
        this.selectAdapter.bindToRecyclerView(this.rvSelect);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new ItemDragAndSwipeCallback(this.selectAdapter));
        itemTouchHelper.attachToRecyclerView(this.rvSelect);
        this.selectAdapter.enableDragItem(itemTouchHelper);
        this.selectAdapter.setOnItemDragListener(new OnItemDragListener() {
            public void onItemDragMoving(ViewHolder viewHolder, int i, ViewHolder viewHolder2, int i2) {
            }

            public void onItemDragStart(ViewHolder viewHolder, int i) {
            }

            public void onItemDragEnd(ViewHolder viewHolder, int i) {
                ProductContentUploadActivity.this.selectAdapter.notifyDataSetChanged();
                ProductContentUploadActivity.this.adapter.notifyDataSetChanged();
            }
        });
    }

    public void initData() {
        formatPublishStr();
        initPermission();
    }

    private void initPermission() {
        PermissionX.init(this).permissions(new String[]{Permission.WRITE_EXTERNAL_STORAGE}).request(new RequestCallback() {
            public void onResult(boolean z, List<String> list, List<String> list2) {
                if (z) {
                    z = ProductContentUploadActivity.this;
                    VideoPicker.provideAllMediaItems(z, z.isImgUploadMode != null ? MimeType.ofImage() : MimeType.ofVideo(), new MediaItemProvider() {
                        public void providerMediaItems(ArrayList<HJProductContentEntity> arrayList, ImageSet imageSet) {
                            if (ProductContentUploadActivity.this.isMLModel == null || ProductContentUploadActivity.this.isImgUploadMode != null) {
                                ProductContentUploadActivity.this.adapter.setNewData(arrayList);
                                ProductContentUploadActivity.this.unSelectList.addAll(arrayList);
                                return;
                            }
                            Observable.just(arrayList).flatMap(new Function<ArrayList<HJProductContentEntity>, ObservableSource<ArrayList<HJProductContentEntity>>>() {
                                public ObservableSource<ArrayList<HJProductContentEntity>> apply(ArrayList<HJProductContentEntity> arrayList) throws Exception {
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList = arrayList.iterator();
                                    while (arrayList.hasNext()) {
                                        HJProductContentEntity hJProductContentEntity = (HJProductContentEntity) arrayList.next();
                                        long j = hJProductContentEntity.duration / 1000;
                                        if (j <= 20 && j > 0) {
                                            arrayList2.add(hJProductContentEntity);
                                        }
                                    }
                                    return Observable.just(arrayList2);
                                }
                            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<ArrayList<HJProductContentEntity>>() {
                                public void accept(ArrayList<HJProductContentEntity> arrayList) {
                                    ProductContentUploadActivity.this.adapter.setNewData(arrayList);
                                    ProductContentUploadActivity.this.unSelectList.addAll(arrayList);
                                }
                            });
                        }
                    });
                    return;
                }
                ProductContentUploadActivity.this.showToast(R.string.fq_no_permission_write);
            }
        });
    }

    public void initListener() {
        super.initListener();
        this.adapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                HJProductContentEntity hJProductContentEntity = (HJProductContentEntity) baseQuickAdapter.getItem(i);
                if (hJProductContentEntity != null) {
                    view = new Intent(ProductContentUploadActivity.this.mContext, VodPreviewPlayerActivity.class);
                    if (hJProductContentEntity.isSelect() != 0) {
                        i = ProductContentUploadActivity.this;
                        i.setPreviewList(i.selectList);
                        baseQuickAdapter = ProductContentUploadActivity.this.selectList.indexOf(hJProductContentEntity);
                    } else {
                        i = ProductContentUploadActivity.this;
                        i.setPreviewList(i.unSelectList);
                        baseQuickAdapter = ProductContentUploadActivity.this.unSelectList.indexOf(hJProductContentEntity);
                        view.putExtra(VodPreviewPlayerActivity.APPEND_MODE, true);
                        view.putExtra(VodPreviewPlayerActivity.START_INDEX, ProductContentUploadActivity.this.selectList.size());
                    }
                    view.putExtra(VodPreviewPlayerActivity.PARAM_POS, baseQuickAdapter);
                    view.putExtra(VodPreviewPlayerActivity.IS_ML_PREVIEW_MODE_TYPE, ProductContentUploadActivity.this.isMLModel);
                    view.putExtra(ConstantUtils.RESULT_FLAG, ProductContentUploadActivity.this.isImgUploadMode);
                    ProductContentUploadActivity.this.startActivityForResult(view, 1);
                }
            }
        });
        this.adapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                if (view.getId() == R.id.tv_index) {
                    HJProductContentEntity hJProductContentEntity = (HJProductContentEntity) baseQuickAdapter.getItem(i);
                    if (hJProductContentEntity != null) {
                        view = ProductContentUploadActivity.this.selectList.size();
                        if (hJProductContentEntity.selectStatus == 1) {
                            hJProductContentEntity.selectStatus = 0;
                            ProductContentUploadActivity.this.selectList.remove(hJProductContentEntity);
                            ProductContentUploadActivity.this.unSelectList.add(hJProductContentEntity);
                        } else {
                            if (ProductContentUploadActivity.this.isMLModel) {
                                if (ProductContentUploadActivity.this.isImgUploadMode && view >= 9) {
                                    baseQuickAdapter = ProductContentUploadActivity.this;
                                    baseQuickAdapter.showToast(baseQuickAdapter.getString(R.string.fq_ml_img_each_upload_tips, new Object[]{String.valueOf(9)}));
                                    return;
                                } else if (!ProductContentUploadActivity.this.isImgUploadMode && view >= 9) {
                                    baseQuickAdapter = ProductContentUploadActivity.this;
                                    baseQuickAdapter.showToast(baseQuickAdapter.getString(R.string.fq_ml_video_each_upload_tips, new Object[]{String.valueOf(9)}));
                                    return;
                                }
                            }
                            hJProductContentEntity.selectStatus = 1;
                            ProductContentUploadActivity.this.selectList.add(hJProductContentEntity);
                            ProductContentUploadActivity.this.unSelectList.remove(hJProductContentEntity);
                        }
                        ProductContentUploadActivity.this.adapter.setData(i, hJProductContentEntity);
                        ProductContentUploadActivity.this.setBottomInfo();
                        ProductContentUploadActivity.this.selectAdapter.setNewData(ProductContentUploadActivity.this.selectList);
                    }
                }
            }
        });
        this.selectAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                baseQuickAdapter = ProductContentUploadActivity.this;
                baseQuickAdapter.setPreviewList(baseQuickAdapter.selectAdapter.getData());
                baseQuickAdapter = new Intent(ProductContentUploadActivity.this.mContext, VodPreviewPlayerActivity.class);
                baseQuickAdapter.putExtra(VodPreviewPlayerActivity.PARAM_POS, i);
                baseQuickAdapter.putExtra(ConstantUtils.RESULT_FLAG, ProductContentUploadActivity.this.isImgUploadMode);
                ProductContentUploadActivity.this.startActivityForResult(baseQuickAdapter, 1);
            }
        });
        this.selectAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                if (view.getId() == R.id.iv_del) {
                    HJProductContentEntity hJProductContentEntity = (HJProductContentEntity) baseQuickAdapter.getItem(i);
                    ProductContentUploadActivity.this.selectList.remove(hJProductContentEntity);
                    hJProductContentEntity.selectStatus = null;
                    ProductContentUploadActivity.this.adapter.notifyDataSetChanged();
                    ProductContentUploadActivity.this.selectAdapter.notifyItemRemoved(i);
                    ProductContentUploadActivity.this.setBottomInfo();
                }
            }
        });
        this.tvPublish.setOnClickListener(new -$$Lambda$ProductContentUploadActivity$kOBhERAq-AehuHQTrZOwQvwHzzo());
    }

    public /* synthetic */ void lambda$initListener$0$ProductContentUploadActivity(View view) {
        setUploadList();
        setResult(-1);
        finish();
    }

    private void setBottomInfo() {
        int size = this.selectList.size();
        this.tvPublish.setEnabled(isPublishViewEnable(size));
        formatPublishStr();
        int i = 0;
        this.rvSelect.setVisibility(size > 0 ? 0 : 8);
        this.tvPublishTip.setText(getString(R.string.fq_hj_publish_tip, new Object[]{String.valueOf(size)}));
        TextView textView = this.tvPublishTip;
        if (size <= 0) {
            i = 4;
        }
        textView.setVisibility(i);
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        if (intent != null) {
            if (i == 0) {
                if (i2 == -1) {
                    i = intent.getData();
                    Observable.just(i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).map(new -$$Lambda$ProductContentUploadActivity$Fy_4JRo4uEgBed7HiRe4apv_sJ4()).subscribe(new -$$Lambda$ProductContentUploadActivity$ZjrdbKdeyHnT2Emsc7Dunvrd4Vw(this, i));
                }
            } else if (i == 1) {
                if (intent.getBooleanExtra(VodPreviewPlayerActivity.APPEND_MODE, 0) == 0) {
                    this.selectList.clear();
                }
                this.selectList.addAll(getUploadList());
                this.unSelectList.clear();
                this.unSelectList.addAll(this.adapter.getData());
                this.unSelectList.removeAll(this.selectList);
                clearUploadPreviewList();
                this.selectAdapter.setNewData(this.selectList);
                this.selectAdapter.notifyDataSetChanged();
                this.adapter.notifyDataSetChanged();
                setBottomInfo();
            }
        }
    }

    public /* synthetic */ HJProductContentEntity lambda$onActivityResult$1$ProductContentUploadActivity(Uri uri) throws Exception {
        return VideoPicker.getLocalFileInfo(getApplicationContext(), uri);
    }

    public /* synthetic */ void lambda$onActivityResult$2$ProductContentUploadActivity(Uri uri, HJProductContentEntity hJProductContentEntity) throws Exception {
        if (hJProductContentEntity != null) {
            this.selectList.clear();
            hJProductContentEntity.setUriPath(uri.toString());
            this.selectList.add(hJProductContentEntity);
            setUploadList();
            setResult(-1);
            finish();
        }
    }

    private void setUploadList() {
        if (this.isImgUploadMode) {
            ProductImageUploadManage.getInstance().setUploadList(this.selectList);
        } else {
            ProductVideoUploadManage.getInstance().setUploadList(this.selectList);
        }
    }

    private void setPreviewList(List<HJProductContentEntity> list) {
        if (this.isImgUploadMode) {
            ProductImageUploadManage.getInstance().setPreviewList(list);
        } else {
            ProductVideoUploadManage.getInstance().setPreviewList(list);
        }
    }

    private List<HJProductContentEntity> getUploadList() {
        if (this.isImgUploadMode) {
            return ProductImageUploadManage.getInstance().getUploadList();
        }
        return ProductVideoUploadManage.getInstance().getUploadList();
    }

    private void clearUploadPreviewList() {
        if (this.isImgUploadMode) {
            ProductImageUploadManage.getInstance().clear();
        } else {
            ProductVideoUploadManage.getInstance().clear();
        }
    }

    private void formatPublishStr() {
        int size = this.selectList.size();
        if (this.isMLModel) {
            this.tvPublish.setText(getString(R.string.fq_ml_upload_btn_tips, new Object[]{String.valueOf(size)}));
            return;
        }
        this.tvPublish.setText(getString(R.string.fq_hj_product_publish, new Object[]{String.valueOf(size)}));
    }

    private boolean isPublishViewEnable(int i) {
        boolean z = true;
        if (this.isMLModel) {
            if (i <= 0) {
                z = false;
            }
            return z;
        }
        if (i <= 0) {
            z = false;
        }
        return z;
    }
}

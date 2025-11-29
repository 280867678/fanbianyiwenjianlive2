package com.slzhibo.library.ui.view.dialog;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.blankj.utilcode.util.VibrateUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.LYModelDataEntity;
import com.slzhibo.library.model.LYModelDataEntity.Data;
import com.slzhibo.library.ui.adapter.LYModelAdapter;
import com.slzhibo.library.ui.interfaces.OnLYDeviceCallback;
import com.slzhibo.library.ui.view.custom.FQPaintView;
import com.slzhibo.library.ui.view.custom.FQPaintView.MoveListener;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.widget.chart.SuitLines;
import com.slzhibo.library.ui.view.widget.chart.Unit;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

public class LYControlWindowDialog extends BaseBottomDialogFragment {
    private OnLYDeviceCallback callback;
    private SuitLines chartView;
    private Data currentModelData;
    private String customPrice;
    private FQPaintView fqPaintView;
    private boolean isClear = true;
    private ImageView ivEdit;
    private String liveId;
    private LYModelAdapter modelAdapter;
    private List<Data> modelDataList;
    private int modelType = 0;
    private RecyclerView recyclerViewModel;
    private View rlPreviewBg;
    private TextView tvMoney;
    private TextView tvSend;
    private TextView tvTime;

    protected double getHeightScale() {
        return 0.5d;
    }

    public static LYControlWindowDialog newInstance(String str, int i, OnLYDeviceCallback onLYDeviceCallback) {
        Fragment lYControlWindowDialog = new LYControlWindowDialog();
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putInt(ConstantUtils.RESULT_FLAG, i);
        lYControlWindowDialog.setArguments(bundle);
        lYControlWindowDialog.setCallback(onLYDeviceCallback);
        return lYControlWindowDialog;
    }

    protected int getLayoutRes() {
        return R.layout.fq_dialog_ly_control_window;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.liveId = bundle.getString(ConstantUtils.RESULT_ID);
        this.modelType = bundle.getInt(ConstantUtils.RESULT_FLAG, 0);
    }

    protected void initView(View view) {
        this.tvSend = (TextView) view.findViewById(R.id.tv_send);
        this.tvTime = (TextView) view.findViewById(R.id.tv_time);
        this.tvMoney = (TextView) view.findViewById(R.id.tv_money);
        this.rlPreviewBg = view.findViewById(R.id.rl_preview_bg);
        this.ivEdit = (ImageView) view.findViewById(R.id.iv_edit);
        this.chartView = (SuitLines) view.findViewById(R.id.chart_view);
        this.fqPaintView = (FQPaintView) view.findViewById(R.id.fq_paint_view);
        this.recyclerViewModel = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.chartView.setMinAndMaxOfY(0.0f, 20.0f);
        this.rlPreviewBg.setVisibility(8);
        initModelAdapter();
    }

    protected void initListener(View view) {
        super.initListener(view);
        this.fqPaintView.setMoveListener(new MoveListener() {
            public void onYValue(float f) {
                if (LYControlWindowDialog.this.isCustomModel()) {
                    LYControlWindowDialog.this.chartView.addValue(new Unit(f * 20.0f));
                }
            }

            public void onUp() {
                if (LYControlWindowDialog.this.isCustomModel()) {
                    LYControlWindowDialog.this.tvTime.setText(DateUtils.millisecond2TimeMinute((long) (LYControlWindowDialog.this.chartView.getCustomTime() * 1000)));
                    LYControlWindowDialog.this.tvMoney.setText(AppUtils.formatMoneyUnitStr(LYControlWindowDialog.this.mContext, String.valueOf(LYControlWindowDialog.this.chartView.getCustomTime() * NumberUtils.string2int(LYControlWindowDialog.this.customPrice)), false));
                    if (LYControlWindowDialog.this.chartView.hasCustomData()) {
                        LYControlWindowDialog.this.tvSend.setEnabled(true);
                    }
                }
            }
        });
        this.tvSend.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (LYControlWindowDialog.this.callback != null) {
                    if (LYControlWindowDialog.this.isCustomModel() != null) {
                        LYControlWindowDialog.this.callback.onModelSelectedCallback(LYControlWindowDialog.this.modelType, LYControlWindowDialog.this.getCustomDataItem());
                    } else {
                        LYControlWindowDialog.this.callback.onModelSelectedCallback(LYControlWindowDialog.this.modelType, LYControlWindowDialog.this.currentModelData);
                    }
                    LYControlWindowDialog.this.isClear = true;
                    LYControlWindowDialog.this.dismiss();
                }
            }
        });
        view.findViewById(R.id.iv_scaling_shrink).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (LYControlWindowDialog.this.callback != null) {
                    LYControlWindowDialog.this.isClear = false;
                    LYControlWindowDialog.this.dismiss();
                    LYControlWindowDialog.this.callback.onShowControlWindowView();
                }
            }
        });
        this.ivEdit.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                LYControlWindowDialog.this.resetCustomPaint();
            }
        });
        this.modelAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                Data data = (Data) baseQuickAdapter.getItem(i);
                if (data != null) {
                    LYControlWindowDialog.this.currentModelData = data;
                    LYControlWindowDialog.this.modelAdapter.setCheckItem(i);
                    LYControlWindowDialog.this.modelType = data.modelType;
                    if (LYControlWindowDialog.this.isCustomModel() != null) {
                        baseQuickAdapter = LYControlWindowDialog.this;
                        baseQuickAdapter.showModelContentView(baseQuickAdapter.modelType, 0);
                    } else {
                        view = LYControlWindowDialog.this;
                        view.showModelContentView(view.modelType, data);
                    }
                }
            }
        });
    }

    private void initModelAdapter() {
        LayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setOrientation(0);
        this.modelAdapter = new LYModelAdapter(R.layout.fq_item_list_ly_model);
        this.recyclerViewModel.setAdapter(this.modelAdapter);
        this.recyclerViewModel.setLayoutManager(linearLayoutManager);
        this.modelAdapter.bindToRecyclerView(this.recyclerViewModel);
    }

    public void resetCustomPaint() {
        this.chartView.clearDynamicPath();
        this.tvTime.setText(DateUtils.millisecond2TimeMinute(0));
        this.tvMoney.setText(AppUtils.formatMoneyUnitStr(this.mContext, "0", false));
        this.fqPaintView.reset();
        this.tvSend.setEnabled(false);
    }

    public void onResume() {
        super.onResume();
        this.isClear = true;
        sendModelDataRequest();
    }

    public void setCallback(OnLYDeviceCallback onLYDeviceCallback) {
        this.callback = onLYDeviceCallback;
    }

    private void showModelContentView(int i, Data data) {
        this.modelType = i;
        this.fqPaintView.setFrozen(i != -2);
        if (i != -2) {
            this.tvSend.setEnabled(true);
        } else {
            this.tvSend.setEnabled(this.chartView.hasCustomData());
        }
        this.ivEdit.setVisibility(isCustomModel() ? 0 : 4);
        if (data != null) {
            this.tvTime.setText(DateUtils.millisecond2TimeMinute(NumberUtils.string2long(data.duration) * 1000));
            this.tvMoney.setText(AppUtils.formatMoneyUnitStr(this.mContext, data.totalPrice, false));
            this.chartView.setDynamicMode(false);
            this.chartView.feed(getChartList(data.waveBand));
            return;
        }
        this.chartView.setDynamicMode(true);
        this.tvTime.setText(DateUtils.millisecond2TimeMinute((long) (this.chartView.getCustomTime() * 1000)));
        this.tvMoney.setText(AppUtils.formatMoneyUnitStr(this.mContext, String.valueOf(this.chartView.getCustomTime() * NumberUtils.string2int(this.customPrice)), false));
    }

    private void sendModelDataRequest() {
        ApiRetrofit.getInstance().getApiService().modelDataListService(new RequestParams().getLiveId(this.liveId)).map(new ServerResultFunction<LYModelDataEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<LYModelDataEntity>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(LYModelDataEntity lYModelDataEntity) {
                if (lYModelDataEntity != null) {
                    LYControlWindowDialog.this.modelDataList = lYModelDataEntity.modelData;
                    LYControlWindowDialog.this.customPrice = lYModelDataEntity.secondPrice;
                    LYControlWindowDialog.this.modelAdapter.setNewData(LYControlWindowDialog.this.modelDataList);
                    lYModelDataEntity = new Data();
                    lYModelDataEntity.modelType = -2;
                    lYModelDataEntity.name = LYControlWindowDialog.this.getString(R.string.fq_ly_mode_custom);
                    LYControlWindowDialog.this.modelAdapter.addData(lYModelDataEntity);
                    if (LYControlWindowDialog.this.isCustomModel() != null) {
                        LYControlWindowDialog.this.modelAdapter.setCheckItem(LYControlWindowDialog.this.modelAdapter.getData().size() - 1);
                        lYModelDataEntity = LYControlWindowDialog.this;
                        lYModelDataEntity.showModelContentView(lYModelDataEntity.modelType, null);
                    } else {
                        LYControlWindowDialog.this.modelAdapter.setCheckItem(0);
                        lYModelDataEntity = LYControlWindowDialog.this;
                        lYModelDataEntity.currentModelData = (Data) lYModelDataEntity.modelAdapter.getData().get(0);
                        lYModelDataEntity = LYControlWindowDialog.this;
                        lYModelDataEntity.modelType = lYModelDataEntity.currentModelData.modelType;
                        if (LYControlWindowDialog.this.isCustomModel() != null) {
                            lYModelDataEntity = LYControlWindowDialog.this;
                            lYModelDataEntity.showModelContentView(lYModelDataEntity.modelType, null);
                        } else {
                            lYModelDataEntity = LYControlWindowDialog.this;
                            lYModelDataEntity.showModelContentView(lYModelDataEntity.modelType, LYControlWindowDialog.this.currentModelData);
                        }
                    }
                }
            }
        });
    }

    private Data getCustomDataItem() {
        Data customLYModelDataEntity = this.chartView.getCustomLYModelDataEntity();
        customLYModelDataEntity.totalPrice = String.valueOf(NumberUtils.string2int(customLYModelDataEntity.duration) * NumberUtils.string2int(this.customPrice));
        customLYModelDataEntity.id = "";
        return customLYModelDataEntity;
    }

    private List<Unit> getChartList(String str) {
        List<Unit> arrayList = new ArrayList();
        for (String string2int : StringUtils.getListByCommaSplit(str)) {
            arrayList.add(new Unit((float) NumberUtils.string2int(string2int)));
        }
        return arrayList;
    }

    private void sendLocalVibrate(Data data) {
        if (data != null) {
            data = StringUtils.getListByCommaSplitToInteger(data.waveBand);
            if (data != null) {
                if (!data.isEmpty()) {
                    long[] jArr = new long[data.size()];
                    for (int i = 0; i < jArr.length; i++) {
                        jArr[i] = (long) (((Integer) data.get(i)).intValue() * 100);
                    }
                    VibrateUtils.vibrate(jArr, -1);
                }
            }
        }
    }

    public void onDismiss(DialogInterface dialogInterface) {
        if (this.isClear) {
            resetCustomPaint();
        }
        super.onDismiss(dialogInterface);
    }

    private boolean isCustomModel() {
        return this.modelType == -2;
    }
}

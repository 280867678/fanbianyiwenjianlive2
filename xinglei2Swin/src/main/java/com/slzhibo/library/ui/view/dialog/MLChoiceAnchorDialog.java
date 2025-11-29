package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.model.MLAnchorEntity;
import com.slzhibo.library.ui.adapter.MLChoiceAnchorAdapter;
import com.slzhibo.library.ui.interfaces.MLCommonCallback;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener;
import java.util.ArrayList;
import java.util.List;

public class MLChoiceAnchorDialog extends BaseDialogFragment {
    private MLChoiceAnchorAdapter anchorAdapter;
    private MLCommonCallback commonCallback;
    private ArrayList<MLAnchorEntity> dataList;
    private GridLayoutManager gridLayoutManager;
    private boolean isEvaluateType = false;
    private View ivClose;
    private RecyclerView recyclerView;
    private View rlChoiceTipsBg;
    private int spanCount = 6;
    private TextView tvDoNotLike;
    private TextView tvTitleTips;

    public float getDimAmount() {
        return 0.7f;
    }

    public static MLChoiceAnchorDialog newInstance(ArrayList<MLAnchorEntity> arrayList, MLCommonCallback mLCommonCallback) {
        return newInstance(false, arrayList, mLCommonCallback);
    }

    public static MLChoiceAnchorDialog newInstance(boolean z, ArrayList<MLAnchorEntity> arrayList, MLCommonCallback mLCommonCallback) {
        Bundle bundle = new Bundle();
        Fragment mLChoiceAnchorDialog = new MLChoiceAnchorDialog();
        bundle.putParcelableArrayList(ConstantUtils.RESULT_ITEM, arrayList);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        mLChoiceAnchorDialog.setCommonCallback(mLCommonCallback);
        mLChoiceAnchorDialog.setArguments(bundle);
        return mLChoiceAnchorDialog;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.dataList = bundle.getParcelableArrayList(ConstantUtils.RESULT_ITEM);
        this.isEvaluateType = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
    }

    protected int getLayoutRes() {
        return R.layout.fq_ml_dialog_choice;
    }

    protected void initView(View view) {
        this.tvTitleTips = (TextView) view.findViewById(R.id.tv_title_tips);
        this.tvDoNotLike = (TextView) view.findViewById(R.id.tv_do_not_like);
        this.rlChoiceTipsBg = view.findViewById(R.id.rl_choice_tips_bg);
        this.ivClose = view.findViewById(R.id.iv_close);
        this.recyclerView = (RecyclerView) view.findViewById(R.id.rv_recommend_anchor);
        if (this.isEvaluateType != null) {
            this.tvTitleTips.setText(R.string.fq_ml_recommend_title);
            this.tvDoNotLike.setVisibility(0);
            this.ivClose.setVisibility(8);
            this.rlChoiceTipsBg.setVisibility(8);
        } else {
            this.tvTitleTips.setText(R.string.fq_ml_choice_anchor_busy_tips);
            this.tvDoNotLike.setVisibility(8);
            this.ivClose.setVisibility(0);
            this.rlChoiceTipsBg.setVisibility(0);
        }
        initAdapter();
    }

    protected void initListener(View view) {
        super.initListener(view);
        this.ivClose.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                MLChoiceAnchorDialog.this.dismiss();
            }
        });
        this.tvDoNotLike.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                MLChoiceAnchorDialog.this.dismiss();
            }
        });
        this.anchorAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MLAnchorEntity mLAnchorEntity = (MLAnchorEntity) baseQuickAdapter.getItem(i);
                if (mLAnchorEntity != null) {
                    view = view.getId();
                    if (view == R.id.iv_avatar) {
                        if (MLChoiceAnchorDialog.this.commonCallback != null) {
                            MLChoiceAnchorDialog.this.dismiss();
                            MLChoiceAnchorDialog.this.commonCallback.onShowUserDetailCallback(mLAnchorEntity);
                        }
                    } else if (view == R.id.tv_video_chat && MLChoiceAnchorDialog.this.commonCallback != null) {
                        MLChoiceAnchorDialog.this.dismiss();
                        MLChoiceAnchorDialog.this.commonCallback.onVideoChatCallback(mLAnchorEntity);
                    }
                }
            }
        });
    }

    public void onResume() {
        super.onResume();
        this.anchorAdapter.setNewData(formatDataList(this.dataList));
    }

    public void setCommonCallback(MLCommonCallback mLCommonCallback) {
        this.commonCallback = mLCommonCallback;
    }

    private void initAdapter() {
        this.gridLayoutManager = new GridLayoutManager(this.mContext, this.spanCount);
        this.anchorAdapter = new MLChoiceAnchorAdapter(R.layout.fq_ml_item_list_choice);
        this.recyclerView.setLayoutManager(this.gridLayoutManager);
        this.recyclerView.setHasFixedSize(true);
        this.recyclerView.setNestedScrollingEnabled(false);
        this.recyclerView.setAdapter(this.anchorAdapter);
        this.anchorAdapter.bindToRecyclerView(this.recyclerView);
        this.gridLayoutManager.setSpanSizeLookup(new SpanSizeLookup() {
            public int getSpanSize(int i) {
                i = MLChoiceAnchorDialog.this.anchorAdapter.getData().size();
                if (i == 1) {
                    return MLChoiceAnchorDialog.this.spanCount;
                }
                if (i == 2) {
                    return 3;
                }
                return i >= 3 ? 2 : 2;
            }
        });
    }

    private List<MLAnchorEntity> formatDataList(List<MLAnchorEntity> list) {
        return list.size() > 3 ? list.subList(0, 3) : list;
    }
}

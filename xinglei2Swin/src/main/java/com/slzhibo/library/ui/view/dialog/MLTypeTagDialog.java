package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.ui.adapter.MLTypeTagAdapter;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;
import java.util.List;

public class MLTypeTagDialog extends BasePopupWindow {
    private List<LabelEntity> dataList;
    private OnItemClickListener listener;
    private Context mContext;
    private RecyclerView rvTypeTag;
    private MLTypeTagAdapter typeTagAdapter;

    public MLTypeTagDialog(Context context) {
        super(context);
        initView(context);
        setOutSideTouchable(true);
        setBackground(0);
        setAlignBackground(true);
    }

    public View onCreateContentView() {
        return createPopupById(R.layout.fq_ml_dialog_type_tag);
    }

    public void setAdapterItemClickListener(OnItemClickListener onItemClickListener) {
        this.listener = onItemClickListener;
    }

    public void updateDataList(List<LabelEntity> list) {
        this.dataList = list;
        this.typeTagAdapter.setNewData(this.dataList);
    }

    private void initView(Context context) {
        this.mContext = context;
        this.rvTypeTag = (RecyclerView) findViewById(R.id.rv_spinner);
        initTypeTagAdapter();
    }

    private void initTypeTagAdapter() {
        this.typeTagAdapter = new MLTypeTagAdapter(R.layout.fq_ml_item_grid_tag_view);
        this.rvTypeTag.setHasFixedSize(true);
        this.rvTypeTag.setNestedScrollingEnabled(false);
        this.rvTypeTag.setAdapter(this.typeTagAdapter);
        this.rvTypeTag.setLayoutManager(new GridLayoutManager(this.mContext, 5));
        this.typeTagAdapter.bindToRecyclerView(this.rvTypeTag);
        this.typeTagAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                if (MLTypeTagDialog.this.listener != null) {
                    MLTypeTagDialog.this.listener.onItemClick(baseQuickAdapter, view, i);
                }
            }
        });
    }
}

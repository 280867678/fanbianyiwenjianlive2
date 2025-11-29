package com.slzhibo.library.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.slzhibo.library.R;
import com.slzhibo.library.model.MLCityEntity;
import com.slzhibo.library.ui.interfaces.MLCommonCallback;
import com.slzhibo.library.ui.view.widget.indexablerv.IndexableHeaderAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;
import java.util.List;

public class MLCityHeaderAdapter extends IndexableHeaderAdapter<MLCityEntity> {
    private List<MLCityEntity> hotCityData;
    private boolean isHideHeadView = null;
    private MLCommonCallback locationCallback;
    private Context mContext;

    private class VH extends ViewHolder {
        private View ll_other_mars_bg;
        private RecyclerView recyclerView;
        private TextView tv_name;

        public VH(View view) {
            super(view);
            this.recyclerView = (RecyclerView) view.findViewById(R.id.recycler_view);
            this.ll_other_mars_bg = view.findViewById(R.id.ll_other_mars_bg);
            this.tv_name = (TextView) view.findViewById(R.id.tv_name);
        }
    }

    public int getItemViewType() {
        return 1;
    }

    public MLCityHeaderAdapter(Context context, List<MLCityEntity> list, List<MLCityEntity> list2) {
        super(context.getString(R.string.fq_ml_hot), null, list);
        this.mContext = context;
        this.hotCityData = list2;
    }

    public void setLocationCallback(MLCommonCallback mLCommonCallback) {
        this.locationCallback = mLCommonCallback;
    }

    public void setHotCityData(List<MLCityEntity> list, boolean z) {
        this.hotCityData = list;
        this.isHideHeadView = z;
    }

    public ViewHolder onCreateContentViewHolder(ViewGroup viewGroup) {
        return new VH(LayoutInflater.from(this.mContext).inflate(R.layout.fq_ml_layout_head_view_city, viewGroup, false));
    }

    public void onBindContentViewHolder(ViewHolder viewHolder, final MLCityEntity mLCityEntity) {
        VH vh = (VH) viewHolder;
        Adapter mLHotCityAdapter = new MLHotCityAdapter(R.layout.fq_ml_item_grid_hot_city_view);
        vh.recyclerView.setHasFixedSize(true);
        int i = 0;
        vh.recyclerView.setNestedScrollingEnabled(false);
        vh.recyclerView.setAdapter(mLHotCityAdapter);
        vh.recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 4));
        mLHotCityAdapter.bindToRecyclerView(vh.recyclerView);
        mLHotCityAdapter.setNewData(this.hotCityData);
        mLHotCityAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MLCityEntity mLCityEntity = (MLCityEntity) baseQuickAdapter.getItem(i);
                if (!(mLCityEntity == null || MLCityHeaderAdapter.this.locationCallback == null)) {
                    MLCityHeaderAdapter.this.locationCallback.onCityItemClick(i, mLCityEntity);
                }
            }
        });
        View access$200 = vh.ll_other_mars_bg;
        if (this.isHideHeadView) {
            i = 8;
        }
        access$200.setVisibility(i);
        vh.tv_name.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (MLCityHeaderAdapter.this.locationCallback != null) {
                    MLCityHeaderAdapter.this.locationCallback.onCityItemClick(0, mLCityEntity);
                }
            }
        });
        vh.tv_name.setText(mLCityEntity.getName());
    }
}

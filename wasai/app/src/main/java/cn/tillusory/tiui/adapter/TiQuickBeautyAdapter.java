package cn.tillusory.tiui.adapter;

import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import cn.tillusory.tiui.C1559R;
import cn.tillusory.tiui.TiPanelLayout;
import cn.tillusory.tiui.custom.TiSharePreferences;
import cn.tillusory.tiui.model.RxBusAction;
import cn.tillusory.tiui.model.TiQuickBeauty;
import com.hwangjr.rxbus.RxBus;
import java.util.List;

/* loaded from: classes.dex */
public class TiQuickBeautyAdapter extends RecyclerView.AbstractC0647a<TiDesViewHolder> {
    private final List<TiQuickBeauty> list;
    private int selectedPosition;

    public TiQuickBeautyAdapter(List<TiQuickBeauty> list, int i) {
        this.list = list;
        this.selectedPosition = i;
    }

    public void setSelectedPosition(int i) {
        this.selectedPosition = i;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public TiDesViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new TiDesViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C1559R.C1562layout.item_ti_filter, viewGroup, false));
    }

    public void onBindViewHolder(final TiDesViewHolder tiDesViewHolder, int i) {
        if (i == 0) {
            ((ViewGroup.MarginLayoutParams) tiDesViewHolder.itemView.getLayoutParams()).setMargins((int) ((tiDesViewHolder.itemView.getContext().getResources().getDisplayMetrics().density * 16.0f) + 0.5f), 0, 0, 0);
            tiDesViewHolder.itemView.requestLayout();
        } else {
            ((ViewGroup.MarginLayoutParams) tiDesViewHolder.itemView.getLayoutParams()).setMargins(0, 0, 0, 0);
            tiDesViewHolder.itemView.requestLayout();
        }
        tiDesViewHolder.tiTextTV.setText(this.list.get(i).getString(tiDesViewHolder.itemView.getContext()));
        tiDesViewHolder.tiImageIV.setImageDrawable(this.list.get(i).getImageDrawable(tiDesViewHolder.itemView.getContext()));
        if (TiPanelLayout.isFullRatio) {
            tiDesViewHolder.tiShadow.setBackgroundColor(0);
        } else {
            tiDesViewHolder.tiShadow.setBackgroundColor(-1);
        }
        if (this.selectedPosition == i) {
            tiDesViewHolder.tiTextTV.setSelected(true);
            tiDesViewHolder.tiCover.setSelected(true);
            tiDesViewHolder.itemView.setSelected(true);
        } else {
            tiDesViewHolder.tiTextTV.setSelected(false);
            tiDesViewHolder.tiCover.setSelected(false);
            tiDesViewHolder.itemView.setSelected(false);
        }
        tiDesViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: cn.tillusory.tiui.adapter.TiQuickBeautyAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!tiDesViewHolder.itemView.isSelected()) {
                    if (tiDesViewHolder.getAdapterPosition() != -1) {
                        TiQuickBeautyAdapter.this.selectedPosition = tiDesViewHolder.getAdapterPosition();
                        TiSharePreferences.getInstance().putQuickBeautySelectionPosition(TiQuickBeautyAdapter.this.selectedPosition);
                    }
                    RxBus.get().post(RxBusAction.ACTION_QUICK_BEAUTY, ((TiQuickBeauty) TiQuickBeautyAdapter.this.list.get(TiQuickBeautyAdapter.this.selectedPosition)).getQuickBeautyVal());
                    TiQuickBeautyAdapter.this.notifyDataSetChanged();
                }
            }
        });
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<TiQuickBeauty> list = this.list;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}

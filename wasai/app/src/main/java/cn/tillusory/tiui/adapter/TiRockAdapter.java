package cn.tillusory.tiui.adapter;

import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import cn.tillusory.tiui.C1559R;
import cn.tillusory.tiui.NasiSDKManager;
import cn.tillusory.tiui.TiPanelLayout;
import cn.tillusory.tiui.model.TiRock;
import cn.tillusory.tiui.model.TiSelectedPosition;
import java.util.List;

/* loaded from: classes.dex */
public class TiRockAdapter extends RecyclerView.AbstractC0647a<TiDesViewHolder> {
    private List<TiRock> list;
    private int selectedPosition = TiSelectedPosition.POSITION_ROCK;

    public TiRockAdapter(List<TiRock> list) {
        this.list = list;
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
        } else {
            tiDesViewHolder.tiTextTV.setSelected(false);
            tiDesViewHolder.tiCover.setSelected(false);
        }
        tiDesViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: cn.tillusory.tiui.adapter.TiRockAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (tiDesViewHolder.getAdapterPosition() != -1) {
                    TiRockAdapter.this.selectedPosition = tiDesViewHolder.getAdapterPosition();
                    TiSelectedPosition.POSITION_ROCK = TiRockAdapter.this.selectedPosition;
                }
                NasiSDKManager.setRockEnum(((TiRock) TiRockAdapter.this.list.get(TiRockAdapter.this.selectedPosition)).getRockEnum());
                TiRockAdapter.this.notifyDataSetChanged();
            }
        });
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<TiRock> list = this.list;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}

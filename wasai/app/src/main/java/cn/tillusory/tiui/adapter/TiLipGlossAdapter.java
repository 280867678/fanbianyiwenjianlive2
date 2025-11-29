package cn.tillusory.tiui.adapter;

import android.os.Handler;
import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import cn.tillusory.tiui.C1559R;
import cn.tillusory.tiui.TiPanelLayout;
import cn.tillusory.tiui.model.RxBusAction;
import cn.tillusory.tiui.model.TiMakeupConfig;
import cn.tillusory.tiui.model.TiMakeupText;
import cn.tillusory.tiui.model.TiSelectedPosition;
import com.bumptech.glide.Glide;
import com.hwangjr.rxbus.RxBus;
import com.liulishuo.okdownload.p380a.p384d.DownloadDispatcher;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class TiLipGlossAdapter extends RecyclerView.AbstractC0647a<TiMakeupItemViewHolder> {
    private List<TiMakeupConfig.TiMakeup> list;
    private List<TiMakeupText> textList;
    private int selectedPosition = TiSelectedPosition.POSITION_LIP_GLOSS;
    private Handler handler = new Handler();
    private Map<String, String> downloadingMakeups = new ConcurrentHashMap();

    public TiLipGlossAdapter(List<TiMakeupConfig.TiMakeup> list, List<TiMakeupText> list2) {
        this.list = list;
        this.textList = list2;
        DownloadDispatcher.m7229a(5);
    }

    public void setSelectedPosition(int i) {
        this.selectedPosition = i;
        TiSelectedPosition.POSITION_LIP_GLOSS = i;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public TiMakeupItemViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new TiMakeupItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C1559R.C1562layout.item_ti_makeup, viewGroup, false));
    }

    public void onBindViewHolder(final TiMakeupItemViewHolder tiMakeupItemViewHolder, int i) {
        TiMakeupConfig.TiMakeup tiMakeup = this.list.get(tiMakeupItemViewHolder.getAdapterPosition());
        if (this.selectedPosition == i) {
            tiMakeupItemViewHolder.itemView.setSelected(true);
        } else {
            tiMakeupItemViewHolder.itemView.setSelected(false);
        }
        if (tiMakeup == TiMakeupConfig.TiMakeup.NO_MAKEUP) {
            tiMakeupItemViewHolder.thumbIV.setImageResource(C1559R.C1560drawable.ic_ti_none);
        } else {
            Glide.m11470b(tiMakeupItemViewHolder.itemView.getContext()).m11132a(this.list.get(i).getThumb()).m11167a(tiMakeupItemViewHolder.thumbIV);
        }
        tiMakeupItemViewHolder.nameTV.setText(this.textList.get(i).getString(tiMakeupItemViewHolder.itemView.getContext()));
        if (TiPanelLayout.isFullRatio) {
            tiMakeupItemViewHolder.nameTV.setTextColor(tiMakeupItemViewHolder.itemView.getContext().getResources().getColorStateList(C1559R.color.color_ti_selector_full));
        } else {
            tiMakeupItemViewHolder.nameTV.setTextColor(tiMakeupItemViewHolder.itemView.getContext().getResources().getColorStateList(C1559R.color.color_ti_selector_not_full));
        }
        tiMakeupItemViewHolder.downloadIV.setVisibility(8);
        tiMakeupItemViewHolder.loadingIV.setVisibility(8);
        tiMakeupItemViewHolder.stopLoadingAnimation();
        tiMakeupItemViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: cn.tillusory.tiui.adapter.TiLipGlossAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (tiMakeupItemViewHolder.getAdapterPosition() != -1) {
                    int i2 = TiLipGlossAdapter.this.selectedPosition;
                    TiLipGlossAdapter.this.selectedPosition = tiMakeupItemViewHolder.getAdapterPosition();
                    TiSelectedPosition.POSITION_LIP_GLOSS = TiLipGlossAdapter.this.selectedPosition;
                    TiLipGlossAdapter tiLipGlossAdapter = TiLipGlossAdapter.this;
                    tiLipGlossAdapter.notifyItemChanged(tiLipGlossAdapter.selectedPosition);
                    TiLipGlossAdapter.this.notifyItemChanged(i2);
                }
                RxBus.get().post(RxBusAction.ACTION_LIP_GLOSS, ((TiMakeupConfig.TiMakeup) TiLipGlossAdapter.this.list.get(TiLipGlossAdapter.this.selectedPosition)).getName());
            }
        });
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<TiMakeupConfig.TiMakeup> list = this.list;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}

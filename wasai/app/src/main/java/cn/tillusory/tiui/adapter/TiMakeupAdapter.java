package cn.tillusory.tiui.adapter;

import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import cn.tillusory.tiui.C1559R;
import cn.tillusory.tiui.TiPanelLayout;
import cn.tillusory.tiui.model.RxBusAction;
import cn.tillusory.tiui.model.TiMakeupType;
import com.hwangjr.rxbus.RxBus;
import java.util.List;

/* loaded from: classes.dex */
public class TiMakeupAdapter extends RecyclerView.AbstractC0647a<TiDesViewHolder> {
    private final List<TiMakeupType> list;
    private int selectedPosition = 0;

    public TiMakeupAdapter(List<TiMakeupType> list) {
        this.list = list;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public TiDesViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new TiDesViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C1559R.C1562layout.item_ti_des, viewGroup, false));
    }

    public void onBindViewHolder(final TiDesViewHolder tiDesViewHolder, int i) {
        if (i == 0) {
            ((ViewGroup.MarginLayoutParams) tiDesViewHolder.itemView.getLayoutParams()).setMargins((int) ((tiDesViewHolder.itemView.getContext().getResources().getDisplayMetrics().density * 13.0f) + 0.5f), 0, 0, 0);
            tiDesViewHolder.itemView.requestLayout();
        } else {
            ((ViewGroup.MarginLayoutParams) tiDesViewHolder.itemView.getLayoutParams()).setMargins(0, 0, 0, 0);
            tiDesViewHolder.itemView.requestLayout();
        }
        tiDesViewHolder.tiTextTV.setText(this.list.get(i).getString(tiDesViewHolder.itemView.getContext()));
        if (TiPanelLayout.isFullRatio) {
            tiDesViewHolder.tiTextTV.setTextColor(tiDesViewHolder.itemView.getContext().getResources().getColor(C1559R.color.white));
            tiDesViewHolder.tiImageIV.setImageDrawable(this.list.get(i).getFullImageDrawable(tiDesViewHolder.itemView.getContext()));
        } else {
            tiDesViewHolder.tiTextTV.setTextColor(tiDesViewHolder.itemView.getContext().getResources().getColor(C1559R.color.ti_unselected));
            tiDesViewHolder.tiImageIV.setImageDrawable(this.list.get(i).getImageDrawable(tiDesViewHolder.itemView.getContext()));
        }
        tiDesViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: cn.tillusory.tiui.adapter.TiMakeupAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TiMakeupAdapter.this.selectedPosition = tiDesViewHolder.getAdapterPosition();
                switch (C16322.$SwitchMap$cn$tillusory$tiui$model$TiMakeupType[((TiMakeupType) TiMakeupAdapter.this.list.get(TiMakeupAdapter.this.selectedPosition)).ordinal()]) {
                    case 1:
                        RxBus.get().post(RxBusAction.ACTION_BLUSHER);
                        break;
                    case 2:
                        RxBus.get().post(RxBusAction.ACTION_EYEBROW);
                        break;
                    case 3:
                        RxBus.get().post(RxBusAction.ACTION_EYESHADOW);
                        break;
                    case 4:
                        RxBus.get().post(RxBusAction.ACTION_LIP_GLOSS);
                        break;
                }
                TiMakeupAdapter.this.notifyDataSetChanged();
            }
        });
    }

    /* renamed from: cn.tillusory.tiui.adapter.TiMakeupAdapter$2 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C16322 {
        static final /* synthetic */ int[] $SwitchMap$cn$tillusory$tiui$model$TiMakeupType = new int[TiMakeupType.values().length];

        static {
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiMakeupType[TiMakeupType.BLUSHER_MAKEUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiMakeupType[TiMakeupType.EYEBROW_MAKEUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiMakeupType[TiMakeupType.EYESHADOW_MAKEUP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiMakeupType[TiMakeupType.Lip_Gloss.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<TiMakeupType> list = this.list;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}

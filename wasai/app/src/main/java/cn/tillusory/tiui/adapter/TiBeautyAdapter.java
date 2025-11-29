package cn.tillusory.tiui.adapter;

import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import cn.tillusory.tiui.C1559R;
import cn.tillusory.tiui.TiPanelLayout;
import cn.tillusory.tiui.model.RxBusAction;
import cn.tillusory.tiui.model.TiBeauty;
import cn.tillusory.tiui.model.TiSelectedPosition;
import com.hwangjr.rxbus.RxBus;
import java.util.List;

/* loaded from: classes.dex */
public class TiBeautyAdapter extends RecyclerView.AbstractC0647a<TiDesViewHolder> {
    private final List<TiBeauty> list;
    private int selectedPosition = TiSelectedPosition.POSITION_BEAUTY;

    public TiBeautyAdapter(List<TiBeauty> list) {
        this.list = list;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public TiDesViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new TiDesViewHolder(i == 1 ? LayoutInflater.from(viewGroup.getContext()).inflate(C1559R.C1562layout.item_ti_label, viewGroup, false) : LayoutInflater.from(viewGroup.getContext()).inflate(C1559R.C1562layout.item_ti_des, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemViewType(int i) {
        return this.list.get(i).getType();
    }

    public void onBindViewHolder(final TiDesViewHolder tiDesViewHolder, int i) {
        if (tiDesViewHolder.getItemViewType() == 1) {
            tiDesViewHolder.tiTextTV.setText(this.list.get(i).getString(tiDesViewHolder.itemView.getContext()));
            if (TiPanelLayout.isFullRatio) {
                tiDesViewHolder.tiTextTV.setTextColor(tiDesViewHolder.itemView.getContext().getResources().getColor(C1559R.color.white));
            } else {
                tiDesViewHolder.tiTextTV.setTextColor(tiDesViewHolder.itemView.getContext().getResources().getColor(C1559R.color.ti_unselected));
            }
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tiDesViewHolder.itemView.getLayoutParams();
            if (i == 0) {
                marginLayoutParams.setMargins((int) ((tiDesViewHolder.itemView.getContext().getResources().getDisplayMetrics().density * 13.0f) + 0.5f), 0, 0, 0);
            } else {
                marginLayoutParams.setMargins(0, 0, 0, 0);
            }
            tiDesViewHolder.itemView.requestLayout();
            tiDesViewHolder.tiTextTV.setText(this.list.get(i).getString(tiDesViewHolder.itemView.getContext()));
            if (TiPanelLayout.isFullRatio) {
                tiDesViewHolder.tiTextTV.setTextColor(tiDesViewHolder.itemView.getContext().getResources().getColorStateList(C1559R.color.color_ti_selector_full));
                tiDesViewHolder.tiImageIV.setImageDrawable(this.list.get(i).getFullImageDrawable(tiDesViewHolder.itemView.getContext()));
            } else {
                tiDesViewHolder.tiTextTV.setTextColor(tiDesViewHolder.itemView.getContext().getResources().getColorStateList(C1559R.color.color_ti_selector_not_full));
                tiDesViewHolder.tiImageIV.setImageDrawable(this.list.get(i).getImageDrawable(tiDesViewHolder.itemView.getContext()));
            }
            if (this.selectedPosition == i) {
                tiDesViewHolder.tiTextTV.setSelected(true);
                tiDesViewHolder.tiImageIV.setSelected(true);
            } else {
                tiDesViewHolder.tiTextTV.setSelected(false);
                tiDesViewHolder.tiImageIV.setSelected(false);
            }
            tiDesViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: cn.tillusory.tiui.adapter.TiBeautyAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (tiDesViewHolder.getAdapterPosition() != -1) {
                        TiBeautyAdapter.this.selectedPosition = tiDesViewHolder.getAdapterPosition();
                        TiSelectedPosition.POSITION_BEAUTY = TiBeautyAdapter.this.selectedPosition;
                    }
                    switch (C15732.$SwitchMap$cn$tillusory$tiui$model$TiBeauty[((TiBeauty) TiBeautyAdapter.this.list.get(TiBeautyAdapter.this.selectedPosition)).ordinal()]) {
                        case 1:
                            RxBus.get().post(RxBusAction.ACTION_SKIN_WHITENING);
                            break;
                        case 2:
                            RxBus.get().post(RxBusAction.ACTION_SKIN_BLEMISH_REMOVAL);
                            break;
                        case 4:
                            RxBus.get().post(RxBusAction.ACTION_SKIN_PRECISE_BEAUTY);
                            break;
                        case 5:
                            RxBus.get().post(RxBusAction.ACTION_SKIN_TENDERNESS);
                            break;
                        case 6:
                            RxBus.get().post(RxBusAction.ACTION_SKIN_BRIGHTNESS);
                            break;
                        case 7:
                            RxBus.get().post(RxBusAction.ACTION_SKIN_SHARPNESS);
                            break;
                        case 8:
                            RxBus.get().post(RxBusAction.ACTION_SKIN_PRECISE_TENDERNESS);
                            break;
                        case 9:
                            RxBus.get().post(RxBusAction.ACTION_SKIN_DARK_CIRCLE);
                            break;
                        case 10:
                            RxBus.get().post(RxBusAction.ACTION_SKIN_CROWS_FEET);
                            break;
                        case 11:
                            RxBus.get().post(RxBusAction.ACTION_SKIN_NASOLABIAL_FOLD);
                            break;
                        case 12:
                            RxBus.get().post(RxBusAction.ACTION_SKIN_HIGH_LIGHT);
                            break;
                    }
                    TiBeautyAdapter.this.notifyDataSetChanged();
                }
            });
        }
    }

    /* renamed from: cn.tillusory.tiui.adapter.TiBeautyAdapter$2 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C15732 {
        static final /* synthetic */ int[] $SwitchMap$cn$tillusory$tiui$model$TiBeauty = new int[TiBeauty.values().length];

        static {
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiBeauty[TiBeauty.WHITENING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiBeauty[TiBeauty.BLEMISH_REMOVAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiBeauty[TiBeauty.LABEL_PRECISE_BEAUTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiBeauty[TiBeauty.PRECISE_BEAUTY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiBeauty[TiBeauty.TENDERNESS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiBeauty[TiBeauty.BRIGHTNESS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiBeauty[TiBeauty.SHARPNESS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiBeauty[TiBeauty.PRECISE_TENDERNESS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiBeauty[TiBeauty.DARK_CIRCLE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiBeauty[TiBeauty.CROWS_FEET.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiBeauty[TiBeauty.NASOLABIAL_FOLD.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiBeauty[TiBeauty.HIGH_LIGHT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<TiBeauty> list = this.list;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}

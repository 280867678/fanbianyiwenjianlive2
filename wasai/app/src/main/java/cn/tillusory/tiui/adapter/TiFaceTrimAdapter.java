package cn.tillusory.tiui.adapter;

import android.graphics.PorterDuff;
import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import cn.tillusory.tiui.C1559R;
import cn.tillusory.tiui.TiPanelLayout;
import cn.tillusory.tiui.model.RxBusAction;
import cn.tillusory.tiui.model.TiFaceTrim;
import cn.tillusory.tiui.model.TiSelectedPosition;
import com.hwangjr.rxbus.RxBus;
import java.util.List;

/* loaded from: classes.dex */
public class TiFaceTrimAdapter extends RecyclerView.AbstractC0647a<TiDesViewHolder> {
    public static int ITEM_CATEGORY_TITLE = 1;
    public static int ITEM_COMMON = 2;
    public static int ITEM_LABEL = 4;
    private List<TiFaceTrim> list;
    private int selectedPosition = TiSelectedPosition.POSITION_FACE_TRIM;

    public TiFaceTrimAdapter(List<TiFaceTrim> list) {
        this.list = list;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemViewType(int i) {
        return this.list.get(i).getType();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public TiDesViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == ITEM_LABEL) {
            return new TiDesViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C1559R.C1562layout.item_ti_label_face_shape, viewGroup, false));
        }
        if (i == ITEM_CATEGORY_TITLE) {
            return new TiDesCategoryViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C1559R.C1562layout.item_ti_des_category, viewGroup, false));
        }
        return new TiDesViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C1559R.C1562layout.item_ti_des, viewGroup, false));
    }

    public void onBindViewHolder(final TiDesViewHolder tiDesViewHolder, int i) {
        if (getItemViewType(i) == ITEM_LABEL) {
            tiDesViewHolder.tiTextTV.setText(this.list.get(i).getString(tiDesViewHolder.itemView.getContext()));
            if (TiPanelLayout.isFullRatio) {
                tiDesViewHolder.tiTextTV.setTextColor(tiDesViewHolder.itemView.getContext().getResources().getColor(C1559R.color.white));
            } else {
                tiDesViewHolder.tiTextTV.setTextColor(tiDesViewHolder.itemView.getContext().getResources().getColor(C1559R.color.ti_unselected));
            }
        } else {
            if (i == 0) {
                ((ViewGroup.MarginLayoutParams) tiDesViewHolder.itemView.getLayoutParams()).setMargins((int) ((tiDesViewHolder.itemView.getContext().getResources().getDisplayMetrics().density * 13.0f) + 0.5f), 0, 0, 0);
                tiDesViewHolder.itemView.requestLayout();
            } else {
                ((ViewGroup.MarginLayoutParams) tiDesViewHolder.itemView.getLayoutParams()).setMargins(0, 0, 0, 0);
                tiDesViewHolder.itemView.requestLayout();
            }
            tiDesViewHolder.tiTextTV.setText(this.list.get(i).getString(tiDesViewHolder.itemView.getContext()));
            if (tiDesViewHolder.getItemViewType() == ITEM_CATEGORY_TITLE && !TiPanelLayout.isFullRatio) {
                ((TiDesCategoryViewHolder) tiDesViewHolder).tiTitleTV.getBackground().setColorFilter(tiDesViewHolder.itemView.getResources().getColor(C1559R.color.ti_bubble_gray), PorterDuff.Mode.DARKEN);
            }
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
            tiDesViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: cn.tillusory.tiui.adapter.TiFaceTrimAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (tiDesViewHolder.getAdapterPosition() != -1) {
                        TiFaceTrimAdapter.this.selectedPosition = tiDesViewHolder.getAdapterPosition();
                        TiSelectedPosition.POSITION_FACE_TRIM = TiFaceTrimAdapter.this.selectedPosition;
                    }
                    switch (C16022.$SwitchMap$cn$tillusory$tiui$model$TiFaceTrim[((TiFaceTrim) TiFaceTrimAdapter.this.list.get(TiFaceTrimAdapter.this.selectedPosition)).ordinal()]) {
                        case 1:
                            RxBus.get().post(RxBusAction.ACTION_EYE_MAGNIFYING);
                            break;
                        case 2:
                            RxBus.get().post(RxBusAction.ACTION_CHIN_SLIMMING);
                            break;
                        case 3:
                            RxBus.get().post(RxBusAction.ACTION_FACE_NARROWING);
                            break;
                        case 4:
                            RxBus.get().post(RxBusAction.ACTION_CHEEKBONE_SLIMMING);
                            break;
                        case 5:
                            RxBus.get().post(RxBusAction.ACTION_JAWBONE_SLIMMING);
                            break;
                        case 6:
                            RxBus.get().post(RxBusAction.ACTION_JAW_TRANSFORMING);
                            break;
                        case 7:
                            RxBus.get().post(RxBusAction.ACTION_JAW_SLIMMING);
                            break;
                        case 8:
                            RxBus.get().post(RxBusAction.ACTION_FOREHEAD_TRANSFORMING);
                            break;
                        case 9:
                            RxBus.get().post(RxBusAction.ACTION_EYE_INNER_CORNERS);
                            break;
                        case 10:
                            RxBus.get().post(RxBusAction.ACTION_EYE_OUTER_CORNERS);
                            break;
                        case 11:
                            RxBus.get().post(RxBusAction.ACTION_EYE_SPACING);
                            break;
                        case 12:
                            RxBus.get().post(RxBusAction.ACTION_EYE_CORNERS);
                            break;
                        case 13:
                            RxBus.get().post(RxBusAction.ACTION_NOSE_MINIFYING);
                            break;
                        case 14:
                            RxBus.get().post(RxBusAction.ACTION_NOSE_ELONGATING);
                            break;
                        case 15:
                            RxBus.get().post(RxBusAction.ACTION_MOUTH_TRANSFORMING);
                            break;
                        case 16:
                            RxBus.get().post(RxBusAction.ACTION_MOUTH_HEIGHT);
                            break;
                        case 17:
                            RxBus.get().post(RxBusAction.ACTION_MOUTH_LIP_SIZE);
                            break;
                        case 18:
                            RxBus.get().post(RxBusAction.ACTION_MOUTH_SMILING);
                            break;
                        case 19:
                            RxBus.get().post(RxBusAction.ACTION_BROW_HEIGHT);
                            break;
                        case 20:
                            RxBus.get().post(RxBusAction.ACTION_BROW_LENGTH);
                            break;
                        case 21:
                            RxBus.get().post(RxBusAction.ACTION_BROW_SPACE);
                            break;
                        case 22:
                            RxBus.get().post(RxBusAction.ACTION_BROW_SIZE);
                            break;
                        case 23:
                            RxBus.get().post(RxBusAction.ACTION_BROW_CORNER);
                            break;
                    }
                    TiFaceTrimAdapter.this.notifyDataSetChanged();
                }
            });
        }
    }

    /* renamed from: cn.tillusory.tiui.adapter.TiFaceTrimAdapter$2 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C16022 {
        static final /* synthetic */ int[] $SwitchMap$cn$tillusory$tiui$model$TiFaceTrim = new int[TiFaceTrim.values().length];

        static {
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiFaceTrim[TiFaceTrim.EYE_MAGNIFYING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiFaceTrim[TiFaceTrim.CHIN_SLIMMING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiFaceTrim[TiFaceTrim.FACE_NARROWING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiFaceTrim[TiFaceTrim.CHEEKBONE_SLIMMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiFaceTrim[TiFaceTrim.JAWBONE_SLIMMING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiFaceTrim[TiFaceTrim.JAW_TRANSFORMING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiFaceTrim[TiFaceTrim.JAW_SLIMMING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiFaceTrim[TiFaceTrim.FOREHEAD_TRANSFORMING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiFaceTrim[TiFaceTrim.EYE_INNER_CORNERS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiFaceTrim[TiFaceTrim.EYE_OUTER_CORNERS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiFaceTrim[TiFaceTrim.EYE_SPACING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiFaceTrim[TiFaceTrim.EYE_CORNERS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiFaceTrim[TiFaceTrim.NOSE_MINIFYING.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiFaceTrim[TiFaceTrim.NOSE_ELONGATING.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiFaceTrim[TiFaceTrim.MOUTH_TRANSFORMING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiFaceTrim[TiFaceTrim.MOUTH_HEIGHT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiFaceTrim[TiFaceTrim.MOUTH_LIP_SIZE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiFaceTrim[TiFaceTrim.MOUTH_SMILING.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiFaceTrim[TiFaceTrim.BROW_HEIGHT.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiFaceTrim[TiFaceTrim.BROW_LENGTH.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiFaceTrim[TiFaceTrim.BROW_SPACE.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiFaceTrim[TiFaceTrim.BROW_SIZE.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiFaceTrim[TiFaceTrim.BROW_CORNER.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<TiFaceTrim> list = this.list;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}

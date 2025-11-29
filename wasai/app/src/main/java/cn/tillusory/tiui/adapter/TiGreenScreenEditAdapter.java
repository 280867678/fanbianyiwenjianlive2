package cn.tillusory.tiui.adapter;

import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import cn.tillusory.tiui.C1559R;
import cn.tillusory.tiui.model.RxBusAction;
import cn.tillusory.tiui.model.TiGreenScreenEdit;
import cn.tillusory.tiui.model.TiSelectedPosition;
import com.hwangjr.rxbus.RxBus;
import java.util.List;

/* loaded from: classes.dex */
public class TiGreenScreenEditAdapter extends RecyclerView.AbstractC0647a<TiGreenScreenEditViewHolder> {
    private List<TiGreenScreenEdit> list;
    private int selectedPosition = TiSelectedPosition.POSITION_GREEN_SCREEN_EDIT;

    public TiGreenScreenEditAdapter(List<TiGreenScreenEdit> list) {
        this.list = list;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public TiGreenScreenEditViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new TiGreenScreenEditViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C1559R.C1562layout.item_ti_green_screen, viewGroup, false));
    }

    public void onBindViewHolder(final TiGreenScreenEditViewHolder tiGreenScreenEditViewHolder, int i) {
        if (i == 0) {
            ((ViewGroup.MarginLayoutParams) tiGreenScreenEditViewHolder.itemView.getLayoutParams()).setMargins((int) ((tiGreenScreenEditViewHolder.itemView.getContext().getResources().getDisplayMetrics().density * 13.0f) + 0.5f), 0, 0, 0);
            tiGreenScreenEditViewHolder.itemView.requestLayout();
        } else {
            ((ViewGroup.MarginLayoutParams) tiGreenScreenEditViewHolder.itemView.getLayoutParams()).setMargins(0, 0, 0, 0);
            tiGreenScreenEditViewHolder.itemView.requestLayout();
        }
        tiGreenScreenEditViewHolder.thumbIV.setImageDrawable(this.list.get(i).getImageDrawable(tiGreenScreenEditViewHolder.itemView.getContext()));
        tiGreenScreenEditViewHolder.nameTV.setText(this.list.get(i).getString(tiGreenScreenEditViewHolder.itemView.getContext()));
        if (this.selectedPosition == i) {
            tiGreenScreenEditViewHolder.nameTV.setSelected(true);
            tiGreenScreenEditViewHolder.thumbIV.setSelected(true);
        } else {
            tiGreenScreenEditViewHolder.nameTV.setSelected(false);
            tiGreenScreenEditViewHolder.thumbIV.setSelected(false);
        }
        tiGreenScreenEditViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: cn.tillusory.tiui.adapter.TiGreenScreenEditAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TiGreenScreenEditAdapter.this.selectedPosition = tiGreenScreenEditViewHolder.getAdapterPosition();
                TiSelectedPosition.POSITION_GREEN_SCREEN_EDIT = TiGreenScreenEditAdapter.this.selectedPosition;
                switch (C16222.$SwitchMap$cn$tillusory$tiui$model$TiGreenScreenEdit[((TiGreenScreenEdit) TiGreenScreenEditAdapter.this.list.get(TiGreenScreenEditAdapter.this.selectedPosition)).ordinal()]) {
                    case 1:
                        RxBus.get().post(RxBusAction.ACTION_GREEN_SCREEN_SIMILARITY);
                        break;
                    case 2:
                        RxBus.get().post(RxBusAction.ACTION_GREEN_SCREEN_SMOOTHNESS);
                        break;
                    case 3:
                        RxBus.get().post(RxBusAction.ACTION_GREEN_SCREEN_ALPHA);
                        break;
                }
                TiGreenScreenEditAdapter.this.notifyDataSetChanged();
            }
        });
    }

    /* renamed from: cn.tillusory.tiui.adapter.TiGreenScreenEditAdapter$2 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C16222 {
        static final /* synthetic */ int[] $SwitchMap$cn$tillusory$tiui$model$TiGreenScreenEdit = new int[TiGreenScreenEdit.values().length];

        static {
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiGreenScreenEdit[TiGreenScreenEdit.SIMILARITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiGreenScreenEdit[TiGreenScreenEdit.SMOOTHNESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$cn$tillusory$tiui$model$TiGreenScreenEdit[TiGreenScreenEdit.ALPHA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<TiGreenScreenEdit> list = this.list;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}

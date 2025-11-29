package cn.tillusory.tiui.adapter;

import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import cn.tillusory.tiui.C1559R;
import cn.tillusory.tiui.NasiSDKManager;
import cn.tillusory.tiui.model.TiSelectedPosition;
import cn.tillusory.tiui.model.TiWatermarkConfig;
import com.bumptech.glide.Glide;
import com.liulishuo.okdownload.p380a.p384d.DownloadDispatcher;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class TiWatermarkAdapter extends RecyclerView.AbstractC0647a<TiStickerViewHolder> {
    private List<TiWatermarkConfig.TiWatermark> watermarkList;
    private final int ITEM_TYPE_ONE = 1;
    private final int ITEM_TYPE_TWO = 2;
    private int selectedPosition = TiSelectedPosition.POSITION_WATERMARK;
    private Map<String, String> downloadingWatermarks = new ConcurrentHashMap();

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemViewType(int i) {
        return i == 0 ? 1 : 2;
    }

    public TiWatermarkAdapter(List<TiWatermarkConfig.TiWatermark> list) {
        this.watermarkList = list;
        DownloadDispatcher.m7229a(5);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public TiStickerViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new TiStickerViewHolder(i == 1 ? LayoutInflater.from(viewGroup.getContext()).inflate(C1559R.C1562layout.item_ti_sticker_one, viewGroup, false) : LayoutInflater.from(viewGroup.getContext()).inflate(C1559R.C1562layout.item_ti_sticker, viewGroup, false));
    }

    public void onBindViewHolder(final TiStickerViewHolder tiStickerViewHolder, int i) {
        final TiWatermarkConfig.TiWatermark tiWatermark = this.watermarkList.get(tiStickerViewHolder.getAdapterPosition());
        if (this.selectedPosition == i) {
            tiStickerViewHolder.itemView.setSelected(true);
        } else {
            tiStickerViewHolder.itemView.setSelected(false);
        }
        if (tiWatermark == TiWatermarkConfig.TiWatermark.NO_WATERMARK) {
            tiStickerViewHolder.thumbIV.setImageResource(C1559R.C1560drawable.ic_ti_none_sticker);
        } else {
            Glide.m11470b(tiStickerViewHolder.itemView.getContext()).m11132a(this.watermarkList.get(i).getThumb()).m11167a(tiStickerViewHolder.thumbIV);
        }
        if (tiWatermark.isDownloaded()) {
            tiStickerViewHolder.downloadIV.setVisibility(8);
            tiStickerViewHolder.loadingIV.setVisibility(8);
            tiStickerViewHolder.stopLoadingAnimation();
        } else if (this.downloadingWatermarks.containsKey(tiWatermark.getName())) {
            tiStickerViewHolder.downloadIV.setVisibility(8);
            tiStickerViewHolder.loadingIV.setVisibility(0);
            tiStickerViewHolder.startLoadingAnimation();
        } else {
            tiStickerViewHolder.downloadIV.setVisibility(0);
            tiStickerViewHolder.loadingIV.setVisibility(8);
            tiStickerViewHolder.stopLoadingAnimation();
        }
        tiStickerViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: cn.tillusory.tiui.adapter.TiWatermarkAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!tiWatermark.isDownloaded()) {
                    if (!TiWatermarkAdapter.this.downloadingWatermarks.containsKey(tiWatermark.getName())) {
                    }
                } else if (tiStickerViewHolder.getAdapterPosition() != -1) {
                    if (tiWatermark == TiWatermarkConfig.TiWatermark.NO_WATERMARK) {
                        NasiSDKManager.setWatermark(false, 0, 0, 0, "");
                    } else {
                        NasiSDKManager.setWatermark(true, tiWatermark.getX(), tiWatermark.getY(), tiWatermark.getRatio(), tiWatermark.getName());
                    }
                    int i2 = TiWatermarkAdapter.this.selectedPosition;
                    TiWatermarkAdapter.this.selectedPosition = tiStickerViewHolder.getAdapterPosition();
                    TiSelectedPosition.POSITION_WATERMARK = TiWatermarkAdapter.this.selectedPosition;
                    TiWatermarkAdapter tiWatermarkAdapter = TiWatermarkAdapter.this;
                    tiWatermarkAdapter.notifyItemChanged(tiWatermarkAdapter.selectedPosition);
                    TiWatermarkAdapter.this.notifyItemChanged(i2);
                }
            }
        });
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<TiWatermarkConfig.TiWatermark> list = this.watermarkList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}

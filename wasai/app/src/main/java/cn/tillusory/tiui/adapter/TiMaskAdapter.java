package cn.tillusory.tiui.adapter;

import android.os.Handler;
import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import cn.tillusory.sdk.TiSDK;
import cn.tillusory.tiui.C1559R;
import cn.tillusory.tiui.NasiSDKManager;
import cn.tillusory.tiui.model.TiMaskConfig;
import cn.tillusory.tiui.model.TiSelectedPosition;
import com.bumptech.glide.Glide;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.p380a.p382b.EndCause;
import com.liulishuo.okdownload.p380a.p384d.DownloadDispatcher;
import com.liulishuo.okdownload.p380a.p390i.DownloadListener2;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class TiMaskAdapter extends RecyclerView.AbstractC0647a<TiStickerViewHolder> {
    private List<TiMaskConfig.TiMask> maskList;
    private final int ITEM_TYPE_ONE = 1;
    private final int ITEM_TYPE_TWO = 2;
    private int selectedPosition = TiSelectedPosition.POSITION_MASK;
    private Handler handler = new Handler();
    private Map<String, String> downloadingMasks = new ConcurrentHashMap();

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemViewType(int i) {
        return i == 0 ? 1 : 2;
    }

    public TiMaskAdapter(List<TiMaskConfig.TiMask> list) {
        this.maskList = list;
        DownloadDispatcher.m7229a(5);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public TiStickerViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new TiStickerViewHolder(i == 1 ? LayoutInflater.from(viewGroup.getContext()).inflate(C1559R.C1562layout.item_ti_sticker_one, viewGroup, false) : LayoutInflater.from(viewGroup.getContext()).inflate(C1559R.C1562layout.item_ti_sticker, viewGroup, false));
    }

    public void onBindViewHolder(TiStickerViewHolder tiStickerViewHolder, int i) {
        TiMaskConfig.TiMask tiMask = this.maskList.get(tiStickerViewHolder.getAdapterPosition());
        if (this.selectedPosition == i) {
            tiStickerViewHolder.itemView.setSelected(true);
        } else {
            tiStickerViewHolder.itemView.setSelected(false);
        }
        if (tiMask == TiMaskConfig.TiMask.NO_MASK) {
            tiStickerViewHolder.thumbIV.setImageResource(C1559R.C1560drawable.ic_ti_none_sticker);
        } else {
            Glide.m11470b(tiStickerViewHolder.itemView.getContext()).m11132a(this.maskList.get(i).getThumb()).m11167a(tiStickerViewHolder.thumbIV);
        }
        if (tiMask.isDownloaded()) {
            tiStickerViewHolder.downloadIV.setVisibility(8);
            tiStickerViewHolder.loadingIV.setVisibility(8);
            tiStickerViewHolder.stopLoadingAnimation();
        } else if (this.downloadingMasks.containsKey(tiMask.getName())) {
            tiStickerViewHolder.downloadIV.setVisibility(8);
            tiStickerViewHolder.loadingIV.setVisibility(0);
            tiStickerViewHolder.startLoadingAnimation();
        } else {
            tiStickerViewHolder.downloadIV.setVisibility(0);
            tiStickerViewHolder.loadingIV.setVisibility(8);
            tiStickerViewHolder.stopLoadingAnimation();
        }
        tiStickerViewHolder.itemView.setOnClickListener(new View$OnClickListenerC16331(tiMask, tiStickerViewHolder));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.tillusory.tiui.adapter.TiMaskAdapter$1 */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC16331 implements View.OnClickListener {
        final /* synthetic */ TiStickerViewHolder val$holder;
        final /* synthetic */ TiMaskConfig.TiMask val$tiMask;

        View$OnClickListenerC16331(TiMaskConfig.TiMask tiMask, TiStickerViewHolder tiStickerViewHolder) {
            this.val$tiMask = tiMask;
            this.val$holder = tiStickerViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!this.val$tiMask.isDownloaded()) {
                if (!TiMaskAdapter.this.downloadingMasks.containsKey(this.val$tiMask.getName())) {
                    if (new File(TiSDK.getMaskPath(this.val$holder.itemView.getContext()) + File.separator + this.val$tiMask.getName()).mkdirs()) {
                        String url = this.val$tiMask.getUrl();
                        new DownloadTask.C3644a(url, new File(TiSDK.getMaskPath(this.val$holder.itemView.getContext()) + File.separator + this.val$tiMask.getName())).m7038b(30).m7039a(1).m7040a().m7063a(new DownloadListener2() { // from class: cn.tillusory.tiui.adapter.TiMaskAdapter.1.1
                            @Override // com.liulishuo.okdownload.DownloadListener
                            public void taskStart(DownloadTask cVar) {
                                TiMaskAdapter.this.downloadingMasks.put(View$OnClickListenerC16331.this.val$tiMask.getName(), View$OnClickListenerC16331.this.val$tiMask.getUrl());
                                TiMaskAdapter.this.handler.post(new Runnable() { // from class: cn.tillusory.tiui.adapter.TiMaskAdapter.1.1.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        TiMaskAdapter.this.notifyDataSetChanged();
                                    }
                                });
                            }

                            @Override // com.liulishuo.okdownload.DownloadListener
                            public void taskEnd(DownloadTask cVar, EndCause aVar, final Exception exc) {
                                if (aVar == EndCause.COMPLETED) {
                                    TiMaskAdapter.this.downloadingMasks.remove(View$OnClickListenerC16331.this.val$tiMask.getName());
                                    View$OnClickListenerC16331.this.val$tiMask.setDownloaded(true);
                                    View$OnClickListenerC16331.this.val$tiMask.downloaded();
                                    TiMaskAdapter.this.handler.post(new Runnable() { // from class: cn.tillusory.tiui.adapter.TiMaskAdapter.1.1.2
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            TiMaskAdapter.this.notifyDataSetChanged();
                                        }
                                    });
                                    return;
                                }
                                TiMaskAdapter.this.downloadingMasks.remove(View$OnClickListenerC16331.this.val$tiMask.getName());
                                TiMaskAdapter.this.handler.post(new Runnable() { // from class: cn.tillusory.tiui.adapter.TiMaskAdapter.1.1.3
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        TiMaskAdapter.this.notifyDataSetChanged();
                                        if (exc != null) {
                                            Toast.makeText(View$OnClickListenerC16331.this.val$holder.itemView.getContext(), exc.getMessage(), 0).show();
                                        }
                                    }
                                });
                            }
                        });
                    }
                }
            } else if (this.val$holder.getAdapterPosition() != -1) {
                NasiSDKManager.setMask(this.val$tiMask.getName());
                int i = TiMaskAdapter.this.selectedPosition;
                TiMaskAdapter.this.selectedPosition = this.val$holder.getAdapterPosition();
                TiSelectedPosition.POSITION_MASK = TiMaskAdapter.this.selectedPosition;
                TiMaskAdapter tiMaskAdapter = TiMaskAdapter.this;
                tiMaskAdapter.notifyItemChanged(tiMaskAdapter.selectedPosition);
                TiMaskAdapter.this.notifyItemChanged(i);
            }
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<TiMaskConfig.TiMask> list = this.maskList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}

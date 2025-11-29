package cn.tillusory.tiui.adapter;

import android.os.Handler;
import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import cn.tillusory.sdk.TiSDK;
import cn.tillusory.sdk.common.TiUtils;
import cn.tillusory.tiui.C1559R;
import cn.tillusory.tiui.NasiSDKManager;
import cn.tillusory.tiui.model.TiSelectedPosition;
import cn.tillusory.tiui.model.TiStickerConfig;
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
public class TiStickerAdapter extends RecyclerView.AbstractC0647a<TiStickerViewHolder> {
    private List<TiStickerConfig.TiSticker> stickerList;
    private final int ITEM_TYPE_ONE = 1;
    private final int ITEM_TYPE_TWO = 2;
    private int selectedPosition = TiSelectedPosition.POSITION_STICKER;
    private Handler handler = new Handler();
    private Map<String, String> downloadingStickers = new ConcurrentHashMap();

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemViewType(int i) {
        return i == 0 ? 1 : 2;
    }

    public TiStickerAdapter(List<TiStickerConfig.TiSticker> list) {
        this.stickerList = list;
        DownloadDispatcher.m7229a(5);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public TiStickerViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new TiStickerViewHolder(i == 1 ? LayoutInflater.from(viewGroup.getContext()).inflate(C1559R.C1562layout.item_ti_sticker_one, viewGroup, false) : LayoutInflater.from(viewGroup.getContext()).inflate(C1559R.C1562layout.item_ti_sticker, viewGroup, false));
    }

    public void onBindViewHolder(TiStickerViewHolder tiStickerViewHolder, int i) {
        TiStickerConfig.TiSticker tiSticker = this.stickerList.get(tiStickerViewHolder.getAdapterPosition());
        if (this.selectedPosition == i) {
            tiStickerViewHolder.itemView.setSelected(true);
        } else {
            tiStickerViewHolder.itemView.setSelected(false);
        }
        if (tiSticker == TiStickerConfig.TiSticker.NO_STICKER) {
            tiStickerViewHolder.thumbIV.setImageResource(C1559R.C1560drawable.ic_ti_none_sticker);
        } else {
            Glide.m11470b(tiStickerViewHolder.itemView.getContext()).m11132a(this.stickerList.get(i).getThumb()).m11167a(tiStickerViewHolder.thumbIV);
        }
        if (tiSticker.isDownloaded()) {
            tiStickerViewHolder.downloadIV.setVisibility(8);
            tiStickerViewHolder.loadingIV.setVisibility(8);
            tiStickerViewHolder.stopLoadingAnimation();
        } else if (this.downloadingStickers.containsKey(tiSticker.getName())) {
            tiStickerViewHolder.downloadIV.setVisibility(8);
            tiStickerViewHolder.loadingIV.setVisibility(0);
            tiStickerViewHolder.startLoadingAnimation();
        } else {
            tiStickerViewHolder.downloadIV.setVisibility(0);
            tiStickerViewHolder.loadingIV.setVisibility(8);
            tiStickerViewHolder.stopLoadingAnimation();
        }
        tiStickerViewHolder.itemView.setOnClickListener(new View$OnClickListenerC16441(tiSticker, tiStickerViewHolder));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.tillusory.tiui.adapter.TiStickerAdapter$1 */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC16441 implements View.OnClickListener {
        final /* synthetic */ TiStickerViewHolder val$holder;
        final /* synthetic */ TiStickerConfig.TiSticker val$tiSticker;

        View$OnClickListenerC16441(TiStickerConfig.TiSticker tiSticker, TiStickerViewHolder tiStickerViewHolder) {
            this.val$tiSticker = tiSticker;
            this.val$holder = tiStickerViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!this.val$tiSticker.isDownloaded()) {
                if (!TiStickerAdapter.this.downloadingStickers.containsKey(this.val$tiSticker.getName())) {
                    new DownloadTask.C3644a(this.val$tiSticker.getUrl(), new File(TiSDK.getStickerPath(this.val$holder.itemView.getContext()))).m7038b(30).m7039a(1).m7040a().m7063a(new C16451());
                }
            } else if (this.val$holder.getAdapterPosition() != -1) {
                NasiSDKManager.setSticker(this.val$tiSticker.getName());
                int i = TiStickerAdapter.this.selectedPosition;
                TiStickerAdapter.this.selectedPosition = this.val$holder.getAdapterPosition();
                TiSelectedPosition.POSITION_STICKER = TiStickerAdapter.this.selectedPosition;
                TiStickerAdapter tiStickerAdapter = TiStickerAdapter.this;
                tiStickerAdapter.notifyItemChanged(tiStickerAdapter.selectedPosition);
                TiStickerAdapter.this.notifyItemChanged(i);
            }
        }

        /* renamed from: cn.tillusory.tiui.adapter.TiStickerAdapter$1$1 */
        /* loaded from: classes.dex */
        class C16451 extends DownloadListener2 {
            C16451() {
            }

            @Override // com.liulishuo.okdownload.DownloadListener
            public void taskStart(DownloadTask cVar) {
                TiStickerAdapter.this.downloadingStickers.put(View$OnClickListenerC16441.this.val$tiSticker.getName(), View$OnClickListenerC16441.this.val$tiSticker.getUrl());
                TiStickerAdapter.this.handler.post(new Runnable() { // from class: cn.tillusory.tiui.adapter.TiStickerAdapter.1.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        TiStickerAdapter.this.notifyDataSetChanged();
                    }
                });
            }

            @Override // com.liulishuo.okdownload.DownloadListener
            public void taskEnd(final DownloadTask cVar, EndCause aVar, final Exception exc) {
                TiStickerAdapter.this.downloadingStickers.remove(View$OnClickListenerC16441.this.val$tiSticker.getName());
                if (aVar == EndCause.COMPLETED) {
                    new Thread(new Runnable() { // from class: cn.tillusory.tiui.adapter.TiStickerAdapter.1.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            File file = new File(TiSDK.getStickerPath(View$OnClickListenerC16441.this.val$holder.itemView.getContext()));
                            File m = cVar.m7052m();
                            try {
                                TiUtils.unzip(m, file);
                                if (m != null) {
                                    m.delete();
                                }
                                View$OnClickListenerC16441.this.val$tiSticker.setDownloaded(true);
                                View$OnClickListenerC16441.this.val$tiSticker.downloaded();
                                TiStickerAdapter.this.handler.post(new Runnable() { // from class: cn.tillusory.tiui.adapter.TiStickerAdapter.1.1.2.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        TiStickerAdapter.this.notifyDataSetChanged();
                                    }
                                });
                            } catch (Exception unused) {
                                if (m != null) {
                                    m.delete();
                                }
                            }
                        }
                    }).start();
                } else {
                    TiStickerAdapter.this.handler.post(new Runnable() { // from class: cn.tillusory.tiui.adapter.TiStickerAdapter.1.1.3
                        @Override // java.lang.Runnable
                        public void run() {
                            TiStickerAdapter.this.notifyDataSetChanged();
                            if (exc != null) {
                                Toast.makeText(View$OnClickListenerC16441.this.val$holder.itemView.getContext(), exc.getMessage(), 0).show();
                            }
                        }
                    });
                }
            }
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<TiStickerConfig.TiSticker> list = this.stickerList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}

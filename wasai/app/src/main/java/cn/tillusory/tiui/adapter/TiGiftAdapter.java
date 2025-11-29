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
import cn.tillusory.tiui.model.TiGiftConfig;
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
public class TiGiftAdapter extends RecyclerView.AbstractC0647a<TiStickerViewHolder> {
    private List<TiGiftConfig.TiGift> giftList;
    private final int ITEM_TYPE_ONE = 1;
    private final int ITEM_TYPE_TWO = 2;
    private int selectedPosition = TiSelectedPosition.POSITION_GIFT;
    private Handler handler = new Handler();
    private Map<String, String> downloadingGifts = new ConcurrentHashMap();

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemViewType(int i) {
        return i == 0 ? 1 : 2;
    }

    public TiGiftAdapter(List<TiGiftConfig.TiGift> list) {
        this.giftList = list;
        DownloadDispatcher.m7229a(5);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public TiStickerViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new TiStickerViewHolder(i == 1 ? LayoutInflater.from(viewGroup.getContext()).inflate(C1559R.C1562layout.item_ti_sticker_one, viewGroup, false) : LayoutInflater.from(viewGroup.getContext()).inflate(C1559R.C1562layout.item_ti_sticker, viewGroup, false));
    }

    public void onBindViewHolder(TiStickerViewHolder tiStickerViewHolder, int i) {
        TiGiftConfig.TiGift tiGift = this.giftList.get(tiStickerViewHolder.getAdapterPosition());
        if (this.selectedPosition == i) {
            tiStickerViewHolder.itemView.setSelected(true);
        } else {
            tiStickerViewHolder.itemView.setSelected(false);
        }
        if (tiGift == TiGiftConfig.TiGift.NO_GIFT) {
            tiStickerViewHolder.thumbIV.setImageResource(C1559R.C1560drawable.ic_ti_none_sticker);
        } else {
            Glide.m11470b(tiStickerViewHolder.itemView.getContext()).m11132a(this.giftList.get(i).getThumb()).m11167a(tiStickerViewHolder.thumbIV);
        }
        if (tiGift.isDownloaded()) {
            tiStickerViewHolder.downloadIV.setVisibility(8);
            tiStickerViewHolder.loadingIV.setVisibility(8);
            tiStickerViewHolder.stopLoadingAnimation();
        } else if (this.downloadingGifts.containsKey(tiGift.getName())) {
            tiStickerViewHolder.downloadIV.setVisibility(8);
            tiStickerViewHolder.loadingIV.setVisibility(0);
            tiStickerViewHolder.startLoadingAnimation();
        } else {
            tiStickerViewHolder.downloadIV.setVisibility(0);
            tiStickerViewHolder.loadingIV.setVisibility(8);
            tiStickerViewHolder.stopLoadingAnimation();
        }
        tiStickerViewHolder.itemView.setOnClickListener(new View$OnClickListenerC16101(tiGift, tiStickerViewHolder));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.tillusory.tiui.adapter.TiGiftAdapter$1 */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC16101 implements View.OnClickListener {
        final /* synthetic */ TiStickerViewHolder val$holder;
        final /* synthetic */ TiGiftConfig.TiGift val$tiGift;

        View$OnClickListenerC16101(TiGiftConfig.TiGift tiGift, TiStickerViewHolder tiStickerViewHolder) {
            this.val$tiGift = tiGift;
            this.val$holder = tiStickerViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!this.val$tiGift.isDownloaded()) {
                if (!TiGiftAdapter.this.downloadingGifts.containsKey(this.val$tiGift.getName())) {
                    new DownloadTask.C3644a(this.val$tiGift.getUrl(), new File(TiSDK.getGiftPath(this.val$holder.itemView.getContext()))).m7038b(30).m7039a(1).m7040a().m7063a(new C16111());
                }
            } else if (this.val$holder.getAdapterPosition() != -1) {
                NasiSDKManager.setGift(this.val$tiGift.getName());
                int i = TiGiftAdapter.this.selectedPosition;
                TiGiftAdapter.this.selectedPosition = this.val$holder.getAdapterPosition();
                TiSelectedPosition.POSITION_GIFT = TiGiftAdapter.this.selectedPosition;
                TiGiftAdapter tiGiftAdapter = TiGiftAdapter.this;
                tiGiftAdapter.notifyItemChanged(tiGiftAdapter.selectedPosition);
                TiGiftAdapter.this.notifyItemChanged(i);
            }
        }

        /* renamed from: cn.tillusory.tiui.adapter.TiGiftAdapter$1$1 */
        /* loaded from: classes.dex */
        class C16111 extends DownloadListener2 {
            C16111() {
            }

            @Override // com.liulishuo.okdownload.DownloadListener
            public void taskStart(DownloadTask cVar) {
                TiGiftAdapter.this.downloadingGifts.put(View$OnClickListenerC16101.this.val$tiGift.getName(), View$OnClickListenerC16101.this.val$tiGift.getUrl());
                TiGiftAdapter.this.handler.post(new Runnable() { // from class: cn.tillusory.tiui.adapter.TiGiftAdapter.1.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        TiGiftAdapter.this.notifyDataSetChanged();
                    }
                });
            }

            @Override // com.liulishuo.okdownload.DownloadListener
            public void taskEnd(final DownloadTask cVar, EndCause aVar, final Exception exc) {
                TiGiftAdapter.this.downloadingGifts.remove(View$OnClickListenerC16101.this.val$tiGift.getName());
                if (aVar == EndCause.COMPLETED) {
                    new Thread(new Runnable() { // from class: cn.tillusory.tiui.adapter.TiGiftAdapter.1.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            File file = new File(TiSDK.getGiftPath(View$OnClickListenerC16101.this.val$holder.itemView.getContext()));
                            File m = cVar.m7052m();
                            try {
                                TiUtils.unzip(m, file);
                                if (m != null) {
                                    m.delete();
                                }
                                View$OnClickListenerC16101.this.val$tiGift.setDownloaded(true);
                                View$OnClickListenerC16101.this.val$tiGift.downLoaded();
                                TiGiftAdapter.this.handler.post(new Runnable() { // from class: cn.tillusory.tiui.adapter.TiGiftAdapter.1.1.2.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        TiGiftAdapter.this.notifyDataSetChanged();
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
                    TiGiftAdapter.this.handler.post(new Runnable() { // from class: cn.tillusory.tiui.adapter.TiGiftAdapter.1.1.3
                        @Override // java.lang.Runnable
                        public void run() {
                            TiGiftAdapter.this.notifyDataSetChanged();
                            if (exc != null) {
                                Toast.makeText(View$OnClickListenerC16101.this.val$holder.itemView.getContext(), exc.getMessage(), 0).show();
                            }
                        }
                    });
                }
            }
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<TiGiftConfig.TiGift> list = this.giftList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}

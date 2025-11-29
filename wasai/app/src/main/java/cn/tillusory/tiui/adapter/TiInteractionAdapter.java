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
import cn.tillusory.tiui.model.RxBusAction;
import cn.tillusory.tiui.model.TiInteractionConfig;
import cn.tillusory.tiui.model.TiSelectedPosition;
import com.bumptech.glide.Glide;
import com.hwangjr.rxbus.RxBus;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.p380a.p382b.EndCause;
import com.liulishuo.okdownload.p380a.p384d.DownloadDispatcher;
import com.liulishuo.okdownload.p380a.p390i.DownloadListener2;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class TiInteractionAdapter extends RecyclerView.AbstractC0647a<TiStickerViewHolder> {
    private List<TiInteractionConfig.TiInteraction> interactionList;
    private final int ITEM_TYPE_ONE = 1;
    private final int ITEM_TYPE_TWO = 2;
    private int selectedPosition = TiSelectedPosition.POSITION_INTERACTION;
    private Handler handler = new Handler();
    private Map<String, String> downloadingInteractions = new ConcurrentHashMap();

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemViewType(int i) {
        return i == 0 ? 1 : 2;
    }

    public TiInteractionAdapter(List<TiInteractionConfig.TiInteraction> list) {
        this.interactionList = list;
        DownloadDispatcher.m7229a(5);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public TiStickerViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new TiStickerViewHolder(i == 1 ? LayoutInflater.from(viewGroup.getContext()).inflate(C1559R.C1562layout.item_ti_sticker_one, viewGroup, false) : LayoutInflater.from(viewGroup.getContext()).inflate(C1559R.C1562layout.item_ti_sticker, viewGroup, false));
    }

    public void onBindViewHolder(TiStickerViewHolder tiStickerViewHolder, int i) {
        TiInteractionConfig.TiInteraction tiInteraction = this.interactionList.get(tiStickerViewHolder.getAdapterPosition());
        if (this.selectedPosition == i) {
            tiStickerViewHolder.itemView.setSelected(true);
        } else {
            tiStickerViewHolder.itemView.setSelected(false);
        }
        if (tiInteraction == TiInteractionConfig.TiInteraction.NO_INTERACTION) {
            tiStickerViewHolder.thumbIV.setImageResource(C1559R.C1560drawable.ic_ti_none_sticker);
        } else {
            Glide.m11470b(tiStickerViewHolder.itemView.getContext()).m11132a(this.interactionList.get(i).getThumb()).m11167a(tiStickerViewHolder.thumbIV);
        }
        if (tiInteraction.isDownloaded()) {
            tiStickerViewHolder.downloadIV.setVisibility(8);
            tiStickerViewHolder.loadingIV.setVisibility(8);
            tiStickerViewHolder.stopLoadingAnimation();
        } else if (this.downloadingInteractions.containsKey(tiInteraction.getName())) {
            tiStickerViewHolder.downloadIV.setVisibility(8);
            tiStickerViewHolder.loadingIV.setVisibility(0);
            tiStickerViewHolder.startLoadingAnimation();
        } else {
            tiStickerViewHolder.downloadIV.setVisibility(0);
            tiStickerViewHolder.loadingIV.setVisibility(8);
            tiStickerViewHolder.stopLoadingAnimation();
        }
        tiStickerViewHolder.itemView.setOnClickListener(new View$OnClickListenerC16241(tiInteraction, tiStickerViewHolder));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.tillusory.tiui.adapter.TiInteractionAdapter$1 */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC16241 implements View.OnClickListener {
        final /* synthetic */ TiStickerViewHolder val$holder;
        final /* synthetic */ TiInteractionConfig.TiInteraction val$tiInteraction;

        View$OnClickListenerC16241(TiInteractionConfig.TiInteraction tiInteraction, TiStickerViewHolder tiStickerViewHolder) {
            this.val$tiInteraction = tiInteraction;
            this.val$holder = tiStickerViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!this.val$tiInteraction.isDownloaded()) {
                if (!TiInteractionAdapter.this.downloadingInteractions.containsKey(this.val$tiInteraction.getName())) {
                    new DownloadTask.C3644a(this.val$tiInteraction.getUrl(), new File(TiSDK.getInteractionPath(this.val$holder.itemView.getContext()))).m7038b(30).m7039a(1).m7040a().m7063a(new C16251());
                }
            } else if (this.val$holder.getAdapterPosition() != -1) {
                NasiSDKManager.setInteraction(this.val$tiInteraction.getName());
                int i = TiInteractionAdapter.this.selectedPosition;
                TiInteractionAdapter.this.selectedPosition = this.val$holder.getAdapterPosition();
                TiSelectedPosition.POSITION_INTERACTION = TiInteractionAdapter.this.selectedPosition;
                TiInteractionAdapter tiInteractionAdapter = TiInteractionAdapter.this;
                tiInteractionAdapter.notifyItemChanged(tiInteractionAdapter.selectedPosition);
                TiInteractionAdapter.this.notifyItemChanged(i);
                RxBus.get().post(RxBusAction.ACTION_SHOW_INTERACTION, ((TiInteractionConfig.TiInteraction) TiInteractionAdapter.this.interactionList.get(TiInteractionAdapter.this.selectedPosition)).getHint());
            }
        }

        /* renamed from: cn.tillusory.tiui.adapter.TiInteractionAdapter$1$1 */
        /* loaded from: classes.dex */
        class C16251 extends DownloadListener2 {
            C16251() {
            }

            @Override // com.liulishuo.okdownload.DownloadListener
            public void taskStart(DownloadTask cVar) {
                TiInteractionAdapter.this.downloadingInteractions.put(View$OnClickListenerC16241.this.val$tiInteraction.getName(), View$OnClickListenerC16241.this.val$tiInteraction.getUrl());
                TiInteractionAdapter.this.handler.post(new Runnable() { // from class: cn.tillusory.tiui.adapter.TiInteractionAdapter.1.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        TiInteractionAdapter.this.notifyDataSetChanged();
                    }
                });
            }

            @Override // com.liulishuo.okdownload.DownloadListener
            public void taskEnd(final DownloadTask cVar, EndCause aVar, final Exception exc) {
                TiInteractionAdapter.this.downloadingInteractions.remove(View$OnClickListenerC16241.this.val$tiInteraction.getName());
                if (aVar == EndCause.COMPLETED) {
                    new Thread(new Runnable() { // from class: cn.tillusory.tiui.adapter.TiInteractionAdapter.1.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            File file = new File(TiSDK.getInteractionPath(View$OnClickListenerC16241.this.val$holder.itemView.getContext()));
                            File m = cVar.m7052m();
                            try {
                                TiUtils.unzip(m, file);
                                if (m != null) {
                                    m.delete();
                                }
                                View$OnClickListenerC16241.this.val$tiInteraction.setDownloaded(true);
                                View$OnClickListenerC16241.this.val$tiInteraction.downloaded();
                                TiInteractionAdapter.this.handler.post(new Runnable() { // from class: cn.tillusory.tiui.adapter.TiInteractionAdapter.1.1.2.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        TiInteractionAdapter.this.notifyDataSetChanged();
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
                    TiInteractionAdapter.this.handler.post(new Runnable() { // from class: cn.tillusory.tiui.adapter.TiInteractionAdapter.1.1.3
                        @Override // java.lang.Runnable
                        public void run() {
                            TiInteractionAdapter.this.notifyDataSetChanged();
                            if (exc != null) {
                                Toast.makeText(View$OnClickListenerC16241.this.val$holder.itemView.getContext(), exc.getMessage(), 0).show();
                            }
                        }
                    });
                }
            }
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<TiInteractionConfig.TiInteraction> list = this.interactionList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}

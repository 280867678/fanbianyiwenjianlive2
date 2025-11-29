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
import cn.tillusory.tiui.model.TiPortraitConfig;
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
public class TiPortraitAdapter extends RecyclerView.AbstractC0647a<TiStickerViewHolder> {
    private List<TiPortraitConfig.TiPortrait> portraitList;
    private final int ITEM_TYPE_ONE = 1;
    private final int ITEM_TYPE_TWO = 2;
    private int selectedPosition = TiSelectedPosition.POSITION_PORTRAIT;
    private Handler handler = new Handler();
    private Map<String, String> downloadingStickers = new ConcurrentHashMap();

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemViewType(int i) {
        return i == 0 ? 1 : 2;
    }

    public TiPortraitAdapter(List<TiPortraitConfig.TiPortrait> list) {
        this.portraitList = list;
        DownloadDispatcher.m7229a(5);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public TiStickerViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new TiStickerViewHolder(i == 1 ? LayoutInflater.from(viewGroup.getContext()).inflate(C1559R.C1562layout.item_ti_sticker_one, viewGroup, false) : LayoutInflater.from(viewGroup.getContext()).inflate(C1559R.C1562layout.item_ti_sticker, viewGroup, false));
    }

    public void onBindViewHolder(TiStickerViewHolder tiStickerViewHolder, int i) {
        TiPortraitConfig.TiPortrait tiPortrait = this.portraitList.get(tiStickerViewHolder.getAdapterPosition());
        if (this.selectedPosition == i) {
            tiStickerViewHolder.itemView.setSelected(true);
        } else {
            tiStickerViewHolder.itemView.setSelected(false);
        }
        if (tiPortrait == TiPortraitConfig.TiPortrait.NO_Portrait) {
            tiStickerViewHolder.thumbIV.setImageResource(C1559R.C1560drawable.ic_ti_none_sticker);
        } else {
            Glide.m11470b(tiStickerViewHolder.itemView.getContext()).m11132a(this.portraitList.get(i).getThumb()).m11167a(tiStickerViewHolder.thumbIV);
        }
        if (tiPortrait.isDownloaded()) {
            tiStickerViewHolder.downloadIV.setVisibility(8);
            tiStickerViewHolder.loadingIV.setVisibility(8);
            tiStickerViewHolder.stopLoadingAnimation();
        } else if (this.downloadingStickers.containsKey(tiPortrait.getName())) {
            tiStickerViewHolder.downloadIV.setVisibility(8);
            tiStickerViewHolder.loadingIV.setVisibility(0);
            tiStickerViewHolder.startLoadingAnimation();
        } else {
            tiStickerViewHolder.downloadIV.setVisibility(0);
            tiStickerViewHolder.loadingIV.setVisibility(8);
            tiStickerViewHolder.stopLoadingAnimation();
        }
        tiStickerViewHolder.itemView.setOnClickListener(new View$OnClickListenerC16381(tiPortrait, tiStickerViewHolder));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.tillusory.tiui.adapter.TiPortraitAdapter$1 */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC16381 implements View.OnClickListener {
        final /* synthetic */ TiStickerViewHolder val$holder;
        final /* synthetic */ TiPortraitConfig.TiPortrait val$tiPortrait;

        View$OnClickListenerC16381(TiPortraitConfig.TiPortrait tiPortrait, TiStickerViewHolder tiStickerViewHolder) {
            this.val$tiPortrait = tiPortrait;
            this.val$holder = tiStickerViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!this.val$tiPortrait.isDownloaded()) {
                if (!TiPortraitAdapter.this.downloadingStickers.containsKey(this.val$tiPortrait.getName())) {
                    new DownloadTask.C3644a(this.val$tiPortrait.getUrl(), new File(TiSDK.getPortraitPath(this.val$holder.itemView.getContext()))).m7038b(30).m7039a(1).m7040a().m7063a(new C16391());
                }
            } else if (this.val$holder.getAdapterPosition() != -1) {
                NasiSDKManager.setPortrait(this.val$tiPortrait.getName());
                int i = TiPortraitAdapter.this.selectedPosition;
                TiPortraitAdapter.this.selectedPosition = this.val$holder.getAdapterPosition();
                TiSelectedPosition.POSITION_PORTRAIT = TiPortraitAdapter.this.selectedPosition;
                TiPortraitAdapter tiPortraitAdapter = TiPortraitAdapter.this;
                tiPortraitAdapter.notifyItemChanged(tiPortraitAdapter.selectedPosition);
                TiPortraitAdapter.this.notifyItemChanged(i);
            }
        }

        /* renamed from: cn.tillusory.tiui.adapter.TiPortraitAdapter$1$1 */
        /* loaded from: classes.dex */
        class C16391 extends DownloadListener2 {
            C16391() {
            }

            @Override // com.liulishuo.okdownload.DownloadListener
            public void taskStart(DownloadTask cVar) {
                TiPortraitAdapter.this.downloadingStickers.put(View$OnClickListenerC16381.this.val$tiPortrait.getName(), View$OnClickListenerC16381.this.val$tiPortrait.getUrl());
                TiPortraitAdapter.this.notifyDataSetChanged();
            }

            @Override // com.liulishuo.okdownload.DownloadListener
            public void taskEnd(final DownloadTask cVar, EndCause aVar, Exception exc) {
                TiPortraitAdapter.this.downloadingStickers.remove(View$OnClickListenerC16381.this.val$tiPortrait.getName());
                if (aVar == EndCause.COMPLETED) {
                    new Thread(new Runnable() { // from class: cn.tillusory.tiui.adapter.TiPortraitAdapter.1.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            File file = new File(TiSDK.getPortraitPath(View$OnClickListenerC16381.this.val$holder.itemView.getContext()));
                            File m = cVar.m7052m();
                            try {
                                TiUtils.unzip(m, file);
                                if (m != null) {
                                    m.delete();
                                }
                                View$OnClickListenerC16381.this.val$tiPortrait.setDownloaded(true);
                                View$OnClickListenerC16381.this.val$tiPortrait.downloaded();
                                TiPortraitAdapter.this.handler.post(new Runnable() { // from class: cn.tillusory.tiui.adapter.TiPortraitAdapter.1.1.1.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        TiPortraitAdapter.this.notifyDataSetChanged();
                                    }
                                });
                            } catch (Exception unused) {
                                if (m != null) {
                                    m.delete();
                                }
                            }
                        }
                    }).start();
                    return;
                }
                TiPortraitAdapter.this.notifyDataSetChanged();
                if (exc != null) {
                    Toast.makeText(View$OnClickListenerC16381.this.val$holder.itemView.getContext(), exc.getMessage(), 0).show();
                }
            }
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<TiPortraitConfig.TiPortrait> list = this.portraitList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}

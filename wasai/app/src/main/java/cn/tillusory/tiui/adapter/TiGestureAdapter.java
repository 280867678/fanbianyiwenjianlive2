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
import cn.tillusory.tiui.model.TiGestureConfig;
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
public class TiGestureAdapter extends RecyclerView.AbstractC0647a<TiStickerViewHolder> {
    private List<TiGestureConfig.TiGesture> gestureList;
    private final int ITEM_TYPE_ONE = 1;
    private final int ITEM_TYPE_TWO = 2;
    private int selectedPosition = TiSelectedPosition.POSITION_GESTURE;
    private Handler handler = new Handler();
    private Map<String, String> downloadingInteractions = new ConcurrentHashMap();

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemViewType(int i) {
        return i == 0 ? 1 : 2;
    }

    public TiGestureAdapter(List<TiGestureConfig.TiGesture> list) {
        this.gestureList = list;
        DownloadDispatcher.m7229a(5);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public TiStickerViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new TiStickerViewHolder(i == 1 ? LayoutInflater.from(viewGroup.getContext()).inflate(C1559R.C1562layout.item_ti_sticker_one, viewGroup, false) : LayoutInflater.from(viewGroup.getContext()).inflate(C1559R.C1562layout.item_ti_sticker, viewGroup, false));
    }

    public void onBindViewHolder(TiStickerViewHolder tiStickerViewHolder, int i) {
        TiGestureConfig.TiGesture tiGesture = this.gestureList.get(tiStickerViewHolder.getAdapterPosition());
        if (this.selectedPosition == i) {
            tiStickerViewHolder.itemView.setSelected(true);
        } else {
            tiStickerViewHolder.itemView.setSelected(false);
        }
        if (tiGesture == TiGestureConfig.TiGesture.NO_Gesture) {
            tiStickerViewHolder.thumbIV.setImageResource(C1559R.C1560drawable.ic_ti_none_sticker);
        } else {
            Glide.m11470b(tiStickerViewHolder.itemView.getContext()).m11132a(this.gestureList.get(i).getThumb()).m11167a(tiStickerViewHolder.thumbIV);
        }
        if (tiGesture.isDownloaded()) {
            tiStickerViewHolder.downloadIV.setVisibility(8);
            tiStickerViewHolder.loadingIV.setVisibility(8);
            tiStickerViewHolder.stopLoadingAnimation();
        } else if (this.downloadingInteractions.containsKey(tiGesture.getName())) {
            tiStickerViewHolder.downloadIV.setVisibility(8);
            tiStickerViewHolder.loadingIV.setVisibility(0);
            tiStickerViewHolder.startLoadingAnimation();
        } else {
            tiStickerViewHolder.downloadIV.setVisibility(0);
            tiStickerViewHolder.loadingIV.setVisibility(8);
            tiStickerViewHolder.stopLoadingAnimation();
        }
        tiStickerViewHolder.itemView.setOnClickListener(new View$OnClickListenerC16041(tiGesture, tiStickerViewHolder));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.tillusory.tiui.adapter.TiGestureAdapter$1 */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC16041 implements View.OnClickListener {
        final /* synthetic */ TiStickerViewHolder val$holder;
        final /* synthetic */ TiGestureConfig.TiGesture val$tiGesture;

        View$OnClickListenerC16041(TiGestureConfig.TiGesture tiGesture, TiStickerViewHolder tiStickerViewHolder) {
            this.val$tiGesture = tiGesture;
            this.val$holder = tiStickerViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!this.val$tiGesture.isDownloaded()) {
                if (!TiGestureAdapter.this.downloadingInteractions.containsKey(this.val$tiGesture.getName())) {
                    new DownloadTask.C3644a(this.val$tiGesture.getUrl(), new File(TiSDK.getGesturePath(this.val$holder.itemView.getContext()))).m7038b(30).m7039a(1).m7040a().m7063a(new C16051());
                }
            } else if (this.val$holder.getAdapterPosition() != -1) {
                NasiSDKManager.setGesture(this.val$tiGesture.getName());
                int i = TiGestureAdapter.this.selectedPosition;
                TiGestureAdapter.this.selectedPosition = this.val$holder.getAdapterPosition();
                TiSelectedPosition.POSITION_GESTURE = TiGestureAdapter.this.selectedPosition;
                TiGestureAdapter tiGestureAdapter = TiGestureAdapter.this;
                tiGestureAdapter.notifyItemChanged(tiGestureAdapter.selectedPosition);
                TiGestureAdapter.this.notifyItemChanged(i);
                RxBus.get().post(RxBusAction.ACTION_SHOW_GESTURE, ((TiGestureConfig.TiGesture) TiGestureAdapter.this.gestureList.get(TiGestureAdapter.this.selectedPosition)).getHint());
            }
        }

        /* renamed from: cn.tillusory.tiui.adapter.TiGestureAdapter$1$1 */
        /* loaded from: classes.dex */
        class C16051 extends DownloadListener2 {
            C16051() {
            }

            @Override // com.liulishuo.okdownload.DownloadListener
            public void taskStart(DownloadTask cVar) {
                TiGestureAdapter.this.downloadingInteractions.put(View$OnClickListenerC16041.this.val$tiGesture.getName(), View$OnClickListenerC16041.this.val$tiGesture.getUrl());
                TiGestureAdapter.this.handler.post(new Runnable() { // from class: cn.tillusory.tiui.adapter.TiGestureAdapter.1.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        TiGestureAdapter.this.notifyDataSetChanged();
                    }
                });
            }

            @Override // com.liulishuo.okdownload.DownloadListener
            public void taskEnd(final DownloadTask cVar, EndCause aVar, final Exception exc) {
                TiGestureAdapter.this.downloadingInteractions.remove(View$OnClickListenerC16041.this.val$tiGesture.getName());
                if (aVar == EndCause.COMPLETED) {
                    new Thread(new Runnable() { // from class: cn.tillusory.tiui.adapter.TiGestureAdapter.1.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            File file = new File(TiSDK.getGesturePath(View$OnClickListenerC16041.this.val$holder.itemView.getContext()));
                            File m = cVar.m7052m();
                            try {
                                TiUtils.unzip(m, file);
                                if (m != null) {
                                    m.delete();
                                }
                                View$OnClickListenerC16041.this.val$tiGesture.setDownloaded(true);
                                View$OnClickListenerC16041.this.val$tiGesture.downloaded();
                                TiGestureAdapter.this.handler.post(new Runnable() { // from class: cn.tillusory.tiui.adapter.TiGestureAdapter.1.1.2.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        TiGestureAdapter.this.notifyDataSetChanged();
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
                    TiGestureAdapter.this.handler.post(new Runnable() { // from class: cn.tillusory.tiui.adapter.TiGestureAdapter.1.1.3
                        @Override // java.lang.Runnable
                        public void run() {
                            TiGestureAdapter.this.notifyDataSetChanged();
                            if (exc != null) {
                                Toast.makeText(View$OnClickListenerC16041.this.val$holder.itemView.getContext(), exc.getMessage(), 0).show();
                            }
                        }
                    });
                }
            }
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<TiGestureConfig.TiGesture> list = this.gestureList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}

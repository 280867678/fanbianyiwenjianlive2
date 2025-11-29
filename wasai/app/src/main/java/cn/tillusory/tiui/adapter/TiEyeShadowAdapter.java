package cn.tillusory.tiui.adapter;

import android.os.Handler;
import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import cn.tillusory.sdk.TiSDK;
import cn.tillusory.tiui.C1559R;
import cn.tillusory.tiui.TiPanelLayout;
import cn.tillusory.tiui.model.RxBusAction;
import cn.tillusory.tiui.model.TiMakeupConfig;
import cn.tillusory.tiui.model.TiMakeupText;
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
public class TiEyeShadowAdapter extends RecyclerView.AbstractC0647a<TiMakeupItemViewHolder> {
    private List<TiMakeupConfig.TiMakeup> list;
    private final List<TiMakeupText> textList;
    private int selectedPosition = TiSelectedPosition.POSITION_EYESHADOW;
    private Handler handler = new Handler();
    private Map<String, String> downloadingMakeups = new ConcurrentHashMap();

    public TiEyeShadowAdapter(List<TiMakeupConfig.TiMakeup> list, List<TiMakeupText> list2) {
        this.list = list;
        this.textList = list2;
        DownloadDispatcher.m7229a(5);
    }

    public void setSelectedPosition(int i) {
        this.selectedPosition = i;
        TiSelectedPosition.POSITION_EYESHADOW = i;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public TiMakeupItemViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new TiMakeupItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C1559R.C1562layout.item_ti_makeup, viewGroup, false));
    }

    public void onBindViewHolder(TiMakeupItemViewHolder tiMakeupItemViewHolder, int i) {
        TiMakeupConfig.TiMakeup tiMakeup = this.list.get(tiMakeupItemViewHolder.getAdapterPosition());
        if (this.selectedPosition == i) {
            tiMakeupItemViewHolder.itemView.setSelected(true);
        } else {
            tiMakeupItemViewHolder.itemView.setSelected(false);
        }
        if (tiMakeup == TiMakeupConfig.TiMakeup.NO_MAKEUP) {
            tiMakeupItemViewHolder.thumbIV.setImageResource(C1559R.C1560drawable.ic_ti_none);
        } else {
            Glide.m11470b(tiMakeupItemViewHolder.itemView.getContext()).m11132a(this.list.get(i).getThumb()).m11167a(tiMakeupItemViewHolder.thumbIV);
        }
        tiMakeupItemViewHolder.nameTV.setText(this.textList.get(i).getString(tiMakeupItemViewHolder.itemView.getContext()));
        if (TiPanelLayout.isFullRatio) {
            tiMakeupItemViewHolder.nameTV.setTextColor(tiMakeupItemViewHolder.itemView.getContext().getResources().getColorStateList(C1559R.color.color_ti_selector_full));
        } else {
            tiMakeupItemViewHolder.nameTV.setTextColor(tiMakeupItemViewHolder.itemView.getContext().getResources().getColorStateList(C1559R.color.color_ti_selector_not_full));
        }
        if (tiMakeup.isDownloaded()) {
            tiMakeupItemViewHolder.downloadIV.setVisibility(8);
            tiMakeupItemViewHolder.loadingIV.setVisibility(8);
            tiMakeupItemViewHolder.stopLoadingAnimation();
        } else if (this.downloadingMakeups.containsKey(tiMakeup.getName())) {
            tiMakeupItemViewHolder.downloadIV.setVisibility(8);
            tiMakeupItemViewHolder.loadingIV.setVisibility(0);
            tiMakeupItemViewHolder.startLoadingAnimation();
        } else {
            tiMakeupItemViewHolder.downloadIV.setVisibility(0);
            tiMakeupItemViewHolder.loadingIV.setVisibility(8);
            tiMakeupItemViewHolder.stopLoadingAnimation();
        }
        tiMakeupItemViewHolder.itemView.setOnClickListener(new View$OnClickListenerC15901(tiMakeup, tiMakeupItemViewHolder));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.tillusory.tiui.adapter.TiEyeShadowAdapter$1 */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC15901 implements View.OnClickListener {
        final /* synthetic */ TiMakeupItemViewHolder val$holder;
        final /* synthetic */ TiMakeupConfig.TiMakeup val$tiMakeup;

        View$OnClickListenerC15901(TiMakeupConfig.TiMakeup tiMakeup, TiMakeupItemViewHolder tiMakeupItemViewHolder) {
            this.val$tiMakeup = tiMakeup;
            this.val$holder = tiMakeupItemViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.val$tiMakeup.isDownloaded()) {
                if (this.val$holder.getAdapterPosition() != -1) {
                    int i = TiEyeShadowAdapter.this.selectedPosition;
                    TiEyeShadowAdapter.this.selectedPosition = this.val$holder.getAdapterPosition();
                    TiSelectedPosition.POSITION_EYESHADOW = TiEyeShadowAdapter.this.selectedPosition;
                    TiEyeShadowAdapter tiEyeShadowAdapter = TiEyeShadowAdapter.this;
                    tiEyeShadowAdapter.notifyItemChanged(tiEyeShadowAdapter.selectedPosition);
                    TiEyeShadowAdapter.this.notifyItemChanged(i);
                }
                RxBus.get().post(RxBusAction.ACTION_EYESHADOW, ((TiMakeupConfig.TiMakeup) TiEyeShadowAdapter.this.list.get(TiEyeShadowAdapter.this.selectedPosition)).getName());
            } else if (!TiEyeShadowAdapter.this.downloadingMakeups.containsKey(this.val$tiMakeup.getName())) {
                if (!new File(TiSDK.getMakeupPath(this.val$holder.itemView.getContext()) + File.separator + this.val$tiMakeup.getType() + File.separator + this.val$tiMakeup.getName()).exists()) {
                    if (!new File(TiSDK.getMakeupPath(this.val$holder.itemView.getContext()) + File.separator + this.val$tiMakeup.getType() + File.separator + this.val$tiMakeup.getName()).mkdirs()) {
                        return;
                    }
                }
                String url = this.val$tiMakeup.getUrl();
                new DownloadTask.C3644a(url, new File(TiSDK.getMakeupPath(this.val$holder.itemView.getContext()) + File.separator + this.val$tiMakeup.getType() + File.separator + this.val$tiMakeup.getName())).m7038b(30).m7040a().m7063a(new DownloadListener2() { // from class: cn.tillusory.tiui.adapter.TiEyeShadowAdapter.1.1
                    @Override // com.liulishuo.okdownload.DownloadListener
                    public void taskStart(DownloadTask cVar) {
                        TiEyeShadowAdapter.this.downloadingMakeups.put(View$OnClickListenerC15901.this.val$tiMakeup.getName(), View$OnClickListenerC15901.this.val$tiMakeup.getUrl());
                        TiEyeShadowAdapter.this.handler.post(new Runnable() { // from class: cn.tillusory.tiui.adapter.TiEyeShadowAdapter.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                TiEyeShadowAdapter.this.notifyDataSetChanged();
                            }
                        });
                    }

                    @Override // com.liulishuo.okdownload.DownloadListener
                    public void taskEnd(DownloadTask cVar, EndCause aVar, final Exception exc) {
                        if (aVar == EndCause.COMPLETED) {
                            TiEyeShadowAdapter.this.downloadingMakeups.remove(View$OnClickListenerC15901.this.val$tiMakeup.getName());
                            View$OnClickListenerC15901.this.val$tiMakeup.setDownloaded(true);
                            View$OnClickListenerC15901.this.val$tiMakeup.downloaded();
                            TiEyeShadowAdapter.this.handler.post(new Runnable() { // from class: cn.tillusory.tiui.adapter.TiEyeShadowAdapter.1.1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    TiEyeShadowAdapter.this.notifyDataSetChanged();
                                }
                            });
                            return;
                        }
                        TiEyeShadowAdapter.this.downloadingMakeups.remove(View$OnClickListenerC15901.this.val$tiMakeup.getName());
                        TiEyeShadowAdapter.this.handler.post(new Runnable() { // from class: cn.tillusory.tiui.adapter.TiEyeShadowAdapter.1.1.3
                            @Override // java.lang.Runnable
                            public void run() {
                                TiEyeShadowAdapter.this.notifyDataSetChanged();
                                if (exc != null) {
                                    Toast.makeText(View$OnClickListenerC15901.this.val$holder.itemView.getContext(), exc.getMessage(), 0).show();
                                }
                            }
                        });
                    }
                });
            }
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<TiMakeupConfig.TiMakeup> list = this.list;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}

package com.limit.cache.adapter;

import android.annotation.SuppressLint;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.arialyy.aria.core.common.AbsEntity;
import com.arialyy.aria.core.download.DownloadEntity;
import com.arialyy.aria.core.download.DownloadGroupEntity;
import com.arialyy.aria.util.CommonUtil;
import com.blankj.utilcode.util.C3364g;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.CacheMovie;
import com.limit.cache.p337d.C5361n;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p089d.p090a.p093l.C1444i;
import p063c.p089d.p090a.p093l.C1449m;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public class DownloadMovieAdapter extends BaseQuickAdapter<CacheMovie, BaseViewHolder> {

    /* renamed from: a */
    private final Map<String, Integer> f20540a = new ConcurrentHashMap();

    /* renamed from: b */
    private boolean f20541b = false;

    /* JADX WARN: Multi-variable type inference failed */
    public DownloadMovieAdapter(List<CacheMovie> list) {
        super(R.layout.item_downloading, list);
        this.mData = list;
        for (int i = 0; i < list.size(); i++) {
            this.f20540a.put(m23387c(((CacheMovie) list.get(i)).getEntity()), Integer.valueOf(i));
        }
    }

    /* renamed from: c */
    private String m23387c(AbsEntity absEntity) {
        return absEntity instanceof DownloadEntity ? ((DownloadEntity) absEntity).getUrl() : absEntity instanceof DownloadGroupEntity ? ((DownloadGroupEntity) absEntity).getGroupHash() : "";
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: d */
    private void m23388d(BaseViewHolder baseViewHolder, CacheMovie cacheMovie) {
        String str;
        String str2;
        AbsEntity entity = cacheMovie.getEntity();
        ProgressBar progressBar = (ProgressBar) baseViewHolder.getView(R.id.pb_loading);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tvSpeed);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_title);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tvProgress);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.ivPause);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tvPause);
        imageView.setVisibility(8);
        textView4.setVisibility(8);
        if (entity == null) {
            return;
        }
        long m15443e = C3364g.m15443e(C1449m.m7391b());
        C1441g.m7353a("availablesize:" + m15443e);
        switch (entity.getState()) {
            case -1:
            case 3:
            case 6:
                if (m15443e >= IjkMediaMeta.AV_CH_STEREO_RIGHT) {
                    if (entity.getId() < 0) {
                        m23391m(cacheMovie);
                    } else {
                        m23390j(cacheMovie);
                    }
                    str = "请稍等...";
                    textView.setText(str);
                    break;
                } else {
                    C5361n.m23922g(entity, this.mContext);
                    ToastUtils.m15310r("空间不足！！！");
                    return;
                }
            case 0:
                str2 = "下载失败";
                textView.setText(str2);
                imageView.setVisibility(0);
                textView4.setVisibility(0);
                break;
            case 1:
                progressBar.setVisibility(4);
                textView.setText(C1444i.m7368a(entity.getCompleteTime(), "yyyy.MM.dd") + "下载");
                textView3.setVisibility(4);
                C1441g.m7353a("下载完成，准备下载下一个");
                break;
            case 2:
                str2 = "已暂停";
                textView.setText(str2);
                imageView.setVisibility(0);
                textView4.setVisibility(0);
                break;
            case 4:
            case 5:
                if (m15443e >= IjkMediaMeta.AV_CH_STEREO_RIGHT) {
                    progressBar.setVisibility(0);
                    textView3.setVisibility(0);
                    str = entity.getConvertSpeed();
                    textView.setText(str);
                    break;
                } else {
                    C5361n.m23922g(entity, this.mContext);
                    ToastUtils.m15310r("空间不足！！！");
                    return;
                }
        }
        progressBar.setProgress(entity.getPercent());
        textView2.setText(cacheMovie.getTitle());
    }

    /* renamed from: f */
    private synchronized int m23389f(String str) {
        for (String str2 : this.f20540a.keySet()) {
            if (str2.equals(str)) {
                return this.f20540a.get(str2).intValue();
            }
        }
        return -1;
    }

    /* renamed from: j */
    private void m23390j(CacheMovie cacheMovie) {
        AbsEntity entity = cacheMovie.getEntity();
        int taskType = entity.getTaskType();
        if (taskType == 1 || taskType == 7) {
            C5361n.m23923h(entity, this.mContext);
        }
    }

    /* renamed from: m */
    private void m23391m(CacheMovie cacheMovie) {
        int taskType = cacheMovie.getEntity().getTaskType();
        if (taskType == 1 || taskType == 7) {
            C5361n.m23918c(cacheMovie.getTitle(), cacheMovie.getUrl(), this.mContext);
        }
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: n */
    private void m23392n(BaseViewHolder baseViewHolder, AbsEntity absEntity) {
        long m15443e = C3364g.m15443e(C1449m.m7391b());
        C1441g.m7353a("availablesize:" + m15443e);
        if (m15443e < IjkMediaMeta.AV_CH_STEREO_RIGHT) {
            C5361n.m23922g(absEntity, this.mContext);
            ToastUtils.m15310r("空间不足！！！");
            return;
        }
        ProgressBar progressBar = (ProgressBar) baseViewHolder.getView(R.id.pb_loading);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tvProgress);
        ((TextView) baseViewHolder.getView(R.id.tvSpeed)).setText(absEntity.getConvertSpeed());
        if (absEntity.getTaskType() == 7 || absEntity.getTaskType() == 8) {
            if (absEntity.getPercent() != 0) {
                progressBar.setProgress(absEntity.getPercent());
            }
            textView.setText(CommonUtil.formatFileSize(absEntity.getCurrentProgress()));
            return;
        }
        long fileSize = absEntity.getFileSize();
        long currentProgress = absEntity.getCurrentProgress();
        int i = fileSize == 0 ? 0 : (int) ((100 * currentProgress) / fileSize);
        textView.setText(CommonUtil.formatFileSize(currentProgress) + "/" + CommonUtil.formatFileSize(fileSize));
        progressBar.setProgress(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @SuppressLint({"SetTextI18n"})
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, CacheMovie cacheMovie) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_check);
        C1444i.m7378k(cacheMovie.getTitle(), (TextView) baseViewHolder.getView(R.id.tv_title));
        C1427c.m7326c((ImageView) baseViewHolder.getView(R.id.iv_cover), cacheMovie.getCover());
        imageView.setVisibility(this.f20541b ? 0 : 8);
        imageView.setImageResource(cacheMovie.isSelected() ? R.drawable.icon_checked : R.drawable.icon_uncheck);
        m23388d(baseViewHolder, cacheMovie);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: b */
    public void convertPayloads(BaseViewHolder baseViewHolder, CacheMovie cacheMovie, List<Object> list) {
        super.convertPayloads(baseViewHolder, cacheMovie, list);
        m23392n(baseViewHolder, (AbsEntity) list.get(0));
    }

    /* renamed from: e */
    public void mo19235e() {
        this.f20541b = false;
        notifyDataSetChanged();
    }

    /* renamed from: g */
    public boolean mo19236g() {
        for (CacheMovie cacheMovie : getData()) {
            if (!cacheMovie.isSelected()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    public boolean mo19237h() {
        for (CacheMovie cacheMovie : getData()) {
            if (cacheMovie.isSelected()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: i */
    public boolean mo19238i() {
        return this.f20541b;
    }

    /* renamed from: k */
    public synchronized void mo19239k(AbsEntity absEntity) {
        if (absEntity == null) {
            return;
        }
        int m23389f = m23389f(absEntity.getKey());
        if (m23389f != -1 && m23389f < this.mData.size()) {
            for (T t : this.mData) {
                if (t.getEntity().getKey().equals(absEntity.getKey())) {
                    this.mData.set(m23389f, t);
                }
            }
            notifyItemChanged(m23389f, absEntity);
        }
    }

    /* renamed from: l */
    public void mo19240l() {
        this.f20541b = true;
        notifyDataSetChanged();
    }

    /* renamed from: o */
    public synchronized void mo19241o(AbsEntity absEntity) {
        if (this.mData.isEmpty()) {
            return;
        }
        if (absEntity.getState() != 7) {
            int m23389f = m23389f(m23387c(absEntity));
            if (m23389f != -1 && m23389f < this.mData.size()) {
                for (T t : this.mData) {
                    if (t != null && t.getEntity() != null && t.getEntity().getKey() != null && t.getEntity().getKey().equals(absEntity.getKey())) {
                        t.setEntity(absEntity);
                        this.mData.set(m23389f, t);
                    }
                }
                notifyItemChanged(m23389f);
            }
            return;
        }
        for (T t2 : this.mData) {
            if (t2.getEntity().getKey().equals(absEntity.getKey())) {
                this.mData.remove(t2);
            }
        }
        this.f20540a.clear();
        int i = 0;
        for (T t3 : this.mData) {
            this.f20540a.put(m23387c(t3.getEntity()), Integer.valueOf(i));
            i++;
        }
        notifyDataSetChanged();
    }
}

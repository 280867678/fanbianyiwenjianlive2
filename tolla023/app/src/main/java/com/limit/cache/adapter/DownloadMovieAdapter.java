package com.limit.cache.adapter;

import android.annotation.SuppressLint;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.arialyy.aria.core.common.AbsEntity;
import com.arialyy.aria.core.download.DownloadEntity;
import com.arialyy.aria.core.download.DownloadGroupEntity;
import com.arialyy.aria.util.CommonUtil;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.CacheMovie;
import com.limit.cache.p341d.C5487o;
import com.p490wr.p491xf0493707.R;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1478j;

/* loaded from: classes.dex */
public class DownloadMovieAdapter extends BaseQuickAdapter<CacheMovie, BaseViewHolder> {

    /* renamed from: a */
    private final Map<String, Integer> f22890a = new ConcurrentHashMap();

    /* renamed from: b */
    private boolean f22891b = false;

    /* JADX WARN: Multi-variable type inference failed */
    public DownloadMovieAdapter(List<CacheMovie> list) {
        super(R.layout.item_downloading, list);
        this.mData = list;
        for (int i = 0; i < list.size(); i++) {
            this.f22890a.put(m8745c(((CacheMovie) list.get(i)).getEntity()), Integer.valueOf(i));
        }
    }

    /* renamed from: c */
    private String m8745c(AbsEntity absEntity) {
        return absEntity instanceof DownloadEntity ? ((DownloadEntity) absEntity).getUrl() : absEntity instanceof DownloadGroupEntity ? ((DownloadGroupEntity) absEntity).getGroupHash() : "";
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: d */
    private void m8744d(BaseViewHolder baseViewHolder, CacheMovie cacheMovie) {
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
        switch (entity.getState()) {
            case -1:
            case 3:
            case 6:
                if (entity.getId() < 0) {
                    m8735m(cacheMovie);
                } else {
                    m8738j(cacheMovie);
                }
                str = "请稍等...";
                textView.setText(str);
                break;
            case 0:
                str2 = "下载失败";
                textView.setText(str2);
                imageView.setVisibility(0);
                textView4.setVisibility(0);
                break;
            case 1:
                progressBar.setVisibility(4);
                textView.setText(C1478j.m21693a(entity.getCompleteTime(), "yyyy.MM.dd") + "下载");
                textView3.setVisibility(4);
                break;
            case 2:
                str2 = "已暂停";
                textView.setText(str2);
                imageView.setVisibility(0);
                textView4.setVisibility(0);
                break;
            case 4:
            case 5:
                str = entity.getConvertSpeed();
                textView.setText(str);
                break;
        }
        progressBar.setProgress(entity.getPercent());
        textView2.setText(cacheMovie.getTitle());
    }

    /* renamed from: f */
    private synchronized int m8742f(String str) {
        for (String str2 : this.f22890a.keySet()) {
            if (str2.equals(str)) {
                return this.f22890a.get(str2).intValue();
            }
        }
        return -1;
    }

    /* renamed from: j */
    private void m8738j(CacheMovie cacheMovie) {
        AbsEntity entity = cacheMovie.getEntity();
        int taskType = entity.getTaskType();
        if (taskType == 1 || taskType == 7) {
            C5487o.m8206h(entity, this.mContext);
        }
    }

    /* renamed from: m */
    private void m8735m(CacheMovie cacheMovie) {
        int taskType = cacheMovie.getEntity().getTaskType();
        if (taskType == 1 || taskType == 7) {
            C5487o.m8211c(cacheMovie.getTitle(), cacheMovie.getUrl(), this.mContext);
        }
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: n */
    private void m8734n(BaseViewHolder baseViewHolder, AbsEntity absEntity) {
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
        C1478j.m21679o(cacheMovie.getTitle(), (TextView) baseViewHolder.getView(R.id.tv_title));
        C1457d.m21751c((ImageView) baseViewHolder.getView(R.id.iv_cover), cacheMovie.getCover());
        imageView.setVisibility(this.f22891b ? 0 : 8);
        imageView.setImageResource(cacheMovie.isSelected() ? R.drawable.icon_checked : R.drawable.icon_uncheck);
        m8744d(baseViewHolder, cacheMovie);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: b */
    public void convertPayloads(BaseViewHolder baseViewHolder, CacheMovie cacheMovie, List<Object> list) {
        super.convertPayloads(baseViewHolder, cacheMovie, list);
        m8734n(baseViewHolder, (AbsEntity) list.get(0));
    }

    /* renamed from: e */
    public void m8743e() {
        this.f22891b = false;
        notifyDataSetChanged();
    }

    /* renamed from: g */
    public boolean m8741g() {
        for (CacheMovie cacheMovie : getData()) {
            if (!cacheMovie.isSelected()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    public boolean m8740h() {
        for (CacheMovie cacheMovie : getData()) {
            if (cacheMovie.isSelected()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: i */
    public boolean m8739i() {
        return this.f22891b;
    }

    /* renamed from: k */
    public synchronized void m8737k(AbsEntity absEntity) {
        if (absEntity == null) {
            return;
        }
        int m8742f = m8742f(absEntity.getKey());
        if (m8742f != -1 && m8742f < this.mData.size()) {
            for (T t : this.mData) {
                if (t.getEntity().getKey().equals(absEntity.getKey())) {
                    this.mData.set(m8742f, t);
                }
            }
            notifyItemChanged(m8742f, absEntity);
        }
    }

    /* renamed from: l */
    public void m8736l() {
        this.f22891b = true;
        notifyDataSetChanged();
    }

    /* renamed from: o */
    public synchronized void m8733o(AbsEntity absEntity) {
        if (this.mData.isEmpty()) {
            return;
        }
        if (absEntity.getState() != 7) {
            int m8742f = m8742f(m8745c(absEntity));
            if (m8742f != -1 && m8742f < this.mData.size()) {
                for (T t : this.mData) {
                    if (t != null && t.getEntity() != null && t.getEntity().getKey() != null && t.getEntity().getKey().equals(absEntity.getKey())) {
                        t.setEntity(absEntity);
                        this.mData.set(m8742f, t);
                    }
                }
                notifyItemChanged(m8742f);
            }
            return;
        }
        for (T t2 : this.mData) {
            if (t2.getEntity().getKey().equals(absEntity.getKey())) {
                this.mData.remove(t2);
            }
        }
        this.f22890a.clear();
        int i = 0;
        for (T t3 : this.mData) {
            this.f22890a.put(m8745c(t3.getEntity()), Integer.valueOf(i));
            i++;
        }
        notifyDataSetChanged();
    }
}

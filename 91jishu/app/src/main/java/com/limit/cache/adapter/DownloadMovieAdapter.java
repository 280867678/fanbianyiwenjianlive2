package com.limit.cache.adapter;

import android.annotation.SuppressLint;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.arialyy.aria.core.common.AbsEntity;
import com.arialyy.aria.core.download.DownloadEntity;
import com.arialyy.aria.core.download.DownloadGroupEntity;
import com.arialyy.aria.util.CommonUtil;
import com.blankj.utilcode.util.C3382g;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.CacheMovie;
import com.limit.cache.p336d.C5386n;
import com.p481cw.p482x173d658.R;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p089d.p090a.p093l.C1462i;
import p063c.p089d.p090a.p093l.C1467m;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public class DownloadMovieAdapter extends BaseQuickAdapter<CacheMovie, BaseViewHolder> {

    /* renamed from: a */
    private final Map<String, Integer> f22693a = new ConcurrentHashMap();

    /* renamed from: b */
    private boolean f22694b = false;

    /* JADX WARN: Multi-variable type inference failed */
    public DownloadMovieAdapter(List<CacheMovie> list) {
        super(R.layout.item_downloading, list);
        this.mData = list;
        for (int i = 0; i < list.size(); i++) {
            this.f22693a.put(m7844c(((CacheMovie) list.get(i)).getEntity()), Integer.valueOf(i));
        }
    }

    /* renamed from: c */
    private String m7844c(AbsEntity absEntity) {
        return absEntity instanceof DownloadEntity ? ((DownloadEntity) absEntity).getUrl() : absEntity instanceof DownloadGroupEntity ? ((DownloadGroupEntity) absEntity).getGroupHash() : "";
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: d */
    private void m7843d(BaseViewHolder baseViewHolder, CacheMovie cacheMovie) {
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
        long m14381e = C3382g.m14381e(C1467m.m20649b());
        C1459g.m20687a("availablesize:" + m14381e);
        switch (entity.getState()) {
            case -1:
            case 3:
            case 6:
                if (m14381e >= IjkMediaMeta.AV_CH_STEREO_RIGHT) {
                    if (entity.getId() < 0) {
                        m7834m(cacheMovie);
                    } else {
                        m7837j(cacheMovie);
                    }
                    str = "请稍等...";
                    textView.setText(str);
                    break;
                } else {
                    C5386n.m7415g(entity, this.mContext);
                    ToastUtils.m14502r("空间不足！！！");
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
                textView.setText(C1462i.m20672a(entity.getCompleteTime(), "yyyy.MM.dd") + "下载");
                textView3.setVisibility(4);
                C1459g.m20687a("下载完成，准备下载下一个");
                break;
            case 2:
                str2 = "已暂停";
                textView.setText(str2);
                imageView.setVisibility(0);
                textView4.setVisibility(0);
                break;
            case 4:
            case 5:
                if (m14381e >= IjkMediaMeta.AV_CH_STEREO_RIGHT) {
                    progressBar.setVisibility(0);
                    textView3.setVisibility(0);
                    str = entity.getConvertSpeed();
                    textView.setText(str);
                    break;
                } else {
                    C5386n.m7415g(entity, this.mContext);
                    ToastUtils.m14502r("空间不足！！！");
                    return;
                }
        }
        progressBar.setProgress(entity.getPercent());
        textView2.setText(cacheMovie.getTitle());
    }

    /* renamed from: f */
    private synchronized int m7841f(String str) {
        for (String str2 : this.f22693a.keySet()) {
            if (str2.equals(str)) {
                return this.f22693a.get(str2).intValue();
            }
        }
        return -1;
    }

    /* renamed from: j */
    private void m7837j(CacheMovie cacheMovie) {
        AbsEntity entity = cacheMovie.getEntity();
        int taskType = entity.getTaskType();
        if (taskType == 1 || taskType == 7) {
            C5386n.m7414h(entity, this.mContext);
        }
    }

    /* renamed from: m */
    private void m7834m(CacheMovie cacheMovie) {
        int taskType = cacheMovie.getEntity().getTaskType();
        if (taskType == 1 || taskType == 7) {
            C5386n.m7419c(cacheMovie.getTitle(), cacheMovie.getUrl(), this.mContext);
        }
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: n */
    private void m7833n(BaseViewHolder baseViewHolder, AbsEntity absEntity) {
        long m14381e = C3382g.m14381e(C1467m.m20649b());
        C1459g.m20687a("availablesize:" + m14381e);
        if (m14381e < IjkMediaMeta.AV_CH_STEREO_RIGHT) {
            C5386n.m7415g(absEntity, this.mContext);
            ToastUtils.m14502r("空间不足！！！");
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
        C1462i.m20662k(cacheMovie.getTitle(), (TextView) baseViewHolder.getView(R.id.tv_title));
        C1445c.m20708c((ImageView) baseViewHolder.getView(R.id.iv_cover), cacheMovie.getCover());
        imageView.setVisibility(this.f22694b ? 0 : 8);
        imageView.setImageResource(cacheMovie.isSelected() ? R.drawable.icon_checked : R.drawable.icon_uncheck);
        m7843d(baseViewHolder, cacheMovie);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: b */
    public void convertPayloads(BaseViewHolder baseViewHolder, CacheMovie cacheMovie, List<Object> list) {
        super.convertPayloads(baseViewHolder, cacheMovie, list);
        m7833n(baseViewHolder, (AbsEntity) list.get(0));
    }

    /* renamed from: e */
    public void m7842e() {
        this.f22694b = false;
        notifyDataSetChanged();
    }

    /* renamed from: g */
    public boolean m7840g() {
        for (CacheMovie cacheMovie : getData()) {
            if (!cacheMovie.isSelected()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    public boolean m7839h() {
        for (CacheMovie cacheMovie : getData()) {
            if (cacheMovie.isSelected()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: i */
    public boolean m7838i() {
        return this.f22694b;
    }

    /* renamed from: k */
    public synchronized void m7836k(AbsEntity absEntity) {
        if (absEntity == null) {
            return;
        }
        int m7841f = m7841f(absEntity.getKey());
        if (m7841f != -1 && m7841f < this.mData.size()) {
            for (T t : this.mData) {
                if (t.getEntity().getKey().equals(absEntity.getKey())) {
                    this.mData.set(m7841f, t);
                }
            }
            notifyItemChanged(m7841f, absEntity);
        }
    }

    /* renamed from: l */
    public void m7835l() {
        this.f22694b = true;
        notifyDataSetChanged();
    }

    /* renamed from: o */
    public synchronized void m7832o(AbsEntity absEntity) {
        if (this.mData.isEmpty()) {
            return;
        }
        if (absEntity.getState() != 7) {
            int m7841f = m7841f(m7844c(absEntity));
            if (m7841f != -1 && m7841f < this.mData.size()) {
                for (T t : this.mData) {
                    if (t != null && t.getEntity() != null && t.getEntity().getKey() != null && t.getEntity().getKey().equals(absEntity.getKey())) {
                        t.setEntity(absEntity);
                        this.mData.set(m7841f, t);
                    }
                }
                notifyItemChanged(m7841f);
            }
            return;
        }
        for (T t2 : this.mData) {
            if (t2.getEntity().getKey().equals(absEntity.getKey())) {
                this.mData.remove(t2);
            }
        }
        this.f22693a.clear();
        int i = 0;
        for (T t3 : this.mData) {
            this.f22693a.put(m7844c(t3.getEntity()), Integer.valueOf(i));
            i++;
        }
        notifyDataSetChanged();
    }
}

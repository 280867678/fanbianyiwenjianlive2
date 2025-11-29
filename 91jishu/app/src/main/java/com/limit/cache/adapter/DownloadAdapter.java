package com.limit.cache.adapter;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.arialyy.aria.core.common.AbsEntity;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.CacheMovie;
import com.p481cw.p482x173d658.R;
import java.util.ArrayList;
import java.util.List;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1462i;

/* loaded from: classes.dex */
public class DownloadAdapter extends BaseQuickAdapter<CacheMovie, BaseViewHolder> {

    /* renamed from: a */
    private boolean f22692a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.adapter.DownloadAdapter$a */
    /* loaded from: classes.dex */
    public static class C5297a extends BaseQuickAdapter<CacheMovie.Tag, BaseViewHolder> {
        public C5297a(List<CacheMovie.Tag> list) {
            super(R.layout.item_list_tag, list);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.chad.library.adapter.base.BaseQuickAdapter
        /* renamed from: a */
        public void convert(BaseViewHolder baseViewHolder, CacheMovie.Tag tag) {
            baseViewHolder.setText(R.id.tvTag, tag.getTitle());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008c, code lost:
        if (r12 != 6) goto L31;
     */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @SuppressLint({"SetTextI18n"})
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void convert(BaseViewHolder baseViewHolder, CacheMovie cacheMovie) {
        C5297a c5297a;
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_title);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_check);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tvProgress);
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R.id.tags);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tvSpeed);
        ProgressBar progressBar = (ProgressBar) baseViewHolder.getView(R.id.pb_loading);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.ivPause);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tvPause);
        AbsEntity entity = cacheMovie.getEntity();
        if (entity == null) {
            return;
        }
        int i = 8;
        imageView3.setVisibility(8);
        textView4.setVisibility(8);
        int itemType = cacheMovie.getItemType();
        if (itemType == 100) {
            progressBar.setVisibility(4);
            textView3.setText(C1462i.m20672a(entity.getCompleteTime(), "yyyy.MM.dd") + "下载");
            textView2.setText("");
        } else if (itemType == 101) {
            progressBar.setVisibility(0);
            int state = entity.getState();
            if (state != -1) {
                if (state == 0) {
                    textView3.setText("下载失败");
                } else if (state != 2 && state != 3) {
                    if (state == 4 || state == 5) {
                        textView3.setText(!TextUtils.isEmpty(entity.getConvertSpeed()) ? entity.getConvertSpeed() : "请稍后…");
                        if (entity.getFileSize() > 0) {
                            textView2.setText(((entity.getCurrentProgress() * 100) / entity.getFileSize()) + "%");
                        }
                        progressBar.setProgress(entity.getPercent());
                    }
                }
            }
            textView3.setText("已暂停");
            imageView3.setVisibility(0);
            textView4.setVisibility(0);
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext, 0, false));
        if (cacheMovie.getTags() != null) {
            c5297a = new C5297a(cacheMovie.getTags().size() <= 4 ? cacheMovie.getTags() : cacheMovie.getTags().subList(0, 4));
        } else {
            c5297a = new C5297a(new ArrayList());
        }
        recyclerView.setAdapter(c5297a);
        C1462i.m20662k(cacheMovie.getTitle(), textView);
        if (TextUtils.isEmpty(cacheMovie.getCover())) {
            imageView.setImageResource(R.color.color_loading);
        } else {
            C1445c.m20708c(imageView, cacheMovie.getCover());
        }
        if (this.f22692a) {
            i = 0;
        }
        imageView2.setVisibility(i);
        imageView2.setImageResource(cacheMovie.isSelected() ? R.drawable.icon_checked : R.drawable.icon_uncheck);
    }
}

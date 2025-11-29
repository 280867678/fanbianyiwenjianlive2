package com.limit.cache.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.SearchMv;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1478j;

/* loaded from: classes.dex */
public class SearchMoviesAdapter extends BaseQuickAdapter<SearchMv, BaseViewHolder> {

    /* renamed from: a */
    static String f22931a = "";

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, SearchMv searchMv) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_mv_title);
        baseViewHolder.setText(R.id.tvNum, searchMv.getScore());
        String m8617b = m8617b(searchMv.getAvatar(), searchMv.getIcon(), searchMv.getCover());
        if (m8617b.contains("http")) {
            f22931a = m8617b.substring(0, m8617b.indexOf("com/") + 3);
        } else {
            m8617b = f22931a + m8617b;
        }
        C1478j.m21679o(m8617b(searchMv.getTitle(), searchMv.getUname(), null), textView);
        C1457d.m21751c(imageView, m8617b);
    }

    /* renamed from: b */
    String m8617b(String str, String str2, String str3) {
        return (str == null || str.isEmpty()) ? (str2 == null || str2.isEmpty()) ? (str3 == null || str3.isEmpty()) ? "" : str3 : str2 : str;
    }
}

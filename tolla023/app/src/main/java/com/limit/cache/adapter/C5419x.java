package com.limit.cache.adapter;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.limit.cache.bean.config.WinNewEntity;
import com.p490wr.p491xf0493707.R;
import java.util.List;
import p426f.p440x.p442c.C7603l;
import p447g.p448a.p449a.p450c.AbstractC7633a;

/* renamed from: com.limit.cache.adapter.x */
/* loaded from: classes.dex */
public final class C5419x extends AbstractC7633a<WinNewEntity> {
    public C5419x(Context context, List<? extends WinNewEntity> list) {
        super(context, list);
    }

    @Override // p447g.p448a.p449a.p450c.AbstractC7633a
    /* renamed from: c */
    public View mo1910c(int i) {
        View m1911b = m1911b(R.layout.item_win_info);
        WinNewEntity winNewEntity = (WinNewEntity) this.f29985b.get(i);
        String str = null;
        ((TextView) m1911b.findViewById(R.id.tv_item_win_info_name)).setText(winNewEntity == null ? null : winNewEntity.getAccount());
        ((TextView) m1911b.findViewById(R.id.tv_item_win_info_game)).setText(winNewEntity == null ? null : winNewEntity.getGame());
        TextView textView = (TextView) m1911b.findViewById(R.id.tv_item_win_info_money);
        if (winNewEntity != null) {
            str = winNewEntity.getMoney();
        }
        textView.setText(str);
        C7603l.m1981d(m1911b, "view");
        return m1911b;
    }
}

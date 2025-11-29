package com.limit.cache.adapter;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.limit.cache.bean.config.WinNewEntity;
import com.p481cw.p482x173d658.R;
import java.util.List;
import p421f.p435x.p437c.C7261l;
import p442g.p443a.p444a.p445c.AbstractC7290a;

/* renamed from: com.limit.cache.adapter.t */
/* loaded from: classes.dex */
public final class C5327t extends AbstractC7290a<WinNewEntity> {
    public C5327t(Context context, List<? extends WinNewEntity> list) {
        super(context, list);
    }

    @Override // p442g.p443a.p444a.p445c.AbstractC7290a
    /* renamed from: c */
    public View mo1793c(int i) {
        View m1794b = m1794b(R.layout.item_win_info);
        WinNewEntity winNewEntity = (WinNewEntity) this.f29226b.get(i);
        String str = null;
        ((TextView) m1794b.findViewById(R.id.tv_item_win_info_name)).setText(winNewEntity == null ? null : winNewEntity.getAccount());
        ((TextView) m1794b.findViewById(R.id.tv_item_win_info_game)).setText(winNewEntity == null ? null : winNewEntity.getGame());
        TextView textView = (TextView) m1794b.findViewById(R.id.tv_item_win_info_money);
        if (winNewEntity != null) {
            str = winNewEntity.getMoney();
        }
        textView.setText(str);
        C7261l.m1864d(m1794b, "view");
        return m1794b;
    }
}

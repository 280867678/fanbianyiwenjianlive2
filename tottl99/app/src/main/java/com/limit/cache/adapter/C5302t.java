package com.limit.cache.adapter;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.limit.cache.bean.config.WinNewEntity;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.List;
import p423f.p437x.p439c.C7234l;
import p444g.p445a.p446a.p447c.AbstractC7263a;

/* renamed from: com.limit.cache.adapter.t */
/* loaded from: classes.dex */
public final class C5302t extends AbstractC7263a<WinNewEntity> {
    public C5302t(Context context, List<? extends WinNewEntity> list) {
        super(context, list);
    }

    @Override // p444g.p445a.p446a.p447c.AbstractC7263a
    /* renamed from: c */
    public View mo19342c(int i) {
        View mo25061b = mo25061b(R.layout.item_win_info);
        WinNewEntity winNewEntity = (WinNewEntity) this.f26377b.get(i);
        String str = null;
        ((TextView) mo25061b.findViewById(R.id.tv_item_win_info_name)).setText(winNewEntity == null ? null : winNewEntity.getAccount());
        ((TextView) mo25061b.findViewById(R.id.tv_item_win_info_game)).setText(winNewEntity == null ? null : winNewEntity.getGame());
        TextView textView = (TextView) mo25061b.findViewById(R.id.tv_item_win_info_money);
        if (winNewEntity != null) {
            str = winNewEntity.getMoney();
        }
        textView.setText(str);
        C7234l.m30616d(mo25061b, "view");
        return mo25061b;
    }
}

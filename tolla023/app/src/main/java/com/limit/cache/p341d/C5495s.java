package com.limit.cache.p341d;

import com.limit.cache.bean.GameData;
import com.limit.cache.bean.ObGameData;
import com.limit.cache.bean.ObSubGame;
import com.p490wr.p491xf0493707.R;
import java.util.ArrayList;
import java.util.List;
import p426f.p430s.C7512l;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.d.s */
/* loaded from: classes.dex */
public final class C5495s {

    /* renamed from: a */
    public static final C5495s f23187a = new C5495s();

    private C5495s() {
    }

    /* renamed from: a */
    private final List<GameData> m8199a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new GameData(R.drawable.icon_sport, R.drawable.icon_sport_select, "体育", null, 8, null));
        arrayList.add(new GameData(R.drawable.icon_chess, R.drawable.icon_chess_select, "棋牌", null, 8, null));
        arrayList.add(new GameData(R.drawable.icon_zr, R.drawable.icon_zr_select, "真人", null, 8, null));
        arrayList.add(new GameData(R.drawable.icon_lottery, R.drawable.icon_lottery_select, "彩票", null, 8, null));
        arrayList.add(new GameData(R.drawable.icon_e_sport, R.drawable.icon_e_sport_select, "电竞", null, 8, null));
        arrayList.add(new GameData(R.drawable.icon_electric, R.drawable.icon_electric_select, "电子", null, 8, null));
        return arrayList;
    }

    /* renamed from: b */
    public final void m8198b(List<ObGameData> list) {
        C7603l.m1980e(list, "list");
        List<GameData> m8199a = m8199a();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                C7512l.m2091p();
            }
            ObGameData obGameData = (ObGameData) obj;
            obGameData.setImg_res_pick(m8199a.get(i).getIcon_select());
            obGameData.setImg_res(m8199a.get(i).getIcon());
            int i3 = 0;
            for (Object obj2 : obGameData.getSub()) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    C7512l.m2091p();
                }
                ((ObSubGame) obj2).setImg_res(R.drawable.image_placeholder);
                i3 = i4;
            }
            i = i2;
        }
    }
}

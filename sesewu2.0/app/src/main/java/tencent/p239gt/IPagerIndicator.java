package tencent.p239gt;

import java.util.List;
import tencent.p270ht.PositionData;

/* renamed from: tencent.gt.c */
/* loaded from: classes.dex */
public interface IPagerIndicator {
    /* renamed from: a */
    void mo8390a(List<PositionData> list);

    void onPageScrollStateChanged(int i);

    void onPageScrolled(int i, float f, int i2);

    void onPageSelected(int i);
}

package p477jc.magicindicator.buildins.commonnavigator.abs;

import java.util.List;
import p477jc.magicindicator.buildins.commonnavigator.model.PositionData;

/* renamed from: jc.magicindicator.buildins.commonnavigator.abs.IPagerIndicator */
/* loaded from: classes.dex */
public interface IPagerIndicator {
    void onPageScrollStateChanged(int i);

    void onPageScrolled(int i, float f, int i2);

    void onPageSelected(int i);

    void onPositionDataProvide(List<PositionData> list);
}

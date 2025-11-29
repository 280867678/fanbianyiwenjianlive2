package p477jc.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.widget.LinearLayout;
import p477jc.magicindicator.buildins.commonnavigator.abs.IMeasurablePagerTitleView;

/* renamed from: jc.magicindicator.buildins.commonnavigator.titles.CountColorTransitionPagerTitleView */
/* loaded from: classes.dex */
public class CountColorTransitionPagerTitleView extends LinearLayout implements IMeasurablePagerTitleView {
    @Override // p477jc.magicindicator.buildins.commonnavigator.abs.IMeasurablePagerTitleView
    public int getContentBottom() {
        return 60;
    }

    @Override // p477jc.magicindicator.buildins.commonnavigator.abs.IMeasurablePagerTitleView
    public int getContentLeft() {
        return 0;
    }

    @Override // p477jc.magicindicator.buildins.commonnavigator.abs.IMeasurablePagerTitleView
    public int getContentRight() {
        return 0;
    }

    @Override // p477jc.magicindicator.buildins.commonnavigator.abs.IMeasurablePagerTitleView
    public int getContentTop() {
        return 0;
    }

    @Override // p477jc.magicindicator.buildins.commonnavigator.abs.IPagerTitleView
    public void onDeselected(int i, int i2) {
    }

    @Override // p477jc.magicindicator.buildins.commonnavigator.abs.IPagerTitleView
    public void onEnter(int i, int i2, float f, boolean z) {
    }

    @Override // p477jc.magicindicator.buildins.commonnavigator.abs.IPagerTitleView
    public void onLeave(int i, int i2, float f, boolean z) {
    }

    @Override // p477jc.magicindicator.buildins.commonnavigator.abs.IPagerTitleView
    public void onSelected(int i, int i2) {
    }

    public CountColorTransitionPagerTitleView(Context context) {
        super(context);
    }
}

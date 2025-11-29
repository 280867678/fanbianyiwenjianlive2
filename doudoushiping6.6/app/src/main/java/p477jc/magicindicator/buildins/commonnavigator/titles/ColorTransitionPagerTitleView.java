package p477jc.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import p477jc.magicindicator.buildins.ArgbEvaluatorHolder;

/* renamed from: jc.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView */
/* loaded from: classes.dex */
public class ColorTransitionPagerTitleView extends SimplePagerTitleView {
    @Override // p477jc.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, p477jc.magicindicator.buildins.commonnavigator.abs.IPagerTitleView
    public void onDeselected(int i, int i2) {
    }

    @Override // p477jc.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, p477jc.magicindicator.buildins.commonnavigator.abs.IPagerTitleView
    public void onSelected(int i, int i2) {
    }

    public ColorTransitionPagerTitleView(Context context) {
        super(context);
    }

    @Override // p477jc.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, p477jc.magicindicator.buildins.commonnavigator.abs.IPagerTitleView
    public void onLeave(int i, int i2, float f, boolean z) {
        setTextColor(ArgbEvaluatorHolder.eval(f, this.mSelectedColor, this.mNormalColor));
    }

    @Override // p477jc.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, p477jc.magicindicator.buildins.commonnavigator.abs.IPagerTitleView
    public void onEnter(int i, int i2, float f, boolean z) {
        setTextColor(ArgbEvaluatorHolder.eval(f, this.mNormalColor, this.mSelectedColor));
    }
}

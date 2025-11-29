package p477jc.magicindicator.abs;

/* renamed from: jc.magicindicator.abs.IPagerNavigator */
/* loaded from: classes.dex */
public interface IPagerNavigator {
    void notifyDataSetChanged();

    void onAttachToMagicIndicator();

    void onDetachFromMagicIndicator();

    void onPageScrollStateChanged(int i);

    void onPageScrolled(int i, float f, int i2);

    void onPageSelected(int i);
}

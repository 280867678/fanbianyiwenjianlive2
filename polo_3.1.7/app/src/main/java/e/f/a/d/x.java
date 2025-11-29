package e.f.a.d;

import android.content.Context;
import android.graphics.Typeface;
import android.support.v4.view.ViewPager;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import com.comod.view.magicindicator.buildins.commonnavigator.indicators.LineGradientPagerIndicator;
import com.comod.view.magicindicator.ext.titles.ScaleTransitionPagerTitleView;
import java.util.List;

/* compiled from: MagicIndicatorUtil.java */
/* loaded from: classes.dex */
public class x {

    /* compiled from: MagicIndicatorUtil.java */
    /* loaded from: classes.dex */
    public static class a extends ScaleTransitionPagerTitleView {
        public a(Context context) {
            super(context);
        }

        @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView, com.comod.view.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, e.f.b.a.e.c.a.d
        public void a(int i2, int i3) {
            super.a(i2, i3);
            setTypeface(Typeface.DEFAULT);
        }

        @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView, com.comod.view.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, e.f.b.a.e.c.a.d
        public void b(int i2, int i3) {
            super.b(i2, i3);
            setTypeface(Typeface.DEFAULT_BOLD);
        }
    }

    public static ScaleTransitionPagerTitleView a(Context context, final int i2, List<String> list, final ViewPager viewPager, int i3, int i4, int i5) {
        a aVar = new a(context);
        aVar.setText(list.get(i2));
        aVar.setTextSize(i3);
        aVar.setNormalColor(i4);
        aVar.setSelectedColor(i5);
        aVar.setOnClickListener(new View.OnClickListener() { // from class: e.f.a.d.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewPager.this.setCurrentItem(i2);
            }
        });
        return aVar;
    }

    public static LineGradientPagerIndicator a(Context context, int i2, int i3, int[] iArr, float[] fArr) {
        LineGradientPagerIndicator lineGradientPagerIndicator = new LineGradientPagerIndicator(context);
        lineGradientPagerIndicator.setMode(1);
        lineGradientPagerIndicator.setLineHeight(i2);
        lineGradientPagerIndicator.setRoundRadius(i3);
        lineGradientPagerIndicator.setStartInterpolator(new AccelerateInterpolator());
        lineGradientPagerIndicator.setEndInterpolator(new DecelerateInterpolator(1.5f));
        lineGradientPagerIndicator.setGradientColorList(iArr);
        lineGradientPagerIndicator.setGradientPositionList(fArr);
        return lineGradientPagerIndicator;
    }
}

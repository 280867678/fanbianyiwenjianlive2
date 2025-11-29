package e.c.a.k;

import android.content.Context;
import android.graphics.Typeface;
import android.support.v4.view.ViewPager;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import com.comod.view.magicindicator.buildins.commonnavigator.indicators.DotPagerIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.indicators.LineGradientPagerIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import com.comod.view.magicindicator.ext.titles.ScaleTransitionPagerTitleView;
import e.f.a.d.x;
import e.f.b.a.e.b;
import e.f.b.a.e.c.a.c;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* compiled from: CustomMagicIndicatorUtil.java */
/* loaded from: classes.dex */
public class m {

    /* compiled from: CustomMagicIndicatorUtil.java */
    /* loaded from: classes.dex */
    public static class a extends SimplePagerTitleView {
        public a(Context context) {
            super(context);
        }

        @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, e.f.b.a.e.c.a.d
        public void a(int i2, int i3) {
            super.a(i2, i3);
            setTypeface(Typeface.DEFAULT);
        }

        @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, e.f.b.a.e.c.a.d
        public void b(int i2, int i3) {
            super.b(i2, i3);
            setTypeface(Typeface.DEFAULT_BOLD);
        }
    }

    public static SimplePagerTitleView a(Context context, final int i2, List<String> list, final ViewPager viewPager, int i3, int i4, int i5) {
        a aVar = new a(context);
        aVar.setText(list.get(i2));
        aVar.setTextSize(i3);
        aVar.setNormalColor(i4);
        aVar.setSelectedColor(i5);
        aVar.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.k.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewPager.this.setCurrentItem(i2);
            }
        });
        return aVar;
    }

    public static LineGradientPagerIndicator b(Context context) {
        return x.a(context, b.a(context, 3.0d), b.a(context, 3.0d), new int[]{context.getResources().getColor(R.color.color_fd8f2e), context.getResources().getColor(R.color.color_f0cb1c)}, new float[]{0.0f, 1.0f});
    }

    public static DotPagerIndicator a(Context context, int i2) {
        DotPagerIndicator dotPagerIndicator = new DotPagerIndicator(context);
        dotPagerIndicator.setColor(i2);
        dotPagerIndicator.setXOffset(5.0f);
        dotPagerIndicator.setYOffset(15.0f);
        return dotPagerIndicator;
    }

    public static c a(Context context) {
        return a(context, b.a(context, 20.0d), b.a(context, 3.0d), b.a(context, 3.0d), new int[]{context.getResources().getColor(R.color.color_fd8f2e), context.getResources().getColor(R.color.color_f0cb1c)}, new float[]{0.0f, 1.0f});
    }

    public static c a(Context context, int i2, int i3, int i4, int[] iArr, float[] fArr) {
        LineGradientPagerIndicator lineGradientPagerIndicator = new LineGradientPagerIndicator(context);
        lineGradientPagerIndicator.setMode(2);
        lineGradientPagerIndicator.setLineHeight(i3);
        lineGradientPagerIndicator.setLineWidth(i2);
        lineGradientPagerIndicator.setRoundRadius(i4);
        lineGradientPagerIndicator.setStartInterpolator(new AccelerateInterpolator());
        lineGradientPagerIndicator.setEndInterpolator(new DecelerateInterpolator(1.5f));
        lineGradientPagerIndicator.setGradientColorList(iArr);
        lineGradientPagerIndicator.setGradientPositionList(fArr);
        return lineGradientPagerIndicator;
    }

    public static ScaleTransitionPagerTitleView a(Context context, int i2, List<String> list, ViewPager viewPager) {
        return x.a(context, i2, list, viewPager, 16, context.getResources().getColor(R.color.color_666), context.getResources().getColor(R.color.color_333));
    }
}

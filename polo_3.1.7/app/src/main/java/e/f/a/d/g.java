package e.f.a.d;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.view.ViewPager;
import android.view.View;
import android.widget.LinearLayout;
import com.comod.baselib.R$drawable;
import com.comod.baselib.R$id;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import e.f.b.a.e.c.a.c;
import e.f.b.a.e.c.a.d;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ComViewPagerHelper.java */
/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a  reason: collision with root package name */
    public ViewPager f8719a;

    /* renamed from: b  reason: collision with root package name */
    public MagicIndicator f8720b;

    /* compiled from: ComViewPagerHelper.java */
    /* loaded from: classes.dex */
    public class a implements ViewPager.OnPageChangeListener {
        public a() {
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i2) {
            g.this.a(i2);
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i2, float f2, int i3) {
            g.this.a(i2, f2, i3);
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageSelected(int i2) {
            g.this.b(i2);
        }
    }

    /* compiled from: ComViewPagerHelper.java */
    /* loaded from: classes.dex */
    public class b extends e.f.b.a.e.c.a.a {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ List f8722b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ List f8723c;

        public b(List list, List list2) {
            this.f8722b = list;
            this.f8723c = list2;
        }

        @Override // e.f.b.a.e.c.a.a
        public int a() {
            List list = this.f8722b;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // e.f.b.a.e.c.a.a
        public d a(Context context, int i2) {
            g gVar = g.this;
            return gVar.a(context, i2, gVar.f8719a, this.f8722b, this.f8723c);
        }

        @Override // e.f.b.a.e.c.a.a
        public c a(Context context) {
            return g.this.c(context);
        }
    }

    public g(Context context, Activity activity, List<String> list, List<Fragment> list2, List<Integer> list3, FragmentManager fragmentManager) {
        try {
            this.f8719a = (ViewPager) activity.findViewById(R$id.viewPager);
            this.f8720b = (MagicIndicator) activity.findViewById(R$id.indicator);
            a(context, list, list2, list3, fragmentManager);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public abstract d a(Context context, int i2, ViewPager viewPager, List<String> list, List<Integer> list2);

    public void a(int i2) {
    }

    public void a(int i2, float f2, int i3) {
    }

    public boolean a() {
        return false;
    }

    public int b() {
        return 0;
    }

    public int b(Context context) {
        return n.a(context, 15);
    }

    public void b(int i2) {
    }

    public int c() {
        ViewPager viewPager = this.f8719a;
        if (viewPager != null) {
            return viewPager.getChildCount();
        }
        return 0;
    }

    public c c(Context context) {
        return null;
    }

    public int d() {
        return 2;
    }

    public boolean e() {
        return false;
    }

    public final void a(Context context, List<String> list, List<Fragment> list2, List<Integer> list3, FragmentManager fragmentManager) {
        if (list != null && list2 != null && !list.isEmpty() && !list2.isEmpty()) {
            CommonPagerAdapter commonPagerAdapter = new CommonPagerAdapter(fragmentManager, list2);
            this.f8719a.setOffscreenPageLimit(d());
            this.f8719a.setAdapter(commonPagerAdapter);
            this.f8719a.addOnPageChangeListener(new a());
            ArrayList arrayList = new ArrayList();
            if (list3 != null && !list3.isEmpty()) {
                arrayList.addAll(list3);
            }
            a(context, list, arrayList);
        }
    }

    public void c(int i2) {
        ViewPager viewPager = this.f8719a;
        if (viewPager != null) {
            viewPager.setCurrentItem(i2);
        }
    }

    public g(Context context, View view, List<String> list, List<Fragment> list2, List<Integer> list3, FragmentManager fragmentManager) {
        try {
            this.f8719a = (ViewPager) view.findViewById(R$id.viewPager);
            this.f8720b = (MagicIndicator) view.findViewById(R$id.indicator);
            a(context, list, list2, list3, fragmentManager);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a(Context context, List<String> list, List<Integer> list2) {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(context);
            commonNavigator.setAdjustMode(a());
            commonNavigator.setAdapter(new b(list, list2));
            this.f8720b.setNavigator(commonNavigator);
            LinearLayout titleContainer = commonNavigator.getTitleContainer();
            if (e()) {
                titleContainer.setShowDividers(2);
                titleContainer.setDividerPadding(b(context));
                titleContainer.setDividerDrawable(a(context));
            }
            e.f.b.a.c.a(this.f8720b, this.f8719a);
            this.f8719a.setCurrentItem(b());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final Drawable a(Context context) {
        return context.getResources().getDrawable(R$drawable.vertical_line_color_ccc);
    }
}

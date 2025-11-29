package b.c.a.a;

import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager.widget.ViewPager;
import com.junge.algorithmAide.Activity.MainActivity;

/* loaded from: classes.dex */
public class t implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ViewPager f2586b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DrawerLayout f2587c;

    public t(MainActivity mainActivity, ViewPager viewPager, DrawerLayout drawerLayout) {
        this.f2586b = viewPager;
        this.f2587c = drawerLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f2586b.setCurrentItem(2);
        this.f2587c.b(3);
    }
}

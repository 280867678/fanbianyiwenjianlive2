package com.hex.wanshiwu.v2.core.component;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.hex.wanshiwu.v2.core.component.model.BottomNavigationTab;
import java.util.List;
import me.imid.swipebacklayout.lib.app.SwipeBackActivity;

/* renamed from: com.hex.wanshiwu.v2.core.component.AbsBottomNavigationActivity */
/* loaded from: classes2.dex */
public abstract class AbsBottomNavigationActivity extends SwipeBackActivity {

    /* renamed from: t */
    public FragmentStateAdapter f29019t;

    /* renamed from: u */
    public ViewPager2 f29020u;

    /* renamed from: v */
    public BottomNavigationView f29021v;

    public static Intent newIntent(Activity activity, Class<?> cls) {
        return new Intent(activity, cls);
    }

    /* renamed from: a */
    public abstract List<BottomNavigationTab> mo9280a(BottomNavigationView bottomNavigationView);

    /* renamed from: a */
    public final void m14645a(final List<BottomNavigationTab> list) {
        this.f29021v.setItemIconTintList(null);
        for (int i = 0; i < list.size(); i++) {
            BottomNavigationTab bottomNavigationTab = list.get(i);
            this.f29021v.getMenu().add(0, bottomNavigationTab.m14630a(), i, bottomNavigationTab.m14629b()).setIcon(bottomNavigationTab.m14630a());
        }
        this.f29021v.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() { // from class: com.hex.wanshiwu.v2.core.component.AbsBottomNavigationActivity.2
            @Override // com.google.android.material.navigation.NavigationBarView.OnItemSelectedListener
            /* renamed from: a */
            public boolean mo14643a(@NonNull MenuItem menuItem) {
                int i2 = 0;
                while (true) {
                    if (i2 >= list.size()) {
                        i2 = 0;
                        break;
                    } else if (((BottomNavigationTab) list.get(i2)).m14630a() == menuItem.getItemId()) {
                        break;
                    } else {
                        i2++;
                    }
                }
                AbsBottomNavigationActivity.this.f29020u.m36162a(i2, false);
                return true;
            }
        });
    }

    /* renamed from: b */
    public final void m14644b(final List<BottomNavigationTab> list) {
        this.f29020u = (ViewPager2) findViewById(R.id.mainContainer);
        this.f29019t = new FragmentStateAdapter(this) { // from class: com.hex.wanshiwu.v2.core.component.AbsBottomNavigationActivity.1
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                return list.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NonNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                return ((BottomNavigationTab) list.get(i)).mo9278c();
            }
        };
        this.f29020u.setAdapter(this.f29019t);
        this.f29020u.setOffscreenPageLimit(this.f29019t.mo8888b());
        this.f29020u.setUserInputEnabled(false);
    }

    /* renamed from: g */
    public int mo14642g() {
        return R.layout.nidongde_common_bottom_navigation_activity;
    }

    /* renamed from: h */
    public void mo9279h() {
    }

    /* renamed from: i */
    public void mo9882i() {
    }

    public abstract void initConfigStatusBar();

    @Override // me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        mo9882i();
        if (Build.VERSION.SDK_INT >= 23) {
            initConfigStatusBar();
        }
        mo9279h();
        setContentView(mo14642g());
        this.f29021v = (BottomNavigationView) findViewById(R.id.bottomNavigation);
        List<BottomNavigationTab> a = mo9280a(this.f29021v);
        m14644b(a);
        m14645a(a);
    }
}

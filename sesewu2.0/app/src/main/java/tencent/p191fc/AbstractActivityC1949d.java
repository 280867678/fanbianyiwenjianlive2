package tencent.p191fc;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.qq.ssw6.R;
import java.util.List;
import tencent.p112ct.SwipeBackActivity;
import tencent.p222gc.BottomNavigationTab;

/* compiled from: AbsBottomNavigationActivity.java */
/* renamed from: tencent.fc.d */
/* loaded from: classes.dex */
public abstract class AbstractActivityC1949d extends SwipeBackActivity {

    /* renamed from: o */
    public FragmentStateAdapter f9192o;

    /* renamed from: p */
    public ViewPager2 f9193p;

    /* renamed from: q */
    public BottomNavigationView f9194q;

    /* renamed from: A */
    public abstract List<BottomNavigationTab> mo8590A(BottomNavigationView bottomNavigationView);

    /* renamed from: B */
    public abstract void mo8589B();

    /* renamed from: C */
    public void mo8588C() {
    }

    /* renamed from: D */
    public void mo8587D() {
    }

    @Override // tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        mo8587D();
        mo8589B();
        mo8588C();
        setContentView(mo8583z());
        BottomNavigationView bottomNavigationView = (BottomNavigationView) findViewById(R.id.bottomNavigation);
        this.f9194q = bottomNavigationView;
        List<BottomNavigationTab> A = mo8590A(bottomNavigationView);
        this.f9193p = (ViewPager2) findViewById(R.id.mainContainer);
        AbsBottomNavigationActivity bVar = new AbsBottomNavigationActivity(this, this, A);
        this.f9192o = bVar;
        this.f9193p.setAdapter(bVar);
        this.f9193p.setOffscreenPageLimit(this.f9192o.getItemCount());
        this.f9193p.setUserInputEnabled(false);
        this.f9194q.setItemIconTintList(null);
        for (int i = 0; i < A.size(); i++) {
            BottomNavigationTab aVar = A.get(i);
            this.f9194q.getMenu().add(0, aVar.f9874b, i, aVar.f9873a).setIcon(aVar.f9874b);
        }
        this.f9194q.setOnNavigationItemSelectedListener(new C1948c(this, A));
    }

    /* renamed from: z */
    public int mo8583z() {
        return R.layout.nidongde_common_bottom_navigation_activity;
    }
}

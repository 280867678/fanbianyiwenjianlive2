package tencent.p191fc;

import android.view.MenuItem;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.List;
import tencent.p222gc.BottomNavigationTab;

/* compiled from: AbsBottomNavigationActivity.java */
/* renamed from: tencent.fc.c */
/* loaded from: classes.dex */
public class C1948c implements BottomNavigationView.AbstractC0358b {

    /* renamed from: a */
    public final /* synthetic */ List f9191a;
    public final /* synthetic */ AbstractActivityC1949d this$0;

    public C1948c(AbstractActivityC1949d dVar, List list) {
        this.this$0 = dVar;
        this.f9191a = list;
    }

    @Override // com.google.android.material.navigation.NavigationBarView.AbstractC0408c
    /* renamed from: a */
    public boolean mo8120a(MenuItem menuItem) {
        int i = 0;
        while (true) {
            if (i >= this.f9191a.size()) {
                i = 0;
                break;
            } else if (((BottomNavigationTab) this.f9191a.get(i)).f9874b == menuItem.getItemId()) {
                break;
            } else {
                i++;
            }
        }
        this.this$0.f9193p.setCurrentItem(i, false);
        return true;
    }
}

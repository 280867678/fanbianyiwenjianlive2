package b.c.a.a;

import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import b.c.a.f.a;
import com.junge.algorithmAide.Activity.MainActivity;

/* loaded from: classes.dex */
public class u implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DrawerLayout f2588b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ MainActivity f2589c;

    public u(MainActivity mainActivity, DrawerLayout drawerLayout) {
        this.f2589c = mainActivity;
        this.f2588b = drawerLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        new a(this.f2589c.p).start();
        this.f2588b.b(3);
    }
}

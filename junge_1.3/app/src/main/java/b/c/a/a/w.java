package b.c.a.a;

import android.content.Intent;
import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import com.junge.algorithmAide.Activity.MainActivity;
import com.junge.algorithmAide.Activity.UserAgreement;

/* loaded from: classes.dex */
public class w implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DrawerLayout f2592b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ MainActivity f2593c;

    public w(MainActivity mainActivity, DrawerLayout drawerLayout) {
        this.f2593c = mainActivity;
        this.f2592b = drawerLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Intent intent = new Intent();
        intent.setClass(this.f2593c, UserAgreement.class);
        this.f2593c.startActivity(intent);
        this.f2592b.b(3);
    }
}

package b.c.a.a;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import com.junge.algorithmAide.Activity.MainActivity;
import com.junge.algorithmAide.MyApplication;

/* loaded from: classes.dex */
public class x implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DrawerLayout f2594b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ MainActivity f2595c;

    public x(MainActivity mainActivity, DrawerLayout drawerLayout) {
        this.f2595c = mainActivity;
        this.f2594b = drawerLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        MyApplication.f2876c.getClass();
        Uri parse = Uri.parse(MyApplication.f2877d.getWebsite());
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(parse);
        this.f2595c.startActivity(intent);
        this.f2594b.b(3);
    }
}

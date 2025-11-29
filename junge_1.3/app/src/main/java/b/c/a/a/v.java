package b.c.a.a;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import com.junge.algorithmAide.Activity.MainActivity;
import com.junge.algorithmAide.MyApplication;

/* loaded from: classes.dex */
public class v implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DrawerLayout f2590b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ MainActivity f2591c;

    public v(MainActivity mainActivity, DrawerLayout drawerLayout) {
        this.f2591c = mainActivity;
        this.f2590b = drawerLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        MyApplication.f2876c.getClass();
        String qQGroupKey = MyApplication.f2877d.getQQGroupKey();
        Intent intent = new Intent();
        intent.setData(Uri.parse("mqqopensdkapi://bizAgent/qm/qr?url=http%3A%2F%2Fqm.qq.com%2Fcgi-bin%2Fqm%2Fqr%3Ffrom%3Dapp%26p%3Dandroid%26jump_from%3Dwebapi%26k%3D" + qQGroupKey));
        try {
            this.f2591c.startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.f2590b.b(3);
    }
}

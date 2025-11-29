package d.e.d.g1;

import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.widget.RelativeLayout;
import com.duoduo.dj.App;
import com.shoujiduoduo.dj.R;
import d.e.d.h1.s;

/* compiled from: UserUSongAdapter.java */
/* loaded from: classes.dex */
public class v extends o {
    public v(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [android.content.Context, com.duoduo.dj.App] */
    @Override // d.e.d.g1.o
    protected void a(int i2, View view) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        int a2 = s.a(App.d(), 15.0f);
        if (i2 % 2 == 0) {
            layoutParams.setMargins(a2, 0, 0, 0);
        } else {
            layoutParams.setMargins(0, 0, a2, 0);
        }
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.layout_wrapper);
        if (relativeLayout != null) {
            relativeLayout.setLayoutParams(layoutParams);
        }
    }
}

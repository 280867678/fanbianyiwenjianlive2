package tencent.p112ct;

import android.app.Activity;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.Objects;
import me.imid.swipebacklayout.lib.SwipeBackLayout;
import tencent.p302j.ActivityC2501f;

/* renamed from: tencent.ct.a */
/* loaded from: classes.dex */
public class SwipeBackActivity extends ActivityC2501f {

    /* renamed from: n */
    public SwipeBackActivityHelper f7119n;

    @Override // tencent.p302j.ActivityC2501f, android.app.Activity
    public View findViewById(int i) {
        SwipeBackActivityHelper bVar;
        View e = m8057u().mo8024e(i);
        if (e != null || (bVar = this.f7119n) == null) {
            return e;
        }
        SwipeBackLayout swipeBackLayout = bVar.f7121b;
        if (swipeBackLayout != null) {
            return swipeBackLayout.findViewById(i);
        }
        return null;
    }

    @Override // tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        SwipeBackActivityHelper bVar = new SwipeBackActivityHelper(this);
        this.f7119n = bVar;
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        bVar.f7120a.getWindow().getDecorView().setBackgroundDrawable(null);
        bVar.f7121b = (SwipeBackLayout) LayoutInflater.from(bVar.f7120a).inflate(R.layout.swipeback_layout, (ViewGroup) null);
    }

    @Override // tencent.p302j.ActivityC2501f, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        SwipeBackActivityHelper bVar = this.f7119n;
        SwipeBackLayout swipeBackLayout = bVar.f7121b;
        Activity activity = bVar.f7120a;
        Objects.requireNonNull(swipeBackLayout);
        TypedArray obtainStyledAttributes = activity.getTheme().obtainStyledAttributes(new int[]{16842836});
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.getChildAt(0);
        viewGroup2.setBackgroundResource(resourceId);
        viewGroup.removeView(viewGroup2);
        swipeBackLayout.addView(viewGroup2);
        swipeBackLayout.setContentView(viewGroup2);
        SwipeBackListenerActivityAdapter cVar = new SwipeBackListenerActivityAdapter(activity);
        if (swipeBackLayout.f4948i == null) {
            swipeBackLayout.f4948i = new ArrayList();
        }
        swipeBackLayout.f4948i.add(cVar);
        viewGroup.addView(swipeBackLayout);
    }
}

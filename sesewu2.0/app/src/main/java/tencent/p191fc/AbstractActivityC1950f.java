package tencent.p191fc;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.qq.ssw6.R;

/* compiled from: AbsBottomNavigationWithToolBarActivity.java */
/* renamed from: tencent.fc.f */
/* loaded from: classes.dex */
public abstract class AbstractActivityC1950f extends AbstractActivityC1949d {

    /* renamed from: r */
    public String f9195r = "";

    /* renamed from: G */
    public static Intent m8584G(Activity activity, String str, Class<?> cls) {
        Intent intent = new Intent(activity, cls);
        intent.putExtra("key_toolbar_title", str);
        return intent;
    }

    /* renamed from: E */
    public void mo8586E() {
        this.f9195r = getIntent().getStringExtra("key_toolbar_title");
    }

    /* renamed from: F */
    public void mo8585F(View view, TextView textView, ImageView imageView) {
    }

    @Override // tencent.p191fc.AbstractActivityC1949d, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        mo8586E();
        View findViewById = findViewById(R.id.tool_bar_container);
        if (findViewById != null) {
            TextView textView = (TextView) findViewById.findViewById(R.id.nav_title);
            textView.setText(this.f9195r);
            ImageView imageView = (ImageView) findViewById.findViewById(R.id.nav_back);
            imageView.setOnClickListener(new AbsBottomNavigationWithToolBarActivity(this));
            mo8585F(findViewById, textView, imageView);
        }
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: z */
    public int mo8583z() {
        return R.layout.nidongde_common_bottom_navigation_with_tool_bar_activity;
    }
}

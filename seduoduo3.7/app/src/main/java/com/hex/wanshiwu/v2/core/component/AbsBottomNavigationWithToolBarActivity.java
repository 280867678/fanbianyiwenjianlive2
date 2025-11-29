package com.hex.wanshiwu.v2.core.component;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.aiyouni.sdd67.R;

/* renamed from: com.hex.wanshiwu.v2.core.component.AbsBottomNavigationWithToolBarActivity */
/* loaded from: classes2.dex */
public abstract class AbsBottomNavigationWithToolBarActivity extends AbsBottomNavigationActivity {
    public static final String KEY_TOOLBAR_TITLE = "key_toolbar_title";

    /* renamed from: w */
    public String f29024w = "";

    public static Intent newIntent(Activity activity, String str, Class<?> cls) {
        Intent intent = new Intent(activity, cls);
        intent.putExtra(KEY_TOOLBAR_TITLE, str);
        return intent;
    }

    /* renamed from: a */
    public void mo9281a(@NonNull View view, @NonNull TextView textView, @NonNull ImageView imageView) {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    /* renamed from: g */
    public int mo14642g() {
        return R.layout.nidongde_common_bottom_navigation_with_tool_bar_activity;
    }

    /* renamed from: j */
    public void mo11139j() {
        this.f29024w = getIntent().getStringExtra(KEY_TOOLBAR_TITLE);
    }

    /* renamed from: k */
    public void m14641k() {
        View findViewById = findViewById(R.id.tool_bar_container);
        if (findViewById != null) {
            TextView textView = (TextView) findViewById.findViewById(R.id.nav_title);
            textView.setText(this.f29024w);
            ImageView imageView = (ImageView) findViewById.findViewById(R.id.nav_back);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.hex.wanshiwu.v2.core.component.AbsBottomNavigationWithToolBarActivity.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    AbsBottomNavigationWithToolBarActivity.this.finish();
                }
            });
            mo9281a(findViewById, textView, imageView);
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        mo11139j();
        m14641k();
    }
}

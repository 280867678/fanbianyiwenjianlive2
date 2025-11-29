package com.bilibili.boxing_impl.p137ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.bilibili.boxing.AbsBoxingActivity;
import com.bilibili.boxing.AbsBoxingViewFragment;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing_impl.C1824R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bilibili.boxing_impl.ui.BoxingActivity */
/* loaded from: classes.dex */
public class BoxingActivity extends AbsBoxingActivity {

    /* renamed from: a */
    private BoxingViewFragment f12127a;

    @Override // com.bilibili.boxing.AbsBoxingActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1824R.C1827layout.activity_boxing);
        m31673b();
        m31674a(m31949a());
    }

    @Override // com.bilibili.boxing.AbsBoxingActivity
    @NonNull
    /* renamed from: a */
    public AbsBoxingViewFragment mo31671a(ArrayList<BaseMedia> arrayList) {
        this.f12127a = (BoxingViewFragment) getSupportFragmentManager().mo37644a(BoxingViewFragment.f12179c);
        if (this.f12127a == null) {
            this.f12127a = (BoxingViewFragment) BoxingViewFragment.m31601l().m31930a(arrayList);
            getSupportFragmentManager().mo37677a().m37517b(C1824R.C1826id.content_layout, this.f12127a, BoxingViewFragment.f12179c).mo37504g();
        }
        return this.f12127a;
    }

    /* renamed from: b */
    private void m31673b() {
        Toolbar toolbar = (Toolbar) findViewById(C1824R.C1826id.nav_top_bar);
        setSupportActionBar(toolbar);
        getSupportActionBar().mo43515c(true);
        getSupportActionBar().mo43510d(false);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.bilibili.boxing_impl.ui.BoxingActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BoxingActivity.this.onBackPressed();
            }
        });
    }

    /* renamed from: a */
    private void m31674a(BoxingConfig boxingConfig) {
        TextView textView = (TextView) findViewById(C1824R.C1826id.pick_album_txt);
        if (boxingConfig.m31832f() == BoxingConfig.Mode.VIDEO) {
            textView.setText(C1824R.string.boxing_video_title);
            textView.setCompoundDrawables(null, null, null, null);
            return;
        }
        this.f12127a.m31625a(textView);
    }

    @Override // com.bilibili.boxing.Boxing.AbstractC1800a
    /* renamed from: a */
    public void mo31672a(Intent intent, @Nullable List<BaseMedia> list) {
        setResult(-1, intent);
        finish();
    }
}

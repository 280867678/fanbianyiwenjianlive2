package com.bilibili.boxing_impl.p130ui;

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
import com.bilibili.boxing_impl.C1612R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bilibili.boxing_impl.ui.BoxingActivity */
/* loaded from: classes.dex */
public class BoxingActivity extends AbsBoxingActivity {

    /* renamed from: a */
    private BoxingViewFragment f10609a;

    @Override // com.bilibili.boxing.AbsBoxingActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1612R.C1615layout.activity_boxing);
        m27794b();
        m27795a(m28099a());
    }

    @Override // com.bilibili.boxing.AbsBoxingActivity
    @NonNull
    /* renamed from: a */
    public AbsBoxingViewFragment mo27792a(ArrayList<BaseMedia> arrayList) {
        this.f10609a = (BoxingViewFragment) getSupportFragmentManager().mo33966a(BoxingViewFragment.f10661c);
        if (this.f10609a == null) {
            this.f10609a = (BoxingViewFragment) BoxingViewFragment.m27722l().m28080a(arrayList);
            getSupportFragmentManager().mo33999a().m33839b(C1612R.C1614id.content_layout, this.f10609a, BoxingViewFragment.f10661c).mo33826g();
        }
        return this.f10609a;
    }

    /* renamed from: b */
    private void m27794b() {
        Toolbar toolbar = (Toolbar) findViewById(C1612R.C1614id.nav_top_bar);
        setSupportActionBar(toolbar);
        getSupportActionBar().mo38591c(true);
        getSupportActionBar().mo38586d(false);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.bilibili.boxing_impl.ui.BoxingActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BoxingActivity.this.onBackPressed();
            }
        });
    }

    /* renamed from: a */
    private void m27795a(BoxingConfig boxingConfig) {
        TextView textView = (TextView) findViewById(C1612R.C1614id.pick_album_txt);
        if (boxingConfig.m27987d() == BoxingConfig.Mode.VIDEO) {
            textView.setText(C1612R.string.boxing_video_title);
            textView.setCompoundDrawables(null, null, null, null);
            return;
        }
        this.f10609a.m27746a(textView);
    }

    @Override // com.bilibili.boxing.Boxing.AbstractC1588a
    /* renamed from: a */
    public void mo27793a(Intent intent, @Nullable List<BaseMedia> list) {
        setResult(-1, intent);
        finish();
    }
}

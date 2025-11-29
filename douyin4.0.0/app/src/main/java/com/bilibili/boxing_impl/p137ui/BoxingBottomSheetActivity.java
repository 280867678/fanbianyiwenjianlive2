package com.bilibili.boxing_impl.p137ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.bilibili.boxing.AbsBoxingActivity;
import com.bilibili.boxing.AbsBoxingViewFragment;
import com.bilibili.boxing.BoxingMediaLoader;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing.model.entity.impl.ImageMedia;
import com.bilibili.boxing_impl.C1824R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bilibili.boxing_impl.ui.BoxingBottomSheetActivity */
/* loaded from: classes.dex */
public class BoxingBottomSheetActivity extends AbsBoxingActivity implements View.OnClickListener {

    /* renamed from: a */
    private BottomSheetBehavior<FrameLayout> f12129a;

    /* renamed from: b */
    private ImageView f12130b;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bilibili.boxing.AbsBoxingActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1824R.C1827layout.activity_boxing_bottom_sheet);
        m31670b();
        this.f12129a = BottomSheetBehavior.m17854c((FrameLayout) findViewById(C1824R.C1826id.content_layout));
        this.f12129a.m17860b(4);
        this.f12130b = (ImageView) findViewById(C1824R.C1826id.media_result);
        this.f12130b.setOnClickListener(this);
    }

    @Override // com.bilibili.boxing.AbsBoxingActivity
    @NonNull
    /* renamed from: a */
    public AbsBoxingViewFragment mo31671a(ArrayList<BaseMedia> arrayList) {
        BoxingBottomSheetFragment bVar = (BoxingBottomSheetFragment) getSupportFragmentManager().mo37644a(BoxingBottomSheetFragment.f12159c);
        if (bVar != null) {
            return bVar;
        }
        BoxingBottomSheetFragment l = BoxingBottomSheetFragment.m31646l();
        getSupportFragmentManager().mo37677a().m37528a(C1824R.C1826id.content_layout, l, BoxingBottomSheetFragment.f12159c).mo37504g();
        return l;
    }

    /* renamed from: b */
    private void m31670b() {
        Toolbar toolbar = (Toolbar) findViewById(C1824R.C1826id.nav_top_bar);
        setSupportActionBar(toolbar);
        getSupportActionBar().mo43515c(true);
        getSupportActionBar().mo43508e(C1824R.string.boxing_default_album);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.bilibili.boxing_impl.ui.BoxingBottomSheetActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BoxingBottomSheetActivity.this.onBackPressed();
            }
        });
    }

    /* renamed from: c */
    private boolean m31669c() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f12129a;
        if (bottomSheetBehavior == null || bottomSheetBehavior.m17847f() == 5) {
            return false;
        }
        this.f12129a.m17860b(5);
        return true;
    }

    /* renamed from: d */
    private boolean m31668d() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f12129a;
        if (bottomSheetBehavior == null || bottomSheetBehavior.m17847f() == 4) {
            return false;
        }
        this.f12129a.m17860b(4);
        return true;
    }

    /* renamed from: e */
    private void m31667e() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f12129a;
        if (bottomSheetBehavior != null) {
            if (bottomSheetBehavior.m17847f() == 5) {
                this.f12129a.m17860b(4);
            } else {
                this.f12129a.m17860b(5);
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!m31669c()) {
            super.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == C1824R.C1826id.media_result) {
            m31667e();
        }
    }

    @Override // com.bilibili.boxing.Boxing.AbstractC1800a
    /* renamed from: a */
    public void mo31672a(Intent intent, @Nullable List<BaseMedia> list) {
        if (!(this.f12130b == null || list == null || list.isEmpty())) {
            BoxingMediaLoader.m31879a().m31877a(this.f12130b, ((ImageMedia) list.get(0)).getPath(), 1080, 720, null);
        }
        m31669c();
    }
}

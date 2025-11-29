package com.bilibili.boxing_impl.p130ui;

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
import com.bilibili.boxing_impl.C1612R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bilibili.boxing_impl.ui.BoxingBottomSheetActivity */
/* loaded from: classes.dex */
public class BoxingBottomSheetActivity extends AbsBoxingActivity implements View.OnClickListener {

    /* renamed from: a */
    private BottomSheetBehavior<FrameLayout> f10611a;

    /* renamed from: b */
    private ImageView f10612b;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bilibili.boxing.AbsBoxingActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1612R.C1615layout.activity_boxing_bottom_sheet);
        m27791b();
        this.f10611a = BottomSheetBehavior.m15269c((FrameLayout) findViewById(C1612R.C1614id.content_layout));
        this.f10611a.m15275b(4);
        this.f10612b = (ImageView) findViewById(C1612R.C1614id.media_result);
        this.f10612b.setOnClickListener(this);
    }

    @Override // com.bilibili.boxing.AbsBoxingActivity
    @NonNull
    /* renamed from: a */
    public AbsBoxingViewFragment mo27792a(ArrayList<BaseMedia> arrayList) {
        BoxingBottomSheetFragment bVar = (BoxingBottomSheetFragment) getSupportFragmentManager().mo33966a(BoxingBottomSheetFragment.f10641c);
        if (bVar != null) {
            return bVar;
        }
        BoxingBottomSheetFragment l = BoxingBottomSheetFragment.m27767l();
        getSupportFragmentManager().mo33999a().m33850a(C1612R.C1614id.content_layout, l, BoxingBottomSheetFragment.f10641c).mo33826g();
        return l;
    }

    /* renamed from: b */
    private void m27791b() {
        Toolbar toolbar = (Toolbar) findViewById(C1612R.C1614id.nav_top_bar);
        setSupportActionBar(toolbar);
        getSupportActionBar().mo38591c(true);
        getSupportActionBar().mo38584e(C1612R.string.boxing_default_album);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.bilibili.boxing_impl.ui.BoxingBottomSheetActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BoxingBottomSheetActivity.this.onBackPressed();
            }
        });
    }

    /* renamed from: c */
    private boolean m27790c() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f10611a;
        if (bottomSheetBehavior == null || bottomSheetBehavior.m15262f() == 5) {
            return false;
        }
        this.f10611a.m15275b(5);
        return true;
    }

    /* renamed from: d */
    private boolean m27789d() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f10611a;
        if (bottomSheetBehavior == null || bottomSheetBehavior.m15262f() == 4) {
            return false;
        }
        this.f10611a.m15275b(4);
        return true;
    }

    /* renamed from: e */
    private void m27788e() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f10611a;
        if (bottomSheetBehavior != null) {
            if (bottomSheetBehavior.m15262f() == 5) {
                this.f10611a.m15275b(4);
            } else {
                this.f10611a.m15275b(5);
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!m27790c()) {
            super.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == C1612R.C1614id.media_result) {
            m27788e();
        }
    }

    @Override // com.bilibili.boxing.Boxing.AbstractC1588a
    /* renamed from: a */
    public void mo27793a(Intent intent, @Nullable List<BaseMedia> list) {
        if (!(this.f10612b == null || list == null || list.isEmpty())) {
            BoxingMediaLoader.m28029a().m28027a(this.f10612b, ((ImageMedia) list.get(0)).m27944d(), 1080, 720, null);
        }
        m27790c();
    }
}

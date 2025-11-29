package com.bilibili.boxing_impl.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.bilibili.boxing.AbsBoxingActivity;
import com.bilibili.boxing.d;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing.model.entity.impl.ImageMedia;
import com.bilibili.boxing_impl.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class BoxingBottomSheetActivity extends AbsBoxingActivity implements View.OnClickListener {
    private BottomSheetBehavior<FrameLayout> o0;
    private ImageView p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BoxingBottomSheetActivity.this.onBackPressed();
        }
    }

    private boolean c() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.o0;
        if (bottomSheetBehavior == null || bottomSheetBehavior.e() == 4) {
            return false;
        }
        this.o0.c(4);
        return true;
    }

    private void d() {
        Toolbar toolbar = (Toolbar) findViewById(R.id.nav_top_bar);
        setSupportActionBar(toolbar);
        getSupportActionBar().d(true);
        getSupportActionBar().n(R.string.boxing_default_album);
        toolbar.setNavigationOnClickListener(new a());
    }

    private boolean g() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.o0;
        if (bottomSheetBehavior == null || bottomSheetBehavior.e() == 5) {
            return false;
        }
        this.o0.c(5);
        return true;
    }

    private void h() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.o0;
        if (bottomSheetBehavior != null) {
            if (bottomSheetBehavior.e() == 5) {
                this.o0.c(4);
            } else {
                this.o0.c(5);
            }
        }
    }

    @Override // com.bilibili.boxing.AbsBoxingActivity
    @NonNull
    public com.bilibili.boxing.a a(ArrayList<BaseMedia> arrayList) {
        b bVar = (b) getSupportFragmentManager().a(b.A0);
        if (bVar != null) {
            return bVar;
        }
        b r = b.r();
        getSupportFragmentManager().a().a(R.id.content_layout, r, b.A0).f();
        return r;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!g()) {
            super.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.media_result) {
            h();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bilibili.boxing.AbsBoxingActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_boxing_bottom_sheet);
        d();
        this.o0 = BottomSheetBehavior.c((FrameLayout) findViewById(R.id.content_layout));
        this.o0.c(4);
        this.p0 = (ImageView) findViewById(R.id.media_result);
        this.p0.setOnClickListener(this);
    }

    @Override // com.bilibili.boxing.b.a
    public void a(Intent intent, @Nullable List<BaseMedia> list) {
        if (!(this.p0 == null || list == null || list.isEmpty())) {
            d.c().a(this.p0, ((ImageMedia) list.get(0)).getPath(), 1080, 720, null);
        }
        g();
    }
}

package com.bilibili.boxing;

import android.content.ContentResolver;
import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.bilibili.boxing.g.b;
import com.bilibili.boxing.h.a;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.AlbumEntity;
import com.bilibili.boxing.model.entity.BaseMedia;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class AbsBoxingViewActivity extends AppCompatActivity implements a.b {
    ArrayList<BaseMedia> o0;
    String p0;
    int q0;
    private a.AbstractC0127a r0;

    private void a(Bundle bundle, Intent intent) {
        if (bundle != null) {
            this.o0 = bundle.getParcelableArrayList(b.f3345b);
            this.p0 = bundle.getString(b.f3346c);
            this.q0 = bundle.getInt("com.bilibili.boxing.Boxing.start_pos", 0);
        } else if (intent != null) {
            this.q0 = intent.getIntExtra("com.bilibili.boxing.Boxing.start_pos", 0);
            this.o0 = intent.getParcelableArrayListExtra(b.f3345b);
            this.p0 = intent.getStringExtra(b.f3346c);
        }
    }

    @Override // com.bilibili.boxing.h.a.b
    public final void a(@NonNull BaseMedia baseMedia, int i) {
    }

    @Override // com.bilibili.boxing.h.a.b
    public void a(@Nullable List<BaseMedia> list, int i) {
    }

    public final String b() {
        return this.p0;
    }

    @Override // com.bilibili.boxing.h.a.b
    public void b(@Nullable List<AlbumEntity> list) {
    }

    public final int c() {
        BoxingConfig a2 = b.b().a();
        if (a2 == null) {
            return 9;
        }
        return a2.d();
    }

    @NonNull
    public final ArrayList<BaseMedia> d() {
        ArrayList<BaseMedia> arrayList = this.o0;
        return arrayList != null ? arrayList : new ArrayList<>();
    }

    @Override // com.bilibili.boxing.h.a.b
    public void e() {
    }

    @Override // com.bilibili.boxing.h.a.b
    @NonNull
    public final ContentResolver f() {
        return getApplicationContext().getContentResolver();
    }

    public final int g() {
        return this.q0;
    }

    public final boolean h() {
        BoxingConfig a2 = b.b().a();
        return (a2 == null || !a2.t() || a2.c() == null) ? false : true;
    }

    public final void i() {
        this.r0.a(0, "");
    }

    public abstract void j();

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        BoxingConfig boxingConfig;
        super.onCreate(bundle);
        if (bundle != null) {
            boxingConfig = (BoxingConfig) bundle.getParcelable("com.bilibili.boxing.Boxing.config");
        } else {
            boxingConfig = b.b().a();
        }
        a(boxingConfig);
        a(bundle, getIntent());
        a(new com.bilibili.boxing.h.b(this));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        a.AbstractC0127a aVar = this.r0;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        super.onSaveInstanceState(bundle, persistableBundle);
        bundle.putParcelable("com.bilibili.boxing.Boxing.config", b.b().a());
    }

    @Override // com.bilibili.boxing.h.a.b
    public final void a(@NonNull a.AbstractC0127a aVar) {
        this.r0 = aVar;
    }

    public final void a(@NonNull ImageView imageView, @NonNull String str, int i, int i2, com.bilibili.boxing.f.a aVar) {
        d.c().a(imageView, str, i, i2, aVar);
    }

    @Override // com.bilibili.boxing.h.a.b
    public void a(@NonNull List<BaseMedia> list) {
        new Intent().putParcelableArrayListExtra("com.bilibili.boxing.Boxing.result", (ArrayList) list);
    }

    @Override // com.bilibili.boxing.h.a.b
    public final void a(BoxingConfig boxingConfig) {
        if (boxingConfig != null) {
            b.b().a(boxingConfig);
        }
    }

    public final void a(List<BaseMedia> list, List<BaseMedia> list2) {
        this.r0.a(list, list2);
    }

    public final void a(int i, String str) {
        this.r0.a(i, str);
    }
}

package com.bilibili.boxing;

import android.content.ContentResolver;
import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.bilibili.boxing.model.BoxingManager;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.AlbumEntity;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing.p124a.IBoxingCallback;
import com.bilibili.boxing.p125b.PickerContract;
import com.bilibili.boxing.p125b.PickerPresenter;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class AbsBoxingViewActivity extends AppCompatActivity implements PickerContract.AbstractC1590b {

    /* renamed from: a */
    ArrayList<BaseMedia> f10393a;

    /* renamed from: b */
    String f10394b;

    /* renamed from: c */
    int f10395c;

    /* renamed from: d */
    private PickerContract.AbstractC1589a f10396d;

    /* renamed from: a */
    public abstract void mo6518a();

    @Override // com.bilibili.boxing.p125b.PickerContract.AbstractC1590b
    /* renamed from: a */
    public final void mo28050a(@NonNull BaseMedia baseMedia, int i) {
    }

    @Override // com.bilibili.boxing.p125b.PickerContract.AbstractC1590b
    /* renamed from: a */
    public void mo27739a(@Nullable List<AlbumEntity> list) {
    }

    @Override // com.bilibili.boxing.p125b.PickerContract.AbstractC1590b
    /* renamed from: a */
    public void mo6512a(@Nullable List<BaseMedia> list, int i) {
    }

    @Override // com.bilibili.boxing.p125b.PickerContract.AbstractC1590b
    /* renamed from: b */
    public void mo27736b() {
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        BoxingConfig boxingConfig;
        super.onCreate(bundle);
        if (bundle != null) {
            boxingConfig = (BoxingConfig) bundle.getParcelable("com.bilibili.boxing.Boxing.config");
        } else {
            boxingConfig = BoxingManager.m28020a().m28016b();
        }
        mo28051a(boxingConfig);
        m28096a(bundle, getIntent());
        mo28052a(new PickerPresenter(this));
    }

    /* renamed from: a */
    private void m28096a(Bundle bundle, Intent intent) {
        if (bundle != null) {
            this.f10393a = bundle.getParcelableArrayList(Boxing.f10405a);
            this.f10394b = bundle.getString(Boxing.f10406b);
            this.f10395c = bundle.getInt("com.bilibili.boxing.Boxing.start_pos", 0);
        } else if (intent != null) {
            this.f10395c = intent.getIntExtra("com.bilibili.boxing.Boxing.start_pos", 0);
            this.f10393a = intent.getParcelableArrayListExtra(Boxing.f10405a);
            this.f10394b = intent.getStringExtra(Boxing.f10406b);
        }
    }

    @Override // com.bilibili.boxing.p125b.PickerContract.AbstractC1590b
    /* renamed from: a */
    public final void mo28052a(@NonNull PickerContract.AbstractC1589a aVar) {
        this.f10396d = aVar;
    }

    @Override // com.bilibili.boxing.p125b.PickerContract.AbstractC1590b
    @NonNull
    /* renamed from: c */
    public final ContentResolver mo28048c() {
        return getApplicationContext().getContentResolver();
    }

    /* renamed from: a */
    public final void m28095a(@NonNull ImageView imageView, @NonNull String str, int i, int i2, IBoxingCallback aVar) {
        BoxingMediaLoader.m28029a().m28027a(imageView, str, i, i2, aVar);
    }

    @Override // com.bilibili.boxing.p125b.PickerContract.AbstractC1590b
    /* renamed from: b */
    public void mo28049b(@NonNull List<BaseMedia> list) {
        new Intent().putParcelableArrayListExtra("com.bilibili.boxing.Boxing.result", (ArrayList) list);
    }

    /* renamed from: d */
    public final boolean m28093d() {
        BoxingConfig b = BoxingManager.m28020a().m28016b();
        return (b == null || !b.m27967r() || b.m27983f() == null) ? false : true;
    }

    @Override // com.bilibili.boxing.p125b.PickerContract.AbstractC1590b
    /* renamed from: a */
    public final void mo28051a(BoxingConfig boxingConfig) {
        if (boxingConfig != null) {
            BoxingManager.m28020a().m28017a(boxingConfig);
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        super.onSaveInstanceState(bundle, persistableBundle);
        bundle.putParcelable("com.bilibili.boxing.Boxing.config", BoxingManager.m28020a().m28016b());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        PickerContract.AbstractC1589a aVar = this.f10396d;
        if (aVar != null) {
            aVar.mo28041b();
        }
    }

    /* renamed from: a */
    public final void m28094a(List<BaseMedia> list, List<BaseMedia> list2) {
        this.f10396d.mo28042a(list, list2);
    }

    /* renamed from: e */
    public final void m28092e() {
        this.f10396d.mo28046a(0, "");
    }

    /* renamed from: a */
    public final void m28097a(int i, String str) {
        this.f10396d.mo28046a(i, str);
    }

    /* renamed from: f */
    public final int m28091f() {
        BoxingConfig b = BoxingManager.m28020a().m28016b();
        if (b == null) {
            return 9;
        }
        return b.m27981g();
    }

    @NonNull
    /* renamed from: g */
    public final ArrayList<BaseMedia> m28090g() {
        ArrayList<BaseMedia> arrayList = this.f10393a;
        return arrayList != null ? arrayList : new ArrayList<>();
    }

    /* renamed from: h */
    public final String m28089h() {
        return this.f10394b;
    }

    /* renamed from: i */
    public final int m28088i() {
        return this.f10395c;
    }
}

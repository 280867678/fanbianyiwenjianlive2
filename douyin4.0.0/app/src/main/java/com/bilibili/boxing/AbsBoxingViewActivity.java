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
import com.bilibili.boxing.p131a.IBoxingCallback;
import com.bilibili.boxing.p132b.PickerContract;
import com.bilibili.boxing.p132b.PickerPresenter;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class AbsBoxingViewActivity extends AppCompatActivity implements PickerContract.AbstractC1802b {

    /* renamed from: a */
    ArrayList<BaseMedia> f11923a;

    /* renamed from: b */
    String f11924b;

    /* renamed from: c */
    int f11925c;

    /* renamed from: d */
    private PickerContract.AbstractC1801a f11926d;

    /* renamed from: a */
    public abstract void mo6693a();

    @Override // com.bilibili.boxing.p132b.PickerContract.AbstractC1802b
    /* renamed from: a */
    public final void mo31900a(@NonNull BaseMedia baseMedia, int i) {
    }

    @Override // com.bilibili.boxing.p132b.PickerContract.AbstractC1802b
    /* renamed from: a */
    public void mo31618a(@Nullable List<AlbumEntity> list) {
    }

    @Override // com.bilibili.boxing.p132b.PickerContract.AbstractC1802b
    /* renamed from: a */
    public void mo6687a(@Nullable List<BaseMedia> list, int i) {
    }

    @Override // com.bilibili.boxing.p132b.PickerContract.AbstractC1802b
    /* renamed from: b */
    public void mo31615b() {
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        BoxingConfig boxingConfig;
        super.onCreate(bundle);
        if (bundle != null) {
            boxingConfig = (BoxingConfig) bundle.getParcelable("com.bilibili.boxing.Boxing.config");
        } else {
            boxingConfig = BoxingManager.m31870a().m31866b();
        }
        mo31901a(boxingConfig);
        m31946a(bundle, getIntent());
        mo31902a(new PickerPresenter(this));
    }

    /* renamed from: a */
    private void m31946a(Bundle bundle, Intent intent) {
        if (bundle != null) {
            this.f11923a = bundle.getParcelableArrayList(Boxing.f11935a);
            this.f11924b = bundle.getString(Boxing.f11936b);
            this.f11925c = bundle.getInt("com.bilibili.boxing.Boxing.start_pos", 0);
        } else if (intent != null) {
            this.f11925c = intent.getIntExtra("com.bilibili.boxing.Boxing.start_pos", 0);
            this.f11923a = intent.getParcelableArrayListExtra(Boxing.f11935a);
            this.f11924b = intent.getStringExtra(Boxing.f11936b);
        }
    }

    @Override // com.bilibili.boxing.p132b.PickerContract.AbstractC1802b
    /* renamed from: a */
    public final void mo31902a(@NonNull PickerContract.AbstractC1801a aVar) {
        this.f11926d = aVar;
    }

    @Override // com.bilibili.boxing.p132b.PickerContract.AbstractC1802b
    @NonNull
    /* renamed from: c */
    public final ContentResolver mo31898c() {
        return getApplicationContext().getContentResolver();
    }

    /* renamed from: a */
    public final void m31945a(@NonNull ImageView imageView, @NonNull String str, int i, int i2, IBoxingCallback aVar) {
        BoxingMediaLoader.m31879a().m31877a(imageView, str, i, i2, aVar);
    }

    @Override // com.bilibili.boxing.p132b.PickerContract.AbstractC1802b
    /* renamed from: b */
    public void mo31899b(@NonNull List<BaseMedia> list) {
        new Intent().putParcelableArrayListExtra("com.bilibili.boxing.Boxing.result", (ArrayList) list);
    }

    /* renamed from: d */
    public final boolean m31943d() {
        BoxingConfig b = BoxingManager.m31870a().m31866b();
        return (b == null || !b.m31813t() || b.m31828h() == null) ? false : true;
    }

    @Override // com.bilibili.boxing.p132b.PickerContract.AbstractC1802b
    /* renamed from: a */
    public final void mo31901a(BoxingConfig boxingConfig) {
        if (boxingConfig != null) {
            BoxingManager.m31870a().m31867a(boxingConfig);
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        super.onSaveInstanceState(bundle, persistableBundle);
        bundle.putParcelable("com.bilibili.boxing.Boxing.config", BoxingManager.m31870a().m31866b());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        PickerContract.AbstractC1801a aVar = this.f11926d;
        if (aVar != null) {
            aVar.mo31891b();
        }
    }

    /* renamed from: a */
    public final void m31944a(List<BaseMedia> list, List<BaseMedia> list2) {
        this.f11926d.mo31892a(list, list2);
    }

    /* renamed from: e */
    public final void m31942e() {
        this.f11926d.mo31896a(0, "");
    }

    /* renamed from: a */
    public final void m31947a(int i, String str) {
        this.f11926d.mo31896a(i, str);
    }

    /* renamed from: f */
    public final int m31941f() {
        BoxingConfig b = BoxingManager.m31870a().m31866b();
        if (b == null) {
            return 9;
        }
        return b.m31826i();
    }

    @NonNull
    /* renamed from: g */
    public final ArrayList<BaseMedia> m31940g() {
        ArrayList<BaseMedia> arrayList = this.f11923a;
        return arrayList != null ? arrayList : new ArrayList<>();
    }

    /* renamed from: h */
    public final String m31939h() {
        return this.f11924b;
    }

    /* renamed from: i */
    public final int m31938i() {
        return this.f11925c;
    }
}

package com.bilibili.boxing;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.bilibili.boxing.b;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.BaseMedia;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class AbsBoxingActivity extends AppCompatActivity implements b.a {
    private ArrayList<BaseMedia> a(Intent intent) {
        return intent.getParcelableArrayListExtra(b.f3345b);
    }

    @NonNull
    public abstract a a(ArrayList<BaseMedia> arrayList);

    public BoxingConfig b() {
        return com.bilibili.boxing.g.b.b().a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a a2 = a(a(getIntent()));
        BoxingConfig a3 = com.bilibili.boxing.g.b.b().a();
        a2.a(new com.bilibili.boxing.h.b(a2));
        a2.a(a3);
        b.b().a(a2, this);
    }
}

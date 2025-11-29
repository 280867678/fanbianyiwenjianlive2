package com.bilibili.boxing;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.bilibili.boxing.Boxing;
import com.bilibili.boxing.model.BoxingManager;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing.p125b.PickerPresenter;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class AbsBoxingActivity extends AppCompatActivity implements Boxing.AbstractC1588a {
    @NonNull
    /* renamed from: a */
    public abstract AbsBoxingViewFragment mo27792a(ArrayList<BaseMedia> arrayList);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AbsBoxingViewFragment a = mo27792a(m28098a(getIntent()));
        BoxingConfig b = BoxingManager.m28020a().m28016b();
        a.mo28052a(new PickerPresenter(a));
        a.mo28051a(b);
        Boxing.m28070a().m28057a(a, this);
    }

    /* renamed from: a */
    private ArrayList<BaseMedia> m28098a(Intent intent) {
        return intent.getParcelableArrayListExtra(Boxing.f10405a);
    }

    /* renamed from: a */
    public BoxingConfig m28099a() {
        return BoxingManager.m28020a().m28016b();
    }
}

package com.bilibili.boxing;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.bilibili.boxing.Boxing;
import com.bilibili.boxing.model.BoxingManager;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing.p132b.PickerPresenter;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class AbsBoxingActivity extends AppCompatActivity implements Boxing.AbstractC1800a {
    @NonNull
    /* renamed from: a */
    public abstract AbsBoxingViewFragment mo31671a(ArrayList<BaseMedia> arrayList);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AbsBoxingViewFragment a = mo31671a(m31948a(getIntent()));
        BoxingConfig b = BoxingManager.m31870a().m31866b();
        a.mo31902a(new PickerPresenter(a));
        a.mo31901a(b);
        Boxing.m31920a().m31907a(a, this);
    }

    /* renamed from: a */
    private ArrayList<BaseMedia> m31948a(Intent intent) {
        return intent.getParcelableArrayListExtra(Boxing.f11935a);
    }

    /* renamed from: a */
    public BoxingConfig m31949a() {
        return BoxingManager.m31870a().m31866b();
    }
}

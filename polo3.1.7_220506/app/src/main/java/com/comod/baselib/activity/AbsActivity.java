package com.comod.baselib.activity;

import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.p004v7.app.AppCompatActivity;
import android.view.View;
import com.comod.baselib.BaseAppContext;
import com.comod.baselib.R$color;
import com.comod.baselib.R$id;
import p067e.p248k.p249a.ImmersionBar;

/* loaded from: classes.dex */
public abstract class AbsActivity extends AppCompatActivity {
    /* renamed from: B */
    public void m20164B() {
        ImmersionBar b = ImmersionBar.m5078b(this);
        b.m5105D();
        b.m5082a(true, R$color.white);
        b.m5070c(true);
        b.m5072c(R$color.white);
        b.m5045w();
    }

    /* renamed from: a */
    public abstract void m20163a(Bundle bundle);

    public void backClick(View view) {
        try {
            if (view.getId() == R$id.img_back) {
                onBackPressed();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.support.p001v4.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        try {
            m20164B();
            BaseAppContext.m20167a().mo20166a(this);
            setContentView(m20162z());
            m20163a(bundle);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            BaseAppContext.m20167a().mo20165b(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void subTitleClick(View view) {
    }

    /* renamed from: z */
    public abstract int m20162z();
}

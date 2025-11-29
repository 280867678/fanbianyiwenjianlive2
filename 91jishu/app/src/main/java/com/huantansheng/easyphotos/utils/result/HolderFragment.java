package com.huantansheng.easyphotos.utils.result;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.huantansheng.easyphotos.p331ui.EasyPhotosActivity;
import p063c.p219j.p220a.p222l.AbstractC3114a;
import p063c.p219j.p220a.p222l.AbstractC3115b;
import p063c.p219j.p220a.p224n.p226b.p227b.C3124c;

/* loaded from: classes.dex */
public class HolderFragment extends Fragment {

    /* renamed from: a */
    private AbstractC3115b f20238a;

    /* renamed from: b */
    private AbstractC3114a f20239b;

    /* renamed from: I */
    public void m7918I(AbstractC3115b abstractC3115b) {
        this.f20238a = abstractC3115b;
        EasyPhotosActivity.m8054f1(this, 68);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (-1 == i2) {
            if (i != 68) {
                if (i != 85 || this.f20239b == null) {
                    return;
                }
                C3124c c3124c = (C3124c) intent.getParcelableExtra("keyOfEasyPhotosResult");
                throw null;
            } else if (this.f20238a == null) {
            } else {
                this.f20238a.mo5915a(intent.getParcelableArrayListExtra("keyOfEasyPhotosResult"), intent.getBooleanExtra("keyOfEasyPhotosResultSelectedOriginal", false));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
    }
}

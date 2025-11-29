package com.huantansheng.easyphotos.utils.result;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.huantansheng.easyphotos.p336ui.EasyPhotosActivity;
import p063c.p221k.p222a.p224l.AbstractC3138a;
import p063c.p221k.p222a.p224l.AbstractC3139b;
import p063c.p221k.p222a.p226n.p228b.p229b.C3148c;

/* loaded from: classes.dex */
public class HolderFragment extends Fragment {

    /* renamed from: a */
    private AbstractC3139b f20411a;

    /* renamed from: b */
    private AbstractC3138a f20412b;

    /* renamed from: L */
    public void m8828L(AbstractC3139b abstractC3139b) {
        this.f20411a = abstractC3139b;
        EasyPhotosActivity.m8961p1(this, 68);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (-1 == i2) {
            if (i != 68) {
                if (i != 85 || this.f20412b == null) {
                    return;
                }
                C3148c c3148c = (C3148c) intent.getParcelableExtra("keyOfEasyPhotosResult");
                throw null;
            } else if (this.f20411a == null) {
            } else {
                this.f20411a.mo5632a(intent.getParcelableArrayListExtra("keyOfEasyPhotosResult"), intent.getBooleanExtra("keyOfEasyPhotosResultSelectedOriginal", false));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
    }
}

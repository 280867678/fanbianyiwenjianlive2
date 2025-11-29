package com.huantansheng.easyphotos.utils.result;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.huantansheng.easyphotos.p332ui.EasyPhotosActivity;
import p063c.p219j.p220a.p222l.AbstractC3096a;
import p063c.p219j.p220a.p222l.AbstractC3097b;
import p063c.p219j.p220a.p224n.p226b.p227b.C3106c;

/* loaded from: classes.dex */
public class HolderFragment extends Fragment {

    /* renamed from: a */
    private AbstractC3097b f20225a;

    /* renamed from: b */
    private AbstractC3096a f20226b;

    /* renamed from: I */
    public void mo18757I(AbstractC3097b abstractC3097b) {
        this.f20225a = abstractC3097b;
        EasyPhotosActivity.m23159f1(this, 68);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (-1 == i2) {
            if (i != 68) {
                if (i != 85 || this.f20226b == null) {
                    return;
                }
                C3106c c3106c = (C3106c) intent.getParcelableExtra("keyOfEasyPhotosResult");
                throw null;
            } else if (this.f20225a == null) {
            } else {
                this.f20225a.mo10517a(intent.getParcelableArrayListExtra("keyOfEasyPhotosResult"), intent.getBooleanExtra("keyOfEasyPhotosResultSelectedOriginal", false));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
    }
}

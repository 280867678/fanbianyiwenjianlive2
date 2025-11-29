package com.hex.wanshiwu.v2.core.component;

import android.os.Bundle;
import com.google.gson.Gson;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BaseNiDongDeFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment */
/* loaded from: classes2.dex */
public abstract class BaseNiDongDeFragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public final Gson f29028da = new Gson();

    @NotNull
    /* renamed from: La */
    public final Gson m14637La() {
        return this.f29028da;
    }

    /* renamed from: Ma */
    public void mo9177Ma() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        mo9177Ma();
    }
}

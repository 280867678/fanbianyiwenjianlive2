package com.hex.wanshiwu.home.models;

import android.graphics.drawable.Drawable;
import com.lody.virtual.client.core.VirtualCore;
import com.lody.virtual.remote.InstalledAppInfo;

/* loaded from: classes2.dex */
public class MultiplePackageAppData implements AppData {

    /* renamed from: a */
    public InstalledAppInfo f28635a;

    /* renamed from: b */
    public int f28636b;

    /* renamed from: c */
    public boolean f28637c;

    /* renamed from: d */
    public boolean f28638d;

    /* renamed from: e */
    public Drawable f28639e;

    /* renamed from: f */
    public String f28640f;

    /* renamed from: g */
    public String f28641g;

    /* renamed from: h */
    public boolean f28642h;

    public MultiplePackageAppData(PackageAppData packageAppData, int i) {
        Drawable.ConstantState constantState;
        this.f28636b = i;
        this.f28635a = VirtualCore.get().getInstalledAppInfo(packageAppData.f28643a, 0);
        this.f28637c = !this.f28635a.isLaunched(i);
        this.f28641g = packageAppData.m14854a();
        Drawable drawable = packageAppData.f28647e;
        if (!(drawable == null || (constantState = drawable.getConstantState()) == null)) {
            this.f28639e = constantState.newDrawable();
        }
        this.f28640f = packageAppData.f28644b;
    }

    @Override // com.hex.wanshiwu.home.models.AppData
    public String getName() {
        return this.f28640f;
    }

    @Override // com.hex.wanshiwu.home.models.AppData
    public String getPackageName() {
        return this.f28635a.packageName;
    }

    @Override // com.hex.wanshiwu.home.models.AppData
    public boolean isInstalling() {
        return this.f28642h;
    }

    @Override // com.hex.wanshiwu.home.models.AppData
    public boolean isLoading() {
        return this.f28638d;
    }
}

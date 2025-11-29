package com.kwad.components.core.internal.api;

import android.text.TextUtils;
import com.kwad.sdk.api.KsImage;

/* loaded from: classes6.dex */
public class a implements KsImage {

    /* renamed from: a  reason: collision with root package name */
    private int f2576a;

    /* renamed from: b  reason: collision with root package name */
    private int f2577b;
    private String c;

    public a(int i, int i2, String str) {
        this.f2576a = i;
        this.f2577b = i2;
        this.c = str;
    }

    @Override // com.kwad.sdk.api.KsImage
    public int getHeight() {
        return this.f2577b;
    }

    @Override // com.kwad.sdk.api.KsImage
    public String getImageUrl() {
        return this.c;
    }

    @Override // com.kwad.sdk.api.KsImage
    public int getWidth() {
        return this.f2576a;
    }

    @Override // com.kwad.sdk.api.KsImage
    public boolean isValid() {
        return this.f2576a > 0 && this.f2577b > 0 && !TextUtils.isEmpty(this.c);
    }
}

package com.flurry.sdk;

import android.content.Context;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.flurry.sdk.cn */
/* loaded from: classes.dex */
public final class C1134cn extends AbstractRunnableC1136cp {

    /* renamed from: i */
    public final Context f2591i;

    public C1134cn(Context context, String str) {
        this.f2591i = context;
        this.f2592a = str;
    }

    @Override // com.flurry.sdk.AbstractRunnableC1136cp
    /* renamed from: a */
    public final InputStream mo19644a() throws IOException {
        if (this.f2591i != null && !TextUtils.isEmpty(this.f2592a)) {
            try {
                return this.f2591i.getAssets().open(this.f2592a);
            } catch (FileNotFoundException unused) {
                C1150cy.m19601b("LocalAssetsTransport", "File Not Found when opening " + this.f2592a);
            } catch (IOException unused2) {
                C1150cy.m19601b("LocalAssetsTransport", "IO Exception when opening " + this.f2592a);
            }
        }
        return null;
    }

    @Override // com.flurry.sdk.AbstractRunnableC1136cp
    /* renamed from: b */
    public final void mo19642b() {
    }
}

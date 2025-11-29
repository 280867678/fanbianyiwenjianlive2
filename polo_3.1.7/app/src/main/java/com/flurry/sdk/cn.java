package com.flurry.sdk;

import android.content.Context;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class cn extends cp {

    /* renamed from: i  reason: collision with root package name */
    public final Context f1809i;

    public cn(Context context, String str) {
        this.f1809i = context;
        this.f1810a = str;
    }

    @Override // com.flurry.sdk.cp
    public final InputStream a() throws IOException {
        if (this.f1809i != null && !TextUtils.isEmpty(this.f1810a)) {
            try {
                return this.f1809i.getAssets().open(this.f1810a);
            } catch (FileNotFoundException unused) {
                cy.b("LocalAssetsTransport", "File Not Found when opening " + this.f1810a);
            } catch (IOException unused2) {
                cy.b("LocalAssetsTransport", "IO Exception when opening " + this.f1810a);
            }
        }
        return null;
    }

    @Override // com.flurry.sdk.cp
    public final void b() {
    }
}

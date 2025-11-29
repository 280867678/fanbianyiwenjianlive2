package com.googlecode.mp4parser.p254f;

import android.util.Log;
import com.xiaomi.mipush.sdk.C16737c;

/* renamed from: com.googlecode.mp4parser.f.a */
/* loaded from: classes4.dex */
public class C7464a extends AbstractC7475j {

    /* renamed from: b */
    private static final String f24931b = "isoparser";

    /* renamed from: a */
    String f24932a;

    public C7464a(String str) {
        this.f24932a = str;
    }

    @Override // com.googlecode.mp4parser.p254f.AbstractC7475j
    /* renamed from: a */
    public void mo45116a(String str) {
        Log.d(f24931b, this.f24932a + C16737c.f52579I + str);
    }

    @Override // com.googlecode.mp4parser.p254f.AbstractC7475j
    /* renamed from: b */
    public void mo45115b(String str) {
        Log.w(f24931b, this.f24932a + C16737c.f52579I + str);
    }

    @Override // com.googlecode.mp4parser.p254f.AbstractC7475j
    /* renamed from: c */
    public void mo45114c(String str) {
        Log.e(f24931b, this.f24932a + C16737c.f52579I + str);
    }
}

package com.android.volley.toolbox;

import com.android.volley.C3108h;
import com.android.volley.C3112j;
import com.android.volley.Request;
import java.io.UnsupportedEncodingException;

/* renamed from: com.android.volley.toolbox.s */
/* loaded from: classes2.dex */
public class C3154s extends Request<String> {

    /* renamed from: a */
    private final C3112j.AbstractC3114b<String> f9441a;

    public C3154s(int i, String str, C3112j.AbstractC3114b<String> bVar, C3112j.AbstractC3113a aVar) {
        super(i, str, aVar);
        this.f9441a = bVar;
    }

    public C3154s(String str, C3112j.AbstractC3114b<String> bVar, C3112j.AbstractC3113a aVar) {
        this(0, str, bVar, aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void mo61586b(String str) {
        this.f9441a.mo61588a(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.volley.Request
    /* renamed from: a */
    public C3112j<String> mo61587a(C3108h hVar) {
        String str;
        try {
            str = new String(hVar.f9322b, C3134h.m61646a(hVar.f9323c));
        } catch (UnsupportedEncodingException unused) {
            str = new String(hVar.f9322b);
        }
        return C3112j.m61709a(str, C3134h.m61648a(hVar));
    }
}

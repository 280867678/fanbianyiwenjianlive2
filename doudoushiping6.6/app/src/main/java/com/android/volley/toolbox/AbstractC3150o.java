package com.android.volley.toolbox;

import com.android.volley.C3108h;
import com.android.volley.C3112j;
import com.android.volley.C3117m;
import com.android.volley.Request;
import java.io.UnsupportedEncodingException;

/* renamed from: com.android.volley.toolbox.o */
/* loaded from: classes2.dex */
public abstract class AbstractC3150o<T> extends Request<T> {

    /* renamed from: a */
    private static final String f9431a = "utf-8";

    /* renamed from: b */
    private static final String f9432b = String.format("application/json; charset=%s", "utf-8");

    /* renamed from: c */
    private final C3112j.AbstractC3114b<T> f9433c;

    /* renamed from: d */
    private final String f9434d;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.volley.Request
    /* renamed from: a */
    public abstract C3112j<T> mo61587a(C3108h hVar);

    public AbstractC3150o(String str, String str2, C3112j.AbstractC3114b<T> bVar, C3112j.AbstractC3113a aVar) {
        this(-1, str, str2, bVar, aVar);
    }

    public AbstractC3150o(int i, String str, String str2, C3112j.AbstractC3114b<T> bVar, C3112j.AbstractC3113a aVar) {
        super(i, str, aVar);
        this.f9433c = bVar;
        this.f9434d = str2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.volley.Request
    /* renamed from: b */
    public void mo61586b(T t) {
        this.f9433c.mo61588a(t);
    }

    @Override // com.android.volley.Request
    /* renamed from: n */
    public String mo61603n() {
        return mo61601r();
    }

    @Override // com.android.volley.Request
    /* renamed from: o */
    public byte[] mo61602o() {
        return mo61600s();
    }

    @Override // com.android.volley.Request
    /* renamed from: r */
    public String mo61601r() {
        return f9432b;
    }

    @Override // com.android.volley.Request
    /* renamed from: s */
    public byte[] mo61600s() {
        try {
            if (this.f9434d == null) {
                return null;
            }
            return this.f9434d.getBytes("utf-8");
        } catch (UnsupportedEncodingException unused) {
            C3117m.m61696d("Unsupported Encoding while trying to get the bytes of %s using %s", this.f9434d, "utf-8");
            return null;
        }
    }
}

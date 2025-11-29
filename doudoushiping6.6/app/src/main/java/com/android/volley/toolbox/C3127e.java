package com.android.volley.toolbox;

import android.os.Handler;
import android.os.Looper;
import com.android.volley.AbstractC3098b;
import com.android.volley.C3108h;
import com.android.volley.C3112j;
import com.android.volley.Request;

/* renamed from: com.android.volley.toolbox.e */
/* loaded from: classes2.dex */
public class C3127e extends Request<Object> {

    /* renamed from: a */
    private final AbstractC3098b f9375a;

    /* renamed from: b */
    private final Runnable f9376b;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.volley.Request
    /* renamed from: a */
    public C3112j<Object> mo61587a(C3108h hVar) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.volley.Request
    /* renamed from: b */
    public void mo61586b(Object obj) {
    }

    public C3127e(AbstractC3098b bVar, Runnable runnable) {
        super(0, null, null);
        this.f9375a = bVar;
        this.f9376b = runnable;
    }

    @Override // com.android.volley.Request
    /* renamed from: j */
    public boolean mo61673j() {
        this.f9375a.mo61595b();
        if (this.f9376b == null) {
            return true;
        }
        new Handler(Looper.getMainLooper()).postAtFrontOfQueue(this.f9376b);
        return true;
    }

    @Override // com.android.volley.Request
    /* renamed from: u */
    public Request.Priority mo61604u() {
        return Request.Priority.IMMEDIATE;
    }
}

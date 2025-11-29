package com.android.volley.toolbox;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AccountManagerFuture;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.android.volley.AuthFailureError;

/* renamed from: com.android.volley.toolbox.a */
/* loaded from: classes2.dex */
public class C3122a implements AbstractC3123b {

    /* renamed from: a */
    private final Context f9361a;

    /* renamed from: b */
    private final Account f9362b;

    /* renamed from: c */
    private final String f9363c;

    /* renamed from: d */
    private final boolean f9364d;

    public C3122a(Context context, Account account, String str) {
        this(context, account, str, false);
    }

    public C3122a(Context context, Account account, String str, boolean z) {
        this.f9361a = context;
        this.f9362b = account;
        this.f9363c = str;
        this.f9364d = z;
    }

    /* renamed from: a */
    public Account m61687a() {
        return this.f9362b;
    }

    @Override // com.android.volley.toolbox.AbstractC3123b
    /* renamed from: b */
    public String mo61685b() throws AuthFailureError {
        AccountManagerFuture<Bundle> authToken = AccountManager.get(this.f9361a).getAuthToken(this.f9362b, this.f9363c, this.f9364d, null, null);
        try {
            Bundle result = authToken.getResult();
            String str = null;
            if (authToken.isDone() && !authToken.isCancelled()) {
                if (!result.containsKey("intent")) {
                    str = result.getString("authtoken");
                } else {
                    throw new AuthFailureError((Intent) result.getParcelable("intent"));
                }
            }
            if (str != null) {
                return str;
            }
            throw new AuthFailureError("Got null auth token for type: " + this.f9363c);
        } catch (Exception e) {
            throw new AuthFailureError("Error while retrieving auth token", e);
        }
    }

    @Override // com.android.volley.toolbox.AbstractC3123b
    /* renamed from: a */
    public void mo61686a(String str) {
        AccountManager.get(this.f9361a).invalidateAuthToken(this.f9362b.type, str);
    }
}

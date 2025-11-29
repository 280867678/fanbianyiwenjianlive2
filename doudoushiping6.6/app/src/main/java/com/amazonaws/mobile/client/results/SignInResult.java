package com.amazonaws.mobile.client.results;

import java.util.Map;

/* loaded from: classes2.dex */
public class SignInResult {

    /* renamed from: a */
    public static final SignInResult f6866a = new SignInResult(SignInState.DONE);

    /* renamed from: b */
    private final SignInState f6867b;

    /* renamed from: c */
    private final Map<String, String> f6868c;

    /* renamed from: d */
    private final UserCodeDeliveryDetails f6869d;

    private SignInResult(SignInState signInState) {
        this.f6867b = signInState;
        this.f6868c = null;
        this.f6869d = null;
    }

    public SignInResult(SignInState signInState, Map<String, String> map) {
        this.f6867b = signInState;
        this.f6868c = map;
        this.f6869d = null;
    }

    public SignInResult(SignInState signInState, UserCodeDeliveryDetails userCodeDeliveryDetails) {
        this.f6867b = signInState;
        this.f6868c = null;
        this.f6869d = userCodeDeliveryDetails;
    }

    /* renamed from: a */
    public SignInState m65328a() {
        return this.f6867b;
    }

    /* renamed from: b */
    public Map<String, String> m65327b() {
        return this.f6868c;
    }

    /* renamed from: c */
    public UserCodeDeliveryDetails m65326c() {
        return this.f6869d;
    }
}

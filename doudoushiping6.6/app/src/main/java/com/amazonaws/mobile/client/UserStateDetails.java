package com.amazonaws.mobile.client;

import java.util.Map;

/* loaded from: classes2.dex */
public class UserStateDetails {

    /* renamed from: a */
    private final UserState f6793a;

    /* renamed from: b */
    private final Map<String, String> f6794b;

    /* renamed from: c */
    private Exception f6795c;

    public UserStateDetails(UserState userState, Map<String, String> map) {
        this.f6793a = userState;
        this.f6794b = map;
    }

    /* renamed from: a */
    public UserState m65388a() {
        return this.f6793a;
    }

    /* renamed from: b */
    public Map<String, String> m65386b() {
        return this.f6794b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m65387a(Exception exc) {
        this.f6795c = exc;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public Exception m65385c() {
        return this.f6795c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof UserStateDetails)) {
            return super.equals(obj);
        }
        UserStateDetails userStateDetails = (UserStateDetails) obj;
        if (!this.f6793a.equals(userStateDetails.f6793a)) {
            return false;
        }
        Map<String, String> map = userStateDetails.f6794b;
        Map<String, String> map2 = this.f6794b;
        if (map == map2) {
            return true;
        }
        if (map2 == null) {
            return false;
        }
        return map2.equals(map);
    }
}

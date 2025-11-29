package com.google.android.gms.common;

import android.content.Intent;

/* loaded from: classes.dex */
public class UserRecoverableException extends Exception {

    /* renamed from: a */
    public final Intent f19892a;

    public UserRecoverableException(String str, Intent intent) {
        super(str);
        this.f19892a = intent;
    }
}

package cn.jpush.android.p143c;

import android.os.Bundle;

/* renamed from: cn.jpush.android.c.a */
/* loaded from: classes.dex */
public class C1349a {

    /* renamed from: a */
    private String f6604a;

    /* renamed from: b */
    private int f6605b;

    /* renamed from: c */
    private Bundle f6606c;

    public C1349a(String str, int i) {
        this.f6604a = str;
        this.f6605b = i;
    }

    /* renamed from: a */
    public int m18499a() {
        return this.f6605b;
    }

    /* renamed from: a */
    public void m18498a(Bundle bundle) {
        this.f6606c = bundle;
    }

    public String toString() {
        return "CmdMessage{cmd='" + this.f6604a + "', errorCode=" + this.f6605b + ", extra=" + this.f6606c + '}';
    }
}

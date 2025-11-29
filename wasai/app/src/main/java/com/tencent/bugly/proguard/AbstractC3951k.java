package com.tencent.bugly.proguard;

import java.io.Serializable;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.proguard.k */
/* loaded from: classes.dex */
public abstract class AbstractC3951k implements Serializable {
    /* renamed from: a */
    public abstract void mo5961a(C3948i iVar);

    /* renamed from: a */
    public abstract void mo5960a(C3950j jVar);

    /* renamed from: a */
    public abstract void mo5959a(StringBuilder sb, int i);

    public String toString() {
        StringBuilder sb = new StringBuilder();
        mo5959a(sb, 0);
        return sb.toString();
    }
}

package com.tencent.open.p414b;

import android.os.Bundle;
import java.io.Serializable;
import java.util.HashMap;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.b.b */
/* loaded from: classes.dex */
public class C4202b implements Serializable {

    /* renamed from: a */
    public final HashMap<String, String> f18911a = new HashMap<>();

    public C4202b(Bundle bundle) {
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                this.f18911a.put(str, bundle.getString(str));
            }
        }
    }
}

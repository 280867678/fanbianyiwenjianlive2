package com.trend.lazyinject.lib.ipc;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.trend.lazyinject.lib.LazyInject;
import com.trend.lazyinject.lib.utils.ContentProviderCompat;

/* loaded from: classes2.dex */
public class InjectIPCProviderClient implements LazyInjectIPC {

    /* renamed from: a */
    public Context f33983a = LazyInject.m7440a();

    /* renamed from: b */
    public String f33984b;

    /* renamed from: c */
    public Uri f33985c;

    public InjectIPCProviderClient(String str) {
        this.f33984b = str;
        this.f33985c = Uri.parse("content://" + str);
    }

    @Override // com.trend.lazyinject.lib.ipc.LazyInjectIPC
    /* renamed from: a */
    public Object mo7412a(Class cls, String str, Object[] objArr) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("CTYPE", cls);
        bundle.putString("PKEY", str);
        BundleWrapper.m7420a(bundle, objArr);
        Bundle a = ContentProviderCompat.m7395a(this.f33983a, this.f33985c, "provide", null, bundle);
        if (a == null) {
            return null;
        }
        a.setClassLoader(InjectIPCProviderClient.class.getClassLoader());
        return BundleWrapper.m7418b(a);
    }

    @Override // com.trend.lazyinject.lib.ipc.LazyInjectIPC
    /* renamed from: b */
    public Object mo7411b(Class cls, String str, Object[] objArr) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("CTYPE", cls);
        bundle.putString("PKEY", str);
        BundleWrapper.m7420a(bundle, objArr);
        Bundle a = ContentProviderCompat.m7395a(this.f33983a, this.f33985c, "invoke", null, bundle);
        if (a == null) {
            return null;
        }
        a.setClassLoader(InjectIPCProviderClient.class.getClassLoader());
        return BundleWrapper.m7418b(a);
    }
}

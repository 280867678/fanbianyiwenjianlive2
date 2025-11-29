package com.google.android.datatransport.runtime.backends;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Nullable;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
/* loaded from: classes.dex */
public class MetadataBackendRegistry implements BackendRegistry {

    /* renamed from: a */
    public final BackendFactoryProvider f13527a;

    /* renamed from: b */
    public final CreationContextFactory f13528b;

    /* renamed from: c */
    public final Map<String, TransportBackend> f13529c;

    @Inject
    public MetadataBackendRegistry(Context context, CreationContextFactory creationContextFactory) {
        this(new BackendFactoryProvider(context), creationContextFactory);
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendRegistry
    @Nullable
    /* renamed from: a */
    public synchronized TransportBackend mo31007a(String str) {
        if (this.f13529c.containsKey(str)) {
            return this.f13529c.get(str);
        }
        BackendFactory a = this.f13527a.m31004a(str);
        if (a == null) {
            return null;
        }
        TransportBackend create = a.create(this.f13528b.m31009a(str));
        this.f13529c.put(str, create);
        return create;
    }

    public MetadataBackendRegistry(BackendFactoryProvider backendFactoryProvider, CreationContextFactory creationContextFactory) {
        this.f13529c = new HashMap();
        this.f13527a = backendFactoryProvider;
        this.f13528b = creationContextFactory;
    }

    /* loaded from: classes.dex */
    static class BackendFactoryProvider {

        /* renamed from: a */
        public final Context f13530a;

        /* renamed from: b */
        public Map<String, String> f13531b = null;

        public BackendFactoryProvider(Context context) {
            this.f13530a = context;
        }

        /* renamed from: b */
        public static Bundle m31003b(Context context) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("BackendRegistry", "Context has no PackageManager.");
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, TransportBackendDiscovery.class), 128);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
                return null;
            }
        }

        @Nullable
        /* renamed from: a */
        public BackendFactory m31004a(String str) {
            String str2 = m31006a().get(str);
            if (str2 == null) {
                return null;
            }
            try {
                return (BackendFactory) Class.forName(str2).asSubclass(BackendFactory.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (ClassNotFoundException e) {
                Log.w("BackendRegistry", String.format("Class %s is not found.", str2), e);
                return null;
            } catch (IllegalAccessException e2) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s.", str2), e2);
                return null;
            } catch (InstantiationException e3) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s.", str2), e3);
                return null;
            } catch (NoSuchMethodException e4) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s", str2), e4);
                return null;
            } catch (InvocationTargetException e5) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s", str2), e5);
                return null;
            }
        }

        /* renamed from: a */
        public final Map<String, String> m31006a() {
            if (this.f13531b == null) {
                this.f13531b = m31005a(this.f13530a);
            }
            return this.f13531b;
        }

        /* renamed from: a */
        public final Map<String, String> m31005a(Context context) {
            Bundle b = m31003b(context);
            if (b == null) {
                Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                return Collections.emptyMap();
            }
            HashMap hashMap = new HashMap();
            for (String str : b.keySet()) {
                Object obj = b.get(str);
                if ((obj instanceof String) && str.startsWith("backend:")) {
                    for (String str2 : ((String) obj).split(",", -1)) {
                        String trim = str2.trim();
                        if (!trim.isEmpty()) {
                            hashMap.put(trim, str.substring(8));
                        }
                    }
                }
            }
            return hashMap;
        }
    }
}

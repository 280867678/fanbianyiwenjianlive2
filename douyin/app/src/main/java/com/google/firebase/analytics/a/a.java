package com.google.firebase.analytics.a;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Size;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public interface a {

    @KeepForSdk
    /* renamed from: com.google.firebase.analytics.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0241a {
        @KeepForSdk
        void a();

        @KeepForSdk
        void a(Set<String> set);

        @KeepForSdk
        void b();
    }

    @KeepForSdk
    /* loaded from: classes.dex */
    public interface b {
        @KeepForSdk
        void a(int i, @Nullable Bundle bundle);
    }

    @KeepForSdk
    /* loaded from: classes.dex */
    public static class c {
        @KeepForSdk

        /* renamed from: a  reason: collision with root package name */
        public String f6995a;
        @KeepForSdk

        /* renamed from: b  reason: collision with root package name */
        public String f6996b;
        @KeepForSdk

        /* renamed from: c  reason: collision with root package name */
        public Object f6997c;
        @KeepForSdk

        /* renamed from: d  reason: collision with root package name */
        public String f6998d;
        @KeepForSdk
        public long e;
        @KeepForSdk
        public String f;
        @KeepForSdk
        public Bundle g;
        @KeepForSdk
        public String h;
        @KeepForSdk
        public Bundle i;
        @KeepForSdk
        public long j;
        @KeepForSdk
        public String k;
        @KeepForSdk
        public Bundle l;
        @KeepForSdk
        public long m;
        @KeepForSdk
        public boolean n;
        @KeepForSdk
        public long o;
    }

    @KeepForSdk
    @WorkerThread
    int a(@NonNull @Size(min = 1) String str);

    @KeepForSdk
    AbstractC0241a a(String str, b bVar);

    @KeepForSdk
    @WorkerThread
    List<c> a(@NonNull String str, @Nullable @Size(max = 23, min = 1) String str2);

    @KeepForSdk
    @WorkerThread
    Map<String, Object> a(boolean z);

    @KeepForSdk
    void a(@NonNull c cVar);

    @KeepForSdk
    void a(@NonNull String str, @NonNull String str2, Bundle bundle);

    @KeepForSdk
    void a(@NonNull String str, @NonNull String str2, Object obj);

    @KeepForSdk
    void clearConditionalUserProperty(@NonNull @Size(max = 24, min = 1) String str, @Nullable String str2, @Nullable Bundle bundle);
}

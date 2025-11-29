package com.google.firebase.analytics.connector;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Size;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: com.google.firebase.analytics.connector.a */
/* loaded from: classes2.dex */
public interface AbstractC4379a {

    @KeepForSdk
    /* renamed from: com.google.firebase.analytics.connector.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4380a {
        @KeepForSdk
        /* renamed from: a */
        void mo16838a();

        @KeepForSdk
        /* renamed from: a */
        void mo16837a(Set<String> set);

        @KeepForSdk
        /* renamed from: b */
        void mo16836b();
    }

    @KeepForSdk
    /* renamed from: com.google.firebase.analytics.connector.a$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4381b {
        @KeepForSdk
        /* renamed from: a */
        void m16853a(int i, @Nullable Bundle bundle);
    }

    @KeepForSdk
    /* renamed from: com.google.firebase.analytics.connector.a$c */
    /* loaded from: classes2.dex */
    public static class C4382c {
        @KeepForSdk

        /* renamed from: a */
        public String f24968a;
        @KeepForSdk

        /* renamed from: b */
        public String f24969b;
        @KeepForSdk

        /* renamed from: c */
        public Object f24970c;
        @KeepForSdk

        /* renamed from: d */
        public String f24971d;
        @KeepForSdk

        /* renamed from: e */
        public long f24972e;
        @KeepForSdk

        /* renamed from: f */
        public String f24973f;
        @KeepForSdk

        /* renamed from: g */
        public Bundle f24974g;
        @KeepForSdk

        /* renamed from: h */
        public String f24975h;
        @KeepForSdk

        /* renamed from: i */
        public Bundle f24976i;
        @KeepForSdk

        /* renamed from: j */
        public long f24977j;
        @KeepForSdk

        /* renamed from: k */
        public String f24978k;
        @KeepForSdk

        /* renamed from: l */
        public Bundle f24979l;
        @KeepForSdk

        /* renamed from: m */
        public long f24980m;
        @KeepForSdk

        /* renamed from: n */
        public boolean f24981n;
        @KeepForSdk

        /* renamed from: o */
        public long f24982o;
    }

    @KeepForSdk
    @WorkerThread
    /* renamed from: a */
    int mo16846a(@NonNull @Size(min = 1) String str);

    @KeepForSdk
    /* renamed from: a */
    AbstractC4380a mo16845a(String str, AbstractC4381b bVar);

    @KeepForSdk
    @WorkerThread
    /* renamed from: a */
    List<C4382c> mo16844a(@NonNull String str, @Nullable @Size(max = 23, min = 1) String str2);

    @KeepForSdk
    @WorkerThread
    /* renamed from: a */
    Map<String, Object> mo16841a(boolean z);

    @KeepForSdk
    /* renamed from: a */
    void mo16850a(@NonNull C4382c cVar);

    @KeepForSdk
    /* renamed from: a */
    void mo16843a(@NonNull String str, @NonNull String str2, Bundle bundle);

    @KeepForSdk
    /* renamed from: a */
    void mo16842a(@NonNull String str, @NonNull String str2, Object obj);

    @KeepForSdk
    /* renamed from: b */
    void mo16839b(@NonNull @Size(max = 24, min = 1) String str, @Nullable String str2, @Nullable Bundle bundle);
}

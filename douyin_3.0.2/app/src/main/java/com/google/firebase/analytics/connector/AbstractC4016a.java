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
/* loaded from: classes.dex */
public interface AbstractC4016a {

    @KeepForSdk
    /* renamed from: com.google.firebase.analytics.connector.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC4017a {
        @KeepForSdk
        /* renamed from: a */
        void mo14253a();

        @KeepForSdk
        /* renamed from: a */
        void mo14252a(Set<String> set);

        @KeepForSdk
        /* renamed from: b */
        void mo14251b();
    }

    @KeepForSdk
    /* renamed from: com.google.firebase.analytics.connector.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC4018b {
        @KeepForSdk
        /* renamed from: a */
        void m14268a(int i, @Nullable Bundle bundle);
    }

    @KeepForSdk
    /* renamed from: com.google.firebase.analytics.connector.a$c */
    /* loaded from: classes.dex */
    public static class C4019c {
        @KeepForSdk

        /* renamed from: a */
        public String f22942a;
        @KeepForSdk

        /* renamed from: b */
        public String f22943b;
        @KeepForSdk

        /* renamed from: c */
        public Object f22944c;
        @KeepForSdk

        /* renamed from: d */
        public String f22945d;
        @KeepForSdk

        /* renamed from: e */
        public long f22946e;
        @KeepForSdk

        /* renamed from: f */
        public String f22947f;
        @KeepForSdk

        /* renamed from: g */
        public Bundle f22948g;
        @KeepForSdk

        /* renamed from: h */
        public String f22949h;
        @KeepForSdk

        /* renamed from: i */
        public Bundle f22950i;
        @KeepForSdk

        /* renamed from: j */
        public long f22951j;
        @KeepForSdk

        /* renamed from: k */
        public String f22952k;
        @KeepForSdk

        /* renamed from: l */
        public Bundle f22953l;
        @KeepForSdk

        /* renamed from: m */
        public long f22954m;
        @KeepForSdk

        /* renamed from: n */
        public boolean f22955n;
        @KeepForSdk

        /* renamed from: o */
        public long f22956o;
    }

    @KeepForSdk
    @WorkerThread
    /* renamed from: a */
    int mo14261a(@NonNull @Size(min = 1) String str);

    @KeepForSdk
    /* renamed from: a */
    AbstractC4017a mo14260a(String str, AbstractC4018b bVar);

    @KeepForSdk
    @WorkerThread
    /* renamed from: a */
    List<C4019c> mo14259a(@NonNull String str, @Nullable @Size(max = 23, min = 1) String str2);

    @KeepForSdk
    @WorkerThread
    /* renamed from: a */
    Map<String, Object> mo14256a(boolean z);

    @KeepForSdk
    /* renamed from: a */
    void mo14265a(@NonNull C4019c cVar);

    @KeepForSdk
    /* renamed from: a */
    void mo14258a(@NonNull String str, @NonNull String str2, Bundle bundle);

    @KeepForSdk
    /* renamed from: a */
    void mo14257a(@NonNull String str, @NonNull String str2, Object obj);

    @KeepForSdk
    /* renamed from: b */
    void mo14254b(@NonNull @Size(max = 24, min = 1) String str, @Nullable String str2, @Nullable Bundle bundle);
}

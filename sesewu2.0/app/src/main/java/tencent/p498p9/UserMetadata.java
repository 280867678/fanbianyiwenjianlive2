package tencent.p498p9;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import tencent.p467o9.CrashlyticsBackgroundWorker;
import tencent.p622t9.FileStore;

/* renamed from: tencent.p9.h */
/* loaded from: classes.dex */
public class UserMetadata {

    /* renamed from: a */
    public final C4308a f17180a = new C4308a(this, false);

    /* renamed from: b */
    public final C4308a f17181b = new C4308a(this, true);

    /* renamed from: c */
    public final AtomicMarkableReference<String> f17182c = new AtomicMarkableReference<>(null, false);

    /* compiled from: UserMetadata.java */
    /* renamed from: tencent.p9.h$a */
    /* loaded from: classes.dex */
    public class C4308a {

        /* renamed from: a */
        public final AtomicMarkableReference<KeysMap> f17183a;

        public C4308a(UserMetadata hVar, boolean z) {
            new AtomicReference(null);
            this.f17183a = new AtomicMarkableReference<>(new KeysMap(64, z ? RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST : 1024), false);
        }

        /* renamed from: a */
        public Map<String, String> m4911a() {
            Map<String, String> unmodifiableMap;
            KeysMap reference = this.f17183a.getReference();
            synchronized (reference) {
                unmodifiableMap = Collections.unmodifiableMap(new HashMap(reference.f17151a));
            }
            return unmodifiableMap;
        }
    }

    public UserMetadata(String str, FileStore fVar, CrashlyticsBackgroundWorker mVar) {
    }
}

package androidx.core.content.p025pm;

import androidx.annotation.AnyThread;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import java.util.ArrayList;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.core.content.pm.d */
/* loaded from: classes.dex */
public abstract class ShortcutInfoCompatSaver<T> {

    /* compiled from: ShortcutInfoCompatSaver.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: androidx.core.content.pm.d$a */
    /* loaded from: classes.dex */
    public static class C0513a extends ShortcutInfoCompatSaver<Void> {
        /* renamed from: c */
        public Void mo39675a() {
            return null;
        }

        /* renamed from: c */
        public Void mo39674a(List<ShortcutInfoCompat> list) {
            return null;
        }

        /* renamed from: d */
        public Void mo39673b(List<String> list) {
            return null;
        }
    }

    @AnyThread
    /* renamed from: a */
    public abstract T mo39675a();

    @AnyThread
    /* renamed from: a */
    public abstract T mo39674a(List<ShortcutInfoCompat> list);

    @AnyThread
    /* renamed from: b */
    public abstract T mo39673b(List<String> list);

    @WorkerThread
    /* renamed from: b */
    public List<ShortcutInfoCompat> m39676b() throws Exception {
        return new ArrayList();
    }
}

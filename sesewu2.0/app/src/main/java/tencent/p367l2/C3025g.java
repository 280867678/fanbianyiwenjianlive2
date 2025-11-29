package tencent.p367l2;

import android.content.Context;

/* compiled from: InternalCacheDiskCacheFactory.java */
/* renamed from: tencent.l2.g */
/* loaded from: classes.dex */
public final class C3025g extends DiskLruCacheFactory {
    public C3025g(Context context) {
        super(new InternalCacheDiskCacheFactory(context, "image_manager_disk_cache"), 262144000L);
    }
}

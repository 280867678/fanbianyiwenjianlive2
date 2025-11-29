package tencent.p333k;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import java.util.WeakHashMap;
import tencent.p488p.ResourceManagerInternal;

@SuppressLint({"RestrictedAPI"})
/* renamed from: tencent.k.a */
/* loaded from: classes.dex */
public final class AppCompatResources {

    /* renamed from: a */
    public static final ThreadLocal<TypedValue> f12326a = new ThreadLocal<>();

    /* renamed from: b */
    public static final WeakHashMap<Context, SparseArray<Object>> f12327b = new WeakHashMap<>(0);

    /* renamed from: c */
    public static final Object f12328c = new Object();

    /* renamed from: a */
    public static Drawable m7561a(Context context, int i) {
        return ResourceManagerInternal.m5242c().m5240e(context, i);
    }
}

package com.google.android.exoplayer2.util;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.exoplayer2.util.AbstractC2101z6;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.google.android.exoplayer2.util.d7 */
/* loaded from: classes6.dex */
public class C1313d7 extends C2027x6<C1313d7> {
    public static final AtomicInteger OooOOO0 = new AtomicInteger(0);
    public int OooO;
    public final Uri OooO0Oo;
    public LifecycleOwner OooO0o;
    public Context OooO0o0;
    public String OooO0oO;
    public int OooO0oo;
    public long OooOO0;
    public String OooOO0O = String.valueOf(OooOOO0.getAndIncrement());
    public AbstractC2101z6.OooO00o OooOO0o;

    public C1313d7(@NonNull Uri uri) {
        this.OooO0Oo = uri;
        OooO0oO("DRouter_request_build_uri", uri.toString());
    }

    public static C1313d7 OooO0oo(String str) {
        return new C1313d7(str == null ? Uri.EMPTY : Uri.parse(str));
    }

    public Context OooO() {
        return this.OooO0o0;
    }

    @NonNull
    public String OooOO0() {
        return this.OooOO0O;
    }

    @NonNull
    public Uri OooOO0O() {
        return this.OooO0Oo;
    }

    public void OooOO0o(Context context) {
        OooOOO0(context, null);
    }

    public void OooOOO0(Context context, AbstractC1386f7 f7Var) {
        if (context == null) {
            context = C1810r6.OooO0OO();
        }
        this.OooO0o0 = context;
        C1490i7.OooO0O0(this, f7Var).OooO0o();
    }
}

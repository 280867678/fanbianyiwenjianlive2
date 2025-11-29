package com.google.android.datatransport.cct.p336a;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
/* renamed from: com.google.android.datatransport.cct.a.zzu */
/* loaded from: classes.dex */
public final class zzu extends Enum<zzu> {

    /* renamed from: a */
    public static final zzu f13421a = new zzu("DEFAULT", 0, 0);

    /* renamed from: b */
    public static final zzu f13422b = new zzu("UNMETERED_ONLY", 1, 1);

    /* renamed from: c */
    public static final zzu f13423c = new zzu("UNMETERED_OR_DAILY", 2, 2);

    /* renamed from: d */
    public static final zzu f13424d = new zzu("FAST_IF_RADIO_AWAKE", 3, 3);

    /* renamed from: e */
    public static final zzu f13425e = new zzu("NEVER", 4, 4);

    /* renamed from: f */
    public static final zzu f13426f = new zzu("UNRECOGNIZED", 5, -1);

    /* renamed from: g */
    public static final SparseArray<zzu> f13427g = new SparseArray<>();

    static {
        zzu[] zzuVarArr = {f13421a, f13422b, f13423c, f13424d, f13425e, f13426f};
        f13427g.put(0, f13421a);
        f13427g.put(1, f13422b);
        f13427g.put(2, f13423c);
        f13427g.put(3, f13424d);
        f13427g.put(4, f13425e);
        f13427g.put(-1, f13426f);
    }

    public zzu(String str, int i, int i2) {
    }
}

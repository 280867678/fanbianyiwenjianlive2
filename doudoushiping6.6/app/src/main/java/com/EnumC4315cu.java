package com;

/* compiled from: ۢۖۢۢۢۢۢۢۖۢۖۖۢۢۢۖۢۖۢۢۖۖۢۢۢۢۢۢۖۢ */
/* renamed from: com.cu */
/* loaded from: classes6.dex */
public enum EnumC4315cu {
    DESTROYED,
    INITIALIZED,
    CREATED,
    STARTED,
    RESUMED;

    public boolean isAtLeast(EnumC4315cu cuVar) {
        return compareTo(cuVar) >= 0;
    }
}

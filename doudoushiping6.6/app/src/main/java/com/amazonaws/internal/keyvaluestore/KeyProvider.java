package com.amazonaws.internal.keyvaluestore;

import java.security.Key;

/* loaded from: classes2.dex */
interface KeyProvider {
    /* renamed from: a */
    Key mo65860a(String str) throws KeyNotGeneratedException;

    /* renamed from: b */
    Key mo65859b(String str) throws KeyNotFoundException;

    /* renamed from: c */
    void mo65858c(String str);
}

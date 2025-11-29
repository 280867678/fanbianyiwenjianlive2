package com.google.android.gms.common.server.response;

import com.google.android.gms.common.server.response.FastParser;
import java.io.BufferedReader;
import java.io.IOException;

/* renamed from: com.google.android.gms.common.server.response.e */
/* loaded from: classes.dex */
final class C3286e implements FastParser.AbstractC3281a<Boolean> {
    @Override // com.google.android.gms.common.server.response.FastParser.AbstractC3281a
    /* renamed from: a */
    public final /* synthetic */ Boolean mo21132a(FastParser fastParser, BufferedReader bufferedReader) throws FastParser.ParseException, IOException {
        boolean a;
        a = fastParser.m21184a(bufferedReader, false);
        return Boolean.valueOf(a);
    }
}

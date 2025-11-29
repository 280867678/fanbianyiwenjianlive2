package com.google.android.gms.common.server.response;

import com.google.android.gms.common.server.response.FastParser;
import java.io.BufferedReader;
import java.io.IOException;

/* renamed from: com.google.android.gms.common.server.response.b */
/* loaded from: classes.dex */
final class C3283b implements FastParser.AbstractC3281a<Long> {
    @Override // com.google.android.gms.common.server.response.FastParser.AbstractC3281a
    /* renamed from: a */
    public final /* synthetic */ Long mo21132a(FastParser fastParser, BufferedReader bufferedReader) throws FastParser.ParseException, IOException {
        long e;
        e = fastParser.m21171e(bufferedReader);
        return Long.valueOf(e);
    }
}

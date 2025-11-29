package com.google.android.gms.common.server.response;

import com.google.android.gms.common.server.response.FastParser;
import java.io.BufferedReader;
import java.io.IOException;

/* renamed from: com.google.android.gms.common.server.response.b */
/* loaded from: classes.dex */
final class C2920b implements FastParser.AbstractC2918a<Long> {
    @Override // com.google.android.gms.common.server.response.FastParser.AbstractC2918a
    /* renamed from: a */
    public final /* synthetic */ Long mo18547a(FastParser fastParser, BufferedReader bufferedReader) throws FastParser.ParseException, IOException {
        long e;
        e = fastParser.m18586e(bufferedReader);
        return Long.valueOf(e);
    }
}

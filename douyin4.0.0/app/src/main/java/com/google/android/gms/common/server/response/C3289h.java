package com.google.android.gms.common.server.response;

import com.google.android.gms.common.server.response.FastParser;
import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;

/* renamed from: com.google.android.gms.common.server.response.h */
/* loaded from: classes.dex */
final class C3289h implements FastParser.AbstractC3281a<BigDecimal> {
    @Override // com.google.android.gms.common.server.response.FastParser.AbstractC3281a
    /* renamed from: a */
    public final /* synthetic */ BigDecimal mo21132a(FastParser fastParser, BufferedReader bufferedReader) throws FastParser.ParseException, IOException {
        BigDecimal i;
        i = fastParser.m21165i(bufferedReader);
        return i;
    }
}

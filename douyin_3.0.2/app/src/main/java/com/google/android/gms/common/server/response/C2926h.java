package com.google.android.gms.common.server.response;

import com.google.android.gms.common.server.response.FastParser;
import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;

/* renamed from: com.google.android.gms.common.server.response.h */
/* loaded from: classes.dex */
final class C2926h implements FastParser.AbstractC2918a<BigDecimal> {
    @Override // com.google.android.gms.common.server.response.FastParser.AbstractC2918a
    /* renamed from: a */
    public final /* synthetic */ BigDecimal mo18547a(FastParser fastParser, BufferedReader bufferedReader) throws FastParser.ParseException, IOException {
        BigDecimal i;
        i = fastParser.m18580i(bufferedReader);
        return i;
    }
}

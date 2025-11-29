package com.google.android.gms.common.server.response;

import com.google.android.gms.common.server.response.FastParser;
import java.io.BufferedReader;
import java.io.IOException;

/* renamed from: com.google.android.gms.common.server.response.d */
/* loaded from: classes.dex */
final class C2922d implements FastParser.AbstractC2918a<Double> {
    @Override // com.google.android.gms.common.server.response.FastParser.AbstractC2918a
    /* renamed from: a */
    public final /* synthetic */ Double mo18547a(FastParser fastParser, BufferedReader bufferedReader) throws FastParser.ParseException, IOException {
        double h;
        h = fastParser.m18581h(bufferedReader);
        return Double.valueOf(h);
    }
}

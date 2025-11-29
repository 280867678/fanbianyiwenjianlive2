package com.google.android.gms.common.server.response;

import com.google.android.gms.common.server.response.FastParser;
import java.io.BufferedReader;
import java.io.IOException;

/* renamed from: com.google.android.gms.common.server.response.d */
/* loaded from: classes.dex */
final class C3285d implements FastParser.AbstractC3281a<Double> {
    @Override // com.google.android.gms.common.server.response.FastParser.AbstractC3281a
    /* renamed from: a */
    public final /* synthetic */ Double mo21132a(FastParser fastParser, BufferedReader bufferedReader) throws FastParser.ParseException, IOException {
        double h;
        h = fastParser.m21166h(bufferedReader);
        return Double.valueOf(h);
    }
}

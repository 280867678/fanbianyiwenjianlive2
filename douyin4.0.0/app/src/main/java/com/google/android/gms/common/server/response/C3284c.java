package com.google.android.gms.common.server.response;

import com.google.android.gms.common.server.response.FastParser;
import java.io.BufferedReader;
import java.io.IOException;

/* renamed from: com.google.android.gms.common.server.response.c */
/* loaded from: classes.dex */
final class C3284c implements FastParser.AbstractC3281a<Float> {
    @Override // com.google.android.gms.common.server.response.FastParser.AbstractC3281a
    /* renamed from: a */
    public final /* synthetic */ Float mo21132a(FastParser fastParser, BufferedReader bufferedReader) throws FastParser.ParseException, IOException {
        float g;
        g = fastParser.m21167g(bufferedReader);
        return Float.valueOf(g);
    }
}

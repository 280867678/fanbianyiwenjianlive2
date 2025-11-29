package com.google.zxing.client.result;

import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class URIParsedResult extends ParsedResult {

    /* renamed from: a */
    public static final Pattern f28141a = Pattern.compile(":/*([^/@]+)@[^/]+");

    /* renamed from: b */
    public final String f28142b;

    /* renamed from: c */
    public final String f28143c;

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: a */
    public String mo15138a() {
        StringBuilder sb = new StringBuilder(30);
        ParsedResult.m15140a(this.f28143c, sb);
        ParsedResult.m15140a(this.f28142b, sb);
        return sb.toString();
    }
}

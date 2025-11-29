package com.tencent.qmsp.sdk.a;

import android.content.Context;
import com.tencent.cos.xml.s3.Base64Codec;
import com.tencent.qmsp.sdk.f.k;
import e.u.d.a.a.a;
import java.io.File;

/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static final byte[] f6402a = {52, 125, -96, 80};

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f6403b = {107, 124, -70, 66, Base64Codec.PAD};

    /* renamed from: c  reason: collision with root package name */
    public static final byte[] f6404c = {107, 67, -107, 117, 97};

    public static String a() {
        Context context;
        context = a.getContext();
        return context.getDir(k.a(f6402a), 0).toString();
    }

    public static String b() {
        return a() + File.separator + k.a(f6403b);
    }

    public static String c() {
        return a() + File.separator + k.a(f6404c);
    }
}

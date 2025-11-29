package com.tencent.qmsp.sdk.p040a;

import android.content.Context;
import com.tencent.cos.xml.p039s3.Base64Codec;
import com.tencent.qmsp.sdk.p045f.C3573k;
import java.io.File;
import p067e.p452u.p467d.p468a.p469a.AbstractC6080a;

/* renamed from: com.tencent.qmsp.sdk.a.b */
/* loaded from: classes2.dex */
public class C3480b {

    /* renamed from: a */
    public static final byte[] f10378a = {52, 125, -96, 80};

    /* renamed from: b */
    public static final byte[] f10379b = {107, 124, -70, 66, Base64Codec.PAD};

    /* renamed from: c */
    public static final byte[] f10380c = {107, 67, -107, 117, 97};

    /* renamed from: a */
    public static String m12392a() {
        Context context;
        context = AbstractC6080a.getContext();
        return context.getDir(C3573k.m12111a(f10378a), 0).toString();
    }

    /* renamed from: b */
    public static String m12391b() {
        return m12392a() + File.separator + C3573k.m12111a(f10379b);
    }

    /* renamed from: c */
    public static String m12390c() {
        return m12392a() + File.separator + C3573k.m12111a(f10380c);
    }
}

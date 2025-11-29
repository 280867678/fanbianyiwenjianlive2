package com.slzhibo.library.p018ui.view.widget.svga;

import android.content.Context;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.File;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;
import p509g.p514i.p516b.Intrinsics;
import p509g.p514i.p516b.PrimitiveCompanionObjects;

/* compiled from: SVGACache.kt */
/* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGACache */
/* loaded from: classes2.dex */
public final class SVGACache {

    /* renamed from: c */
    public static final SVGACache f9342c = new SVGACache();

    /* renamed from: a */
    public static Type f9340a = Type.DEFAULT;

    /* renamed from: b */
    public static String f9341b = "/";

    /* compiled from: SVGACache.kt */
    /* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGACache$Type */
    /* loaded from: classes2.dex */
    public enum Type {
        DEFAULT,
        FILE
    }

    /* renamed from: a */
    public final void m13397a(Context context) {
        m13396a(context, Type.DEFAULT);
    }

    /* renamed from: b */
    public final boolean m13393b() {
        return !Intrinsics.m378a((Object) "/", (Object) f9341b);
    }

    /* renamed from: c */
    public final String m13391c(String str) {
        byte[] digest;
        Intrinsics.m373b(str, "str");
        MessageDigest instance = MessageDigest.getInstance(LitePalSupport.MD5);
        Charset forName = Charset.forName("UTF-8");
        Intrinsics.m377a((Object) forName, "Charset.forName(charsetName)");
        byte[] bytes = str.getBytes(forName);
        Intrinsics.m377a((Object) bytes, "(this as java.lang.String).getBytes(charset)");
        instance.update(bytes);
        String str2 = "";
        for (byte b : instance.digest()) {
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            PrimitiveCompanionObjects gVar = PrimitiveCompanionObjects.f20877a;
            Object[] objArr = {Byte.valueOf(b)};
            String format = String.format("%02x", Arrays.copyOf(objArr, objArr.length));
            Intrinsics.m377a((Object) format, "java.lang.String.format(format, *args)");
            sb.append(format);
            str2 = sb.toString();
        }
        return str2;
    }

    /* renamed from: d */
    public final File m13390d(String str) {
        Intrinsics.m373b(str, "cacheKey");
        return new File(f9341b + str + ".svga");
    }

    /* renamed from: e */
    public final boolean m13389e(String str) {
        Intrinsics.m373b(str, "cacheKey");
        return (m13398a() ? m13392b(str) : m13390d(str)).exists();
    }

    /* renamed from: a */
    public final void m13396a(Context context, Type type) {
        Intrinsics.m373b(type, "type");
        if (!m13393b() && context != null) {
            StringBuilder sb = new StringBuilder();
            File cacheDir = context.getCacheDir();
            Intrinsics.m377a((Object) cacheDir, "context.cacheDir");
            sb.append(cacheDir.getAbsolutePath());
            sb.append("/svga/");
            f9341b = sb.toString();
            File file = new File(f9341b);
            if (!(!file.exists())) {
                file = null;
            }
            if (file != null) {
                file.mkdir();
            }
            f9340a = type;
        }
    }

    /* renamed from: b */
    public final File m13392b(String str) {
        Intrinsics.m373b(str, "cacheKey");
        return new File(f9341b + str + IOUtils.DIR_SEPARATOR_UNIX);
    }

    /* renamed from: a */
    public final boolean m13398a() {
        return f9340a == Type.DEFAULT;
    }

    /* renamed from: a */
    public final String m13394a(URL url) {
        Intrinsics.m373b(url, "url");
        String url2 = url.toString();
        Intrinsics.m377a((Object) url2, "url.toString()");
        return m13391c(url2);
    }

    /* renamed from: a */
    public final File m13395a(String str) {
        Intrinsics.m373b(str, "audio");
        return new File(f9341b + str + ".mp3");
    }
}

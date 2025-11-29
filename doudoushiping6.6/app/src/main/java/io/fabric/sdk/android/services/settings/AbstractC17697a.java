package io.fabric.sdk.android.services.settings;

import android.content.res.Resources;
import io.fabric.sdk.android.AbstractC17568i;
import io.fabric.sdk.android.AbstractC17571l;
import io.fabric.sdk.android.C17558d;
import io.fabric.sdk.android.C17570k;
import io.fabric.sdk.android.services.common.AbstractC17607a;
import io.fabric.sdk.android.services.common.C17638r;
import io.fabric.sdk.android.services.common.CommonUtils;
import io.fabric.sdk.android.services.network.AbstractC17691c;
import io.fabric.sdk.android.services.network.HttpMethod;
import io.fabric.sdk.android.services.network.HttpRequest;
import java.io.Closeable;
import java.io.InputStream;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: io.fabric.sdk.android.services.settings.a */
/* loaded from: classes.dex */
public abstract class AbstractC17697a extends AbstractC17607a implements AbstractC17702f {

    /* renamed from: A */
    public static final String f56153A = "app[build][libraries][%s]";

    /* renamed from: B */
    public static final String f56154B = "app[build][libraries][%s][version]";

    /* renamed from: C */
    public static final String f56155C = "app[build][libraries][%s][type]";

    /* renamed from: D */
    static final String f56156D = "icon.png";

    /* renamed from: E */
    static final String f56157E = "application/octet-stream";

    /* renamed from: a */
    public static final String f56158a = "app[identifier]";

    /* renamed from: b */
    public static final String f56159b = "app[name]";

    /* renamed from: c */
    public static final String f56160c = "app[instance_identifier]";

    /* renamed from: d */
    public static final String f56161d = "app[display_version]";

    /* renamed from: r */
    public static final String f56162r = "app[build_version]";

    /* renamed from: s */
    public static final String f56163s = "app[source]";

    /* renamed from: t */
    public static final String f56164t = "app[minimum_sdk_version]";

    /* renamed from: u */
    public static final String f56165u = "app[built_sdk_version]";

    /* renamed from: v */
    public static final String f56166v = "app[icon][hash]";

    /* renamed from: w */
    public static final String f56167w = "app[icon][data]";

    /* renamed from: x */
    public static final String f56168x = "app[icon][width]";

    /* renamed from: y */
    public static final String f56169y = "app[icon][height]";

    /* renamed from: z */
    public static final String f56170z = "app[icon][prerendered]";

    public AbstractC17697a(AbstractC17568i iVar, String str, String str2, AbstractC17691c cVar, HttpMethod httpMethod) {
        super(iVar, str, str2, cVar, httpMethod);
    }

    @Override // io.fabric.sdk.android.services.settings.AbstractC17702f
    /* renamed from: a */
    public boolean mo17424a(C17700d dVar) {
        HttpRequest b = m17472b(m17474a(m17837b(), dVar), dVar);
        AbstractC17571l i = C17558d.m18063i();
        i.mo18001a(C17558d.f55732a, "Sending app info to " + m17840a());
        if (dVar.f56195j != null) {
            AbstractC17571l i2 = C17558d.m18063i();
            i2.mo18001a(C17558d.f55732a, "App icon hash is " + dVar.f56195j.f56233a);
            AbstractC17571l i3 = C17558d.m18063i();
            i3.mo18001a(C17558d.f55732a, "App icon size is " + dVar.f56195j.f56235c + "x" + dVar.f56195j.f56236d);
        }
        int c = b.m17600c();
        String str = "POST".equals(b.m17665Q()) ? "Create" : "Update";
        AbstractC17571l i4 = C17558d.m18063i();
        i4.mo18001a(C17558d.f55732a, str + " app request ID: " + b.m17577e(AbstractC17607a.f55906i));
        AbstractC17571l i5 = C17558d.m18063i();
        i5.mo18001a(C17558d.f55732a, "Result was " + c);
        return C17638r.m17760a(c) == 0;
    }

    /* renamed from: a */
    private HttpRequest m17474a(HttpRequest httpRequest, C17700d dVar) {
        return httpRequest.m17635a(AbstractC17607a.f55902e, dVar.f56186a).m17635a(AbstractC17607a.f55904g, "android").m17635a(AbstractC17607a.f55905h, this.f55917q.mo18019a());
    }

    /* renamed from: b */
    private HttpRequest m17472b(HttpRequest httpRequest, C17700d dVar) {
        HttpRequest h = httpRequest.m17559h(f56158a, dVar.f56187b).m17559h(f56159b, dVar.f56191f).m17559h(f56161d, dVar.f56188c).m17559h(f56162r, dVar.f56189d).m17608b(f56163s, Integer.valueOf(dVar.f56192g)).m17559h(f56164t, dVar.f56193h).m17559h(f56165u, dVar.f56194i);
        if (!CommonUtils.m17878e(dVar.f56190e)) {
            h.m17559h(f56160c, dVar.f56190e);
        }
        if (dVar.f56195j != null) {
            InputStream inputStream = null;
            try {
                try {
                    inputStream = this.f55917q.m18028u().getResources().openRawResource(dVar.f56195j.f56234b);
                    h.m17559h(f56166v, dVar.f56195j.f56233a).m17630a(f56167w, f56156D, "application/octet-stream", inputStream).m17608b(f56168x, Integer.valueOf(dVar.f56195j.f56235c)).m17608b(f56169y, Integer.valueOf(dVar.f56195j.f56236d));
                } catch (Resources.NotFoundException e) {
                    AbstractC17571l i = C17558d.m18063i();
                    i.mo17992e(C17558d.f55732a, "Failed to find app icon with resource ID: " + dVar.f56195j.f56234b, e);
                }
            } finally {
                CommonUtils.m17908a((Closeable) inputStream, "Failed to close app icon InputStream.");
            }
        }
        if (dVar.f56196k != null) {
            for (C17570k kVar : dVar.f56196k) {
                h.m17559h(m17475a(kVar), kVar.m18021b());
                h.m17559h(m17473b(kVar), kVar.m18020c());
            }
        }
        return h;
    }

    /* renamed from: a */
    String m17475a(C17570k kVar) {
        return String.format(Locale.US, f56154B, kVar.m18022a());
    }

    /* renamed from: b */
    String m17473b(C17570k kVar) {
        return String.format(Locale.US, f56155C, kVar.m18022a());
    }
}

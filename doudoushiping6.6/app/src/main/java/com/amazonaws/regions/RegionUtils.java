package com.amazonaws.regions;

import com.amazonaws.SDKGlobalConfiguration;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public class RegionUtils {

    /* renamed from: a */
    private static List<Region> f7750a;

    /* renamed from: b */
    private static final Log f7751b = LogFactory.m65836a("com.amazonaws.request");

    /* renamed from: a */
    public static synchronized List<Region> m64573a() {
        List<Region> list;
        synchronized (RegionUtils.class) {
            if (f7750a == null) {
                m64570b();
            }
            list = f7750a;
        }
        return list;
    }

    /* renamed from: a */
    public static synchronized List<Region> m64571a(String str) {
        LinkedList linkedList;
        synchronized (RegionUtils.class) {
            linkedList = new LinkedList();
            for (Region region : m64573a()) {
                if (region.m64593c(str)) {
                    linkedList.add(region);
                }
            }
        }
        return linkedList;
    }

    /* renamed from: b */
    public static Region m64569b(String str) {
        for (Region region : m64573a()) {
            if (region.m64600a().equals(str)) {
                return region;
            }
        }
        return null;
    }

    /* renamed from: c */
    public static Region m64567c(String str) {
        String host = m64565d(str).getHost();
        for (Region region : m64573a()) {
            for (String str2 : region.m64594c().values()) {
                if (m64565d(str2).getHost().equals(host)) {
                    return region;
                }
            }
        }
        throw new IllegalArgumentException("No region found with any service for endpoint " + str);
    }

    /* renamed from: b */
    public static synchronized void m64570b() {
        synchronized (RegionUtils.class) {
            if (System.getProperty(SDKGlobalConfiguration.f5937f) != null) {
                try {
                    m64568c();
                } catch (FileNotFoundException e) {
                    throw new RuntimeException("Couldn't find regions override file specified", e);
                }
            }
            if (f7750a == null) {
                m64566d();
            }
            if (f7750a == null) {
                throw new RuntimeException("Failed to initialize the regions.");
            }
        }
    }

    /* renamed from: c */
    private static void m64568c() throws FileNotFoundException {
        String property = System.getProperty(SDKGlobalConfiguration.f5937f);
        if (f7751b.mo65855a()) {
            Log log = f7751b;
            log.mo65850b("Using local override of the regions file (" + property + ") to initiate regions data...");
        }
        m64572a(new FileInputStream(new File(property)));
    }

    /* renamed from: a */
    private static void m64572a(InputStream inputStream) {
        try {
            f7750a = new RegionMetadataParser().m64575b(inputStream);
        } catch (Exception e) {
            f7751b.mo65843d("Failed to parse regional endpoints", e);
        }
    }

    /* renamed from: d */
    private static void m64566d() {
        if (f7751b.mo65855a()) {
            f7751b.mo65850b("Initializing the regions with default regions");
        }
        f7750a = RegionDefaults.m64588a();
    }

    /* renamed from: d */
    private static URI m64565d(String str) {
        try {
            URI uri = new URI(str);
            if (uri.getHost() != null) {
                return uri;
            }
            return new URI("http://" + str);
        } catch (URISyntaxException e) {
            throw new RuntimeException("Unable to parse service endpoint: " + e.getMessage());
        }
    }
}

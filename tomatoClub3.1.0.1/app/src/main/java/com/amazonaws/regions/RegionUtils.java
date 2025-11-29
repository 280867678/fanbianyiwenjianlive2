package com.amazonaws.regions;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.List;

/* loaded from: classes.dex */
public class RegionUtils {
    private static List<Region> a;
    private static final Log b = LogFactory.a("com.amazonaws.request");

    public static synchronized List<Region> a() {
        List<Region> list;
        synchronized (RegionUtils.class) {
            if (a == null) {
                b();
            }
            list = a;
        }
        return list;
    }

    public static synchronized void b() {
        synchronized (RegionUtils.class) {
            if (System.getProperty("com.amazonaws.regions.RegionUtils.fileOverride") != null) {
                try {
                    d();
                } catch (FileNotFoundException e) {
                    throw new RuntimeException("Couldn't find regions override file specified", e);
                }
            }
            if (a == null) {
                c();
            }
            if (a == null) {
                throw new RuntimeException("Failed to initialize the regions.");
            }
        }
    }

    private static void c() {
        if (b.isDebugEnabled()) {
            b.a("Initializing the regions with default regions");
        }
        a = RegionDefaults.a();
    }

    private static void d() throws FileNotFoundException {
        String property = System.getProperty("com.amazonaws.regions.RegionUtils.fileOverride");
        if (b.isDebugEnabled()) {
            Log log = b;
            log.a("Using local override of the regions file (" + property + ") to initiate regions data...");
        }
        a(new FileInputStream(new File(property)));
    }

    public static Region a(String str) {
        for (Region region : a()) {
            if (region.d().equals(str)) {
                return region;
            }
        }
        return null;
    }

    private static void a(InputStream inputStream) {
        try {
            a = new RegionMetadataParser().a(inputStream);
        } catch (Exception e) {
            b.b("Failed to parse regional endpoints", e);
        }
    }
}

package e.a.s;

import com.amazonaws.logging.LogFactory;
import e.a.o.c;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.List;

/* compiled from: RegionUtils.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static List<a> f7739a;

    /* renamed from: b  reason: collision with root package name */
    public static final c f7740b = LogFactory.a("com.amazonaws.request");

    public static synchronized List<a> a() {
        List<a> list;
        synchronized (d.class) {
            if (f7739a == null) {
                b();
            }
            list = f7739a;
        }
        return list;
    }

    public static synchronized void b() {
        synchronized (d.class) {
            if (System.getProperty("com.amazonaws.regions.RegionUtils.fileOverride") != null) {
                try {
                    d();
                } catch (FileNotFoundException e2) {
                    throw new RuntimeException("Couldn't find regions override file specified", e2);
                }
            }
            if (f7739a == null) {
                c();
            }
            if (f7739a == null) {
                throw new RuntimeException("Failed to initialize the regions.");
            }
        }
    }

    public static void c() {
        if (f7740b.a()) {
            f7740b.a("Initializing the regions with default regions");
        }
        f7739a = b.a();
    }

    public static void d() throws FileNotFoundException {
        String property = System.getProperty("com.amazonaws.regions.RegionUtils.fileOverride");
        if (f7740b.a()) {
            c cVar = f7740b;
            cVar.a("Using local override of the regions file (" + property + ") to initiate regions data...");
        }
        a(new FileInputStream(new File(property)));
    }

    public static a a(String str) {
        for (a aVar : a()) {
            if (aVar.d().equals(str)) {
                return aVar;
            }
        }
        return null;
    }

    public static void a(InputStream inputStream) {
        try {
            f7739a = new c().a(inputStream);
        } catch (Exception e2) {
            f7740b.b("Failed to parse regional endpoints", e2);
        }
    }
}

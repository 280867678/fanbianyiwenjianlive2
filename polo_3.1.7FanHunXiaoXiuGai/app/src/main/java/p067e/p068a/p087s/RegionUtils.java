package p067e.p068a.p087s;

import com.amazonaws.logging.LogFactory;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.List;
import p067e.p068a.p075o.Log;

/* renamed from: e.a.s.d */
/* loaded from: classes.dex */
public class RegionUtils {

    /* renamed from: a */
    public static List<Region> f11981a;

    /* renamed from: b */
    public static final Log f11982b = LogFactory.m21443a("com.amazonaws.request");

    /* renamed from: a */
    public static synchronized List<Region> m10653a() {
        List<Region> list;
        synchronized (RegionUtils.class) {
            if (f11981a == null) {
                m10650b();
            }
            list = f11981a;
        }
        return list;
    }

    /* renamed from: b */
    public static synchronized void m10650b() {
        synchronized (RegionUtils.class) {
            if (System.getProperty("com.amazonaws.regions.RegionUtils.fileOverride") != null) {
                try {
                    m10648d();
                } catch (FileNotFoundException e) {
                    throw new RuntimeException("Couldn't find regions override file specified", e);
                }
            }
            if (f11981a == null) {
                m10649c();
            }
            if (f11981a == null) {
                throw new RuntimeException("Failed to initialize the regions.");
            }
        }
    }

    /* renamed from: c */
    public static void m10649c() {
        if (f11982b.mo10793a()) {
            f11982b.mo10792a("Initializing the regions with default regions");
        }
        f11981a = RegionDefaults.m10661a();
    }

    /* renamed from: d */
    public static void m10648d() throws FileNotFoundException {
        String property = System.getProperty("com.amazonaws.regions.RegionUtils.fileOverride");
        if (f11982b.mo10793a()) {
            Log cVar = f11982b;
            cVar.mo10792a("Using local override of the regions file (" + property + ") to initiate regions data...");
        }
        m10652a(new FileInputStream(new File(property)));
    }

    /* renamed from: a */
    public static Region m10651a(String str) {
        for (Region aVar : m10653a()) {
            if (aVar.m10663d().equals(str)) {
                return aVar;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static void m10652a(InputStream inputStream) {
        try {
            f11981a = new RegionMetadataParser().m10658a(inputStream);
        } catch (Exception e) {
            f11982b.mo10788b("Failed to parse regional endpoints", e);
        }
    }
}

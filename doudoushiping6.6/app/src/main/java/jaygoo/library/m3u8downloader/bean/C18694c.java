package jaygoo.library.m3u8downloader.bean;

import android.net.Uri;
import android.support.annotation.AbstractC0208af;
import org.eclipse.jetty.util.C20977w;

/* renamed from: jaygoo.library.m3u8downloader.bean.c */
/* loaded from: classes3.dex */
public class C18694c implements Comparable<C18694c> {

    /* renamed from: a */
    private String f59455a;

    /* renamed from: b */
    private long f59456b;

    /* renamed from: c */
    private float f59457c;

    public C18694c(String str, float f) {
        this.f59455a = str;
        this.f59457c = f;
    }

    /* renamed from: a */
    public String m14828a() {
        return this.f59455a;
    }

    /* renamed from: a */
    public void m14825a(String str) {
        this.f59455a = str;
    }

    /* renamed from: b */
    public float m14823b() {
        return this.f59457c;
    }

    /* renamed from: a */
    public void m14827a(float f) {
        this.f59457c = f;
    }

    /* renamed from: c */
    public String m14821c() {
        String str = this.f59455a;
        if (str == null) {
            return "error.ts";
        }
        if (str.startsWith("http://") || this.f59455a.startsWith("https://")) {
            return Uri.parse(this.f59455a).getLastPathSegment();
        }
        return this.f59455a;
    }

    /* renamed from: b */
    public String m14822b(String str) {
        String str2 = this.f59455a;
        if (str2 == null) {
            return null;
        }
        if (str2.startsWith("http")) {
            return this.f59455a;
        }
        if (this.f59455a.startsWith("//")) {
            return C20977w.f65411c.concat(this.f59455a);
        }
        return str.concat(this.f59455a);
    }

    public String toString() {
        return this.f59455a + " (" + this.f59457c + "sec)";
    }

    /* renamed from: d */
    public long m14820d() {
        try {
            return Long.parseLong(this.f59455a.substring(0, this.f59455a.lastIndexOf(".")));
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    /* renamed from: a */
    public int compareTo(@AbstractC0208af C18694c cVar) {
        return this.f59455a.compareTo(cVar.f59455a);
    }

    /* renamed from: e */
    public long m14819e() {
        return this.f59456b;
    }

    /* renamed from: a */
    public void m14826a(long j) {
        this.f59456b = j;
    }
}

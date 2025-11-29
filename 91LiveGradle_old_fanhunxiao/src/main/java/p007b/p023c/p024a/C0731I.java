package p007b.p023c.p024a;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import p007b.p012b.p013a.p016c.C0642b;
import p007b.p023c.p024a.C0797ma;

/* renamed from: b.c.a.I */
public class C0731I {

    /* renamed from: a */
    public String f377a;

    /* renamed from: b */
    public String f378b;

    /* renamed from: c */
    public Map<String, C0797ma.C0798a> f379c = new HashMap();

    public C0731I(String str, String str2, String str3) {
        this.f377a = str;
        this.f378b = str3;
    }

    /* renamed from: a */
    public C0642b mo11500a(String str, int i, int i2) {
        Date date;
        int i3;
        C0642b bVar = new C0642b();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.CHINA);
        if (str.toLowerCase().endsWith(".m3u8")) {
            Iterator<Map.Entry<String, C0797ma.C0798a>> it = this.f379c.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    i3 = 0;
                    break;
                }
                Map.Entry<String, C0797ma.C0798a> next = it.next();
                C0797ma.C0798a value = next.getValue();
                if (next.getKey().compareTo(str) == 0) {
                    i3 = value.mo11816c().length();
                    break;
                }
            }
            if (i3 == 0) {
                i3 = this.f378b.length();
            }
            String format = String.format("bytes %d-%d/%d", 0, Integer.valueOf(i3 - 1), Integer.valueOf(i3));
            bVar.mo11329a("Content-Length", String.valueOf(i3));
            bVar.mo11329a("Content-Range", format);
            bVar.mo11329a("Accept-Ranges", "bytes");
            date = new Date();
        } else {
            C0797ma d = mo11508d(str);
            if (d == null) {
                return null;
            }
            int i4 = i2;
            if (i4 == -1) {
                i4 = d.mo11805c() - 1;
            }
            int i5 = (i4 - i) + 1;
            if (i5 < 0) {
                i5 = 0;
            }
            String format2 = String.format("bytes %d-%d/%d", Integer.valueOf(i), Integer.valueOf(i4), Integer.valueOf(d.mo11805c()));
            bVar.mo11329a("Content-Length", String.valueOf(i5));
            bVar.mo11329a("Content-Range", format2);
            bVar.mo11329a("Accept-Ranges", "bytes");
            date = new Date();
        }
        bVar.mo11329a("Date", simpleDateFormat.format(date));
        return bVar;
    }

    /* renamed from: a */
    public C0797ma mo11501a(String str, int i) {
        return this.f379c.get(str).mo11809a(i);
    }

    /* renamed from: a */
    public String mo11502a(String str) {
        for (Map.Entry<String, C0797ma.C0798a> entry : this.f379c.entrySet()) {
            C0797ma.C0798a value = entry.getValue();
            if (entry.getKey().compareTo(str) == 0) {
                return value.mo11816c();
            }
        }
        return this.f379c.get(this.f377a).mo11816c();
    }

    /* renamed from: a */
    public void mo11503a(String str, C0797ma.C0798a aVar) {
        this.f379c.put(aVar.mo11817d(), aVar);
    }

    /* renamed from: a */
    public void mo11504a(String str, String str2) {
        String readLine;
        C0797ma.C0798a b = mo11505b(str);
        if (b != null) {
            String c = b.mo11816c();
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(c.getBytes());
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(byteArrayInputStream));
            String str3 = null;
            loop0:
            while (true) {
                do {
                    try {
                        readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break loop0;
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                } while (!readLine.startsWith("#EXT-X-KEY"));
                str3 = readLine;
            }
            byteArrayInputStream.close();
            if (str3 != null) {
                int indexOf = str3.indexOf("\"");
                int lastIndexOf = str3.lastIndexOf("\"");
                if (indexOf != -1 && lastIndexOf != -1) {
                    String substring = str3.substring(indexOf + 1, lastIndexOf);
                    if (!substring.startsWith(str2)) {
                        b.mo11815b(c.replace(str3, str3.replace(substring, str2 + "/" + substring)));
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public C0797ma.C0798a mo11505b(String str) {
        return this.f379c.get(str);
    }

    /* renamed from: b */
    public C0797ma mo11506b(String str, int i) {
        return this.f379c.get(str).mo11810a((long) i);
    }

    /* renamed from: c */
    public float mo11507c(String str) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(mo11502a(str).getBytes());
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(byteArrayInputStream));
        float f = 0.0f;
        while (true) {
            try {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                } else if (readLine.startsWith("#EXTIN")) {
                    f += Float.parseFloat(readLine.substring(8, readLine.length() - 1));
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        byteArrayInputStream.close();
        return f;
    }

    /* renamed from: d */
    public C0797ma mo11508d(String str) {
        for (Map.Entry<String, C0797ma.C0798a> entry : this.f379c.entrySet()) {
            C0797ma a = entry.getValue().mo11811a(str);
            if (a != null) {
                return a;
            }
        }
        return null;
    }
}

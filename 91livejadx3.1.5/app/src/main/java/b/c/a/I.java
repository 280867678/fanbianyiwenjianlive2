package b.c.a;

import b.b.a.c.b;
import b.c.a.ma;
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

/* loaded from: classes2.dex */
public class I {

    /* renamed from: a  reason: collision with root package name */
    public String f136a;

    /* renamed from: b  reason: collision with root package name */
    public String f137b;
    public Map<String, ma.a> c = new HashMap();

    public I(String str, String str2, String str3) {
        this.f136a = str;
        this.f137b = str3;
    }

    public b a(String str, int i, int i2) {
        Date date;
        int i3;
        b bVar = new b();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.CHINA);
        if (str.toLowerCase().endsWith(".m3u8")) {
            Iterator<Map.Entry<String, ma.a>> it2 = this.c.entrySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    i3 = 0;
                    break;
                }
                Map.Entry<String, ma.a> next = it2.next();
                ma.a value = next.getValue();
                if (next.getKey().compareTo(str) == 0) {
                    i3 = value.c().length();
                    break;
                }
            }
            if (i3 == 0) {
                i3 = this.f137b.length();
            }
            String format = String.format("bytes %d-%d/%d", 0, Integer.valueOf(i3 - 1), Integer.valueOf(i3));
            bVar.a("Content-Length", String.valueOf(i3));
            bVar.a("Content-Range", format);
            bVar.a("Accept-Ranges", "bytes");
            date = new Date();
        } else {
            ma d = d(str);
            if (d == null) {
                return null;
            }
            int i4 = i2;
            if (i4 == -1) {
                i4 = d.c() - 1;
            }
            int i5 = (i4 - i) + 1;
            if (i5 < 0) {
                i5 = 0;
            }
            String format2 = String.format("bytes %d-%d/%d", Integer.valueOf(i), Integer.valueOf(i4), Integer.valueOf(d.c()));
            bVar.a("Content-Length", String.valueOf(i5));
            bVar.a("Content-Range", format2);
            bVar.a("Accept-Ranges", "bytes");
            date = new Date();
        }
        bVar.a("Date", simpleDateFormat.format(date));
        return bVar;
    }

    public ma a(String str, int i) {
        return this.c.get(str).a(i);
    }

    public String a(String str) {
        for (Map.Entry<String, ma.a> entry : this.c.entrySet()) {
            ma.a value = entry.getValue();
            if (entry.getKey().compareTo(str) == 0) {
                return value.c();
            }
        }
        return this.c.get(this.f136a).c();
    }

    public void a(String str, ma.a aVar) {
        this.c.put(aVar.d(), aVar);
    }

    public void a(String str, String str2) {
        String str3;
        String readLine;
        ma.a b2 = b(str);
        if (b2 != null) {
            String c = b2.c();
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(c.getBytes());
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(byteArrayInputStream));
            String str4 = null;
            loop0: while (true) {
                str3 = str4;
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
                str4 = readLine;
            }
            byteArrayInputStream.close();
            if (str4 != null) {
                int indexOf = str4.indexOf("\"");
                int lastIndexOf = str4.lastIndexOf("\"");
                if (indexOf != -1 && lastIndexOf != -1) {
                    String substring = str4.substring(indexOf + 1, lastIndexOf);
                    if (!substring.startsWith(str2)) {
                        b2.b(c.replace(str3, str4.replace(substring, str2 + "/" + substring)));
                    }
                }
            }
        }
    }

    public ma.a b(String str) {
        return this.c.get(str);
    }

    public ma b(String str, int i) {
        return this.c.get(str).a(i);
    }

    public float c(String str) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(a(str).getBytes());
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

    public ma d(String str) {
        for (Map.Entry<String, ma.a> entry : this.c.entrySet()) {
            ma a2 = entry.getValue().a(str);
            if (a2 != null) {
                return a2;
            }
        }
        return null;
    }
}

package com.amazonaws.transform;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes2.dex */
public class StaxUnmarshallerContext {

    /* renamed from: a */
    public final Deque<String> f9092a;

    /* renamed from: b */
    private int f9093b;

    /* renamed from: c */
    private final XmlPullParser f9094c;

    /* renamed from: d */
    private String f9095d;

    /* renamed from: e */
    private Map<String, String> f9096e;

    /* renamed from: f */
    private List<MetadataExpression> f9097f;

    /* renamed from: g */
    private final Map<String, String> f9098g;

    public StaxUnmarshallerContext(XmlPullParser xmlPullParser) {
        this(xmlPullParser, null);
    }

    public StaxUnmarshallerContext(XmlPullParser xmlPullParser, Map<String, String> map) {
        this.f9092a = new LinkedList();
        this.f9095d = "";
        this.f9096e = new HashMap();
        this.f9097f = new ArrayList();
        this.f9094c = xmlPullParser;
        this.f9098g = map;
    }

    /* renamed from: a */
    public String m62029a(String str) {
        Map<String, String> map = this.f9098g;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    /* renamed from: a */
    public String m62030a() throws XmlPullParserException, IOException {
        String nextText = this.f9094c.nextText();
        if (this.f9094c.getEventType() != 3) {
            this.f9094c.next();
        }
        this.f9093b = this.f9094c.getEventType();
        m62021f();
        return nextText;
    }

    /* renamed from: b */
    public int m62026b() {
        return this.f9092a.size();
    }

    /* renamed from: b */
    public boolean m62025b(String str) {
        return m62028a(str, m62026b());
    }

    /* renamed from: a */
    public boolean m62028a(String str, int i) {
        if (".".equals(str)) {
            return true;
        }
        int i2 = i;
        int i3 = -1;
        while (true) {
            i3 = str.indexOf("/", i3 + 1);
            if (i3 <= -1) {
                break;
            } else if (str.charAt(i3 + 1) != '@') {
                i2++;
            }
        }
        if (m62026b() == i2) {
            String str2 = this.f9095d;
            if (str2.endsWith("/" + str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public boolean m62024c() {
        return this.f9093b == 0;
    }

    /* renamed from: d */
    public int m62023d() throws XmlPullParserException, IOException {
        this.f9093b = this.f9094c.next();
        if (this.f9093b == 4) {
            this.f9093b = this.f9094c.next();
        }
        m62021f();
        if (this.f9093b == 2) {
            Iterator<MetadataExpression> it2 = this.f9097f.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                MetadataExpression next = it2.next();
                if (m62028a(next.f9099a, next.f9100b)) {
                    this.f9096e.put(next.f9101c, m62030a());
                    break;
                }
            }
        }
        return this.f9093b;
    }

    /* renamed from: e */
    public Map<String, String> m62022e() {
        return this.f9096e;
    }

    /* renamed from: a */
    public void m62027a(String str, int i, String str2) {
        this.f9097f.add(new MetadataExpression(str, i, str2));
    }

    /* loaded from: classes2.dex */
    private static class MetadataExpression {

        /* renamed from: a */
        public String f9099a;

        /* renamed from: b */
        public int f9100b;

        /* renamed from: c */
        public String f9101c;

        public MetadataExpression(String str, int i, String str2) {
            this.f9099a = str;
            this.f9100b = i;
            this.f9101c = str2;
        }
    }

    /* renamed from: f */
    private void m62021f() {
        int i = this.f9093b;
        if (i == 2) {
            this.f9095d += "/" + this.f9094c.getName();
            this.f9092a.push(this.f9095d);
        } else if (i == 3) {
            this.f9092a.pop();
            this.f9095d = this.f9092a.isEmpty() ? "" : this.f9092a.peek();
        }
    }
}

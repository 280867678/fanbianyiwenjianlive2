package org.apache.http.message;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.http.Header;
import org.apache.http.HeaderIterator;

/* loaded from: classes3.dex */
public class HeaderGroup implements Cloneable, Serializable {

    /* renamed from: a */
    public static final Header[] f44120a = new Header[0];

    /* renamed from: b */
    public final List<Header> f44121b = new ArrayList(16);

    /* renamed from: a */
    public void m664a(Header header) {
        if (header != null) {
            this.f44121b.add(header);
        }
    }

    /* renamed from: b */
    public void m661b(Header header) {
        if (header != null) {
            this.f44121b.remove(header);
        }
    }

    /* renamed from: c */
    public void m660c() {
        this.f44121b.clear();
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    /* renamed from: d */
    public Header[] m657d() {
        List<Header> list = this.f44121b;
        return (Header[]) list.toArray(new Header[list.size()]);
    }

    /* renamed from: e */
    public HeaderIterator m655e() {
        return new BasicListHeaderIterator(this.f44121b, null);
    }

    public String toString() {
        return this.f44121b.toString();
    }

    /* renamed from: a */
    public void m663a(Header[] headerArr) {
        m660c();
        if (headerArr != null) {
            Collections.addAll(this.f44121b, headerArr);
        }
    }

    /* renamed from: b */
    public Header m662b(String str) {
        for (int i = 0; i < this.f44121b.size(); i++) {
            Header header = this.f44121b.get(i);
            if (header.getName().equalsIgnoreCase(str)) {
                return header;
            }
        }
        return null;
    }

    /* renamed from: c */
    public void m658c(Header header) {
        if (header != null) {
            for (int i = 0; i < this.f44121b.size(); i++) {
                if (this.f44121b.get(i).getName().equalsIgnoreCase(header.getName())) {
                    this.f44121b.set(i, header);
                    return;
                }
            }
            this.f44121b.add(header);
        }
    }

    /* renamed from: d */
    public HeaderIterator m656d(String str) {
        return new BasicListHeaderIterator(this.f44121b, str);
    }

    /* renamed from: a */
    public boolean m665a(String str) {
        for (int i = 0; i < this.f44121b.size(); i++) {
            if (this.f44121b.get(i).getName().equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public Header[] m659c(String str) {
        ArrayList arrayList = null;
        for (int i = 0; i < this.f44121b.size(); i++) {
            Header header = this.f44121b.get(i);
            if (header.getName().equalsIgnoreCase(str)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(header);
            }
        }
        return arrayList != null ? (Header[]) arrayList.toArray(new Header[arrayList.size()]) : f44120a;
    }
}

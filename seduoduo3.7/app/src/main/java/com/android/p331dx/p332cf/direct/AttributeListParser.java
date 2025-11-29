package com.android.p331dx.p332cf.direct;

import com.android.p331dx.p332cf.iface.Attribute;
import com.android.p331dx.p332cf.iface.ParseException;
import com.android.p331dx.p332cf.iface.ParseObserver;
import com.android.p331dx.p332cf.iface.StdAttributeList;
import com.android.p331dx.util.ByteArray;
import com.android.p331dx.util.Hex;

/* renamed from: com.android.dx.cf.direct.AttributeListParser */
/* loaded from: classes.dex */
public final class AttributeListParser {

    /* renamed from: a */
    public final DirectClassFile f9441a;

    /* renamed from: b */
    public final int f9442b;

    /* renamed from: c */
    public final int f9443c;

    /* renamed from: d */
    public final AttributeFactory f9444d;

    /* renamed from: e */
    public final StdAttributeList f9445e;

    /* renamed from: f */
    public int f9446f;

    /* renamed from: g */
    public ParseObserver f9447g;

    public AttributeListParser(DirectClassFile directClassFile, int i, int i2, AttributeFactory attributeFactory) {
        if (directClassFile == null) {
            throw new NullPointerException("cf == null");
        } else if (attributeFactory != null) {
            int h = directClassFile.m34708d().m33344h(i2);
            this.f9441a = directClassFile;
            this.f9442b = i;
            this.f9443c = i2;
            this.f9444d = attributeFactory;
            this.f9445e = new StdAttributeList(h);
            this.f9446f = -1;
        } else {
            throw new NullPointerException("attributeFactory == null");
        }
    }

    /* renamed from: a */
    public void m34737a(ParseObserver parseObserver) {
        this.f9447g = parseObserver;
    }

    /* renamed from: b */
    public StdAttributeList m34736b() {
        m34734d();
        return this.f9445e;
    }

    /* renamed from: c */
    public final void m34735c() {
        int size = this.f9445e.size();
        int i = this.f9443c + 2;
        ByteArray d = this.f9441a.m34708d();
        ParseObserver parseObserver = this.f9447g;
        if (parseObserver != null) {
            int i2 = this.f9443c;
            parseObserver.mo34603a(d, i2, 2, "attributes_count: " + Hex.m33308e(size));
        }
        for (int i3 = 0; i3 < size; i3++) {
            try {
                if (this.f9447g != null) {
                    ParseObserver parseObserver2 = this.f9447g;
                    parseObserver2.mo34603a(d, i, 0, "\nattributes[" + i3 + "]:\n");
                    this.f9447g.mo34604a(1);
                }
                Attribute a = this.f9444d.m34739a(this.f9441a, this.f9442b, i, this.f9447g);
                i += a.mo34655a();
                this.f9445e.m34650a(i3, a);
                if (this.f9447g != null) {
                    this.f9447g.mo34604a(-1);
                    ParseObserver parseObserver3 = this.f9447g;
                    parseObserver3.mo34603a(d, i, 0, "end attributes[" + i3 + "]\n");
                }
            } catch (ParseException e) {
                e.m35148a("...while parsing attributes[" + i3 + "]");
                throw e;
            } catch (RuntimeException e2) {
                ParseException parseException = new ParseException(e2);
                parseException.m35148a("...while parsing attributes[" + i3 + "]");
                throw parseException;
            }
        }
        this.f9446f = i;
    }

    /* renamed from: d */
    public final void m34734d() {
        if (this.f9446f < 0) {
            m34735c();
        }
    }

    /* renamed from: a */
    public int m34738a() {
        m34734d();
        return this.f9446f;
    }
}

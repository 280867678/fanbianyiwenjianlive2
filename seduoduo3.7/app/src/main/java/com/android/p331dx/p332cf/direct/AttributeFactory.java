package com.android.p331dx.p332cf.direct;

import com.android.p331dx.p332cf.attrib.RawAttribute;
import com.android.p331dx.p332cf.iface.Attribute;
import com.android.p331dx.p332cf.iface.ParseException;
import com.android.p331dx.p332cf.iface.ParseObserver;
import com.android.p331dx.rop.cst.ConstantPool;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.util.ByteArray;
import com.android.p331dx.util.Hex;

/* renamed from: com.android.dx.cf.direct.AttributeFactory */
/* loaded from: classes.dex */
public class AttributeFactory {
    /* renamed from: a */
    public final Attribute m34739a(DirectClassFile directClassFile, int i, int i2, ParseObserver parseObserver) {
        ParseException e;
        String str;
        if (directClassFile == null) {
            throw new NullPointerException("cf == null");
        } else if (i < 0 || i >= 4) {
            throw new IllegalArgumentException("bad context");
        } else {
            CstString cstString = null;
            try {
                ByteArray d = directClassFile.m34708d();
                ConstantPool e2 = directClassFile.m34707e();
                int h = d.m33344h(i2);
                int i3 = i2 + 2;
                int c = d.m33350c(i3);
                cstString = (CstString) e2.get(h);
                if (parseObserver != null) {
                    try {
                        parseObserver.mo34603a(d, i2, 2, "name: " + cstString.mo33264c());
                        parseObserver.mo34603a(d, i3, 4, "length: " + Hex.m33305h(c));
                    } catch (ParseException e3) {
                        e = e3;
                        StringBuilder sb = new StringBuilder();
                        sb.append("...while parsing ");
                        if (cstString != null) {
                            str = cstString.mo33264c() + " ";
                        } else {
                            str = "";
                        }
                        sb.append(str);
                        sb.append("attribute at offset ");
                        sb.append(Hex.m33305h(i2));
                        e.m35148a(sb.toString());
                        throw e;
                    }
                }
                return mo34678a(directClassFile, i, cstString.m33772j(), i2 + 6, c, parseObserver);
            } catch (ParseException e4) {
                e = e4;
            }
        }
    }

    /* renamed from: a */
    public Attribute mo34678a(DirectClassFile directClassFile, int i, String str, int i2, int i3, ParseObserver parseObserver) {
        ByteArray d = directClassFile.m34708d();
        RawAttribute rawAttribute = new RawAttribute(str, d, i2, i3, directClassFile.m34707e());
        if (parseObserver != null) {
            parseObserver.mo34603a(d, i2, i3, "attribute data");
        }
        return rawAttribute;
    }
}

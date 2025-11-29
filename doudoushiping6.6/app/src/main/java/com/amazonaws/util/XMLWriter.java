package com.amazonaws.util;

import com.alipay.sdk.p086g.C2773a;
import com.amazonaws.AmazonClientException;
import java.io.IOException;
import java.io.Writer;
import java.util.Date;
import java.util.Stack;

/* loaded from: classes2.dex */
public class XMLWriter {

    /* renamed from: a */
    private static final String f9217a = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>";

    /* renamed from: b */
    private final Writer f9218b;

    /* renamed from: c */
    private final String f9219c;

    /* renamed from: d */
    private Stack<String> f9220d;

    /* renamed from: e */
    private boolean f9221e;

    public XMLWriter(Writer writer) {
        this(writer, null);
    }

    public XMLWriter(Writer writer, String str) {
        this.f9220d = new Stack<>();
        this.f9221e = true;
        this.f9218b = writer;
        this.f9219c = str;
        m61833c(f9217a);
    }

    /* renamed from: a */
    public XMLWriter m61836a(String str) {
        m61833c("<" + str);
        if (this.f9221e && this.f9219c != null) {
            m61833c(" xmlns=\"" + this.f9219c + "\"");
            this.f9221e = false;
        }
        m61833c(">");
        this.f9220d.push(str);
        return this;
    }

    /* renamed from: a */
    public XMLWriter m61838a() {
        m61833c("</" + this.f9220d.pop() + ">");
        return this;
    }

    /* renamed from: b */
    public XMLWriter m61834b(String str) {
        m61833c(m61832d(str));
        return this;
    }

    /* renamed from: a */
    public XMLWriter m61835a(Date date) {
        m61833c(m61832d(StringUtils.m61893a(date)));
        return this;
    }

    /* renamed from: a */
    public XMLWriter m61837a(Object obj) {
        m61833c(m61832d(obj.toString()));
        return this;
    }

    /* renamed from: c */
    private void m61833c(String str) {
        try {
            this.f9218b.append((CharSequence) str);
        } catch (IOException e) {
            throw new AmazonClientException("Unable to write XML document", e);
        }
    }

    /* renamed from: d */
    private String m61832d(String str) {
        if (str.contains(C2773a.f5664b)) {
            str = str.replace("&quot;", "\"").replace("&apos;", "'").replace("&lt;", "<").replace("&gt;", ">").replace("&amp;", C2773a.f5664b);
        }
        return str.replace(C2773a.f5664b, "&amp;").replace("\"", "&quot;").replace("'", "&apos;").replace("<", "&lt;").replace(">", "&gt;");
    }
}

package com.googlecode.mp4parser.p235b.p237b;

import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3933l;
import java.nio.ByteBuffer;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* renamed from: com.googlecode.mp4parser.b.b.y */
/* loaded from: classes4.dex */
public class C7369y extends AbstractC7354j {

    /* renamed from: e */
    Date f24482e = new Date();

    /* renamed from: d */
    DateFormat f24481d = new SimpleDateFormat("yyyy-MM-dd'T'kk:mm:ssZ");

    public C7369y() {
        super("©day", 1);
        this.f24481d.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    /* renamed from: a */
    public Date m45575a() {
        return this.f24482e;
    }

    /* renamed from: a */
    public void m45573a(Date date) {
        this.f24482e = date;
    }

    @Override // com.googlecode.mp4parser.p235b.p237b.AbstractC7354j
    /* renamed from: b */
    protected byte[] mo45572b() {
        return C3933l.m57248a(m45571b(this.f24481d.format(this.f24482e)));
    }

    @Override // com.googlecode.mp4parser.p235b.p237b.AbstractC7354j
    /* renamed from: c */
    protected void mo45569c(ByteBuffer byteBuffer) {
        try {
            this.f24482e = this.f24481d.parse(m45574a(C3928g.m57281a(byteBuffer, byteBuffer.remaining())));
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    protected static String m45574a(String str) {
        return str.replaceAll("Z$", "+0000").replaceAll("([0-9][0-9]):([0-9][0-9])$", "$1$2");
    }

    /* renamed from: b */
    protected static String m45571b(String str) {
        return str.replaceAll("\\+0000$", "Z");
    }

    @Override // com.googlecode.mp4parser.p235b.p237b.AbstractC7354j
    /* renamed from: c */
    protected int mo45570c() {
        return C3933l.m57248a(m45571b(this.f24481d.format(this.f24482e))).length;
    }
}

package org.seamless.util.p598d;

import com.tencent.bugly.Bugly;
import java.util.Date;
import java.util.Properties;
import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

/* renamed from: org.seamless.util.d.b */
/* loaded from: classes.dex */
public class C21478b {

    /* renamed from: a */
    protected final Properties f66349a = new Properties();

    /* renamed from: b */
    protected final String f66350b;

    /* renamed from: c */
    protected final String f66351c;

    /* renamed from: d */
    protected final String f66352d;

    public C21478b(String str, String str2, String str3) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Host is required");
        }
        this.f66350b = str;
        this.f66351c = str2;
        this.f66352d = str3;
        this.f66349a.put("mail.smtp.port", "25");
        this.f66349a.put("mail.smtp.socketFactory.fallback", Bugly.SDK_IS_DEV);
        this.f66349a.put("mail.smtp.quitwait", Bugly.SDK_IS_DEV);
        this.f66349a.put("mail.smtp.host", str);
        this.f66349a.put("mail.smtp.starttls.enable", "true");
        if (str2 != null && str3 != null) {
            this.f66349a.put("mail.smtp.auth", "true");
        }
    }

    /* renamed from: a */
    public Properties m1303a() {
        return this.f66349a;
    }

    /* renamed from: b */
    public String m1300b() {
        return this.f66350b;
    }

    /* renamed from: c */
    public String m1298c() {
        return this.f66351c;
    }

    /* renamed from: d */
    public String m1297d() {
        return this.f66352d;
    }

    /* renamed from: a */
    public void m1301a(C21477a aVar) throws MessagingException {
        Session e = m1296e();
        MimeMessage mimeMessage = new MimeMessage(e);
        mimeMessage.setFrom(new InternetAddress(aVar.m1313a()));
        mimeMessage.setRecipients(Message.RecipientType.TO, new InternetAddress[]{new InternetAddress(aVar.m1311b())});
        mimeMessage.setSubject(aVar.m1309c());
        mimeMessage.setSentDate(new Date());
        mimeMessage.setContent(m1299b(aVar));
        Transport a = m1302a(e);
        a.sendMessage(mimeMessage, mimeMessage.getAllRecipients());
        a.close();
    }

    /* renamed from: b */
    protected Multipart m1299b(C21477a aVar) throws MessagingException {
        MimeBodyPart mimeBodyPart = new MimeBodyPart();
        mimeBodyPart.setText(aVar.m1307d());
        MimeMultipart mimeMultipart = new MimeMultipart("alternative");
        mimeMultipart.addBodyPart(mimeBodyPart);
        if (aVar.m1305e() != null) {
            MimeBodyPart mimeBodyPart2 = new MimeBodyPart();
            mimeBodyPart2.setContent(aVar.m1305e(), "text/html");
            mimeMultipart.addBodyPart(mimeBodyPart2);
        }
        return mimeMultipart;
    }

    /* renamed from: e */
    protected Session m1296e() {
        return Session.getInstance(this.f66349a, (Authenticator) null);
    }

    /* renamed from: a */
    protected Transport m1302a(Session session) throws MessagingException {
        String str;
        Transport transport = session.getTransport("smtp");
        String str2 = this.f66351c;
        if (str2 == null || (str = this.f66352d) == null) {
            transport.connect();
        } else {
            transport.connect(str2, str);
        }
        return transport;
    }
}
